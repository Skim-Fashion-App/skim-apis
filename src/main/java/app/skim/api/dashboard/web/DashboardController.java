package app.skim.api.dashboard.web;

import app.skim.api.commerce.OrderActivity;
import app.skim.api.dashboard.internal.DashboardService;
import app.skim.api.identity.SubscriberStats;
import app.skim.contract.api.DashboardApi;
import app.skim.contract.model.AdminDashboard;
import app.skim.contract.model.DashboardAlert;
import app.skim.contract.model.DashboardAlertType;
import app.skim.contract.model.DashboardOrders;
import app.skim.contract.model.DashboardRevenue;
import app.skim.contract.model.DashboardUsers;
import app.skim.contract.model.WeeklyGrowthPoint;
import java.time.ZoneOffset;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/** Tableau de bord des administrateurs (tag {@code Dashboard}, ADR 0026). */
@RestController
class DashboardController implements DashboardApi {

    private final DashboardService dashboards;

    DashboardController(DashboardService dashboards) {
        this.dashboards = dashboards;
    }

    @Override
    public ResponseEntity<AdminDashboard> getAdminDashboard() {
        DashboardService.Dashboard d = dashboards.dashboard();
        SubscriberStats u = d.users();
        OrderActivity.Summary o = d.orders();
        return ResponseEntity.ok(new AdminDashboard()
                .users(new DashboardUsers().total(u.total()).free(u.free()).premium(u.premium()).testers(u.testers()))
                .orders(new DashboardOrders().total(o.total()).toPlace(o.toPlace()).late(o.late()))
                .revenue(new DashboardRevenue().monthlyRecurring(d.monthlyRecurring()).serviceFees(o.serviceFees())
                        .total(d.monthlyRecurring() + o.serviceFees()))
                .orderVolume(o.volume())
                .averageBasket(o.averageBasket())
                .growth(d.growth().stream()
                        .map(g -> new WeeklyGrowthPoint().weekOf(g.weekOf()).newFree(g.newFree()).newPremium(g.newPremium()))
                        .toList())
                .alerts(d.alerts().stream()
                        .map(a -> new DashboardAlert().type(DashboardAlertType.fromValue(a.type().name())).refId(a.refId())
                                .subject(a.subject()).dueAt(a.dueAt().atOffset(ZoneOffset.UTC)))
                        .toList()));
    }
}
