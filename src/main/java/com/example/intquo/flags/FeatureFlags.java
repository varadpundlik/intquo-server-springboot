package com.example.intquo.flags;

import com.flagsmith.FlagsmithClient;
import com.flagsmith.models.Flags;
import org.springframework.stereotype.Component;

/**
 * Feature-flag checks for the Intquo server.
 *
 * <p>References here are intentionally varied so FlagDoctor can demonstrate
 * FD001 (missing/typo), FD004 (type mismatch) and FD006 (dynamic) findings.
 */
@Component
public class FeatureFlags {
    private static final String INTERVIEW_REVIEW_FLAG = "interview_review_v2";

    private final FlagsmithClient flagsmithClient;

    public FeatureFlags(FlagsmithClient flagsmithClient) {
        this.flagsmithClient = flagsmithClient;
    }

    public boolean isNewUserOnboardingEnabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("new_user_onboarding");
    }

    /** Intentional typo of new_user_onboarding: expected to be reported as missing. */
    public boolean isNewUserOnbordingTypoEnabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("new_user_onbording");
    }

    public boolean isSignupRateLimitEnabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("signup_rate_limit");
    }

    public int signupMaxAttempts() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        int maxAttempts = Integer.parseInt(String.valueOf(flags.getFeatureValue("signup_max_attempts")));
        return maxAttempts;
    }

    public boolean isQuestionSearchV2Enabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("question_search_v2");
    }

    /** Intentional typo of question_search_v2: expected to be reported as missing. */
    public boolean isQuestionSerachV2Enabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("question_serach_v2");
    }

    public int questionPageSize() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        int pageSize = Integer.parseInt(String.valueOf(flags.getFeatureValue("question_page_size")));
        return pageSize;
    }

    public String welcomeBannerText() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        String bannerText = String.valueOf(flags.getFeatureValue("welcome_banner_text"));
        return bannerText;
    }

    public boolean isAiAnswerEnabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("ai_answer_enabled");
    }

    public boolean isInterviewCreateBetaEnabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("interview_create_beta");
    }

    /** Intentional typo of interview_create_beta: expected to be reported as missing. */
    public boolean isInterviewCreteBetaEnabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled("interview_crete_beta");
    }

    public boolean isInterviewReviewV2Enabled() {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled(INTERVIEW_REVIEW_FLAG);
    }

    /** Name is resolved at runtime: expected to be reported as a dynamic reference. */
    public boolean isDynamicFeatureEnabled(String featureName) {
        Flags flags = flagsmithClient.getEnvironmentFlags();
        return flags.isFeatureEnabled(featureName);
    }
}
