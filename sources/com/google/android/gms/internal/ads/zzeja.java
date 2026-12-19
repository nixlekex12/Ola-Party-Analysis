package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeja implements zzehl {
    private final Context zza;
    private final zzdjh zzb;
    private final Executor zzc;
    private final zzfgs zzd;

    public zzeja(Context r1, Executor r2, zzdjh r3, zzfgs r4) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r2;
        this.zzd = r4;
    }

    @Nullable
    private static String zzd(zzfgt r1) {
        return r1.zzw.getString("tab_url");
    L4:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r4, final zzfgt r5) {
        String r0 = zzd(r5);
        if (r0 == null) goto L5;
        final Uri r1 = Uri.parse(r0);
    L7:
        return zzgft.zzn(zzgft.zzh(null), new zzeiy(this, r1, r4, r5), this.zzc);
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r2, zzfgt r3) {
        Context r4 = this.zza;
        if ((r4 instanceof Activity) == true) goto L5;
        return false;
    L5:
        if (zzbfm.zzg(r4) == true) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(zzd(r3)) == true) goto L13;
        return true;
    L13:
        return false;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(Uri r10, zzfhf r11, zzfgt r12, Object r13) throws Exception {
        CustomTabsIntent r14 = new CustomTabsIntent.b().a();     // Catch: Throwable -> L4
        r14.a.setData(r10);     // Catch: Throwable -> L4
        com.google.android.gms.ads.internal.overlay.zzc r2 = new com.google.android.gms.ads.internal.overlay.zzc(r14.a, null);     // Catch: Throwable -> L4
        final zzccn r15 = new zzccn();     // Catch: Throwable -> L4
        zzdih r16 = this.zzb.zze(new zzcvf(r11, r12, null), new zzdik(new zzeiz(r15), null));     // Catch: Throwable -> L4
        r15.zzc(new AdOverlayInfoParcel(r2, null, r16.zza(), null, new VersionInfoParcel(0, 0, false), null, null));     // Catch: Throwable -> L4
        this.zzd.zza();     // Catch: Throwable -> L4
        return zzgft.zzh(r16.zzg());
    L4:
        th = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Error in CustomTabsAdRenderer", th);
        throw th;
    }
}
