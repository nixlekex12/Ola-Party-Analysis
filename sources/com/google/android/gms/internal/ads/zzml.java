package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzml extends zzio {
    public static final /* synthetic */ int zzc = 0;
    private final int zzd;
    private final int zze;
    private final int[] zzf;
    private final int[] zzg;
    private final zzdc[] zzh;
    private final Object[] zzi;
    private final HashMap zzj;

    public zzml(Collection r7, zzxi r8) {
        zzdc[] r0 = new zzdc[r7.size()];
        Iterator r1 = r7.iterator();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L6;
        r0[r3] = ((zzlu) r1.next()).zza();
        r3 = r3 + 1;
        goto L4
    L6:
        Object[] r4 = new Object[r7.size()];
        Iterator r9 = r7.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        r4[r2] = ((zzlu) r9.next()).zzb();
        r2 = r2 + 1;
        goto L8
    L10:
        this(r0, r4, r8);
    }

    private zzml(zzdc[] r7, Object[] r8, zzxi r9) {
        int r0 = 0;
        super(false, r9);
        this.zzh = r7;
        int r10 = r7.length;
        this.zzf = new int[r10];
        this.zzg = new int[r10];
        this.zzi = r8;
        this.zzj = new HashMap();
        int r11 = 0;
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r0 >= r7.length) goto L6;
        zzdc r3 = r7[r0];
        this.zzh[r2] = r3;
        this.zzg[r2] = r11;
        this.zzf[r2] = r1;
        r11 = r11 + r3.zzc();
        r1 = r1 + this.zzh[r2].zzb();
        int r5 = r2 + 1;
        this.zzj.put(r8[r2], Integer.valueOf(r2));
        r0 = r0 + 1;
        r2 = r5;
        goto L4
    L6:
        this.zzd = r11;
        this.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final int zzp(Object r2) {
        Integer r3 = (Integer) this.zzj.get(r2);
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.intValue();
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final int zzq(int r3) {
        return zzgd.zzb(this.zzf, r3 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final int zzr(int r3) {
        return zzgd.zzb(this.zzg, r3 + 1, false, false);
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final int zzs(int r2) {
        return this.zzf[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final int zzt(int r2) {
        return this.zzg[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final zzdc zzu(int r2) {
        return this.zzh[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzio
    protected final Object zzv(int r2) {
        return this.zzi[r2];
    }

    final List zzw() {
        return Arrays.asList(this.zzh);
    }

    public final zzml zzx(zzxi r5) {
        zzdc[] r0 = new zzdc[this.zzh.length];
        int r1 = 0;
    L3:
        zzdc[] r2 = this.zzh;
        if (r1 >= r2.length) goto L7;
        r0[r1] = new zzmk(this, r2[r1]);
        r1 = r1 + 1;
        goto L3
    L7:
        return new zzml(r0, this.zzi, r5);
    }
}
