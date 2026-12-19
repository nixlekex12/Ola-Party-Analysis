package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzgj {
    private static final Class zza = null;
    private static final zzgy zzb = null;
    private static final zzgy zzc = null;
    private static final zzgy zzd = null;

    static {
        Class<?> r0 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L4
    L5:
        zza = r0;
        zzb = zzj(false);
        zzc = zzj(true);
        zzd = new zzha();
        return;
    L4:
        r0 = null;
        goto L5
    }

    public static zzgy zza() {
        return zzb;
    }

    public static zzgy zzb() {
        return zzc;
    }

    public static zzgy zzc() {
        return zzd;
    }

    static Object zzd(int r5, List r6, zzex r7, Object r8, zzgy r9) {
        if (r7 != null) goto L5;
        return r8;
    L5:
        if ((r6 instanceof RandomAccess) == false) goto L19;
        int r0 = r6.size();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r0) goto L15;
        int r3 = ((Integer) r6.get(r1)).intValue();
        if (r7.zza() == false) goto L13;
        if (r1 == r2) goto L12;
        r6.set(r2, Integer.valueOf(r3));
    L12:
        r2 = r2 + 1;
    L14:
        r1 = r1 + 1;
        goto L7
    L13:
        r8 = zze(r5, r3, r8, r9);
        goto L14
    L15:
        if (r2 == r0) goto L25;
        r6.subList(r2, r0).clear();
        return r8;
    L25:
        return r8;
    L19:
        Iterator r10 = r6.iterator();
    L21:
        if (r10.hasNext() == false) goto L25;
        int r4 = ((Integer) r10.next()).intValue();
        if (r7.zza() == true) goto L21;
        r8 = zze(r5, r4, r8, r9);
        r10.remove();
        goto L21
    }

    static Object zze(int r2, int r3, Object r4, zzgy r5) {
        if (r4 != null) goto L4;
        r4 = r5.zzc();
    L4:
        r5.zzd(r4, r2, r3);
        return r4;
    }

    static void zzf(zzgy r1, Object r2, Object r3) {
        r1.zzf(r2, r1.zzb(r1.zza(r2), r1.zza(r3)));
    }

    public static void zzg(Class r1) {
        if (zzeu.class.isAssignableFrom(r1) == true) goto L11;
        Class r0 = zza;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAssignableFrom(r1) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    static boolean zzh(Object r2, Object r3) {
        if (r2 == r3) goto L9;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.equals(r3) == true) goto L9;
        return false;
    L9:
        return true;
    }

    static void zzi(zzfr r0, Object r1, Object r2, long r3) {
        zzhi.zzp(r1, r3, zzfr.zza(zzhi.zzf(r1, r3), zzhi.zzf(r2, r3)));
    }

    private static zzgy zzj(boolean r6) {
        Class<?> r1 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L5
    L6:
        if (r1 != null) goto L12;
        return null;
    L12:
        return (zzgy) r1.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(r6)});
    L11:
        return null;
    L5:
        r1 = null;
        goto L6
    }
}
