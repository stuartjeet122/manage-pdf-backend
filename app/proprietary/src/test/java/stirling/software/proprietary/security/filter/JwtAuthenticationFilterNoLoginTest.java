package stirling.software.proprietary.security.filter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import stirling.software.common.model.ApplicationProperties;
import stirling.software.proprietary.security.JwtAuthenticationEntryPoint;
import stirling.software.proprietary.security.service.ApiKeyAuthenticationService;
import stirling.software.proprietary.security.service.CustomUserDetailsService;
import stirling.software.proprietary.security.service.JwtServiceInterface;
import stirling.software.proprietary.security.service.UserService;

class JwtAuthenticationFilterNoLoginTest {

    @Test
    void allowsAnonymousApiRequestsWhenLoginIsDisabled() throws Exception {
        JwtServiceInterface jwtService = mock(JwtServiceInterface.class);
        JwtAuthenticationFilter filter =
                new JwtAuthenticationFilter(
                        jwtService,
                        mock(UserService.class),
                        mock(CustomUserDetailsService.class),
                        new JwtAuthenticationEntryPoint(),
                        new ApplicationProperties.Security(),
                        mock(ApiKeyAuthenticationService.class));
        MockHttpServletRequest request =
                new MockHttpServletRequest("POST", "/api/v1/convert/img/pdf");
        MockHttpServletResponse response = new MockHttpServletResponse();
        MockFilterChain chain = new MockFilterChain();

        filter.doFilter(request, response, chain);

        assertThat(chain.getRequest()).isSameAs(request);
        assertThat(response.getStatus()).isEqualTo(200);
        verifyNoInteractions(jwtService);
    }
}
