package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class AnimatorDurationScaleProvider {
    private static float defaultSystemAnimatorDurationScale = 1.0f;

    static {
    }

    public AnimatorDurationScaleProvider() {
    }

    @VisibleForTesting
    public static void setDefaultSystemAnimatorDurationScale(float r0) {
        defaultSystemAnimatorDurationScale = r0;
    }

    public float getSystemAnimatorDurationScale(@NonNull ContentResolver r3) {
        return Settings.Global.getFloat(r3, "animator_duration_scale", 1.0f);
    }
}
