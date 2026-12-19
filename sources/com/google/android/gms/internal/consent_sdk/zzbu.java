package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.webkit.WebView;
import androidx.annotation.UiThread;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@UiThread
public final class zzbu extends WebView {
    private final Handler zza;
    private final zzca zzb;
    private boolean zzc;

    public zzbu(zzbw r1, Handler r2, zzca r3) {
        super(r1);
        this.zza = r2;
        this.zzb = r3;
    }

    static /* bridge */ /* synthetic */ zzca zza(zzbu r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ void zzb(zzbu r0, boolean r1) {
        r0.zzc = true;
    }

    static /* bridge */ /* synthetic */ boolean zze(zzbu r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ boolean zzf(zzbu r0, String r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.startsWith("consent://") == false) goto L9;
        return true;
    L9:
        return false;
    }

    public final void zzc() {
        final zzca r0 = this.zzb;
        Objects.requireNonNull(r0);
        Runnable r1 = new zzbr(r0);
        this.zza.post(r1);
    }

    public final void zzd(String r2, String r3) {
        final String r4 = r2 + "(" + r3 + ");";
        this.zza.post(new zzbq(this, r4));
    }
}
