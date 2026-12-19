package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdof {
    private final com.google.android.gms.ads.internal.util.zzbq zza;
    private final Clock zzb;
    private final Executor zzc;

    public zzdof(com.google.android.gms.ads.internal.util.zzbq r1, Clock r2, Executor r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    private final Bitmap zzc(byte[] r8, BitmapFactory.Options r9) {
        long r0 = this.zzb.elapsedRealtime();
        boolean r3 = false;
        Bitmap r10 = BitmapFactory.decodeByteArray(r8, 0, r8.length, r9);
        long r4 = this.zzb.elapsedRealtime();
        if (r10 == null) goto L8;
        long r5 = r4 - r0;
        int r11 = r10.getWidth();
        int r1 = r10.getHeight();
        int r2 = r10.getAllocationByteCount();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L7;
        r3 = true;
    L7:
        com.google.android.gms.ads.internal.util.zze.zza("Decoded image w: " + r11 + " h:" + r1 + " bytes: " + r2 + " time: " + r5 + " on ui thread: " + r3);
    L8:
        return r10;
    }

    final /* synthetic */ Bitmap zza(double r4, boolean r6, zzara r7) {
        byte[] r8 = r7.zzb;
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inDensity = (int) (r4 * 160.0d);
        if (r6 == true) goto L6;
        r0.inPreferredConfig = Bitmap.Config.RGB_565;
    L6:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgp)).booleanValue() == false) goto L11;
        r0.inJustDecodeBounds = true;
        zzc(r8, r0);
        r0.inJustDecodeBounds = false;
        int r5 = r0.outWidth * r0.outHeight;
        if (r5 <= 0) goto L11;
        int r9 = r5 - 1;
        r0.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros(r9 / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgq)).intValue())) / 2);
    L11:
        return zzc(r8, r0);
    }

    public final com.google.common.util.concurrent.m zzb(String r2, final double r3, final boolean r5) {
        return zzgft.zzm(this.zza.zza(r2), new zzdoe(this, r3, r5), this.zzc);
    }
}
