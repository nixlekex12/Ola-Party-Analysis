package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpw {
    private final Context zza;
    private final Handler zzb;

    @Nullable
    private final zzps zzc;

    @Nullable
    private final BroadcastReceiver zzd;

    @Nullable
    private final zzpt zze;

    @Nullable
    private zzpp zzf;

    @Nullable
    private zzpx zzg;
    private zzk zzh;
    private boolean zzi;
    private final zzrh zzj;

    /* JADX WARN: Multi-variable type inference failed */
    zzpw(Context r2, zzrh r3, zzk r4, @Nullable zzpx r5) {
        Context r6 = r2.getApplicationContext();
        this.zza = r6;
        this.zzj = r3;
        this.zzh = r4;
        this.zzg = r5;
        zzpt r7 = null;
        Object[] r8 = 0;
        Object[] r9 = 0;
        Handler r10 = new Handler(zzgd.zzy(), null);
        this.zzb = r10;
        if (zzgd.zza < 23) goto L5;
        zzps r11 = new zzps(this, r9 == true ? 1 : 0);
    L6:
        this.zzc = r11;
        this.zzd = new zzpv(this, r8 == true ? 1 : 0);
        Uri r12 = zzpp.zza();
        if (r12 == null) goto L9;
        r7 = new zzpt(this, r10, r6.getContentResolver(), r12);
    L9:
        this.zze = r7;
        return;
    L5:
        r11 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ Context zza(zzpw r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzk zzb(zzpw r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzpx zzd(zzpw r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ void zze(zzpw r0, zzpx r1) {
        r0.zzg = null;
    }

    static /* bridge */ /* synthetic */ void zzf(zzpw r0, zzpp r1) {
        r0.zzj(r1);
    }

    private final void zzj(zzpp r2) {
        if (this.zzi == true) goto L5;
        return;
    L5:
        if (r2.equals(this.zzf) == true) goto L9;
        this.zzf = r2;
        this.zzj.zza.zzJ(r2);
        return;
    }

    public final zzpp zzc() {
        if (this.zzi == false) goto L6;
        zzpp r0 = this.zzf;
        r0.getClass();
        return r0;
    L6:
        this.zzi = true;
        zzpt r1 = this.zze;
        if (r1 == null) goto L10;
        r1.zza();
    L10:
        if (zzgd.zza < 23) goto L14;
        zzps r2 = this.zzc;
        if (r2 == null) goto L14;
        zzpq.zza(this.zza, r2, this.zzb);
    L14:
        Intent r3 = null;
        if (this.zzd == null) goto L17;
        IntentFilter r4 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        r3 = this.zza.registerReceiver(this.zzd, r4, null, this.zzb);
    L17:
        zzpp r5 = zzpp.zzd(this.zza, r3, this.zzh, this.zzg);
        this.zzf = r5;
        return r5;
    }

    public final void zzg(zzk r3) {
        this.zzh = r3;
        zzpx r0 = this.zzg;
        zzj(zzpp.zzc(this.zza, r3, r0));
    }

    @RequiresApi
    public final void zzh(@Nullable AudioDeviceInfo r3) {
        zzpx r0 = this.zzg;
        zzpx r1 = null;
        if (r0 != null) goto L5;
        AudioDeviceInfo r2 = null;
    L7:
        if (zzgd.zzG(r3, r2) == false) goto L9;
        return;
    L9:
        if (r3 == null) goto L11;
        r1 = new zzpx(r3);
    L11:
        this.zzg = r1;
        zzj(zzpp.zzc(this.zza, this.zzh, r1));
        return;
    L5:
        r2 = r0.zza;
        goto L7
    }

    public final void zzi() {
        if (this.zzi == true) goto L5;
        return;
    L5:
        this.zzf = null;
        if (zzgd.zza < 23) goto L10;
        zzps r0 = this.zzc;
        if (r0 == null) goto L10;
        zzpq.zzb(this.zza, r0);
    L10:
        BroadcastReceiver r1 = this.zzd;
        if (r1 == null) goto L13;
        this.zza.unregisterReceiver(r1);
    L13:
        zzpt r2 = this.zze;
        if (r2 == null) goto L16;
        r2.zzb();
    L16:
        this.zzi = false;
    }
}
