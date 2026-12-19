package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzah {
    public static final zzah zza = null;
    private final EnumMap zzb;

    static {
        zza = new zzah(null, null);
    }

    public zzah(Boolean r3, Boolean r4) {
        EnumMap r0 = new EnumMap(zzag.class);
        this.zzb = r0;
        r0.put(zzag.zza, r3);
        r0.put(zzag.zzb, r4);
    }

    public zzah(EnumMap r3) {
        EnumMap r0 = new EnumMap(zzag.class);
        this.zzb = r0;
        r0.putAll(r3);
    }

    public static zzah zza(Bundle r6) {
        if (r6 == null) goto L4;
        EnumMap r0 = new EnumMap(zzag.class);
        zzag[] r1 = zzag.values();
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L9;
        zzag r4 = r1[r3];
        r0.put(r4, zzn(r6.getString(r4.zzd)));
        r3 = r3 + 1;
        goto L6
    L9:
        return new zzah(r0);
    L4:
        return zza;
    }

    public static zzah zzb(String r6) {
        EnumMap r0 = new EnumMap(zzag.class);
        if (r6 == null) goto L21;
        int r1 = 0;
    L5:
        zzag[] r2 = zzag.zzc;
        int r3 = r2.length;
        if (r1 >= 2) goto L21;
        zzag r4 = r2[r1];
        int r5 = r1 + 2;
        if (r5 >= r6.length()) goto L19;
        char r7 = r6.charAt(r5);
        Boolean r8 = null;
        if (r7 != '-') goto L12;
    L18:
        r0.put(r4, r8);
        goto L19
    L12:
        if (r7 != '0') goto L14;
        r8 = Boolean.FALSE;
        goto L18
    L14:
        if (r7 != '1') goto L18;
        r8 = Boolean.TRUE;
    L19:
        r1 = r1 + 1;
    L21:
        return new zzah(r0);
    }

    public static String zzg(Bundle r5) {
        zzag[] r0 = zzag.values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L13;
        zzag r3 = r0[r2];
        if (r5.containsKey(r3.zzd) == false) goto L12;
        String r4 = r5.getString(r3.zzd);
        if (r4 == null) goto L12;
        if (zzn(r4) != null) goto L12;
        return r4;
    L12:
        r2 = r2 + 1;
        goto L3
    L13:
        return null;
    }

    public static boolean zzj(int r0, int r1) {
        if (r0 > r1) goto L5;
        return true;
    L5:
        return false;
    }

    static final int zzm(Boolean r0) {
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.booleanValue() == false) goto L9;
        return 1;
    L9:
        return 2;
    }

    private static Boolean zzn(String r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (r2.equals("granted") == false) goto L10;
        return Boolean.TRUE;
    L10:
        if (r2.equals("denied") == true) goto L12;
        return null;
    L12:
        return Boolean.FALSE;
    }

    public final boolean equals(Object r8) {
        if ((r8 instanceof zzah) == true) goto L5;
        return false;
    L5:
        zzah r9 = (zzah) r8;
        zzag[] r0 = zzag.values();
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L11;
        zzag r4 = r0[r3];
        if (zzm((Boolean) this.zzb.get(r4)) != zzm((Boolean) r9.zzb.get(r4))) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        Iterator r0 = this.zzb.values().iterator();
        int r1 = 17;
    L4:
        if (r0.hasNext() == false) goto L6;
        r1 = (r1 * 31) + zzm((Boolean) r0.next());
        goto L4
    L6:
        return r1;
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder("settings: ");
        zzag[] r1 = zzag.values();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L17;
        zzag r4 = r1[r3];
        if (r3 == 0) goto L7;
        r0.append(", ");
    L7:
        r0.append(r4.name());
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        Boolean r5 = (Boolean) this.zzb.get(r4);
        if (r5 != null) goto L12;
        String r6 = "uninitialized";
    L10:
        r0.append(r6);
        r3 = r3 + 1;
        goto L3
    L12:
        if (true == r5.booleanValue()) goto L14;
        r6 = "denied";
        goto L10
    L14:
        r6 = "granted";
        goto L10
    L17:
        return r0.toString();
    }

    public final zzah zzc(zzah r9) {
        EnumMap r0 = new EnumMap(zzag.class);
        zzag[] r1 = zzag.values();
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L17;
        zzag r5 = r1[r4];
        Boolean r6 = (Boolean) this.zzb.get(r5);
        Boolean r7 = (Boolean) r9.zzb.get(r5);
        if (r6 != null) goto L7;
        r6 = r7;
    L15:
        r0.put(r5, r6);
        r4 = r4 + 1;
        goto L3
    L7:
        if (r7 == null) goto L15;
        if (r6.booleanValue() == true) goto L11;
    L13:
        boolean r8 = false;
    L14:
        r6 = Boolean.valueOf(r8);
        goto L15
    L11:
        if (r7.booleanValue() == false) goto L13;
        r8 = true;
        goto L14
    L17:
        return new zzah(r0);
    }

    public final zzah zzd(zzah r7) {
        EnumMap r0 = new EnumMap(zzag.class);
        zzag[] r1 = zzag.values();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L9;
        zzag r4 = r1[r3];
        Boolean r5 = (Boolean) this.zzb.get(r4);
        if (r5 != null) goto L7;
        r5 = (Boolean) r7.zzb.get(r4);
    L7:
        r0.put(r4, r5);
        r3 = r3 + 1;
        goto L3
    L9:
        return new zzah(r0);
    }

    public final Boolean zze() {
        return (Boolean) this.zzb.get(zzag.zza);
    }

    public final Boolean zzf() {
        return (Boolean) this.zzb.get(zzag.zzb);
    }

    public final String zzh() {
        StringBuilder r0 = new StringBuilder("G1");
        zzag[] r1 = zzag.zzc;
        int r2 = r1.length;
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L14;
        zzag r4 = r1[r3];
        Boolean r5 = (Boolean) this.zzb.get(r4);
        if (r5 != null) goto L9;
        char r6 = '-';
    L12:
        r0.append(r6);
        r3 = r3 + 1;
        goto L4
    L9:
        if (r5.booleanValue() == false) goto L11;
        r6 = '1';
        goto L12
    L11:
        r6 = '0';
        goto L12
    L14:
        return r0.toString();
    }

    public final boolean zzi(zzag r2) {
        Boolean r3 = (Boolean) this.zzb.get(r2);
        if (r3 != null) goto L5;
        return true;
    L5:
        if (r3.booleanValue() == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean zzk(zzah r3) {
        return zzl(r3, (zzag[]) this.zzb.keySet().toArray(new zzag[0]));
    }

    public final boolean zzl(zzah r7, zzag... r8) {
        int r0 = r8.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        zzag r3 = r8[r2];
        Boolean r4 = (Boolean) this.zzb.get(r3);
        Boolean r5 = (Boolean) r7.zzb.get(r3);
        Boolean r6 = Boolean.FALSE;
        if (r4 != r6) goto L10;
        if (r5 == r6) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return false;
    }
}
