package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhli extends androidx.browser.customtabs.i {
    private final WeakReference zza;

    public zzhli(zzbfm r2) {
        this.zza = new WeakReference(r2);
    }

    @Override // androidx.browser.customtabs.i
    public final void onCustomTabsServiceConnected(ComponentName r1, androidx.browser.customtabs.d r2) {
        zzbfm r3 = (zzbfm) this.zza.get();
        if (r3 == null) goto L6;
        r3.zzc(r2);
        return;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r1) {
        zzbfm r2 = (zzbfm) this.zza.get();
        if (r2 == null) goto L6;
        r2.zzd();
        return;
    }
}
