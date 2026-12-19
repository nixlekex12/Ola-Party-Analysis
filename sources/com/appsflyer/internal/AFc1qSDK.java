package com.appsflyer.internal;

import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1qSDK {

    @VisibleForTesting
    private static String AFInAppEventParameterName;

    @VisibleForTesting
    private static String AFKeystoreWrapper;
    public final AFc1lSDK valueOf;
    public final ExecutorService values;

    public AFc1qSDK() {
    }

    public AFc1qSDK(AFc1lSDK r1, ExecutorService r2) {
        this.valueOf = r1;
        this.values = r2;
    }

    @NotNull
    public static final List<StackTraceElement> AFInAppEventParameterName(@NotNull Throwable r10) {
        Intrinsics.checkNotNullParameter(r10, "");
        StackTraceElement[] r11 = r10.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(r11, "");
        ArrayList r1 = new ArrayList();
        int r2 = r11.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L11;
        StackTraceElement r5 = r11[r4];
        String r6 = r5.getClassName();
        Intrinsics.checkNotNullExpressionValue(r6, "");
        if (kotlin.text.h.P(r6, "com.appsflyer", false, 2, null) == true) goto L8;
        r5 = null;
    L8:
        if (r5 == null) goto L10;
        r1.add(r5);
    L10:
        r4 = r4 + 1;
        goto L3
    L11:
        return r1;
    }

    public static void AFInAppEventParameterName(String r2) {
        if (AFKeystoreWrapper != null) goto L5;
        AFKeystoreWrapper(AFa1dSDK.AFInAppEventType().AFInAppEventParameterName().onInstallConversionDataLoadedNative().AFInAppEventParameterName);
    L5:
        String r0 = AFKeystoreWrapper;
        if (r0 == null) goto L9;
        AFLogger.afInfoLog(r2.replace(r0, AFInAppEventParameterName));
        return;
    }

    public static void AFKeystoreWrapper(String r3) {
        AFKeystoreWrapper = r3;
        if (r3 != null) goto L5;
        return;
    L5:
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L7:
        if (r1 >= r3.length()) goto L15;
        if (r1 != 0) goto L10;
    L13:
        r0.append(r3.charAt(r1));
    L14:
        r1 = r1 + 1;
        goto L7
    L10:
        if (r1 == (r3.length() - 1)) goto L13;
        r0.append("*");
        goto L14
    L15:
        AFInAppEventParameterName = r0.toString();
    }
}
