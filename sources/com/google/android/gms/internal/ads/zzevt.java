package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevt implements zzexw {
    private final zzgge zza;
    private final zzfho zzb;

    @Nullable
    private final PackageInfo zzc;
    private final com.google.android.gms.ads.internal.util.zzg zzd;

    public zzevt(zzgge r1, zzfho r2, @Nullable PackageInfo r3, com.google.android.gms.ads.internal.util.zzg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public static /* synthetic */ zzevu zzc(final zzevt r2) {
        final ArrayList r0 = r2.zzb.zzg;
        if (r0 != null) goto L6;
        return new zzevq();
    L6:
        if (r0.isEmpty() == false) goto L9;
        return new zzevr();
    L9:
        return new zzevs(r2, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 26;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzevp(this);
        return this.zza.zzb(r0);
    }

    final /* synthetic */ void zzd(ArrayList r9, Bundle r10) {
        r10.putInt("native_version", 3);
        r10.putStringArrayList("native_templates", r9);
        r10.putStringArrayList("native_custom_templates", this.zzb.zzh);
        String r0 = "landscape";
        if (this.zzb.zzi.zza <= 3) goto L18;
        r10.putBoolean("enable_native_media_orientation", true);
        int r11 = this.zzb.zzi.zzh;
        if (r11 == 1) goto L14;
        if (r11 == 2) goto L13;
        if (r11 != 3) goto L9;
        String r12 = "portrait";
    L16:
        if ("unknown".equals(r12) == true) goto L18;
        r10.putString("native_media_orientation", r12);
        goto L18
    L9:
        if (r11 == 4) goto L11;
        r12 = "unknown";
        goto L16
    L11:
        r12 = "square";
        goto L16
    L13:
        r12 = "landscape";
        goto L16
    L14:
        r12 = "any";
    L18:
        int r13 = this.zzb.zzi.zzc;
        if (r13 == 0) goto L24;
        if (r13 == 1) goto L23;
        if (r13 == 2) goto L26;
        r0 = "unknown";
    L26:
        if ("unknown".equals(r0) == true) goto L28;
        r10.putString("native_image_orientation", r0);
    L28:
        r10.putBoolean("native_multiple_images", this.zzb.zzi.zzd);
        r10.putBoolean("use_custom_mute", this.zzb.zzi.zzg);
        zzbhk r14 = this.zzb.zzi;
        if (r14.zzi == 0) goto L31;
        r10.putBoolean("sccg_tap", r14.zzj);
        r10.putInt("sccg_dir", this.zzb.zzi.zzi);
    L31:
        PackageInfo r15 = this.zzc;
        if (r15 != null) goto L34;
        int r16 = 0;
    L36:
        if (r16 <= this.zzd.zza()) goto L38;
        this.zzd.zzt();
        this.zzd.zzw(r16);
    L38:
        JSONObject r17 = this.zzd.zzq();
        String r1 = null;
        if (r17 == null) goto L44;
        JSONArray r18 = r17.optJSONArray(this.zzb.zzf);
        if (r18 == null) goto L44;
        r1 = r18.toString();
    L44:
        if (TextUtils.isEmpty(r1) == true) goto L46;
        r10.putString("native_advanced_settings", r1);
    L46:
        int r19 = this.zzb.zzk;
        if (r19 <= 1) goto L49;
        r10.putInt("max_num_ads", r19);
    L49:
        zzbnz r20 = this.zzb.zzb;
        if (r20 == null) goto L68;
        if (TextUtils.isEmpty(r20.zzc) == false) goto L65;
        String r2 = "p";
        if (r20.zza < 2) goto L59;
        int r21 = r20.zzd;
        if (r21 == 2) goto L63;
        if (r21 != 3) goto L63;
    L64:
        r10.putString("ia_var", r2);
    L66:
        r10.putBoolean("instr", true);
    L63:
        r2 = "l";
        goto L64
    L59:
        int r22 = r20.zzb;
        if (r22 == 1) goto L63;
        if (r22 == 2) goto L64;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Instream ad video aspect ratio " + r22 + " is wrong.");
        goto L63
    L65:
        r10.putString("ad_tag", r20.zzc);
    L68:
        if (this.zzb.zza() == null) goto L71;
        r10.putBoolean("has_delayed_banner_listener", true);
    L71:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlO)).booleanValue() == true) goto L73;
        return;
    L73:
        if (this.zzb.zzi.zzf == null) goto L75;
        Bundle r23 = new Bundle();
        r23.putBoolean("startMuted", this.zzb.zzi.zzf.zza);
        r23.putBoolean("clickToExpandRequested", this.zzb.zzi.zzf.zzc);
        r23.putBoolean("customControlsRequested", this.zzb.zzi.zzf.zzb);
        r10.putBundle("video", r23);
    L75:
        r10.putBoolean("disable_image_loading", this.zzb.zzi.zzb);
        r10.putInt("preferred_ad_choices_position", this.zzb.zzi.zze);
        return;
    L34:
        r16 = r15.versionCode;
        goto L36
    L23:
        r0 = "portrait";
        goto L26
    L24:
        r0 = "any";
        goto L26
    }
}
