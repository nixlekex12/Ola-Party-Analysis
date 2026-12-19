package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbfm {

    @Nullable
    private androidx.browser.customtabs.m zza;

    @Nullable
    private androidx.browser.customtabs.d zzb;

    @Nullable
    private androidx.browser.customtabs.i zzc;

    @Nullable
    private zzbfl zzd;

    public zzbfm() {
    }

    public static boolean zzg(Context r6) {
        PackageManager r0 = r6.getPackageManager();
        if (r0 == null) goto L16;
        Intent r2 = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo r3 = r0.resolveActivity(r2, 0);
        List<ResolveInfo> r1 = r0.queryIntentActivities(r2, 65536);
        if (r1 == null) goto L16;
        if (r3 == null) goto L16;
        int r4 = 0;
    L10:
        if (r4 >= r1.size()) goto L16;
        ResolveInfo r5 = r1.get(r4);
        if (r3.activityInfo.name.equals(r5.activityInfo.name) == true) goto L14;
        r4 = r4 + 1;
        goto L10
    L14:
        return r3.activityInfo.packageName.equals(zzhlh.zza(r6));
    L16:
        return false;
    }

    @Nullable
    public final androidx.browser.customtabs.m zza() {
        androidx.browser.customtabs.d r0 = this.zzb;
        if (r0 != null) goto L6;
        this.zza = null;
    L9:
        return this.zza;
    L6:
        if (this.zza != null) goto L9;
        this.zza = r0.f(null);
        goto L9
    }

    public final void zzb(Activity r3) {
        if (this.zzb != null) goto L10;
        String r0 = zzhlh.zza(r3);
        if (r0 == null) goto L9;
        zzhli r1 = new zzhli(this);
        this.zzc = r1;
        androidx.browser.customtabs.d.a(r3, r0, r1);
        return;
    L9:
        return;
    }

    public final void zzc(androidx.browser.customtabs.d r3) {
        this.zzb = r3;
        r3.h(0);
        zzbfl r4 = this.zzd;
        if (r4 == null) goto L6;
        r4.zza();
        return;
    }

    public final void zzd() {
        this.zzb = null;
        this.zza = null;
    }

    public final void zze(zzbfl r1) {
        this.zzd = r1;
    }

    public final void zzf(Activity r2) {
        androidx.browser.customtabs.i r0 = this.zzc;
        if (r0 != null) goto L5;
        return;
    L5:
        r2.unbindService(r0);
        this.zzb = null;
        this.zza = null;
        this.zzc = null;
    }
}
