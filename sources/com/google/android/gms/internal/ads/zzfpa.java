package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpa extends ContentObserver {
    private final Context zza;
    private final AudioManager zzb;
    private final zzfoy zzc;
    private float zzd;
    private final zzfpm zze;

    public zzfpa(Handler r1, Context r2, zzfoy r3, zzfpm r4) {
        super(r1);
        this.zza = r2;
        this.zzb = (AudioManager) r2.getSystemService("audio");
        this.zzc = r3;
        this.zze = r4;
    }

    private final float zzc() {
        AudioManager r0 = this.zzb;
        int r2 = r0.getStreamVolume(3);
        int r1 = r0.getStreamMaxVolume(3);
        if (r1 <= 0) goto L10;
        if (r2 <= 0) goto L10;
        float r3 = r2 / r1;
        if (r3 > 1.0f) goto L12;
        return r3;
    L12:
        return 1.0f;
    L10:
        return 0.0f;
    }

    private final void zzd() {
        this.zze.zze(this.zzd);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r2) {
        super.onChange(r2);
        float r3 = zzc();
        if (r3 == this.zzd) goto L6;
        this.zzd = r3;
        zzd();
        return;
    }

    public final void zza() {
        this.zzd = zzc();
        zzd();
        this.zza.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public final void zzb() {
        this.zza.getContentResolver().unregisterContentObserver(this);
    }
}
