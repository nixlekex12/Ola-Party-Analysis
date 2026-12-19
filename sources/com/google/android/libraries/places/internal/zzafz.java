package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzafw;
import com.google.android.libraries.places.internal.zzafz;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzafz<MessageType extends zzafz<MessageType, BuilderType>, BuilderType extends zzafw<MessageType, BuilderType>> extends zzaer<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzaik zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzafz() {
        this.zzd = -1;
        this.zzc = zzaik.zzc();
    }

    protected static zzagg zzA() {
        return zzagw.zze();
    }

    protected static zzagh zzB() {
        return zzahq.zzd();
    }

    protected static zzagh zzC(zzagh r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zzf(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    static Object zzE(Method r0, Object r1, Object... r2) {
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

    protected static Object zzF(zzahh r1, String r2, Object[] r3) {
        return new zzahr(r1, r2, r3);
    }

    protected static void zzI(Class r1, zzafz r2) {
        r2.zzH();
        zzb.put(r1, r2);
    }

    private final int zza(zzahs r2) {
        if (r2 != null) goto L6;
        Class<?> r3 = getClass();
        return zzahp.zza().zzb(r3).zza(this);
    L6:
        return r2.zza(this);
    }

    static zzafz zzx(Class r4) {
        Map r0 = zzb;
        zzafz r1 = (zzafz) r0.get(r4);
        if (r1 == null) goto L16;
    L9:
        if (r1 != null) goto L15;
        r1 = (zzafz) ((zzafz) zzait.zze(r4)).zzb(6, null, null);
        if (r1 == null) goto L14;
        r0.put(r4, r1);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r1;
    L16:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r1 = (zzafz) r0.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzage zzz() {
        return zzaga.zze();
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L11;
        return false;
    L11:
        Class<?> r0 = getClass();
        return zzahp.zza().zzb(r0).zzg(this, (zzafz) r4);
    }

    public final int hashCode() {
        if (zzL() == true) goto L9;
        int r0 = this.zza;
        if (r0 != 0) goto L10;
        int r1 = zzu();
        this.zza = r1;
        return r1;
    L10:
        return r0;
    L9:
        return zzu();
    }

    public final String toString() {
        return zzahj.zza(this, super.toString());
    }

    @Override // com.google.android.libraries.places.internal.zzahh
    public final /* synthetic */ zzahg zzD() {
        return (zzafw) zzb(5, null, null);
    }

    protected final void zzG() {
        zzahp.zza().zzb(getClass()).zzd(this);
        zzH();
    }

    final void zzH() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzJ(int r2) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.libraries.places.internal.zzahh
    public final void zzK(zzafm r3) throws IOException {
        zzahp.zza().zzb(getClass()).zzf(this, zzafn.zza(r3));
    }

    final boolean zzL() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract Object zzb(int r1, Object r2, Object r3);

    @Override // com.google.android.libraries.places.internal.zzaer
    final int zzr(zzahs r4) {
        if (zzL() == false) goto L9;
        int r5 = zza(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L9:
        int r0 = this.zzd & Integer.MAX_VALUE;
        if (r0 == Integer.MAX_VALUE) goto L12;
        return r0;
    L12:
        int r6 = zza(r4);
        if (r6 < 0) goto L17;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r6;
        return r6;
    L17:
        throw new IllegalStateException("serialized size must be non-negative, was " + r6);
    }

    @Override // com.google.android.libraries.places.internal.zzahi
    public final /* synthetic */ zzahh zzt() {
        return (zzafz) zzb(6, null, null);
    }

    final int zzu() {
        return zzahp.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.libraries.places.internal.zzahh
    public final int zzv() {
        if (zzL() == false) goto L9;
        int r0 = zza(null);
        if (r0 < 0) goto L8;
    L15:
        return r0;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r0);
    L9:
        r0 = this.zzd & Integer.MAX_VALUE;
        if (r0 != Integer.MAX_VALUE) goto L15;
        r0 = zza(null);
        if (r0 < 0) goto L17;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r0;
        goto L15
    L17:
        throw new IllegalStateException("serialized size must be non-negative, was " + r0);
    }

    protected final zzafw zzw() {
        return (zzafw) zzb(5, null, null);
    }

    final zzafz zzy() {
        return (zzafz) zzb(4, null, null);
    }
}
