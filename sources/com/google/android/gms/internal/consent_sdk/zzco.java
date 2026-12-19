package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzco {
    @Nullable
    public static zzcm zza(Context r3, String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L21;
        String[] r5 = r4.split("/", -1);
        int r0 = r5.length;
        if (r0 != 1) goto L9;
        String r6 = String.valueOf(r3.getPackageName());
        String r7 = r5[0];
        String r8 = r6.concat("_preferences");
    L12:
        if (TextUtils.isEmpty(r8) == false) goto L14;
        return null;
    L14:
        if (TextUtils.isEmpty(r7) == false) goto L16;
        return null;
    L16:
        return new zzcm(r8, r7);
    L9:
        if (r0 != 2) goto L17;
        r8 = r5[0];
        r7 = r5[1];
        goto L12
    L17:
        return null;
    L21:
        return null;
    }

    public static void zzb(Context r3, Set r4) {
        zzcn r0 = new zzcn(r3);
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        zzcm r1 = zza(r3, (String) r5.next());
        if (r1 == null) goto L4;
        zzcn.zza(r0, r1.zza).remove(r1.zzb);
        goto L4
    L9:
        r0.zzb();
    }
}
