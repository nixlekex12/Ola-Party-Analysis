package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzbx;
import com.google.android.gms.internal.play_billing.zzcb;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcb<MessageType extends zzcb<MessageType, BuilderType>, BuilderType extends zzbx<MessageType, BuilderType>> extends zzak<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzeh zzc;
    private int zzd;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzcb() {
        this.zzd = -1;
        this.zzc = zzeh.zzc();
    }

    static zzcb zzh(Class r4) {
        Map r0 = zzb;
        zzcb r1 = (zzcb) r0.get(r4);
        if (r1 == null) goto L16;
    L9:
        if (r1 != null) goto L15;
        r1 = (zzcb) ((zzcb) zzeq.zze(r4)).zzu(6, null, null);
        if (r1 == null) goto L14;
        r0.put(r4, r1);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r1;
    L16:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r1 = (zzcb) r0.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzcb zzj(zzcb r2, byte[] r3, zzbn r4) throws zzci {
        zzcb r5 = zzw(r2, r3, 0, r3.length, r4);
        if (r5 != null) goto L5;
    L9:
        return r5;
    L5:
        if (r5.zzs() == true) goto L9;
        zzci r6 = new zzef(r5).zza();
        r6.zzf(r5);
        throw r6;
    }

    static Object zzl(Method r0, Object r1, Object... r2) {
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

    protected static Object zzm(zzdf r1, String r2, Object[] r3) {
        return new zzdo(r1, r2, r3);
    }

    protected static void zzp(Class r1, zzcb r2) {
        r2.zzo();
        zzb.put(r1, r2);
    }

    private final int zzv(zzdp r2) {
        return zzdn.zza().zzb(getClass()).zza(this);
    }

    private static zzcb zzw(zzcb r6, byte[] r7, int r8, int r9, zzbn r10) throws zzci {
        zzcb r11 = r6.zzi();
        zzdp r12 = zzdn.zza().zzb(r11.getClass());     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 zzef -> L14 zzci -> L17
        r12.zzh(r11, r7, 0, r9, new zzan(r10));     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 zzef -> L14 zzci -> L17
        r12.zzf(r11);     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 zzef -> L14 zzci -> L17
        return r11;
    L17:
        e = move-exception;
        e.zzf(r11);
        throw e;
    L14:
        e = move-exception;
        zzci r13 = e.zza();
        r13.zzf(r11);
        throw r13;
    L7:
        e = move-exception;
        if ((e.getCause() instanceof zzci) == true) goto L11;
        zzci r14 = new zzci(e);
        r14.zzf(r11);
        throw r14;
    L11:
        throw ((zzci) e.getCause());
    L5:
        zzci r15 = zzci.zzg();
        r15.zzf(r11);
        throw r15;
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
        return zzdn.zza().zzb(r0).zzj(this, (zzcb) r4);
    }

    public final int hashCode() {
        if (zzt() == true) goto L9;
        int r0 = this.zza;
        if (r0 != 0) goto L10;
        int r1 = zzd();
        this.zza = r1;
        return r1;
    L10:
        return r0;
    L9:
        return zzd();
    }

    public final String toString() {
        return zzdh.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.play_billing.zzak
    final int zza(zzdp r4) {
        if (zzt() == false) goto L9;
        int r5 = r4.zza(this);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L9:
        int r0 = this.zzd & Integer.MAX_VALUE;
        if (r0 != Integer.MAX_VALUE) goto L17;
        int r6 = r4.zza(this);
        if (r6 < 0) goto L16;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r6;
        return r6;
    L16:
        throw new IllegalStateException("serialized size must be non-negative, was " + r6);
    L17:
        return r0;
    }

    final int zzd() {
        return zzdn.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdf
    public final int zze() {
        if (zzt() == false) goto L9;
        int r0 = zzv(null);
        if (r0 < 0) goto L8;
    L15:
        return r0;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r0);
    L9:
        r0 = this.zzd & Integer.MAX_VALUE;
        if (r0 != Integer.MAX_VALUE) goto L15;
        r0 = zzv(null);
        if (r0 < 0) goto L17;
        this.zzd = (this.zzd & Integer.MIN_VALUE) | r0;
        goto L15
    L17:
        throw new IllegalStateException("serialized size must be non-negative, was " + r0);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdg
    public final /* synthetic */ zzdf zzf() {
        return (zzcb) zzu(6, null, null);
    }

    protected final zzbx zzg() {
        return (zzbx) zzu(5, null, null);
    }

    final zzcb zzi() {
        return (zzcb) zzu(4, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzdf
    public final /* synthetic */ zzde zzk() {
        return (zzbx) zzu(5, null, null);
    }

    protected final void zzn() {
        zzdn.zza().zzb(getClass()).zzf(this);
        zzo();
    }

    final void zzo() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzq(int r2) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdf
    public final void zzr(zzbi r3) throws IOException {
        zzdn.zza().zzb(getClass()).zzi(this, zzbj.zza(r3));
    }

    public final boolean zzs() {
        byte r2 = ((Byte) zzu(1, null, null)).byteValue();
        if (r2 == 1) goto L14;
        if (r2 != 0) goto L8;
        return false;
    L8:
        boolean r3 = zzdn.zza().zzb(getClass()).zzk(this);
        if (true == r3) goto L11;
        zzcb<MessageType, BuilderType> r0 = null;
    L12:
        zzu(2, r0, null);
        return r3;
    L11:
        r0 = this;
        goto L12
    L14:
        return true;
    }

    final boolean zzt() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract Object zzu(int r1, Object r2, Object r3);
}
