package com.springbootstartertemplate.controller;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.springbootstartertemplate.security.services.UserPrinciple;

/**
 * Base class for all REST controllers.
 * Provides shared logger, HTTP status constants, and per-request locale resolution.
 *
 * TODO: Restrict @CrossOrigin origins from "*" to your frontend domain before going to production.
 */
@CrossOrigin(origins = "*", maxAge = 3600)
public abstract class AbstractController {

    protected static final Logger LOGGER = LoggerFactory.getLogger(AbstractController.class);

    protected static final int HTTP_STATUS_OK = 200;
    protected static final int HTTP_STATUS_KO = 500;

    /**
     * Sets the request locale from the authenticated user's preferred language.
     * Falls back to French ("fr") when the principal is null or has no language set.
     */
    protected void setLocaleContextHolder(UserPrinciple principal) {
        if (principal != null && principal.getUserLanguage() != null) {
            LocaleContextHolder.setLocale(Locale.forLanguageTag(principal.getUserLanguage()), false);
        } else {
            LocaleContextHolder.setLocale(Locale.forLanguageTag("fr"), false);
            if (principal != null) {
                principal.setUserLanguage("fr");
            }
        }
    }
}
