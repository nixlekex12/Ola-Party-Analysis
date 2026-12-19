package com.google.android.gms.internal.ads;

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Environment;

/* JADX INFO: loaded from: classes3.dex */
final class zzbue implements DialogInterface.OnClickListener {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzbug zzc;

    zzbue(zzbug r1, String r2, String r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface r3, int r4) {
        DownloadManager r5 = (DownloadManager) zzbug.zza(this.zzc).getSystemService("download");
        String r6 = this.zza;     // Catch: IllegalStateException -> L5
        String r0 = this.zzb;     // Catch: IllegalStateException -> L5
        DownloadManager.Request r1 = new DownloadManager.Request(Uri.parse(r6));     // Catch: IllegalStateException -> L5
        r1.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, r0);     // Catch: IllegalStateException -> L5
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: IllegalStateException -> L5
        r1.allowScanningByMediaScanner();     // Catch: IllegalStateException -> L5
        r1.setNotificationVisibility(1);     // Catch: IllegalStateException -> L5
        r5.enqueue(r1);     // Catch: IllegalStateException -> L5
        return;
    L5:
        this.zzc.zzh("Could not store picture.");
    }
}
