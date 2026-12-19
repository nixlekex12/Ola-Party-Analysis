package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgzh;
import com.google.android.gms.internal.ads.zzgzi;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgzh<MessageType extends zzgzi<MessageType, BuilderType>, BuilderType extends zzgzh<MessageType, BuilderType>> implements zzhdd {
    public zzgzh() {
    }

    private String zza(String r4) {
        return "Reading " + getClass().getName() + " from a " + r4 + " threw an IOException (should never happen).";
    }

    private static <T> void zzb(Iterable<T> r3, List<? super T> r4) {
        if ((r4 instanceof ArrayList) == true) goto L5;
    L7:
        int r0 = r4.size();
        Iterator<T> r5 = r3.iterator();
    L9:
        if (r5.hasNext() == false) goto L19;
        T r1 = r5.next();
        if (r1 == null) goto L12;
        r4.add(r1);
        goto L9
    L12:
        String r6 = "Element at index " + (r4.size() - r0) + " is null.";
        int r2 = r4.size();
    L13:
        r2 = r2 - 1;
        if (r2 < r0) goto L17;
        r4.remove(r2);
        goto L13
    L17:
        throw new NullPointerException(r6);
    L19:
        return;
    L5:
        if ((r3 instanceof Collection) == false) goto L7;
        ((ArrayList) r4).ensureCapacity(r4.size() + ((Collection) r3).size());
        goto L7
    }

    protected static zzhep zzbb(zzhde r1) {
        return new zzhep(r1);
    }

    @Deprecated
    protected static <T> void zzbc(Iterable<T> r0, Collection<? super T> r1) {
        zzbd(r0, (List) r1);
    }

    protected static <T> void zzbd(Iterable<T> r3, List<? super T> r4) {
        byte[] r0 = zzhcb.zzd;
        r3.getClass();
        if ((r3 instanceof zzhcm) == false) goto L21;
        List r5 = ((zzhcm) r3).zzh();
        zzhcm r1 = (zzhcm) r4;
        int r6 = r4.size();
        Iterator r7 = r5.iterator();
    L6:
        if (r7.hasNext() == false) goto L19;
        Object r2 = r7.next();
        if (r2 == null) goto L9;
        if ((r2 instanceof zzhac) == true) goto L17;
        r1.add((String) r2);
        goto L6
    L17:
        r1.zzi((zzhac) r2);
        goto L6
    L9:
        String r8 = "Element at index " + (r1.size() - r6) + " is null.";
        int r9 = r1.size();
    L10:
        r9 = r9 - 1;
        if (r9 < r6) goto L14;
        r1.remove(r9);
        goto L10
    L14:
        throw new NullPointerException(r8);
    L19:
        return;
    L21:
        if ((r3 instanceof zzhdn) == false) goto L24;
        r4.addAll((Collection) r3);
        return;
    L24:
        zzb(r3, r4);
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzaC();
    }

    public abstract BuilderType zzaC();

    protected abstract BuilderType zzaD(MessageType r1);

    public BuilderType zzaE(zzhac r3) throws zzhcd {
        zzham r4 = r3.zzl();     // Catch: IOException -> L4 zzhcd -> L7
        zzaF(r4);     // Catch: IOException -> L4 zzhcd -> L7
        r4.zzz(0);     // Catch: IOException -> L4 zzhcd -> L7
        return this;
    L7:
        e = move-exception;
        throw e;
    L4:
        e = move-exception;
        throw new RuntimeException(zza("ByteString"), e);
    }

    public BuilderType zzaF(zzham r2) throws IOException {
        return (BuilderType) zzaK(r2, zzhay.zza);
    }

    public BuilderType zzaG(zzhde r2) {
        if (zzbt().getClass().isInstance(r2) == false) goto L7;
        return (BuilderType) zzaD((zzgzi) r2);
    L7:
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public BuilderType zzaH(InputStream r2) throws IOException {
        zzham r3 = zzham.zzI(r2, 4096);
        zzaF(r3);
        r3.zzz(0);
        return this;
    }

    public BuilderType zzaI(byte[] r3) throws zzhcd {
        return (BuilderType) zzaN(r3, 0, r3.length);
    }

    public BuilderType zzaJ(zzhac r2, zzhay r3) throws zzhcd {
        zzham r4 = r2.zzl();     // Catch: IOException -> L4 zzhcd -> L7
        zzaK(r4, r3);     // Catch: IOException -> L4 zzhcd -> L7
        r4.zzz(0);     // Catch: IOException -> L4 zzhcd -> L7
        return this;
    L7:
        e = move-exception;
        throw e;
    L4:
        e = move-exception;
        throw new RuntimeException(zza("ByteString"), e);
    }

    public abstract BuilderType zzaK(zzham r1, zzhay r2) throws IOException;

    public BuilderType zzaL(InputStream r2, zzhay r3) throws IOException {
        zzham r4 = zzham.zzI(r2, 4096);
        zzaK(r4, r3);
        r4.zzz(0);
        return this;
    }

    public BuilderType zzaM(byte[] r3, zzhay r4) throws zzhcd {
        return (BuilderType) zzaO(r3, 0, r3.length, r4);
    }

    public BuilderType zzaN(byte[] r2, int r3, int r4) throws zzhcd {
        zzham r5 = zzham.zzJ(r2, r3, r4, false);     // Catch: IOException -> L5 zzhcd -> L8
        zzaF(r5);     // Catch: IOException -> L5 zzhcd -> L8
        r5.zzz(0);     // Catch: IOException -> L5 zzhcd -> L8
        return this;
    L8:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        throw new RuntimeException(zza("byte array"), e);
    }

    public BuilderType zzaO(byte[] r2, int r3, int r4, zzhay r5) throws zzhcd {
        zzham r6 = zzham.zzJ(r2, r3, r4, false);     // Catch: IOException -> L5 zzhcd -> L8
        zzaK(r6, r5);     // Catch: IOException -> L5 zzhcd -> L8
        r6.zzz(0);     // Catch: IOException -> L5 zzhcd -> L8
        return this;
    L8:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        throw new RuntimeException(zza("byte array"), e);
    }

    public /* bridge */ /* synthetic */ zzhdd zzaP() {
        return zzaC();
    }

    public /* bridge */ /* synthetic */ zzhdd zzaQ(zzhac r1) throws zzhcd {
        zzaE(r1);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhdd zzaR(zzham r1) throws IOException {
        return zzaF(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhdd
    public /* bridge */ /* synthetic */ zzhdd zzaS(zzhde r1) {
        return zzaG(r1);
    }

    public /* bridge */ /* synthetic */ zzhdd zzaT(InputStream r1) throws IOException {
        zzaH(r1);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhdd zzaU(byte[] r1) throws zzhcd {
        return zzaI(r1);
    }

    public /* bridge */ /* synthetic */ zzhdd zzaV(zzhac r1, zzhay r2) throws zzhcd {
        zzaJ(r1, r2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzhdd
    public /* bridge */ /* synthetic */ zzhdd zzaW(zzham r1, zzhay r2) throws IOException {
        return zzaK(r1, r2);
    }

    public /* bridge */ /* synthetic */ zzhdd zzaX(InputStream r1, zzhay r2) throws IOException {
        zzaL(r1, r2);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhdd zzaY(byte[] r1, zzhay r2) throws zzhcd {
        return zzaM(r1, r2);
    }

    public /* bridge */ /* synthetic */ zzhdd zzaZ(byte[] r1, int r2, int r3) throws zzhcd {
        return zzaN(r1, r2, r3);
    }

    public /* bridge */ /* synthetic */ zzhdd zzba(byte[] r1, int r2, int r3, zzhay r4) throws zzhcd {
        return zzaO(r1, r2, r3, r4);
    }

    public boolean zzbe(InputStream r2) throws IOException {
        return zzbf(r2, zzhay.zza);
    }

    public boolean zzbf(InputStream r3, zzhay r4) throws IOException {
        int r0 = r3.read();
        if (r0 != (-1)) goto L6;
        return false;
    L6:
        zzaL(new zzgzg(r3, zzham.zzG(r0, r3)), r4);
        return true;
    }
}
