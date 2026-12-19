package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgz extends zzgv {

    @Nullable
    private zzhh zza;

    @Nullable
    private byte[] zzb;
    private int zzc;
    private int zzd;

    public zzgz() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r3, int r4, int r5) {
        if (r5 != 0) goto L5;
        return 0;
    L5:
        int r0 = this.zzd;
        if (r0 != 0) goto L9;
        return -1;
    L9:
        int r6 = Math.min(r5, r0);
        byte[] r1 = this.zzb;
        int r2 = zzgd.zza;
        System.arraycopy(r1, this.zzc, r3, r4, r6);
        this.zzc += r6;
        this.zzd -= r6;
        zzg(r6);
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r8) throws IOException {
        zzi(r8);
        this.zza = r8;
        Uri r0 = r8.zza.normalizeScheme();
        String r1 = r0.getScheme();
        zzeq.zze(RemoteMessageConst.DATA.equals(r1), "Unsupported scheme: ".concat(String.valueOf(r1)));
        String r2 = r0.getSchemeSpecificPart();
        int r3 = zzgd.zza;
        String[] r4 = r2.split(",", -1);
        if (r4.length != 2) goto L25;
        String r5 = r4[1];
        if (r4[0].contains(";base64") == true) goto L26;
        this.zzb = URLDecoder.decode(r5, zzfxs.zza.name()).getBytes(zzfxs.zzc);
    L12:
        long r6 = r8.zze;
        int r7 = this.zzb.length;
        if (r6 > r7) goto L22;
        int r9 = (int) r6;
        this.zzc = r9;
        int r10 = r7 - r9;
        this.zzd = r10;
        long r11 = r8.zzf;
        if (r11 == (-1)) goto L17;
        this.zzd = (int) Math.min(r10, r11);
    L17:
        zzj(r8);
        long r12 = r8.zzf;
        if (r12 == (-1)) goto L21;
        return r12;
    L21:
        return this.zzd;
    L22:
        this.zzb = null;
        throw new zzhc(AdError.REMOTE_ADS_SERVICE_ERROR);
    L26:
        this.zzb = Base64.decode(r5, 0);     // Catch: IllegalArgumentException -> L8
    L8:
        e = move-exception;
        throw zzch.zzb("Error while parsing Base64 encoded string: ".concat(String.valueOf(r5)), e);
    L25:
        throw zzch.zzb("Unexpected URI format: ".concat(String.valueOf(r0)), null);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        zzhh r0 = this.zza;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() {
        if (this.zzb == null) goto L5;
        this.zzb = null;
        zzh();
    L5:
        this.zza = null;
    }
}
