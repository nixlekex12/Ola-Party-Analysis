package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcdv {
    private static final AtomicInteger zza = null;
    private static final AtomicInteger zzb = null;

    static {
        zza = new AtomicInteger(0);
        zzb = new AtomicInteger(0);
    }

    public zzcdv() {
    }

    protected static AtomicInteger zzD() {
        return zza;
    }

    protected static AtomicInteger zzE() {
        return zzb;
    }

    public static int zzs() {
        return zza.get();
    }

    public static int zzu() {
        return zzb.get();
    }

    public abstract long zzA();

    public abstract long zzB();

    @Nullable
    public abstract Integer zzC();

    public abstract void zzF(Uri[] r1, String r2);

    public abstract void zzG(Uri[] r1, String r2, ByteBuffer r3, boolean r4);

    public abstract void zzH();

    public abstract void zzI(long r1);

    public abstract void zzJ(int r1);

    public abstract void zzK(int r1);

    public abstract void zzL(zzcdu r1);

    public abstract void zzM(int r1);

    public abstract void zzN(int r1);

    public abstract void zzO(boolean r1);

    public abstract void zzP(@Nullable Integer r1);

    public abstract void zzQ(boolean r1);

    public abstract void zzR(int r1);

    public abstract void zzS(Surface r1, boolean r2) throws IOException;

    public abstract void zzT(float r1, boolean r2) throws IOException;

    public abstract void zzU();

    public abstract boolean zzV();

    public abstract int zzr();

    public abstract int zzt();

    public abstract long zzv();

    public abstract long zzw();

    public abstract long zzx();

    public abstract long zzy();

    public abstract long zzz();
}
