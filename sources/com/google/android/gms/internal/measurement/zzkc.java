package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjy;
import com.google.android.gms.internal.measurement.zzkc;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzkc<MessageType extends zzkc<MessageType, BuilderType>, BuilderType extends zzjy<MessageType, BuilderType>> extends zzil<MessageType, BuilderType> {
    private static final Map zza = null;
    protected zzmm zzc;
    protected int zzd;

    static {
        zza = new ConcurrentHashMap();
    }

    public zzkc() {
        this.zzc = zzmm.zzc();
        this.zzd = -1;
    }

    static zzkc zzbC(Class r4) {
        Map r0 = zza;
        zzkc r1 = (zzkc) r0.get(r4);
        if (r1 == null) goto L16;
    L9:
        if (r1 != null) goto L15;
        r1 = (zzkc) ((zzkc) zzmv.zze(r4)).zzl(6, null, null);
        if (r1 == null) goto L14;
        r0.put(r4, r1);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r1;
    L16:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r1 = (zzkc) r0.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzkh zzbD() {
        return zzkd.zzf();
    }

    protected static zzki zzbE() {
        return zzky.zzf();
    }

    protected static zzki zzbF(zzki r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zze(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    protected static zzkj zzbG() {
        return zzls.zze();
    }

    protected static zzkj zzbH(zzkj r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zzd(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    static Object zzbK(Method r0, Object r1, Object... r2) {
        return r0.invoke(r1, r2);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r3 = e.getCause();
        if ((r3 instanceof RuntimeException) == true) goto L14;
        if ((r3 instanceof Error) == false) goto L12;
        throw ((Error) r3);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r3);
    L14:
        throw ((RuntimeException) r3);
    }

    protected static Object zzbL(zzlj r1, String r2, Object[] r3) {
        return new zzlt(r1, r2, r3);
    }

    protected static void zzbM(Class r1, zzkc r2) {
        zza.put(r1, r2);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L12;
        return false;
    L12:
        return zzlr.zza().zzb(getClass()).zzj(this, (zzkc) r4);
    }

    public final int hashCode() {
        int r0 = this.zzb;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = zzlr.zza().zzb(getClass()).zzb(this);
        this.zzb = r1;
        return r1;
    }

    public final String toString() {
        return zzll.zza(this, super.toString());
    }

    protected final zzjy zzbA() {
        return (zzjy) zzl(5, null, null);
    }

    public final zzjy zzbB() {
        zzjy r0 = (zzjy) zzl(5, null, null);
        r0.zzaC(this);
        return r0;
    }

    @Override // com.google.android.gms.internal.measurement.zzlj
    public final /* synthetic */ zzli zzbI() {
        return (zzjy) zzl(5, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlj
    public final /* synthetic */ zzli zzbJ() {
        zzjy r0 = (zzjy) zzl(5, null, null);
        r0.zzaC(this);
        return r0;
    }

    @Override // com.google.android.gms.internal.measurement.zzlj
    public final void zzbN(zzjj r3) throws IOException {
        zzlr.zza().zzb(getClass()).zzi(this, zzjk.zza(r3));
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    public final /* synthetic */ zzlj zzbR() {
        return (zzkc) zzl(6, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzil
    final int zzbu() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzil
    final void zzbx(int r1) {
        this.zzd = r1;
    }

    @Override // com.google.android.gms.internal.measurement.zzlj
    public final int zzbz() {
        int r0 = this.zzd;
        if (r0 != (-1)) goto L6;
        int r1 = zzlr.zza().zzb(getClass()).zza(this);
        this.zzd = r1;
        return r1;
    L6:
        return r0;
    }

    protected abstract Object zzl(int r1, Object r2, Object r3);
}
