package app.skim.api.shared.config;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.mock.env.MockEnvironment;

class RequiredSettingsCheckTest {

    private final RequiredSettingsCheck check = new RequiredSettingsCheck();

    @Test
    void prodWithoutVariablesFailsWithTheirNames() {
        MockEnvironment env = new MockEnvironment();
        env.setActiveProfiles("prod");
        env.setProperty("SKIM_DB_URL", "jdbc:postgresql://db/skim");
        assertThatThrownBy(() -> check.postProcessEnvironment(env, new SpringApplication()))
                .hasMessageContaining("SKIM_DB_PASSWORD")
                .hasMessageContaining("SKIM_COOKIE_DOMAIN")
                .hasMessageNotContaining("SKIM_DB_URL");
    }

    @Test
    void prodWithAllVariablesStarts() {
        MockEnvironment env = new MockEnvironment();
        env.setActiveProfiles("prod");
        RequiredSettingsCheck.REQUIRED_IN_PROD.forEach(name -> env.setProperty(name, "x"));
        assertThatCode(() -> check.postProcessEnvironment(env, new SpringApplication())).doesNotThrowAnyException();
    }

    @Test
    void otherProfilesAreNotConcerned() {
        MockEnvironment env = new MockEnvironment();
        env.setActiveProfiles("dev");
        assertThatCode(() -> check.postProcessEnvironment(env, new SpringApplication())).doesNotThrowAnyException();
    }
}
