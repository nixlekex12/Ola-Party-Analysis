package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class Objects {

    @KeepForSdk
    public static final class ToStringHelper {
        private final List zza;
        private final Object zzb;

        /* synthetic */ ToStringHelper(Object r1, zzai r2) {
            Preconditions.checkNotNull(r1);
            this.zzb = r1;
            this.zza = new ArrayList();
        }

        @NonNull
        @CanIgnoreReturnValue
        @KeepForSdk
        public ToStringHelper add(@NonNull String r2, @Nullable Object r3) {
            Preconditions.checkNotNull(r2);
            this.zza.add(r2 + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(r3));
            return this;
        }

        @NonNull
        @KeepForSdk
        public String toString() {
            StringBuilder r0 = new StringBuilder(100);
            r0.append(this.zzb.getClass().getSimpleName());
            r0.append('{');
            int r1 = this.zza.size();
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L8;
            r0.append((String) this.zza.get(r2));
            if (r2 >= (r1 - 1)) goto L7;
            r0.append(", ");
        L7:
            r2 = r2 + 1;
            goto L3
        L8:
            r0.append('}');
            return r0.toString();
        }
    }

    private Objects() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static boolean checkBundlesEquality(@NonNull Bundle r5, @NonNull Bundle r6) {
        if (r5 == null) goto L19;
        if (r6 == null) goto L19;
        if (r5.size() == r6.size()) goto L9;
        return false;
    L9:
        Set<String> r2 = r5.keySet();
        if (r2.containsAll(r6.keySet()) == true) goto L12;
        return false;
    L12:
        Iterator<String> r3 = r2.iterator();
    L14:
        if (r3.hasNext() == false) goto L18;
        String r4 = r3.next();
        if (equal(r5.get(r4), r6.get(r4)) == true) goto L14;
        return false;
    L18:
        return true;
    L19:
        if (r5 != r6) goto L21;
        return true;
    L21:
        return false;
    }

    @KeepForSdk
    public static boolean equal(@Nullable Object r2, @Nullable Object r3) {
        if (r2 == r3) goto L9;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.equals(r3) == true) goto L9;
        return false;
    L9:
        return true;
    }

    @KeepForSdk
    public static int hashCode(@NonNull Object... r0) {
        return Arrays.hashCode(r0);
    }

    @NonNull
    @KeepForSdk
    public static ToStringHelper toStringHelper(@NonNull Object r2) {
        return new ToStringHelper(r2, null);
    }
}
