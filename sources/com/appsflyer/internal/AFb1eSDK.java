package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface AFb1eSDK {

    public static final class AFa1vSDK {
        public final float AFInAppEventParameterName;

        @Nullable
        public final String valueOf;

        public AFa1vSDK(float r1, @Nullable String r2) {
            this.AFInAppEventParameterName = r1;
            this.valueOf = r2;
        }

        public final boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof AFa1vSDK) == true) goto L8;
            return false;
        L8:
            AFa1vSDK r6 = (AFa1vSDK) r5;
            if (Intrinsics.c(Float.valueOf(this.AFInAppEventParameterName), Float.valueOf(r6.AFInAppEventParameterName)) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.valueOf, r6.valueOf) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public final int hashCode() {
            int r0 = Float.floatToIntBits(this.AFInAppEventParameterName) * 31;
            String r1 = this.valueOf;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public final String toString() {
            StringBuilder r0 = new StringBuilder("BatteryData(level=");
            r0.append(this.AFInAppEventParameterName);
            r0.append(", charging=");
            r0.append(this.valueOf);
            r0.append(')');
            return r0.toString();
        }
    }

    @NotNull
    AFa1vSDK values(@NotNull Context r1);
}
