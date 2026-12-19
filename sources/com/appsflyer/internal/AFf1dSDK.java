package com.appsflyer.internal;

import com.appsflyer.AppsFlyerLib;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1dSDK implements AFf1bSDK {
    public AFf1dSDK() {
    }

    @Override // com.appsflyer.internal.AFf1bSDK
    @NotNull
    public final String valueOf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "");
        String r6 = String.format(r5, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1dSDK.AFInAppEventType().getHostName()});
        Intrinsics.checkNotNullExpressionValue(r6, "");
        return r6;
    }
}
