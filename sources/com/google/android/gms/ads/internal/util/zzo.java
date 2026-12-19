package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.internal.ads.zzbfl;
import com.google.android.gms.internal.ads.zzbfm;
import com.google.android.gms.internal.ads.zzhlh;

/* JADX INFO: loaded from: classes2.dex */
final class zzo implements zzbfl {
    final /* synthetic */ zzbfm zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ Uri zzc;

    zzo(zzt r1, zzbfm r2, Context r3, Uri r4) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzbfl
    public final void zza() {
        CustomTabsIntent r0 = new CustomTabsIntent.b(this.zza.zza()).a();
        r0.a.setPackage(zzhlh.zza(this.zzb));
        r0.a(this.zzb, this.zzc);
        Context r1 = this.zzb;
        this.zza.zzf((Activity) r1);
    }
}
