package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabu {
    private final zzabe zza;

    @Nullable
    private final zzabs zzb;

    @Nullable
    private final zzabt zzc;
    private boolean zzd;

    @Nullable
    private Surface zze;
    private float zzf;
    private float zzg;
    private float zzh;
    private float zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public zzabu(@Nullable Context r3) {
        this.zza = new zzabe();
        zzabt r0 = null;
        if (r3 != null) goto L5;
    L4:
        zzabs r1 = null;
    L8:
        this.zzb = r1;
        if (r1 == null) goto L11;
        r0 = zzabt.zza();
    L11:
        this.zzc = r0;
        this.zzk = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
        this.zzf = -1.0f;
        this.zzi = 1.0f;
        this.zzj = 0;
        return;
    L5:
        DisplayManager r4 = (DisplayManager) r3.getSystemService("display");
        if (r4 == null) goto L4;
        r1 = new zzabs(this, r4);
        goto L8
    }

    static /* bridge */ /* synthetic */ void zzb(zzabu r4, Display r5) {
        if (r5 == null) goto L6;
        long r0 = (long) (1.0E9d / ((double) r5.getRefreshRate()));
        r4.zzk = r0;
        long r1 = (r0 * 80) / 100;
    L4:
        r4.zzl = r1;
        return;
    L6:
        zzfk.zzf("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        r1 = -9223372036854775807L;
        r4.zzk = -9223372036854775807L;
        goto L4
    }

    private final void zzk() {
        if (zzgd.zza < 30) goto L13;
        Surface r0 = this.zze;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.zzj != Integer.MIN_VALUE) goto L9;
        return;
    L9:
        if (this.zzh == 0.0f) goto L16;
        this.zzh = 0.0f;
        zzabr.zza(r0, 0.0f);
        return;
    L16:
        return;
    }

    private final void zzl() {
        this.zzm = 0;
        this.zzp = -1;
        this.zzn = -1;
    }

    private final void zzm() {
        if (zzgd.zza >= 30) goto L5;
        return;
    L5:
        if (this.zze != null) goto L8;
        return;
    L8:
        if (this.zza.zzg() == false) goto L10;
        float r0 = this.zza.zza();
    L11:
        float r2 = this.zzg;
        if (r0 == r2) goto L34;
        boolean r3 = true;
        if (r0 != (-1.0f)) goto L16;
    L25:
        if (r0 == (-1.0f)) goto L27;
    L31:
        this.zzg = r0;
        zzn(false);
        return;
    L27:
        if (this.zza.zzb() >= 30) goto L30;
    L29:
        r3 = false;
    L30:
        if (r3 == true) goto L31;
        return;
    L16:
        if (r2 == (-1.0f)) goto L25;
        float r4 = 1.0f;
        if (this.zza.zzg() == false) goto L23;
        if (this.zza.zzd() < 5000000000L) goto L23;
        r4 = 0.02f;
    L23:
        if (Math.abs(r0 - this.zzg) < r4) goto L29;
    L34:
        return;
    L10:
        r0 = this.zzf;
        goto L11
    }

    private final void zzn(boolean r5) {
        if (zzgd.zza < 30) goto L19;
        Surface r0 = this.zze;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.zzj == Integer.MIN_VALUE) goto L22;
        float r2 = 0.0f;
        if (this.zzd == false) goto L14;
        float r1 = this.zzg;
        if (r1 == (-1.0f)) goto L14;
        r2 = this.zzi * r1;
    L14:
        if (r5 == false) goto L16;
    L17:
        this.zzh = r2;
        zzabr.zza(r0, r2);
        return;
    L16:
        if (this.zzh != r2) goto L17;
        return;
    L22:
        return;
    }

    public final long zza(long r12) {
        if (this.zzp != (-1)) goto L5;
    L10:
        this.zzn = this.zzm;
        this.zzo = r12;
        zzabt r0 = this.zzc;
        if (r0 != null) goto L13;
    L27:
        return r12;
    L13:
        if (this.zzk == (-9223372036854775807L)) goto L27;
        long r1 = r0.zza;
        if (r1 == (-9223372036854775807L)) goto L27;
        long r2 = this.zzk;
        long r3 = r1 + (((r12 - r1) / r2) * r2);
        if (r12 > r3) goto L20;
        long r4 = r3 - r2;
    L21:
        long r5 = this.zzl;
        if ((r3 - r12) < (r12 - r4)) goto L26;
        r3 = r4;
    L26:
        return r3 - r5;
    L20:
        r3 = r2 + r3;
        r4 = r3;
        goto L21
    L5:
        if (this.zza.zzg() == false) goto L10;
        long r6 = this.zza.zzc();
        long r7 = this.zzq + ((long) ((r6 * (this.zzm - this.zzp)) / this.zzi));
        if (Math.abs(r12 - r7) <= 20000000) goto L9;
        zzl();
        goto L10
    L9:
        r12 = r7;
        goto L10
    }

    public final void zzc(float r1) {
        this.zzf = r1;
        this.zza.zzf();
        zzm();
    }

    public final void zzd(long r6) {
        long r0 = this.zzn;
        if (r0 == (-1)) goto L5;
        this.zzp = r0;
        this.zzq = this.zzo;
    L5:
        this.zzm++;
        this.zza.zze(r6 * 1000);
        zzm();
    }

    public final void zze(float r1) {
        this.zzi = r1;
        zzl();
        zzn(false);
    }

    public final void zzf() {
        zzl();
    }

    public final void zzg() {
        this.zzd = true;
        zzl();
        if (this.zzb == null) goto L5;
        zzabt r0 = this.zzc;
        r0.getClass();
        r0.zzb();
        this.zzb.zza();
    L5:
        zzn(false);
    }

    public final void zzh() {
        this.zzd = false;
        zzabs r0 = this.zzb;
        if (r0 == null) goto L5;
        r0.zzb();
        zzabt r1 = this.zzc;
        r1.getClass();
        r1.zzc();
    L5:
        zzk();
    }

    public final void zzi(@Nullable Surface r3) {
        if (true != (r3 instanceof zzabm)) goto L6;
        r3 = null;
    L6:
        if (this.zze != r3) goto L8;
        return;
    L8:
        zzk();
        this.zze = r3;
        zzn(true);
    }

    public final void zzj(int r2) {
        if (this.zzj != r2) goto L5;
        return;
    L5:
        this.zzj = r2;
        zzn(true);
    }
}
