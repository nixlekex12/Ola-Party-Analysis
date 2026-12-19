package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzage extends zzagg {
    private long zzb;
    private long[] zzc;
    private long[] zzd;

    public zzage() {
        super(new zzadt());
        this.zzb = -9223372036854775807L;
        this.zzc = new long[0];
        this.zzd = new long[0];
    }

    private static Double zzg(zzfu r2) {
        return Double.valueOf(Double.longBitsToDouble(r2.zzt()));
    }

    @Nullable
    private static Object zzh(zzfu r4, int r5) {
        if (r5 == 0) goto L43;
        boolean r0 = false;
        int r1 = 0;
        if (r5 == 1) goto L38;
        if (r5 == 2) goto L36;
        if (r5 != 3) goto L10;
        HashMap r6 = new HashMap();
    L29:
        String r2 = zzi(r4);
        int r3 = r4.zzm();
        if (r3 == 9) goto L31;
        Object r7 = zzh(r4, r3);
        if (r7 == null) goto L29;
        r6.put(r2, r7);
        goto L29
    L31:
        return r6;
    L10:
        if (r5 == 8) goto L27;
        if (r5 != 10) goto L14;
        int r8 = r4.zzp();
        ArrayList r9 = new ArrayList(r8);
    L20:
        if (r1 >= r8) goto L25;
        Object r10 = zzh(r4, r4.zzm());
        if (r10 == null) goto L24;
        r9.add(r10);
    L24:
        r1 = r1 + 1;
        goto L20
    L25:
        return r9;
    L14:
        if (r5 == 11) goto L17;
        return null;
    L17:
        Date r11 = new Date((long) zzg(r4).doubleValue());
        r4.zzL(2);
        return r11;
    L27:
        return zzj(r4);
    L36:
        return zzi(r4);
    L38:
        if (r4.zzm() != 1) goto L41;
        r0 = true;
    L41:
        return Boolean.valueOf(r0);
    L43:
        return zzg(r4);
    }

    private static String zzi(zzfu r3) {
        int r0 = r3.zzq();
        int r1 = r3.zzd();
        r3.zzL(r0);
        return new String(r3.zzM(), r1, r0);
    }

    private static HashMap zzj(zzfu r5) {
        int r0 = r5.zzp();
        HashMap r1 = new HashMap(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        String r3 = zzi(r5);
        Object r4 = zzh(r5, r5.zzm());
        if (r4 == null) goto L7;
        r1.put(r3, r4);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzagg
    protected final boolean zza(zzfu r1) {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzagg
    protected final boolean zzb(zzfu r10, long r11) {
        if (r10.zzm() == 2) goto L6;
    L30:
        return false;
    L6:
        if ("onMetaData".equals(zzi(r10)) == false) goto L30;
        if (r10.zzb() == 0) goto L30;
        if (r10.zzm() != 8) goto L30;
        HashMap r12 = zzj(r10);
        Object r13 = r12.get("duration");
        if ((r13 instanceof Double) == false) goto L16;
        double r3 = ((Double) r13).doubleValue();
        if (r3 <= 0.0d) goto L16;
        this.zzb = (long) (r3 * 1000000.0d);
    L16:
        Object r14 = r12.get("keyframes");
        if ((r14 instanceof Map) == false) goto L30;
        Map r15 = (Map) r14;
        Object r16 = r15.get("filepositions");
        Object r17 = r15.get("times");
        if ((r16 instanceof List) == false) goto L30;
        if ((r17 instanceof List) == false) goto L30;
        List r18 = (List) r16;
        List r19 = (List) r17;
        int r0 = r19.size();
        this.zzc = new long[r0];
        this.zzd = new long[r0];
        int r4 = 0;
    L23:
        if (r4 >= r0) goto L30;
        Object r5 = r18.get(r4);
        Object r6 = r19.get(r4);
        if ((r6 instanceof Double) == false) goto L29;
        if ((r5 instanceof Double) == false) goto L29;
        this.zzc[r4] = (long) (((Double) r6).doubleValue() * 1000000.0d);
        this.zzd[r4] = ((Double) r5).longValue();
        r4 = r4 + 1;
    L29:
        this.zzc = new long[0];
        this.zzd = new long[0];
        goto L30
    }

    public final long zzc() {
        return this.zzb;
    }

    public final long[] zzd() {
        return this.zzd;
    }

    public final long[] zze() {
        return this.zzc;
    }
}
