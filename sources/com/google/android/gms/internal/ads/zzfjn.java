package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfjn implements zzfjm {
    private final Object[] zza;

    public zzfjn(com.google.android.gms.ads.internal.client.zzl r3, String r4, int r5, String r6, com.google.android.gms.ads.internal.client.zzw r7) {
        HashSet r0 = new HashSet(Arrays.asList(r6.split(",")));
        ArrayList r1 = new ArrayList();
        r1.add(r6);
        r1.add(r4);
        if (r0.contains("networkType") == false) goto L6;
        r1.add(Integer.valueOf(r5));
    L6:
        if (r0.contains("birthday") == false) goto L9;
        r1.add(Long.valueOf(r3.zzb));
    L9:
        if (r0.contains("extras") == false) goto L13;
        String r8 = zza(r3.zzc);
    L11:
        r1.add(r8);
    L16:
        if (r0.contains("gender") == false) goto L19;
        r1.add(Integer.valueOf(r3.zzd));
    L19:
        if (r0.contains("keywords") == false) goto L25;
        List r9 = r3.zze;
        if (r9 == null) goto L23;
        r1.add(r9.toString());
        goto L25
    L23:
        r1.add(null);
    L25:
        if (r0.contains("isTestDevice") == false) goto L28;
        r1.add(Boolean.valueOf(r3.zzf));
    L28:
        if (r0.contains("tagForChildDirectedTreatment") == false) goto L31;
        r1.add(Integer.valueOf(r3.zzg));
    L31:
        if (r0.contains("manualImpressionsEnabled") == false) goto L34;
        r1.add(Boolean.valueOf(r3.zzh));
    L34:
        if (r0.contains("publisherProvidedId") == false) goto L37;
        r1.add(r3.zzi);
    L37:
        if (r0.contains("location") == false) goto L43;
        Location r10 = r3.zzk;
        if (r10 == null) goto L41;
        r1.add(r10.toString());
        goto L43
    L41:
        r1.add(null);
    L43:
        if (r0.contains("contentUrl") == false) goto L46;
        r1.add(r3.zzl);
    L46:
        if (r0.contains("networkExtras") == false) goto L49;
        r1.add(zza(r3.zzm));
    L49:
        if (r0.contains("customTargeting") == false) goto L52;
        r1.add(zza(r3.zzn));
    L52:
        if (r0.contains("categoryExclusions") == false) goto L58;
        List r11 = r3.zzo;
        if (r11 == null) goto L56;
        r1.add(r11.toString());
        goto L58
    L56:
        r1.add(null);
    L58:
        if (r0.contains("requestAgent") == false) goto L61;
        r1.add(r3.zzp);
    L61:
        if (r0.contains("requestPackage") == false) goto L64;
        r1.add(r3.zzq);
    L64:
        if (r0.contains("isDesignedForFamilies") == false) goto L67;
        r1.add(Boolean.valueOf(r3.zzr));
    L67:
        if (r0.contains("tagForUnderAgeOfConsent") == false) goto L70;
        r1.add(Integer.valueOf(r3.zzt));
    L70:
        if (r0.contains("maxAdContentRating") == false) goto L73;
        r1.add(r3.zzu);
    L73:
        if (r0.contains("orientation") == false) goto L77;
        if (r7 == null) goto L76;
        r1.add(Integer.valueOf(r7.zza));
        goto L77
    L76:
        r1.add(null);
    L77:
        this.zza = r1.toArray();
        return;
    L13:
        if (r0.contains("npa") == false) goto L16;
        r8 = r3.zzc.getString("npa");
        goto L11
    }

    @Nullable
    private static String zza(@Nullable Bundle r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        StringBuilder r0 = new StringBuilder();
        Iterator r1 = new TreeSet(r4.keySet()).iterator();
    L7:
        if (r1.hasNext() == false) goto L17;
        Object r2 = r4.get((String) r1.next());
        if (r2 != null) goto L12;
        String r3 = "null";
    L15:
        r0.append(r3);
        goto L7
    L12:
        if ((r2 instanceof Bundle) == false) goto L14;
        r3 = zza((Bundle) r2);
        goto L15
    L14:
        r3 = r2.toString();
        goto L15
    L17:
        return r0.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfjm
    public final boolean equals(Object r2) {
        if ((r2 instanceof zzfjn) == true) goto L7;
        return false;
    L7:
        return Arrays.equals(this.zza, ((zzfjn) r2).zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfjm
    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        Object[] r0 = this.zza;
        return "[PoolKey#" + Arrays.hashCode(r0) + " " + Arrays.toString(r0) + "]";
    }
}
