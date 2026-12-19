package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzig extends zzgv {
    private final byte[] zza;
    private final DatagramPacket zzb;

    @Nullable
    private Uri zzc;

    @Nullable
    private DatagramSocket zzd;

    @Nullable
    private MulticastSocket zze;

    @Nullable
    private InetAddress zzf;
    private boolean zzg;
    private int zzh;

    public zzig() {
        throw null;
    }

    public zzig(int r4) {
        super(true);
        byte[] r0 = new byte[AdError.SERVER_ERROR_CODE];
        this.zza = r0;
        this.zzb = new DatagramPacket(r0, 0, AdError.SERVER_ERROR_CODE);
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r3, int r4, int r5) throws zzif {
        if (r5 != 0) goto L6;
        return 0;
    L6:
        if (this.zzh == 0) goto L19;
    L17:
        int r0 = this.zzb.getLength();
        int r1 = this.zzh;
        int r6 = Math.min(r1, r5);
        System.arraycopy(this.zza, r0 - r1, r3, r4, r6);
        this.zzh -= r6;
        return r6;
    L19:
        DatagramSocket r2 = this.zzd;     // Catch: IOException -> L11 SocketTimeoutException -> L14
        r2.getClass();
        r2.receive(this.zzb);     // Catch: IOException -> L11 SocketTimeoutException -> L14
        int r7 = this.zzb.getLength();
        this.zzh = r7;
        zzg(r7);
        goto L17
    L14:
        e = move-exception;
        throw new zzif(e, AdError.CACHE_ERROR_CODE);
    L11:
        e = move-exception;
        throw new zzif(e, AdError.INTERNAL_ERROR_CODE);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r4) throws zzif {
        Uri r0 = r4.zza;
        this.zzc = r0;
        String r1 = r0.getHost();
        r1.getClass();
        int r2 = this.zzc.getPort();
        zzi(r4);
        this.zzf = InetAddress.getByName(r1);     // Catch: IOException -> L10 SecurityException -> L13
        InetSocketAddress r3 = new InetSocketAddress(this.zzf, r2);     // Catch: IOException -> L10 SecurityException -> L13
        if (this.zzf.isMulticastAddress() == false) goto L6;
        MulticastSocket r5 = new MulticastSocket(r3);     // Catch: IOException -> L10 SecurityException -> L13
        this.zze = r5;     // Catch: IOException -> L10 SecurityException -> L13
        r5.joinGroup(this.zzf);     // Catch: IOException -> L10 SecurityException -> L13
        this.zzd = this.zze;     // Catch: IOException -> L10 SecurityException -> L13
    L7:
        this.zzd.setSoTimeout(JosStatusCodes.RTN_CODE_COMMON_ERROR);     // Catch: IOException -> L10 SecurityException -> L13
        this.zzg = true;
        zzj(r4);
        return -1;
    L6:
        this.zzd = new DatagramSocket(r3);     // Catch: IOException -> L10 SecurityException -> L13
    L10:
        e = move-exception;
        throw new zzif(e, AdError.INTERNAL_ERROR_CODE);
    L13:
        e = move-exception;
        throw new zzif(e, AdError.INTERNAL_ERROR_2006);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() {
        this.zzc = null;
        MulticastSocket r1 = this.zze;
        if (r1 != null) goto L16;
    L8:
        DatagramSocket r2 = this.zzd;
        if (r2 == null) goto L11;
        r2.close();
        this.zzd = null;
    L11:
        this.zzf = null;
        this.zzh = 0;
        if (this.zzg == false) goto L18;
        this.zzg = false;
        zzh();
        return;
    L18:
        return;
    L16:
        InetAddress r3 = this.zzf;     // Catch: IOException -> L15
        r3.getClass();
        r1.leaveGroup(r3);     // Catch: IOException -> L15
    L7:
        this.zze = null;
        goto L8
    }
}
