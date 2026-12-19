package com.google.android.gms.ads.internal.util.client;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Objects;
import java.lang.reflect.Array;
import java.util.Iterator;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzn {
    public static boolean zza(@Nullable Bundle r9, @Nullable Bundle r10) {
        if (r9 == null) goto L43;
        if (r10 == null) goto L43;
        if (r9.size() == r10.size()) goto L8;
        return false;
    L8:
        Iterator<String> r2 = r9.keySet().iterator();
    L10:
        if (r2.hasNext() == false) goto L42;
        String r3 = r2.next();
        if (r10.containsKey(r3) == false) goto L13;
        Object r4 = r9.get(r3);
        Object r5 = r10.get(r3);
        if (r4 == null) goto L41;
        if (r5 == null) goto L41;
        if ((r4 instanceof Bundle) == true) goto L21;
        if (r4.getClass().isArray() == true) goto L27;
        if (r4.equals(r5) == true) goto L10;
        return false;
    L27:
        int r6 = Array.getLength(r4);
        if (r5.getClass().isArray() == false) goto L37;
        if (r6 != Array.getLength(r5)) goto L37;
        int r7 = 0;
    L32:
        if (r7 >= r6) goto L10;
        if (Objects.equal(Array.get(r4, r7), Array.get(r5, r7)) == false) goto L35;
        r7 = r7 + 1;
        goto L32
    L35:
        return false;
    L37:
        return false;
    L21:
        if ((r5 instanceof Bundle) == false) goto L24;
        if (zza((Bundle) r4, (Bundle) r5) == true) goto L10;
    L24:
        return false;
    L41:
        r10 = r5;
        r9 = r4;
        goto L43
    L13:
        return false;
    L42:
        return true;
    L43:
        if (r9 != null) goto L46;
        if (r10 != null) goto L46;
        return true;
    L46:
        return false;
    }
}
