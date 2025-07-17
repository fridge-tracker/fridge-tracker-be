package com.fridgetracker.fridgetrackerbe.infrastructure.persistence;

import org.springframework.data.domain.AuditorAware;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.security.Principal;
import java.util.Optional;

class AuditorAwareImpl implements AuditorAware<String> {

    /**
     * Returns an optional containing the default auditor.
     *
     * @return an optional containing the default auditor.
     */
    @Override
    @NonNull
    public Optional<String> getCurrentAuditor() {
        return Optional.of(SecurityContextHolder.getContext())
                .map(SecurityContext::getAuthentication)
                .map(Principal::getName)
                .or(() -> Optional.of("anonymousUser"));
    }
}
