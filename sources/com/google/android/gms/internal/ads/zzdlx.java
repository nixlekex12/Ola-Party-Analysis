package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdlx extends zzdly {
    private final JSONObject zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final boolean zze;
    private final boolean zzf;
    private final String zzg;

    @Nullable
    private final JSONObject zzh;

    public zzdlx(zzfgt r3, JSONObject r4) {
        super(r3);
        this.zzb = com.google.android.gms.ads.internal.util.zzbw.zzh(r4, new String[]{"tracking_urls_and_actions", "active_view"});
        boolean r0 = false;
        this.zzc = com.google.android.gms.ads.internal.util.zzbw.zzl(false, r4, new String[]{"allow_pub_owned_ad_view"});
        this.zzd = com.google.android.gms.ads.internal.util.zzbw.zzl(false, r4, new String[]{"attribution", "allow_pub_rendering"});
        this.zze = com.google.android.gms.ads.internal.util.zzbw.zzl(false, r4, new String[]{"enable_omid"});
        this.zzg = com.google.android.gms.ads.internal.util.zzbw.zzb("", r4, new String[]{"watermark_overlay_png_base64"});
        if (r4.optJSONObject("overlay") == null) goto L5;
        r0 = true;
    L5:
        this.zzf = r0;
        zzbeg r5 = zzbep.zzfg;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L10;
        JSONObject r6 = r4.optJSONObject("omid_settings");
    L8:
        this.zzh = r6;
        return;
    L10:
        r6 = null;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    public final zzfhr zza() {
        JSONObject r0 = this.zzh;
        if (r0 == null) goto L6;
        return new zzfhr(r0);
    L6:
        return this.zza.zzW;
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    @Nullable
    public final JSONObject zzc() {
        JSONObject r0 = this.zzb;
        if (r0 == null) goto L9;
        return r0;
    L9:
        return new JSONObject(this.zza.zzA);
    L7:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    public final boolean zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    public final boolean zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    public final boolean zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdly
    public final boolean zzg() {
        return this.zzf;
    }
}
