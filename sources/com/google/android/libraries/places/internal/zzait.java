package com.google.android.libraries.places.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzait {
    static final long zza = 0;
    static final boolean zzb = false;
    private static final Unsafe zzc = null;
    private static final Class zzd = null;
    private static final boolean zze = false;
    private static final zzais zzf = null;
    private static final boolean zzg = false;
    private static final boolean zzh = false;

    static {
        Unsafe r0 = zzg();
        zzc = r0;
        int r8 = zzaet.zza;
        zzd = Memory.class;
        Class<?> r9 = Long.TYPE;
        boolean r10 = zzv(r9);
        zze = r10;
        boolean r11 = zzv(Integer.TYPE);
        zzais r12 = null;
        if (r0 == null) goto L9;
        if (r10 == false) goto L7;
        r12 = new zzair(r0);
        goto L9
    L7:
        if (r11 == false) goto L9;
        r12 = new zzaiq(r0);
    L9:
        zzf = r12;
        boolean r13 = true;
        if (r12 != null) goto L40;
    L11:
        boolean r1 = false;
    L19:
        zzg = r1;
        zzais r2 = zzf;
        if (r2 != null) goto L38;
    L21:
        boolean r3 = false;
    L27:
        zzh = r3;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field r4 = zzB();
        if (r4 == null) goto L33;
        zzais r5 = zzf;
        if (r5 == null) goto L33;
        r5.zza.objectFieldOffset(r4);
    L33:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L36;
        r13 = false;
    L36:
        zzb = r13;
        return;
    L38:
        Class<?> r6 = r2.zza.getClass();     // Catch: Throwable -> L25
        r6.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L25
        r6.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L25
        r6.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L25
        Class<?> r14 = Long.TYPE;     // Catch: Throwable -> L25
        r6.getMethod("getInt", new Class[]{Object.class, r14});     // Catch: Throwable -> L25
        r6.getMethod("putInt", new Class[]{Object.class, r14, Integer.TYPE});     // Catch: Throwable -> L25
        r6.getMethod("getLong", new Class[]{Object.class, r14});     // Catch: Throwable -> L25
        r6.getMethod("putLong", new Class[]{Object.class, r14, r14});     // Catch: Throwable -> L25
        r6.getMethod("getObject", new Class[]{Object.class, r14});     // Catch: Throwable -> L25
        r6.getMethod("putObject", new Class[]{Object.class, r14, Object.class});     // Catch: Throwable -> L25
        r3 = true;
    L25:
        th = move-exception;
        zzh(th);
        goto L21
    L40:
        Class<?> r7 = r12.zza.getClass();     // Catch: Throwable -> L17
        r7.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r7.getMethod("getLong", new Class[]{Object.class, r9});     // Catch: Throwable -> L17
        if (zzB() == null) goto L11;
        r1 = true;
    L17:
        th = move-exception;
        zzh(th);
        goto L11
    }

    private zzait() {
    }

    private static int zzA(Class r1) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayIndexScale(r1);
    }

    private static Field zzB() {
        int r0 = zzaet.zza;
        Field r1 = zzC(Buffer.class, "effectiveDirectAddress");
        if (r1 != null) goto L11;
        Field r2 = zzC(Buffer.class, "address");
        if (r2 != null) goto L7;
    L9:
        return null;
    L7:
        if (r2.getType() != Long.TYPE) goto L9;
        return r2;
    L11:
        return r1;
    }

    private static Field zzC(Class r0, String r1) {
        return r0.getDeclaredField(r1);
    L4:
        return null;
    }

    private static void zzD(Object r5, long r6, byte r8) {
        zzais r0 = zzf;
        long r2 = (-4) & r6;
        int r1 = r0.zza.getInt(r5, r2);
        int r7 = ((~((int) r6)) & 3) << 3;
        int r3 = r1 & (~(255 << r7));
        r0.zza.putInt(r5, r2, ((255 & r8) << r7) | r3);
    }

    private static void zzE(Object r5, long r6, byte r8) {
        zzais r0 = zzf;
        long r2 = (-4) & r6;
        int r7 = (((int) r6) & 3) << 3;
        int r1 = r0.zza.getInt(r5, r2) & (~(255 << r7));
        r0.zza.putInt(r5, r2, ((255 & r8) << r7) | r1);
    }

    static double zza(Object r1, long r2) {
        return zzf.zza(r1, r2);
    }

    static float zzb(Object r1, long r2) {
        return zzf.zzb(r1, r2);
    }

    static int zzc(Object r1, long r2) {
        return zzf.zza.getInt(r1, r2);
    }

    static long zzd(Object r1, long r2) {
        return zzf.zza.getLong(r1, r2);
    }

    static Object zze(Class r1) {
        return zzc.allocateInstance(r1);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static Object zzf(Object r1, long r2) {
        return zzf.zza.getObject(r1, r2);
    }

    static Unsafe zzg() {
        return (Unsafe) AccessController.doPrivileged(new zzaip());
    L4:
        return null;
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable r4) {
        Logger.getLogger(zzait.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
    }

    static /* synthetic */ void zzi(Object r0, long r1, boolean r3) {
        zzD(r0, r1, r3 ? 1 : 0);
    }

    static /* synthetic */ void zzj(Object r0, long r1, boolean r3) {
        zzE(r0, r1, r3 ? 1 : 0);
    }

    static /* bridge */ /* synthetic */ void zzk(Object r0, long r1, byte r3) {
        zzD(r0, r1, r3);
    }

    static /* bridge */ /* synthetic */ void zzl(Object r0, long r1, byte r3) {
        zzE(r0, r1, r3);
    }

    static void zzm(Object r1, long r2, boolean r4) {
        zzf.zzc(r1, r2, r4);
    }

    static void zzn(byte[] r3, long r4, byte r6) {
        zzf.zzd(r3, zza + r4, r6);
    }

    static void zzo(Object r6, long r7, double r9) {
        zzf.zze(r6, r7, r9);
    }

    static void zzp(Object r1, long r2, float r4) {
        zzf.zzf(r1, r2, r4);
    }

    static void zzq(Object r1, long r2, int r4) {
        zzf.zza.putInt(r1, r2, r4);
    }

    static void zzr(Object r7, long r8, long r10) {
        zzf.zza.putLong(r7, r8, r10);
    }

    static void zzs(Object r1, long r2, Object r4) {
        zzf.zza.putObject(r1, r2, r4);
    }

    static /* bridge */ /* synthetic */ boolean zzt(Object r3, long r4) {
        if (((byte) ((zzf.zza.getInt(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zzu(Object r3, long r4) {
        if (((byte) ((zzf.zza.getInt(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzv(Class r10) {
        int r1 = zzaet.zza;
        Class r2 = zzd;     // Catch: Throwable -> L5
        Class r6 = Boolean.TYPE;     // Catch: Throwable -> L5
        r2.getMethod("peekLong", new Class[]{r10, r6});     // Catch: Throwable -> L5
        r2.getMethod("pokeLong", new Class[]{r10, Long.TYPE, r6});     // Catch: Throwable -> L5
        Class r9 = Integer.TYPE;     // Catch: Throwable -> L5
        r2.getMethod("pokeInt", new Class[]{r10, r9, r6});     // Catch: Throwable -> L5
        r2.getMethod("peekInt", new Class[]{r10, r6});     // Catch: Throwable -> L5
        r2.getMethod("pokeByte", new Class[]{r10, Byte.TYPE});     // Catch: Throwable -> L5
        r2.getMethod("peekByte", new Class[]{r10});     // Catch: Throwable -> L5
        r2.getMethod("pokeByteArray", new Class[]{r10, byte[].class, r9, r9});     // Catch: Throwable -> L5
        r2.getMethod("peekByteArray", new Class[]{r10, byte[].class, r9, r9});     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    static boolean zzw(Object r1, long r2) {
        return zzf.zzg(r1, r2);
    }

    static boolean zzx() {
        return zzh;
    }

    static boolean zzy() {
        return zzg;
    }

    private static int zzz(Class r1) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayBaseOffset(r1);
    }
}
