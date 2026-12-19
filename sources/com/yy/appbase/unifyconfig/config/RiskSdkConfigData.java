package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class RiskSdkConfigData {
    private final boolean initSensor;

    public RiskSdkConfigData() {
        this(false, 1, null);
    }

    public RiskSdkConfigData(boolean r1) {
        this.initSensor = r1;
    }

    public /* synthetic */ RiskSdkConfigData(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        this(r1);
    }

    public static /* synthetic */ RiskSdkConfigData copy$default(RiskSdkConfigData r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.initSensor;
    L6:
        return r0.copy(r1);
    }

    public final boolean component1() {
        return this.initSensor;
    }

    @NotNull
    public final RiskSdkConfigData copy(boolean r2) {
        return new RiskSdkConfigData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof RiskSdkConfigData) == true) goto L9;
        return false;
    L9:
        if (this.initSensor == ((RiskSdkConfigData) r4).initSensor) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean getInitSensor() {
        return this.initSensor;
    }

    public int hashCode() {
        boolean r0 = this.initSensor;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "RiskSdkConfigData(initSensor=" + this.initSensor + ')';
    }
}
