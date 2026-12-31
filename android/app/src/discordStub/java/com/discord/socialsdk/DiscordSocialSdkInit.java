package com.discord.socialsdk;

import android.app.Activity;

/**
 * Minimal compile-time stub used only when building with -Pnoise.discord=false.
 * Real Discord Social SDK is used when noise.discord is not false.
 */
public final class DiscordSocialSdkInit {
    private DiscordSocialSdkInit() {}

    public static void setEngineActivity(Activity activity) {
        // no-op stub
    }
}
