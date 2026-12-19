package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"RestrictedApi"})
final class zzfwn {
    private static final zzfwv zzb = null;
    private static final Intent zzc = null;

    @Nullable
    @VisibleForTesting
    final zzfxg zza;
    private final String zzd;

    static {
        zzb = new zzfwv("OverlayDisplayService");
        zzc = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.ads.zzfwi] */
    zzfwn(Context r9) {
        if (zzfxj.zza(r9) == false) goto L5;
        zzfxg r0 = new zzfxg(r9.getApplicationContext(), zzb, "OverlayDisplayService", zzc, new zzfwi(), null);
    L6:
        this.zza = r0;
        this.zzd = r9.getPackageName();
        return;
    L5:
        r0 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ zzfwv zza() {
        return zzb;
    }

    static /* bridge */ /* synthetic */ String zzb(zzfwn r0) {
        return r0.zzd;
    }

    final void zzc() {
        if (this.zza != null) goto L5;
        return;
    L5:
        zzb.zzc("unbind LMD display overlay service", new Object[0]);
        this.zza.zzu();
    }

    final void zzd(zzfwe r10, zzfws r11) {
        if (this.zza != null) goto L6;
        zzb.zza("error: %s", new Object[]{"Play Store not found."});
        return;
    L6:
        TaskCompletionSource r0 = new TaskCompletionSource();
        this.zza.zzs(new zzfwk(this, r0, r10, r11, r0), r0);
    }

    final void zze(zzfwp r10, zzfws r11) {
        if (this.zza != null) goto L7;
        zzb.zza("error: %s", new Object[]{"Play Store not found."});
        return;
    L7:
        if (r10.zzh() != null) goto L10;
        zzb.zza("Failed to convert OverlayDisplayShowRequest when to create a new session: appId cannot be null.", new Object[0]);
        zzfwq r12 = zzfwr.zzc();
        r12.zzb(8160);
        r11.zza(r12.zzc());
        return;
    L10:
        TaskCompletionSource r6 = new TaskCompletionSource();
        this.zza.zzs(new zzfwj(this, r6, r10, r11, r6), r6);
    }

    final void zzf(zzfwu r11, zzfws r12, int r13) {
        if (this.zza != null) goto L6;
        zzb.zza("error: %s", new Object[]{"Play Store not found."});
        return;
    L6:
        TaskCompletionSource r7 = new TaskCompletionSource();
        this.zza.zzs(new zzfwl(this, r7, r11, r13, r12, r7), r7);
    }
}
