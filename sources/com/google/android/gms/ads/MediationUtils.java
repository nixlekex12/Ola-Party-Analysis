package com.google.android.gms.ads;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbep;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MediationUtils {
    public MediationUtils() {
    }

    @Nullable
    public static AdSize findClosestSize(@NonNull Context r10, @NonNull AdSize r11, @NonNull List<AdSize> r12) {
        AdSize r0 = null;
        if (r12 == null) goto L41;
        if (r11 == null) goto L41;
        if (r11.zzh() == false) goto L9;
    L11:
        Iterator<AdSize> r13 = r12.iterator();
    L13:
        if (r13.hasNext() == false) goto L41;
        AdSize r14 = r13.next();
        if (r14 == null) goto L13;
        int r1 = r11.getWidth();
        int r2 = r14.getWidth();
        int r3 = r11.getHeight();
        double r4 = ((double) r1) * 0.5d;
        double r6 = r2;
        int r8 = r14.getHeight();
        if (r4 > r6) goto L13;
        if (r1 < r2) goto L13;
        if (r11.zzi() == true) goto L21;
        if (r11.zzh() == true) goto L30;
        if ((((double) r3) * 0.7d) > r8) goto L13;
        if (r3 < r8) goto L13;
    L36:
        if (r0 == null) goto L40;
        if ((r0.getWidth() * r0.getHeight()) > (r14.getWidth() * r14.getHeight())) goto L13;
    L40:
        r0 = r14;
        goto L13
    L30:
        if (r11.zzb() < r8) goto L13;
    L21:
        int r5 = r11.zza();
        if (((Integer) zzba.zzc().zza(zzbep.zzhW)).intValue() > r2) goto L13;
        if (((Integer) zzba.zzc().zza(zzbep.zzhX)).intValue() > r8) goto L13;
        if (r5 < r8) goto L13;
    L9:
        if (r11.zzi() == true) goto L11;
        float r7 = r10.getResources().getDisplayMetrics().density;
        r11 = new AdSize(Math.round(r11.getWidthInPixels(r10) / r7), Math.round(r11.getHeightInPixels(r10) / r7));
    L41:
        return r0;
    }
}
