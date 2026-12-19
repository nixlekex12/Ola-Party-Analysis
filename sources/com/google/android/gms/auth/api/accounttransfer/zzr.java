package com.google.android.gms.auth.api.accounttransfer;

import android.os.Bundle;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr implements Api.ApiOptions.Optional {
    public static final zzr zza = null;
    private final Bundle zzb;

    static {
        Bundle r0 = new Bundle();
        if (r0.containsKey("accountTypes") == true) goto L5;
        r0.putStringArrayList("accountTypes", new ArrayList(0));
    L5:
        zza = new zzr(r0, null);
    }

    /* synthetic */ zzr(Bundle r1, zzq r2) {
        this.zzb = r1;
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof zzr) == true) goto L8;
        return false;
    L8:
        Bundle r1 = zza();
        Bundle r8 = ((zzr) r7).zza();
        if (r1.size() == r8.size()) goto L11;
        return false;
    L11:
        Iterator<String> r3 = r1.keySet().iterator();
    L13:
        if (r3.hasNext() == false) goto L20;
        String r4 = r3.next();
        if (r8.containsKey(r4) == false) goto L16;
        if (Objects.equal(r1.get(r4), r8.get(r4)) == true) goto L13;
        return false;
    L16:
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        Bundle r0 = zza();
        int r2 = r0.size();
        ArrayList r1 = new ArrayList(r2 + r2);
        ArrayList r3 = new ArrayList(r0.keySet());
        Collections.sort(r3);
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L6;
        String r6 = (String) r3.get(r5);
        r1.add(r6);
        r1.add(r0.get(r6));
        r5 = r5 + 1;
        goto L3
    L6:
        return Objects.hashCode(new Object[]{r1});
    }

    public final Bundle zza() {
        return new Bundle(this.zzb);
    }
}
