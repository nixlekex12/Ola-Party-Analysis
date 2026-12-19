package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaan {
    private static final Comparator zza = null;
    private static final Comparator zzb = null;
    private final ArrayList zzc;
    private final zzaam[] zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;

    static {
        zza = new zzaaj();
        zzb = new zzaak();
    }

    public zzaan(int r1) {
        this.zzd = new zzaam[5];
        this.zzc = new ArrayList();
        this.zze = -1;
    }

    public final float zza(float r6) {
        int r0 = 0;
        if (this.zze == 0) goto L5;
        Collections.sort(this.zzc, zzb);
        this.zze = 0;
    L5:
        float r7 = this.zzg;
        int r1 = 0;
    L7:
        if (r0 >= this.zzc.size()) goto L14;
        float r2 = 0.5f * r7;
        zzaam r3 = (zzaam) this.zzc.get(r0);
        r1 = r1 + r3.zzb;
        if (r1 >= r2) goto L11;
        r0 = r0 + 1;
        goto L7
    L11:
        return r3.zzc;
    L14:
        if (this.zzc.isEmpty() == false) goto L17;
        return Float.NaN;
    L17:
        ArrayList r8 = this.zzc;
        return ((zzaam) r8.get(r8.size() - 1)).zzc;
    }

    public final void zzb(int r4, float r5) {
        if (this.zze == 1) goto L5;
        Collections.sort(this.zzc, zza);
        this.zze = 1;
    L5:
        int r0 = this.zzh;
        if (r0 <= 0) goto L8;
        zzaam[] r1 = this.zzd;
        int r2 = r0 - 1;
        this.zzh = r2;
        zzaam r3 = r1[r2];
    L9:
        int r6 = this.zzf;
        this.zzf = r6 + 1;
        r3.zza = r6;
        r3.zzb = r4;
        r3.zzc = r5;
        this.zzc.add(r3);
        int r7 = this.zzg + r4;
    L10:
        this.zzg = r7;
    L11:
        int r8 = this.zzg;
        if (r8 <= 2000) goto L19;
        int r9 = r8 - 2000;
        zzaam r10 = (zzaam) this.zzc.get(0);
        int r11 = r10.zzb;
        if (r11 > r9) goto L18;
        this.zzg -= r11;
        this.zzc.remove(0);
        int r12 = this.zzh;
        if (r12 >= 5) goto L11;
        zzaam[] r13 = this.zzd;
        this.zzh = r12 + 1;
        r13[r12] = r10;
        goto L11
    L18:
        r10.zzb = r11 - r9;
        r7 = this.zzg - r9;
        goto L10
    L19:
        return;
    L8:
        r3 = new zzaam(null);
        goto L9
    }

    public final void zzc() {
        this.zzc.clear();
        this.zze = -1;
        this.zzf = 0;
        this.zzg = 0;
    }
}
