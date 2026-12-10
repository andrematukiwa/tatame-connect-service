package com.tatame.connect.feature.auth.security;

import com.tatame.connect.feature.auth.repository.UserRepository;
import com.tatame.connect.feature.auth.repository.entity.UserEntity;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String AUTH_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(
        @NonNull HttpServletRequest request,
        @NonNull HttpServletResponse response,
        @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        String header = request.getHeader(AUTH_HEADER);

        if (header != null && header.startsWith(BEARER_PREFIX)) {
            String token = header.substring(BEARER_PREFIX.length());
            jwtService.parseToken(token)
                // Um token emitido antes da desativacao da conta deixa de valer na hora.
                .filter(authenticatedUser -> userRepository.findById(authenticatedUser.userId())
                    .map(UserEntity::isAtivo)
                    .orElse(false))
                .ifPresent(authenticatedUser -> {
                var authority = new SimpleGrantedAuthority("ROLE_" + authenticatedUser.role().name());
                var authentication = new UsernamePasswordAuthenticationToken(
                    authenticatedUser.userId(),
                    null,
                    List.of(authority)
                );
                SecurityContextHolder.getContext().setAuthentication(authentication);
            });
        }

        filterChain.doFilter(request, response);
    }
}
