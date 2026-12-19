package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
final class zzcfz extends SSLSocketFactory {
    final SSLSocketFactory zza;
    final /* synthetic */ zzcga zzb;

    zzcfz(zzcga r1) {
        this.zzb = r1;
        this.zza = (SSLSocketFactory) SSLSocketFactory.getDefault();
    }

    private final Socket zza(Socket r3) throws SocketException {
        zzcga r0 = this.zzb;
        if (zzcga.zzk(r0) <= 0) goto L5;
        r3.setReceiveBufferSize(zzcga.zzk(r0));
    L5:
        zzcga.zzl(this.zzb, r3);
        return r3;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String r2, int r3) throws IOException {
        Socket r4 = this.zza.createSocket(r2, r3);
        zza(r4);
        return r4;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String r2, int r3, InetAddress r4, int r5) throws IOException {
        Socket r6 = this.zza.createSocket(r2, r3, r4, r5);
        zza(r6);
        return r6;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress r2, int r3) throws IOException {
        Socket r4 = this.zza.createSocket(r2, r3);
        zza(r4);
        return r4;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress r2, int r3, InetAddress r4, int r5) throws IOException {
        Socket r6 = this.zza.createSocket(r2, r3, r4, r5);
        zza(r6);
        return r6;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket r2, String r3, int r4, boolean r5) throws IOException {
        Socket r6 = this.zza.createSocket(r2, r3, r4, r5);
        zza(r6);
        return r6;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return this.zza.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        return this.zza.getSupportedCipherSuites();
    }
}
