package com.google.android.gms.internal.ads;

import android.net.Network;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfuq extends zzfue {
    private zzfyw<Integer> zza;
    private zzfyw<Integer> zzb;

    @Nullable
    private zzfup zzc;

    @Nullable
    private HttpURLConnection zzd;

    zzfuq() {
        this(new zzfug(), new zzfuh(), null);
    }

    zzfuq(zzfyw<Integer> r1, zzfyw<Integer> r2, @Nullable zzfup r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    static /* synthetic */ Integer zzf() {
        return -1;
    }

    static /* synthetic */ Integer zzg() {
        return -1;
    }

    static /* synthetic */ Integer zzh(int r0) {
        return Integer.valueOf(r0);
    }

    static /* synthetic */ Integer zzi(int r0) {
        return Integer.valueOf(r0);
    }

    static /* synthetic */ Integer zzj(int r0) {
        return Integer.valueOf(r0);
    }

    static /* synthetic */ Integer zzk(int r0) {
        return Integer.valueOf(r0);
    }

    static /* synthetic */ Integer zzl(int r0) {
        return Integer.valueOf(r0);
    }

    static /* synthetic */ URLConnection zzp(URL r0) throws IOException {
        return r0.openConnection();
    }

    static /* synthetic */ URLConnection zzq(Network r0, URL r1) throws IOException {
        return r0.openConnection(r1);
    }

    public static void zzs(@Nullable HttpURLConnection r0) {
        zzfuf.zza();
        if (r0 == null) goto L6;
        r0.disconnect();
        return;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        zzs(this.zzd);
    }

    public HttpURLConnection zzm() throws IOException {
        zzfuf.zzb(((Integer) this.zza.zza()).intValue(), ((Integer) this.zzb.zza()).intValue());
        zzfup r0 = this.zzc;
        r0.getClass();
        HttpURLConnection r1 = (HttpURLConnection) r0.zza();
        this.zzd = r1;
        return r1;
    }

    public HttpURLConnection zzn(zzfup r2, final int r3, final int r4) throws IOException {
        this.zza = new zzfui(r3);
        this.zzb = new zzfuj(r4);
        this.zzc = r2;
        return zzm();
    }

    @RequiresApi
    public HttpURLConnection zzo(@NonNull final Network r2, @NonNull final URL r3, final int r4, final int r5) throws IOException {
        this.zza = new zzfuk(r4);
        this.zzb = new zzful(r5);
        this.zzc = new zzfum(r2, r3);
        return zzm();
    }

    public URLConnection zzr(@NonNull final URL r2, final int r3) throws IOException {
        this.zza = new zzfun(r3);
        this.zzc = new zzfuo(r2);
        return zzm();
    }
}
