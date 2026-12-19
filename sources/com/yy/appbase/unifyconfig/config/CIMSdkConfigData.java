package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class CIMSdkConfigData {
    private final boolean enableKMM;

    public CIMSdkConfigData() {
        this(false, 1, null);
    }

    public CIMSdkConfigData(boolean r1) {
        this.enableKMM = r1;
    }

    public /* synthetic */ CIMSdkConfigData(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        this(r1);
    }

    public static /* synthetic */ CIMSdkConfigData copy$default(CIMSdkConfigData r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.enableKMM;
    L6:
        return r0.copy(r1);
    }

    public final boolean component1() {
        return this.enableKMM;
    }

    @NotNull
    public final CIMSdkConfigData copy(boolean r2) {
        return new CIMSdkConfigData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof CIMSdkConfigData) == true) goto L9;
        return false;
    L9:
        if (this.enableKMM == ((CIMSdkConfigData) r4).enableKMM) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean getEnableKMM() {
        return this.enableKMM;
    }

    public int hashCode() {
        boolean r0 = this.enableKMM;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "CIMSdkConfigData(enableKMM=" + this.enableKMM + ')';
    }
}
