package app.skim.api;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.util.ClassUtils;
import org.springframework.web.bind.annotation.RestController;

/**
 * Suivi de l'implémentation du contrat : chaque interface générée ({@code *Api}, une par tag) doit être
 * implémentée par un contrôleur, ou figurer dans {@link #PENDING}. La liste se vide module après module ;
 * le test échoue aussi si une interface implémentée y figure encore.
 */
class ContractImplementationTest {

    /** Interfaces du contrat non encore implémentées (ordre du plan : ADR 0004). */
    private static final Set<String> PENDING = Set.of(
            "IdentityApi", "ProfileApi", "CatalogApi", "TeamApi", "CurationApi", "DropsApi");

    @Test
    void everyContractInterfaceIsImplementedOrExplicitlyPending() throws Exception {
        Set<String> contract = scan("app.skim.contract.api", false).stream()
                .filter(name -> name.endsWith("Api"))
                .collect(Collectors.toCollection(TreeSet::new));
        Set<String> implemented = new TreeSet<>();
        for (String controller : scan("app.skim.api", true)) {
            Class<?> type = ClassUtils.forName(controller, getClass().getClassLoader());
            Arrays.stream(type.getInterfaces())
                    .filter(i -> i.getPackageName().equals("app.skim.contract.api"))
                    .forEach(i -> implemented.add(i.getSimpleName()));
        }

        assertThat(contract).as("interfaces générées").isNotEmpty().containsAll(PENDING);
        assertThat(implemented).as("interfaces implémentées encore marquées en attente").doesNotContainAnyElementsOf(PENDING);
        assertThat(contract).as("interfaces ni implémentées ni en attente")
                .allMatch(name -> implemented.contains(name) || PENDING.contains(name));
    }

    private static Set<String> scan(String basePackage, boolean controllers) {
        ClassPathScanningCandidateComponentProvider scanner = new ClassPathScanningCandidateComponentProvider(false) {
            @Override
            protected boolean isCandidateComponent(org.springframework.beans.factory.annotation.AnnotatedBeanDefinition def) {
                return controllers ? def.getMetadata().isConcrete() : def.getMetadata().isInterface();
            }
        };
        scanner.addIncludeFilter(controllers
                ? new AnnotationTypeFilter(RestController.class)
                : (reader, factory) -> reader.getClassMetadata().isInterface());
        return scanner.findCandidateComponents(basePackage).stream()
                .map(BeanDefinition::getBeanClassName)
                .map(name -> controllers ? name : ClassUtils.getShortName(name))
                .collect(Collectors.toSet());
    }
}
