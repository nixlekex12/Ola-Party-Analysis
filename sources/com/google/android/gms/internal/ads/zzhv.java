package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public class zzhv extends zzhc {
    public final zzhh zzb;
    public final int zzc;

    public zzhv(zzhh r1, int r2, int r3) {
        super(zzb(AdError.REMOTE_ADS_SERVICE_ERROR, 1));
        this.zzb = r1;
        this.zzc = 1;
    }

    public zzhv(IOException r1, zzhh r2, int r3, int r4) {
        super(r1, zzb(r3, r4));
        this.zzb = r2;
        this.zzc = r4;
    }

    public zzhv(String r1, zzhh r2, int r3, int r4) {
        super(r1, zzb(r3, r4));
        this.zzb = r2;
        this.zzc = r4;
    }

    public zzhv(String r1, @Nullable IOException r2, zzhh r3, int r4, int r5) {
        super(r1, r2, zzb(r4, r5));
        this.zzb = r3;
        this.zzc = r5;
    }

    public static zzhv zza(IOException r4, zzhh r5, int r6) {
        String r0 = r4.getMessage();
        boolean r1 = r4 instanceof SocketTimeoutException;
        int r2 = AdError.INTERNAL_ERROR_CODE;
        if (r1 == false) goto L6;
        r2 = AdError.CACHE_ERROR_CODE;
    L12:
        if (r2 != 2007) goto L15;
        return new zzhu(r4, r5);
    L15:
        return new zzhv(r4, r5, r2, r6);
    L6:
        if ((r4 instanceof InterruptedIOException) == false) goto L8;
        r2 = 1004;
        goto L12
    L8:
        if (r0 == null) goto L12;
        if (zzfxm.zza(r0).matches("cleartext.*not permitted.*") == false) goto L12;
        r2 = 2007;
        goto L12
    }

    private static int zzb(int r1, int r2) {
        if (r1 == 2000) goto L5;
        return r1;
    L5:
        if (r2 == 1) goto L7;
        return AdError.SERVER_ERROR_CODE;
    L7:
        return AdError.INTERNAL_ERROR_CODE;
    }
}
