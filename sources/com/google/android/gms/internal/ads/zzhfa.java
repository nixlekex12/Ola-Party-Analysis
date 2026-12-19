package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzhfa {
    static final long zza = 0;
    static final boolean zzb = false;
    private static final Unsafe zzc = null;
    private static final Class zzd = null;
    private static final boolean zze = false;
    private static final zzhez zzf = null;
    private static final boolean zzg = false;
    private static final boolean zzh = false;
    private static final long zzi = 0;

    static {
        Unsafe r0 = zzi();
        zzc = r0;
        int r8 = zzgzm.zza;
        zzd = Memory.class;
        Class<?> r9 = Long.TYPE;
        boolean r10 = zzy(r9);
        zze = r10;
        boolean r11 = zzy(Integer.TYPE);
        zzhez r12 = null;
        if (r0 == null) goto L9;
        if (r10 == false) goto L7;
        r12 = new zzhey(r0);
        goto L9
    L7:
        if (r11 == false) goto L9;
        r12 = new zzhex(r0);
    L9:
        zzf = r12;
        boolean r13 = true;
        if (r12 != null) goto L41;
    L11:
        boolean r1 = false;
    L19:
        zzg = r1;
        zzhez r2 = zzf;
        if (r2 != null) goto L39;
    L21:
        boolean r3 = false;
    L27:
        zzh = r3;
        zza = zzC(byte[].class);
        zzC(boolean[].class);
        zzD(boolean[].class);
        zzC(int[].class);
        zzD(int[].class);
        zzC(long[].class);
        zzD(long[].class);
        zzC(float[].class);
        zzD(float[].class);
        zzC(double[].class);
        zzD(double[].class);
        zzC(Object[].class);
        zzD(Object[].class);
        Field r4 = zzE();
        long r5 = -1;
        if (r4 == null) goto L33;
        zzhez r6 = zzf;
        if (r6 == null) goto L33;
        r5 = r6.zza.objectFieldOffset(r4);
    L33:
        zzi = r5;
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L37;
        r13 = false;
    L37:
        zzb = r13;
        return;
    L39:
        Class<?> r7 = r2.zza.getClass();     // Catch: Throwable -> L25
        r7.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L25
        r7.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L25
        r7.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L25
        Class<?> r14 = Long.TYPE;     // Catch: Throwable -> L25
        r7.getMethod("getInt", new Class[]{Object.class, r14});     // Catch: Throwable -> L25
        r7.getMethod("putInt", new Class[]{Object.class, r14, Integer.TYPE});     // Catch: Throwable -> L25
        r7.getMethod("getLong", new Class[]{Object.class, r14});     // Catch: Throwable -> L25
        r7.getMethod("putLong", new Class[]{Object.class, r14, r14});     // Catch: Throwable -> L25
        r7.getMethod("getObject", new Class[]{Object.class, r14});     // Catch: Throwable -> L25
        r7.getMethod("putObject", new Class[]{Object.class, r14, Object.class});     // Catch: Throwable -> L25
        r3 = true;
    L25:
        th = move-exception;
        zzj(th);
        goto L21
    L41:
        Class<?> r15 = r12.zza.getClass();     // Catch: Throwable -> L17
        r15.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r15.getMethod("getLong", new Class[]{Object.class, r9});     // Catch: Throwable -> L17
        if (zzE() == null) goto L11;
        r1 = true;
    L17:
        th = move-exception;
        zzj(th);
        goto L11
    }

    private zzhfa() {
    }

    static boolean zzA() {
        return zzh;
    }

    static boolean zzB() {
        return zzg;
    }

    private static int zzC(Class r1) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayBaseOffset(r1);
    }

    private static int zzD(Class r1) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zza.arrayIndexScale(r1);
    }

    private static Field zzE() {
        int r0 = zzgzm.zza;
        Field r1 = zzF(Buffer.class, "effectiveDirectAddress");
        if (r1 != null) goto L11;
        Field r2 = zzF(Buffer.class, "address");
        if (r2 != null) goto L7;
    L9:
        return null;
    L7:
        if (r2.getType() != Long.TYPE) goto L9;
        return r2;
    L11:
        return r1;
    }

    private static Field zzF(Class r0, String r1) {
        return r0.getDeclaredField(r1);
    L4:
        return null;
    }

    private static void zzG(Object r5, long r6, byte r8) {
        zzhez r0 = zzf;
        long r2 = (-4) & r6;
        int r1 = r0.zza.getInt(r5, r2);
        int r7 = ((~((int) r6)) & 3) << 3;
        int r3 = r1 & (~(255 << r7));
        r0.zza.putInt(r5, r2, ((255 & r8) << r7) | r3);
    }

    private static void zzH(Object r5, long r6, byte r8) {
        zzhez r0 = zzf;
        long r2 = (-4) & r6;
        int r7 = (((int) r6) & 3) << 3;
        int r1 = r0.zza.getInt(r5, r2) & (~(255 << r7));
        r0.zza.putInt(r5, r2, ((255 & r8) << r7) | r1);
    }

    static byte zza(long r1) {
        return zzf.zza(r1);
    }

    static double zzb(Object r1, long r2) {
        return zzf.zzb(r1, r2);
    }

    static float zzc(Object r1, long r2) {
        return zzf.zzc(r1, r2);
    }

    static int zzd(Object r1, long r2) {
        return zzf.zza.getInt(r1, r2);
    }

    static long zze(ByteBuffer r3) {
        zzhez r0 = zzf;
        long r1 = zzi;
        return r0.zza.getLong(r3, r1);
    }

    static long zzf(Object r1, long r2) {
        return zzf.zza.getLong(r1, r2);
    }

    static Object zzg(Class r1) {
        return zzc.allocateInstance(r1);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static Object zzh(Object r1, long r2) {
        return zzf.zza.getObject(r1, r2);
    }

    static Unsafe zzi() {
        return (Unsafe) AccessController.doPrivileged(new zzhew());
    L4:
        return null;
    }

    static /* bridge */ /* synthetic */ void zzj(Throwable r4) {
        Logger.getLogger(zzhfa.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
    }

    static /* synthetic */ void zzk(Object r0, long r1, boolean r3) {
        zzG(r0, r1, r3 ? 1 : 0);
    }

    static /* synthetic */ void zzl(Object r0, long r1, boolean r3) {
        zzH(r0, r1, r3 ? 1 : 0);
    }

    static /* bridge */ /* synthetic */ void zzm(Object r0, long r1, byte r3) {
        zzG(r0, r1, r3);
    }

    static /* bridge */ /* synthetic */ void zzn(Object r0, long r1, byte r3) {
        zzH(r0, r1, r3);
    }

    static void zzo(long r8, byte[] r10, long r11, long r13) {
        zzf.zzd(r8, r10, r11, r13);
    }

    static void zzp(Object r1, long r2, boolean r4) {
        zzf.zze(r1, r2, r4);
    }

    static void zzq(byte[] r3, long r4, byte r6) {
        zzf.zzf(r3, zza + r4, r6);
    }

    static void zzr(Object r6, long r7, double r9) {
        zzf.zzg(r6, r7, r9);
    }

    static void zzs(Object r1, long r2, float r4) {
        zzf.zzh(r1, r2, r4);
    }

    static void zzt(Object r1, long r2, int r4) {
        zzf.zza.putInt(r1, r2, r4);
    }

    static void zzu(Object r7, long r8, long r10) {
        zzf.zza.putLong(r7, r8, r10);
    }

    static void zzv(Object r1, long r2, Object r4) {
        zzf.zza.putObject(r1, r2, r4);
    }

    static /* bridge */ /* synthetic */ boolean zzw(Object r3, long r4) {
        if (((byte) ((zzf.zza.getInt(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zzx(Object r3, long r4) {
        if (((byte) ((zzf.zza.getInt(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzy(Class r10) {
        int r1 = zzgzm.zza;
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

    static boolean zzz(Object r1, long r2) {
        return zzf.zzi(r1, r2);
    }
}
