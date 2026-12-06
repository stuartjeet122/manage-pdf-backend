package stirling.software.SPDF.config;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class AccountFreeApiFilter extends OncePerRequestFilter {

    private static final List<String> BLOCKED_PATHS =
            List.of(
                    "/api/v1/auth",
                    "/api/v1/user",
                    "/api/v1/user-role",
                    "/api/v1/team",
                    "/api/v1/invite",
                    "/api/v1/account-link",
                    "/api/v1/mcp",
                    "/api/v1/payg",
                    "/api/v1/procurement",
                    "/api/v1/admin/login-agreement",
                    "/api/v1/admin/signature-logo",
                    "/api/v1/proprietary/signatures",
                    "/api/v1/general/signatures",
                    "/api/v1/proprietary/ui-data/login",
                    "/api/v1/proprietary/ui-data/teams",
                    "/api/v1/security/cert-sign",
                    "/api/v1/security/timestamp-pdf",
                    "/api/v1/security/remove-cert-sign",
                    "/api/v1/security/validate-signature",
                    "/api/v1/security/verify-pdf",
                    "/workflow/sign");

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getRequestURI();
        boolean blocked = BLOCKED_PATHS.stream()
                .anyMatch(prefix -> path.equals(prefix) || path.startsWith(prefix + "/"));

        if (blocked) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        filterChain.doFilter(request, response);
    }
}
