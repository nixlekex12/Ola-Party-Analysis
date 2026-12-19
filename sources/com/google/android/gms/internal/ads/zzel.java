package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.Spanned;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class zzel {
    private static final String zza = null;
    private static final String zzb = null;
    private static final String zzc = null;
    private static final String zzd = null;
    private static final String zze = null;

    static {
        zza = Integer.toString(0, 36);
        zzb = Integer.toString(1, 36);
        zzc = Integer.toString(2, 36);
        zzd = Integer.toString(3, 36);
        zze = Integer.toString(4, 36);
    }

    public static ArrayList zza(Spanned r8) {
        ArrayList r0 = new ArrayList();
        int r3 = 0;
        zzen[] r1 = (zzen[]) r8.getSpans(0, r8.length(), zzen.class);
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        zzen r5 = r1[r4];
        r0.add(zzb(r8, r5, 1, r5.zza()));
        r4 = r4 + 1;
        goto L3
    L5:
        zzep[] r6 = (zzep[]) r8.getSpans(0, r8.length(), zzep.class);
        int r7 = r6.length;
        int r9 = 0;
    L6:
        if (r9 >= r7) goto L8;
        zzep r10 = r6[r9];
        r0.add(zzb(r8, r10, 2, r10.zza()));
        r9 = r9 + 1;
        goto L6
    L8:
        zzem[] r11 = (zzem[]) r8.getSpans(0, r8.length(), zzem.class);
        int r12 = r11.length;
    L9:
        if (r3 >= r12) goto L11;
        r0.add(zzb(r8, r11[r3], 3, null));
        r3 = r3 + 1;
        goto L9
    L11:
        return r0;
    }

    private static Bundle zzb(Spanned r3, Object r4, int r5, @Nullable Bundle r6) {
        Bundle r0 = new Bundle();
        r0.putInt(zza, r3.getSpanStart(r4));
        r0.putInt(zzb, r3.getSpanEnd(r4));
        r0.putInt(zzc, r3.getSpanFlags(r4));
        r0.putInt(zzd, r5);
        if (r6 == null) goto L5;
        r0.putBundle(zze, r6);
    L5:
        return r0;
    }
}
