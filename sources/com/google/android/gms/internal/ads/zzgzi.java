package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgzh;
import com.google.android.gms.internal.ads.zzgzi;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgzi<MessageType extends zzgzi<MessageType, BuilderType>, BuilderType extends zzgzh<MessageType, BuilderType>> implements zzhde {
    protected int zzq;

    public zzgzi() {
    }

    protected static <T> void zzaQ(Iterable<T> r0, List<? super T> r1) {
        zzgzh.zzbd(r0, r1);
    }

    protected static void zzaR(zzhac r1) throws IllegalArgumentException {
        if (r1.zzp() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Byte string is not UTF-8.");
    }

    private String zzdI(String r4) {
        return "Serializing " + getClass().getName() + " to a " + r4 + " threw an IOException (should never happen).";
    }

    int zzaL() {
        throw new UnsupportedOperationException();
    }

    int zzaM(zzhdz r1) {
        return zzaL();
    }

    @Override // com.google.android.gms.internal.ads.zzhde
    public zzhac zzaN() {
        int r0 = zzaY();     // Catch: IOException -> L4
        zzhac r1 = zzhac.zzb;     // Catch: IOException -> L4
        byte[] r2 = new byte[r0];     // Catch: IOException -> L4
        zzhat r3 = zzhat.zzF(r2, 0, r0);     // Catch: IOException -> L4
        zzda(r3);     // Catch: IOException -> L4
        r3.zzG();     // Catch: IOException -> L4
        return new zzgzy(r2);
    L4:
        e = move-exception;
        throw new RuntimeException(zzdI("ByteString"), e);
    }

    public zzhdj zzaO() {
        throw new UnsupportedOperationException("mutableCopy() is not implemented.");
    }

    zzhep zzaP() {
        return new zzhep(this);
    }

    void zzaS(int r1) {
        throw new UnsupportedOperationException();
    }

    public void zzaT(OutputStream r4) throws IOException {
        int r0 = zzaY();
        zzhar r2 = new zzhar(r4, zzhat.zzB(zzhat.zzD(r0) + r0));
        r2.zzu(r0);
        zzda(r2);
        r2.zzL();
    }

    public void zzaU(OutputStream r3) throws IOException {
        zzhar r1 = new zzhar(r3, zzhat.zzB(zzaY()));
        zzda(r1);
        r1.zzL();
    }

    public byte[] zzaV() {
        int r0 = zzaY();     // Catch: IOException -> L4
        byte[] r1 = new byte[r0];     // Catch: IOException -> L4
        zzhat r2 = zzhat.zzF(r1, 0, r0);     // Catch: IOException -> L4
        zzda(r2);     // Catch: IOException -> L4
        r2.zzG();     // Catch: IOException -> L4
        return r1;
    L4:
        e = move-exception;
        throw new RuntimeException(zzdI("byte array"), e);
    }
}
