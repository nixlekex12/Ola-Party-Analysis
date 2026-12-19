package com.yy.appbase.service;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class SplashModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    private a appOpenAdStatus;

    public SplashModuleData() {
        this.appOpenAdStatus = new a(0, false, false, 7, null);
    }

    @NotNull
    public final a getAppOpenAdStatus() {
        return this.appOpenAdStatus;
    }

    public final void setAppOpenAdStatus(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.appOpenAdStatus = r2;
    }
}
