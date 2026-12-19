package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcef {
    private static final boolean zza = false;
    private final Context zzb;
    private final String zzc;
    private final VersionInfoParcel zzd;

    @Nullable
    private final zzbfb zze;

    @Nullable
    private final zzbfe zzf;
    private final com.google.android.gms.ads.internal.util.zzbh zzg;
    private final long[] zzh;
    private final String[] zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private zzcdk zzo;
    private boolean zzp;
    private boolean zzq;
    private long zzr;

    static {
        int r0 = com.google.android.gms.ads.internal.client.zzay.zze().nextInt(100);
        zzbeg r1 = zzbep.zzmF;
        if (r0 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).intValue()) goto L5;
        boolean r2 = true;
    L6:
        zza = r2;
        return;
    L5:
        r2 = false;
        goto L6
    }

    public zzcef(Context r8, VersionInfoParcel r9, String r10, @Nullable zzbfe r11, @Nullable zzbfb r12) {
        com.google.android.gms.ads.internal.util.zzbf r6 = new com.google.android.gms.ads.internal.util.zzbf();
        r6.zza("min_1", Double.MIN_VALUE, 1.0d);
        r6.zza("1_5", 1.0d, 5.0d);
        r6.zza("5_10", 5.0d, 10.0d);
        r6.zza("10_20", 10.0d, 20.0d);
        r6.zza("20_30", 20.0d, 30.0d);
        r6.zza("30_max", 30.0d, Double.MAX_VALUE);
        this.zzg = r6.zzb();
        int r0 = 0;
        this.zzj = false;
        this.zzk = false;
        this.zzl = false;
        this.zzm = false;
        this.zzr = -1;
        this.zzb = r8;
        this.zzd = r9;
        this.zzc = r10;
        this.zzf = r11;
        this.zze = r12;
        zzbeg r13 = zzbep.zzA;
        String r14 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13);
        if (r14 != null) goto L6;
        this.zzi = new String[0];
        this.zzh = new long[0];
        return;
    L6:
        String[] r15 = TextUtils.split(r14, ",");
        int r16 = r15.length;
        this.zzi = new String[r16];
        this.zzh = new long[r16];
    L8:
        if (r0 >= r15.length) goto L14;
        this.zzh[r0] = Long.parseLong(r15[r0]);     // Catch: NumberFormatException -> L11
    L13:
        r0 = r0 + 1;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to parse frame hash target time number.", e);
        this.zzh[r0] = -1;
        goto L13
    }

    public final void zza(zzcdk r4) {
        zzbfe r1 = this.zzf;
        zzbfb r2 = this.zze;
        zzbew.zza(r1, r2, new String[]{"vpc2"});
        this.zzj = true;
        this.zzf.zzd("vpn", r4.zzj());
        this.zzo = r4;
    }

    public final void zzb() {
        if (this.zzj == true) goto L5;
        return;
    L5:
        if (this.zzk == true) goto L10;
        zzbew.zza(this.zzf, this.zze, new String[]{"vfr2"});
        this.zzk = true;
        return;
    }

    public final void zzc() {
        this.zzn = true;
        if (this.zzk == true) goto L5;
        return;
    L5:
        if (this.zzl == true) goto L9;
        zzbew.zza(this.zzf, this.zze, new String[]{"vfp2"});
        this.zzl = true;
        return;
    }

    public final void zzd() {
        if (zza == true) goto L5;
        return;
    L5:
        if (this.zzp == true) goto L24;
        Bundle r5 = new Bundle();
        r5.putString("type", "native-player-metrics");
        r5.putString("request", this.zzc);
        r5.putString("player", this.zzo.zzj());
        Iterator r0 = this.zzg.zza().iterator();
    L8:
        if (r0.hasNext() == false) goto L10;
        com.google.android.gms.ads.internal.util.zzbe r1 = (com.google.android.gms.ads.internal.util.zzbe) r0.next();
        String r2 = String.valueOf(r1.zza);
        String r3 = Integer.toString(r1.zze);
        r5.putString("fps_c_".concat(r2), r3);
        String r4 = String.valueOf(r1.zza);
        String r6 = Double.toString(r1.zzd);
        r5.putString("fps_p_".concat(r4), r6);
        goto L8
    L10:
        int r7 = 0;
    L11:
        long[] r8 = this.zzh;
        if (r7 >= r8.length) goto L17;
        String r9 = this.zzi[r7];
        if (r9 == null) goto L16;
        r5.putString("fh_".concat(Long.valueOf(r8[r7]).toString()), r9);
    L16:
        r7 = r7 + 1;
        goto L11
    L17:
        Context r10 = this.zzb;
        VersionInfoParcel r11 = this.zzd;
        com.google.android.gms.ads.internal.zzu.zzp().zzh(r10, r11.afmaVersion, "gmob-apps", r5, true);
        this.zzp = true;
        return;
    }

    public final void zze() {
        this.zzn = false;
    }

    public final void zzf(zzcdk r22) {
        if (this.zzl == true) goto L5;
    L12:
        long r3 = com.google.android.gms.ads.internal.zzu.zzB().nanoTime();
        if (this.zzn == true) goto L15;
    L19:
        this.zzq = this.zzn;
        this.zzr = r3;
        long r4 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzB)).longValue();
        long r9 = r22.zza();
        int r11 = 0;
    L20:
        String[] r12 = this.zzi;
        if (r11 >= r12.length) goto L40;
        if (r12[r11] == null) goto L26;
    L39:
        r11 = r11 + 1;
        goto L20
    L26:
        if (r4 <= Math.abs(r9 - this.zzh[r11])) goto L39;
        String[] r5 = this.zzi;
        int r6 = 8;
        Bitmap r10 = r22.getBitmap(8, 8);
        long r13 = 63;
        long r16 = 0;
        int r14 = 0;
    L28:
        if (r14 >= r6) goto L37;
        int r7 = 0;
    L30:
        if (r7 >= r6) goto L36;
        int r8 = r10.getPixel(r7, r14);
        if (((Color.blue(r8) + Color.red(r8)) + Color.green(r8)) <= 128) goto L34;
        long r19 = 1;
    L35:
        r16 = r16 | (r19 << ((int) r13));
        r13 = r13 - 1;
        r7 = r7 + 1;
        r6 = 8;
        goto L30
    L34:
        r19 = 0;
        goto L35
    L36:
        r14 = r14 + 1;
        r6 = 8;
        goto L28
    L37:
        r5[r11] = String.format("%016X", new Object[]{Long.valueOf(r16)});
        return;
    L40:
        return;
    L15:
        if (this.zzq == false) goto L19;
        if (this.zzr == (-1)) goto L19;
        this.zzg.zzb(TimeUnit.SECONDS.toNanos(1) / (r3 - this.zzr));
        goto L19
    L5:
        if (this.zzm == true) goto L12;
        if (com.google.android.gms.ads.internal.util.zze.zzc() == true) goto L9;
    L11:
        zzbew.zza(this.zzf, this.zze, new String[]{"vff2"});
        this.zzm = true;
        goto L12
    L9:
        if (this.zzm == true) goto L11;
        com.google.android.gms.ads.internal.util.zze.zza("VideoMetricsMixin first frame");
        goto L11
    }
}
