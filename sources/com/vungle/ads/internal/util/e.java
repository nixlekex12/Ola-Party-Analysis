package com.vungle.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.vungle.ads.AnalyticsClient;
import java.net.URISyntaxException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {

    @NotNull
    public static final e INSTANCE = null;
    private static final String TAG = null;

    static {
        INSTANCE = new e();
        TAG = e.class.getSimpleName();
    }

    private e() {
    }

    private final Intent getIntentFromUrl(String r5, boolean r6) {
        Intent r1 = null;
        if (r5 != null) goto L20;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == true) goto L14;
        r1 = Intent.parseUri(r5, 0);     // Catch: URISyntaxException -> L8
    L14:
        if (r1 == null) goto L19;
        if (r6 == false) goto L19;
        r1.setFlags(268435456);     // Catch: URISyntaxException -> L8
    L8:
        e = move-exception;
        o.a r7 = o.Companion;
        String r0 = TAG;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r7.e(r0, "url format is not correct " + e.getLocalizedMessage());
    L19:
        return r1;
    L20:
        if (r5.length() == 0) goto L10;
        r2 = false;
        goto L11
    }

    @JvmStatic
    public static final boolean launch(@Nullable String r27, @Nullable String r28, @NotNull Context r29, @Nullable ActivityManager.b r30, @Nullable com.vungle.ads.internal.ui.a r31) {
        Intrinsics.checkNotNullParameter(r29, "context");
        boolean r10 = true;
        if (r27 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L18;
        if (r28 != null) goto L12;
    L15:
        boolean r4 = true;
    L16:
        if (r4 == false) goto L18;
        return false;
    L12:
        if (r28.length() == 0) goto L15;
        r4 = false;
    L18:
        boolean r5 = !(r29 instanceof Activity);
        e r6 = INSTANCE;     // Catch: Exception -> L21
        ActivityManager.Companion.startWhenForeground(r29, r6.getIntentFromUrl(r27, r5), r6.getIntentFromUrl(r28, r5), r30, r31);     // Catch: Exception -> L21
        return true;
    L21:
        e = move-exception;
        if (r27 == null) goto L28;
        if (r27.length() == 0) goto L28;
        r10 = false;
    L28:
        if (r10 == true) goto L30;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 312, "Fail to open " + r27, "", null, null, 24, null);
    L31:
        o.a r1 = o.Companion;
        String r7 = TAG;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r1.e(r7, "Error while opening url" + e.getLocalizedMessage());
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r1.d(r7, "Cannot open url " + r28);
        return false;
    L30:
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 314, "Fail to open " + r28, "", null, null, 24, null);
        goto L31
    L5:
        if (r27.length() == 0) goto L8;
        r3 = false;
        goto L9
    }
}
