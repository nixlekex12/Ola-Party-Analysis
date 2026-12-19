package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzes;
import com.google.android.gms.internal.auth.zzeu;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzeu<MessageType extends zzeu<MessageType, BuilderType>, BuilderType extends zzes<MessageType, BuilderType>> extends zzdp<MessageType, BuilderType> {
    private static final Map zzb = null;
    protected zzgz zzc;

    static {
        zzb = new ConcurrentHashMap();
    }

    public zzeu() {
        this.zzc = zzgz.zza();
    }

    static zzeu zza(Class r4) {
        Map r0 = zzb;
        zzeu r1 = (zzeu) r0.get(r4);
        if (r1 == null) goto L16;
    L9:
        if (r1 != null) goto L15;
        r1 = (zzeu) ((zzeu) zzhi.zze(r4)).zzi(6, null, null);
        if (r1 == null) goto L14;
        r0.put(r4, r1);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r1;
    L16:
        Class.forName(r4.getName(), true, r4.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r1 = (zzeu) r0.get(r4);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static zzeu zzb(zzeu r3, byte[] r4) throws zzfa {
        zzeu r5 = zzj(r3, r4, 0, r4.length, zzek.zza);
        if (r5 == null) goto L17;
        byte r1 = ((Byte) r5.zzi(1, null, null)).byteValue();
        if (r1 == 1) goto L17;
        if (r1 == 0) goto L15;
        boolean r2 = zzge.zza().zzb(r5.getClass()).zzi(r5);
        if (true == r2) goto L11;
        zzeu r6 = null;
    L12:
        r5.zzi(2, r6, null);
        if (r2 == false) goto L15;
    L11:
        r6 = r5;
    L15:
        zzfa r7 = new zzgx(r5).zza();
        r7.zze(r5);
        throw r7;
    L17:
        return r5;
    }

    protected static zzey zzc() {
        return zzgf.zze();
    }

    static Object zze(Method r0, Object r1, Object... r2) {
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

    protected static Object zzf(zzfw r1, String r2, Object[] r3) {
        return new zzgg(r1, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", r3);
    }

    protected static void zzg(Class r1, zzeu r2) {
        zzb.put(r1, r2);
    }

    private static zzeu zzj(zzeu r6, byte[] r7, int r8, int r9, zzek r10) throws zzfa {
        zzeu r11 = (zzeu) r6.zzi(4, null, null);
        zzgh r12 = zzge.zza().zzb(r11.getClass());     // Catch: IndexOutOfBoundsException -> L8 IOException -> L10 zzgx -> L17 zzfa -> L20
        r12.zzg(r11, r7, 0, r9, new zzds(r10));     // Catch: IndexOutOfBoundsException -> L8 IOException -> L10 zzgx -> L17 zzfa -> L20
        r12.zze(r11);     // Catch: IndexOutOfBoundsException -> L8 IOException -> L10 zzgx -> L17 zzfa -> L20
        if (r11.zza != 0) goto L7;
        return r11;
    L7:
        throw new RuntimeException();     // Catch: IndexOutOfBoundsException -> L8 IOException -> L10 zzgx -> L17 zzfa -> L20
    L20:
        e = move-exception;
        e.zze(r11);
        throw e;
    L17:
        e = move-exception;
        zzfa r13 = e.zza();
        r13.zze(r11);
        throw r13;
    L10:
        e = move-exception;
        if ((e.getCause() instanceof zzfa) == true) goto L14;
        zzfa r14 = new zzfa(e);
        r14.zze(r11);
        throw r14;
    L14:
        throw ((zzfa) e.getCause());
    L8:
        zzfa r15 = zzfa.zzf();
        r15.zze(r11);
        throw r15;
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
        return zzge.zza().zzb(getClass()).zzh(this, (zzeu) r4);
    }

    public final int hashCode() {
        int r0 = this.zza;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = zzge.zza().zzb(getClass()).zza(this);
        this.zza = r1;
        return r1;
    }

    public final String toString() {
        return zzfy.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.auth.zzfw
    public final /* synthetic */ zzfv zzd() {
        zzes r0 = (zzes) zzi(5, null, null);
        r0.zze(this);
        return r0;
    }

    @Override // com.google.android.gms.internal.auth.zzfx
    public final /* synthetic */ zzfw zzh() {
        return (zzeu) zzi(6, null, null);
    }

    protected abstract Object zzi(int r1, Object r2, Object r3);
}
