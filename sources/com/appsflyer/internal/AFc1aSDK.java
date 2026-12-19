package com.appsflyer.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class AFc1aSDK {

    @Nullable
    public final String AFInAppEventType;

    @NotNull
    public final AFd1zSDK AFKeystoreWrapper;

    @NotNull
    public final String values;

    public AFc1aSDK(@NotNull String r2, @Nullable String r3, @NotNull AFd1zSDK r4) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r4, "");
        this.values = r2;
        this.AFInAppEventType = r3;
        this.AFKeystoreWrapper = r4;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AFc1aSDK) == true) goto L8;
        return false;
    L8:
        AFc1aSDK r6 = (AFc1aSDK) r5;
        if (Intrinsics.c(this.values, r6.values) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.AFInAppEventType, r6.AFInAppEventType) == true) goto L15;
        return false;
    L15:
        if (this.AFKeystoreWrapper == r6.AFKeystoreWrapper) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r0 = this.values.hashCode() * 31;
        String r1 = this.AFInAppEventType;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((r0 + r2) * 31) + this.AFKeystoreWrapper.hashCode();
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public final String toString() {
        StringBuilder r0 = new StringBuilder("AFc1aSDK(AFKeystoreWrapper=");
        r0.append(this.values);
        r0.append(", AFInAppEventType=");
        r0.append(this.AFInAppEventType);
        r0.append(", valueOf=");
        r0.append(this.AFKeystoreWrapper);
        r0.append(')');
        return r0.toString();
    }
}
