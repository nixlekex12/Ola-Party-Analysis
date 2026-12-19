package com.appsflyer.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1ySDK {

    @NotNull
    final String AFInAppEventType;

    @NotNull
    final String values;

    public AFd1ySDK(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "");
        Intrinsics.checkNotNullParameter(r3, "");
        this.values = r2;
        this.AFInAppEventType = r3;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof AFd1ySDK) == true) goto L8;
        return false;
    L8:
        AFd1ySDK r6 = (AFd1ySDK) r5;
        if (Intrinsics.c(this.values, r6.values) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.AFInAppEventType, r6.AFInAppEventType) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.values.hashCode() * 31) + this.AFInAppEventType.hashCode();
    }

    @NotNull
    public final String toString() {
        StringBuilder r0 = new StringBuilder("HostConfig(prefix=");
        r0.append(this.values);
        r0.append(", host=");
        r0.append(this.AFInAppEventType);
        r0.append(')');
        return r0.toString();
    }
}
