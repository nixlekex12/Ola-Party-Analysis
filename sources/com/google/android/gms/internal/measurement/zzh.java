package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzh {
    public static double zza(double r3) {
        if (Double.isNaN(r3) == false) goto L6;
        return 0.0d;
    L6:
        if (Double.isInfinite(r3) == false) goto L8;
    L16:
        return r3;
    L8:
        if (r3 == 0.0d) goto L16;
        if (r3 == 0.0d) goto L16;
        if (r3 <= 0.0d) goto L13;
        int r0 = 1;
    L15:
        return ((double) r0) * Math.floor(Math.abs(r3));
    L13:
        r0 = -1;
        goto L15
    }

    public static int zzb(double r3) {
        if (Double.isNaN(r3) == false) goto L5;
        return 0;
    L5:
        if (Double.isInfinite(r3) == false) goto L7;
        return 0;
    L7:
        if (r3 == 0.0d) goto L17;
        if (r3 <= 0.0d) goto L11;
        int r0 = 1;
    L13:
        return (int) ((((double) r0) * Math.floor(Math.abs(r3))) % 4.294967296E9d);
    L11:
        r0 = -1;
        goto L13
    L17:
        return 0;
    }

    public static int zzc(zzg r5) {
        int r1 = zzb(r5.zzd("runtime.counter").zzh().doubleValue() + 1.0d);
        if (r1 > 1000000) goto L7;
        r5.zzg("runtime.counter", new zzah(Double.valueOf(r1)));
        return r1;
    L7:
        throw new IllegalStateException("Instructions allowed exceeded");
    }

    public static long zzd(double r2) {
        return ((long) zzb(r2)) & 4294967295L;
    }

    public static zzbl zze(String r3) {
        zzbl r0 = null;
        if (r3 != null) goto L5;
    L7:
        if (r0 == null) goto L10;
        return r0;
    L10:
        throw new IllegalArgumentException(String.format("Unsupported commandId %s", new Object[]{r3}));
    L5:
        if (r3.isEmpty() == true) goto L7;
        r0 = zzbl.zza(Integer.parseInt(r3));
        goto L7
    }

    public static Object zzf(zzap r2) {
        if (zzap.zzg.equals(r2) == false) goto L7;
        return null;
    L7:
        if (zzap.zzf.equals(r2) == false) goto L11;
        return "";
    L11:
        if ((r2 instanceof zzam) == false) goto L15;
        return zzg((zzam) r2);
    L15:
        if ((r2 instanceof zzae) == false) goto L24;
        ArrayList r0 = new ArrayList();
        Iterator r3 = ((zzae) r2).iterator();
    L18:
        if (r3.hasNext() == false) goto L22;
        Object r1 = zzf((zzap) r3.next());
        if (r1 == null) goto L18;
        r0.add(r1);
        goto L18
    L22:
        return r0;
    L24:
        if (r2.zzh().isNaN() == true) goto L28;
        return r2.zzh();
    L28:
        return r2.zzi();
    }

    public static Map zzg(zzam r4) {
        HashMap r0 = new HashMap();
        Iterator r1 = r4.zzb().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        String r2 = (String) r1.next();
        Object r3 = zzf(r4.zzf(r2));
        if (r3 == null) goto L4;
        r0.put(r2, r3);
        goto L4
    L8:
        return r0;
    }

    public static void zzh(String r3, int r4, List r5) {
        if (r5.size() != r4) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("%s operation requires %s parameters found %s", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5.size())}));
    }

    public static void zzi(String r3, int r4, List r5) {
        if (r5.size() < r4) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("%s operation requires at least %s parameters found %s", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5.size())}));
    }

    public static void zzj(String r3, int r4, List r5) {
        if (r5.size() > r4) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(String.format("%s operation requires at most %s parameters found %s", new Object[]{r3, Integer.valueOf(r4), Integer.valueOf(r5.size())}));
    }

    public static boolean zzk(zzap r6) {
        if (r6 != null) goto L5;
        return false;
    L5:
        Double r7 = r6.zzh();
        if (r7.isNaN() == false) goto L8;
    L13:
        return false;
    L8:
        if (r7.doubleValue() < 0.0d) goto L13;
        if (r7.equals(Double.valueOf(Math.floor(r7.doubleValue()))) == false) goto L13;
        return true;
    }

    public static boolean zzl(zzap r4, zzap r5) {
        if (r4.getClass().equals(r5.getClass()) == true) goto L6;
        return false;
    L6:
        if ((r4 instanceof zzau) == false) goto L8;
    L31:
        return true;
    L8:
        if ((r4 instanceof zzan) == true) goto L31;
        if ((r4 instanceof zzah) == false) goto L21;
        if (Double.isNaN(r4.zzh().doubleValue()) == false) goto L15;
    L19:
        return false;
    L15:
        if (Double.isNaN(r5.zzh().doubleValue()) == true) goto L19;
        return r4.zzh().equals(r5.zzh());
    L21:
        if ((r4 instanceof zzat) == false) goto L25;
        return r4.zzi().equals(r5.zzi());
    L25:
        if ((r4 instanceof zzaf) == true) goto L27;
        if (r4 != r5) goto L30;
        return true;
    L30:
        return false;
    L27:
        return r4.zzg().equals(r5.zzg());
    }
}
