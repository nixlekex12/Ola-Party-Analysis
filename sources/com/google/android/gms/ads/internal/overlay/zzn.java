package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.ads.zzdhi;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn {
    public zzn() {
    }

    public static final void zza(Context r3, AdOverlayInfoParcel r4, boolean r5) {
        if (r4.zzk == 4) goto L5;
    L24:
        Intent r0 = new Intent();
        r0.setClassName(r3, "com.google.android.gms.ads.AdActivity");
        r0.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", r4.zzm.isClientJar);
        r0.putExtra("shouldCallOnOverlayOpened", r5);
        Bundle r6 = new Bundle(1);
        r6.putParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", r4);
        r0.putExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo", r6);
        if (PlatformVersion.isAtLeastLollipop() == true) goto L28;
        r0.addFlags(524288);
    L28:
        if ((r3 instanceof Activity) == true) goto L30;
        r0.addFlags(268435456);
    L30:
        com.google.android.gms.ads.internal.zzu.zzp();
        com.google.android.gms.ads.internal.util.zzt.zzT(r3, r0);
        return;
    L5:
        if (r4.zzc != null) goto L24;
        com.google.android.gms.ads.internal.client.zza r7 = r4.zzb;
        if (r7 == null) goto L9;
        r7.onAdClicked();
    L9:
        zzdhi r8 = r4.zzu;
        if (r8 == null) goto L12;
        r8.zzdG();
    L12:
        Activity r9 = r4.zzd.zzi();
        zzc r1 = r4.zza;
        if (r1 != null) goto L15;
    L18:
        com.google.android.gms.ads.internal.zzu.zzh();
        zzc r10 = r4.zza;
        zzaa r11 = r4.zzi;
        if (r10 == null) goto L21;
        zzy r2 = r10.zzi;
    L22:
        zza.zzb(r3, r10, r11, r2);
        return;
    L21:
        r2 = null;
        goto L22
    L15:
        if (r1.zzj == false) goto L18;
        if (r9 == null) goto L18;
        r3 = r9;
        goto L18
    }
}
