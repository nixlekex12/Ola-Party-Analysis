package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcei implements AudioManager.OnAudioFocusChangeListener {
    private final AudioManager zza;
    private final zzceh zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private float zzf;

    public zzcei(Context r2, zzceh r3) {
        this.zzf = 1.0f;
        this.zza = (AudioManager) r2.getSystemService("audio");
        this.zzb = r3;
    }

    private final void zzf() {
        boolean r1 = false;
        if (this.zzd == false) goto L19;
        if (this.zze == true) goto L19;
        if (this.zzf <= 0.0f) goto L19;
        if (this.zzc == true) goto L25;
        AudioManager r0 = this.zza;
        if (r0 != null) goto L13;
    L16:
        this.zzb.zzn();
        return;
    L13:
        if (r0.requestAudioFocus(this, 3, 2) != 1) goto L15;
        r1 = true;
    L15:
        this.zzc = r1;
        goto L16
    L25:
        return;
    L19:
        if (this.zzc == false) goto L26;
        AudioManager r2 = this.zza;
        if (r2 == null) goto L16;
        if (r2.abandonAudioFocus(this) != 0) goto L15;
        r1 = true;
        goto L15
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int r1) {
        if (r1 <= 0) goto L4;
        boolean r2 = true;
    L5:
        this.zzc = r2;
        this.zzb.zzn();
        return;
    L4:
        r2 = false;
        goto L5
    }

    public final float zza() {
        if (this.zze == false) goto L5;
        float r0 = 0.0f;
    L7:
        if (this.zzc == false) goto L9;
        return r0;
    L9:
        return 0.0f;
    L5:
        r0 = this.zzf;
        goto L7
    }

    public final void zzb() {
        this.zzd = true;
        zzf();
    }

    public final void zzc() {
        this.zzd = false;
        zzf();
    }

    public final void zzd(boolean r1) {
        this.zze = r1;
        zzf();
    }

    public final void zze(float r1) {
        this.zzf = r1;
        zzf();
    }
}
