package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhj implements zzhb {
    private final Context zza;
    private final List zzb;
    private final zzhb zzc;

    @Nullable
    private zzhb zzd;

    @Nullable
    private zzhb zze;

    @Nullable
    private zzhb zzf;

    @Nullable
    private zzhb zzg;

    @Nullable
    private zzhb zzh;

    @Nullable
    private zzhb zzi;

    @Nullable
    private zzhb zzj;

    @Nullable
    private zzhb zzk;

    public zzhj(Context r1, zzhb r2) {
        this.zza = r1.getApplicationContext();
        this.zzc = r2;
        this.zzb = new ArrayList();
    }

    private final zzhb zzg() {
        if (this.zze != null) goto L6;
        zzgu r1 = new zzgu(this.zza);
        this.zze = r1;
        zzh(r1);
    L6:
        return this.zze;
    }

    private final void zzh(zzhb r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb.size()) goto L6;
        r3.zzf((zzie) this.zzb.get(r0));
        r0 = r0 + 1;
        goto L4
    }

    private static final void zzi(@Nullable zzhb r0, zzie r1) {
        if (r0 == null) goto L5;
        r0.zzf(r1);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r2, int r3, int r4) throws IOException {
        zzhb r0 = this.zzk;
        r0.getClass();
        return r0.zza(r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r5) throws IOException {
        if (this.zzk != null) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        String r1 = r5.zza.getScheme();
        Uri r2 = r5.zza;
        int r3 = zzgd.zza;
        String r4 = r2.getScheme();
        if (TextUtils.isEmpty(r4) == false) goto L9;
    L56:
        String r6 = r5.zza.getPath();
        if (r6 == null) goto L62;
        if (r6.startsWith("/android_asset/") == false) goto L62;
    L60:
        zzhb r7 = zzg();
    L65:
        this.zzk = r7;
        return this.zzk.zzb(r5);
    L62:
        if (this.zzd != null) goto L64;
        zzhs r8 = new zzhs();
        this.zzd = r8;
        zzh(r8);
    L64:
        r7 = this.zzd;
        goto L65
    L9:
        if ("file".equals(r4) == true) goto L56;
        if ("asset".equals(r1) == true) goto L60;
        if (RemoteMessageConst.Notification.CONTENT.equals(r1) == false) goto L21;
        if (this.zzf != null) goto L19;
        zzgy r9 = new zzgy(this.zza);
        this.zzf = r9;
        zzh(r9);
    L19:
        r7 = this.zzf;
        goto L65
    L21:
        if ("rtmp".equals(r1) == false) goto L35;
        if (this.zzg == null) goto L67;
    L33:
        r7 = this.zzg;
        goto L65
    L67:
        zzhb r10 = (zzhb) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L26 ClassNotFoundException -> L29
        this.zzg = r10;     // Catch: Exception -> L26 ClassNotFoundException -> L29
        zzh(r10);     // Catch: Exception -> L26 ClassNotFoundException -> L29
    L31:
        if (this.zzg != null) goto L33;
        this.zzg = this.zzc;
    L29:
        zzfk.zzf("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
    L26:
        e = move-exception;
        throw new RuntimeException("Error instantiating RTMP extension", e);
    L35:
        if ("udp".equals(r1) == false) goto L41;
        if (this.zzh != null) goto L39;
        zzig r11 = new zzig(AdError.SERVER_ERROR_CODE);
        this.zzh = r11;
        zzh(r11);
    L39:
        r7 = this.zzh;
        goto L65
    L41:
        if (RemoteMessageConst.DATA.equals(r1) == false) goto L47;
        if (this.zzi != null) goto L45;
        zzgz r12 = new zzgz();
        this.zzi = r12;
        zzh(r12);
    L45:
        r7 = this.zzi;
        goto L65
    L47:
        if ("rawresource".equals(r1) == true) goto L53;
        if ("android.resource".equals(r1) == true) goto L53;
        r7 = this.zzc;
    L53:
        if (this.zzj != null) goto L55;
        zzic r13 = new zzic(this.zza);
        this.zzj = r13;
        zzh(r13);
    L55:
        r7 = this.zzj;
        goto L65
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        zzhb r0 = this.zzk;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws IOException {
        zzhb r0 = this.zzk;
        if (r0 != null) goto L12;
        return;
    L12:
        r0.zzd();     // Catch: Throwable -> L8
        this.zzk = null;
        return;
    L8:
        th = move-exception;
        this.zzk = null;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Map zze() {
        zzhb r0 = this.zzk;
        if (r0 != null) goto L6;
        return Collections.emptyMap();
    L6:
        return r0.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzf(zzie r2) {
        r2.getClass();
        this.zzc.zzf(r2);
        this.zzb.add(r2);
        zzi(this.zzd, r2);
        zzi(this.zze, r2);
        zzi(this.zzf, r2);
        zzi(this.zzg, r2);
        zzi(this.zzh, r2);
        zzi(this.zzi, r2);
        zzi(this.zzj, r2);
    }
}
