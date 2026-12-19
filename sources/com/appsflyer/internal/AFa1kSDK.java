package com.appsflyer.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFa1kSDK implements AFa1gSDK {

    @NotNull
    private Map<String, String> AFKeystoreWrapper;

    public AFa1kSDK() {
        this.AFKeystoreWrapper = new LinkedHashMap();
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    @NotNull
    public final Map<String, String> AFInAppEventParameterName(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "");
        if (this.AFKeystoreWrapper.isEmpty() == false) goto L6;
        Resources r6 = r5.getResources();
        DisplayMetrics r0 = r6.getDisplayMetrics();
        int r7 = r6.getConfiguration().screenLayout & 15;
        this.AFKeystoreWrapper.put("xdp", String.valueOf(r0.xdpi));
        this.AFKeystoreWrapper.put("ydp", String.valueOf(r0.ydpi));
        this.AFKeystoreWrapper.put("x_px", String.valueOf(r0.widthPixels));
        this.AFKeystoreWrapper.put("y_px", String.valueOf(r0.heightPixels));
        this.AFKeystoreWrapper.put("d_dpi", String.valueOf(r0.densityDpi));
        this.AFKeystoreWrapper.put("size", String.valueOf(r7));
    L6:
        return this.AFKeystoreWrapper;
    }
}
