package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzmv {
    static final long zza = 0;
    static final boolean zzb = false;
    private static final Unsafe zzc = null;
    private static final Class zzd = null;
    private static final boolean zze = false;
    private static final zzmu zzf = null;
    private static final boolean zzg = false;
    private static final boolean zzh = false;

    static {
        Unsafe r7 = zzg();
        zzc = r7;
        zzd = zzin.zza();
        Class<?> r8 = Long.TYPE;
        boolean r9 = zzv(r8);
        zze = r9;
        boolean r10 = zzv(Integer.TYPE);
        zzmu r11 = null;
        if (r7 == null) goto L9;
        if (r9 == false) goto L7;
        r11 = new zzmt(r7);
        goto L9
    L7:
        if (r10 == false) goto L9;
        r11 = new zzms(r7);
    L9:
        zzf = r11;
        boolean r12 = true;
        if (r11 != null) goto L40;
    L11:
        boolean r13 = false;
    L19:
        zzg = r13;
        zzmu r14 = zzf;
        if (r14 != null) goto L38;
    L21:
        boolean r6 = false;
    L27:
        zzh = r6;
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
        Field r0 = zzB();
        if (r0 == null) goto L33;
        zzmu r1 = zzf;
        if (r1 == null) goto L33;
        r1.zzl(r0);
    L33:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L36;
        r12 = false;
    L36:
        zzb = r12;
        return;
    L38:
        Class<?> r15 = r14.zza.getClass();     // Catch: Throwable -> L25
        r15.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L25
        r15.getMethod("arrayBaseOffset", new Class[]{Class.class});     // Catch: Throwable -> L25
        r15.getMethod("arrayIndexScale", new Class[]{Class.class});     // Catch: Throwable -> L25
        Class<?> r16 = Long.TYPE;     // Catch: Throwable -> L25
        r15.getMethod("getInt", new Class[]{Object.class, r16});     // Catch: Throwable -> L25
        r15.getMethod("putInt", new Class[]{Object.class, r16, Integer.TYPE});     // Catch: Throwable -> L25
        r15.getMethod("getLong", new Class[]{Object.class, r16});     // Catch: Throwable -> L25
        r15.getMethod("putLong", new Class[]{Object.class, r16, r16});     // Catch: Throwable -> L25
        r15.getMethod("getObject", new Class[]{Object.class, r16});     // Catch: Throwable -> L25
        r15.getMethod("putObject", new Class[]{Object.class, r16, Object.class});     // Catch: Throwable -> L25
        r6 = true;
    L25:
        th = move-exception;
        zzh(th);
        goto L21
    L40:
        Class<?> r17 = r11.zza.getClass();     // Catch: Throwable -> L17
        r17.getMethod("objectFieldOffset", new Class[]{Field.class});     // Catch: Throwable -> L17
        r17.getMethod("getLong", new Class[]{Object.class, r8});     // Catch: Throwable -> L17
        if (zzB() == null) goto L11;
        r13 = true;
    L17:
        th = move-exception;
        zzh(th);
        goto L11
    }

    private zzmv() {
    }

    private static int zzA(Class r1) {
        if (zzh == true) goto L5;
        return -1;
    L5:
        return zzf.zzi(r1);
    }

    private static Field zzB() {
        int r0 = zzin.zza;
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
        long r0 = (-4) & r6;
        zzmu r2 = zzf;
        int r3 = r2.zzj(r5, r0);
        int r7 = ((~((int) r6)) & 3) << 3;
        int r4 = r3 & (~(255 << r7));
        r2.zzn(r5, r0, ((255 & r8) << r7) | r4);
    }

    private static void zzE(Object r5, long r6, byte r8) {
        long r0 = (-4) & r6;
        zzmu r2 = zzf;
        int r7 = (((int) r6) & 3) << 3;
        int r3 = r2.zzj(r5, r0) & (~(255 << r7));
        r2.zzn(r5, r0, ((255 & r8) << r7) | r3);
    }

    static double zza(Object r1, long r2) {
        return zzf.zza(r1, r2);
    }

    static float zzb(Object r1, long r2) {
        return zzf.zzb(r1, r2);
    }

    static int zzc(Object r1, long r2) {
        return zzf.zzj(r1, r2);
    }

    static long zzd(Object r1, long r2) {
        return zzf.zzk(r1, r2);
    }

    static Object zze(Class r1) {
        return zzc.allocateInstance(r1);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static Object zzf(Object r1, long r2) {
        return zzf.zzm(r1, r2);
    }

    static Unsafe zzg() {
        return (Unsafe) AccessController.doPrivileged(new zzmr());
    L4:
        return null;
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable r4) {
        Logger.getLogger(zzmv.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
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
        zzf.zzn(r1, r2, r4);
    }

    static void zzr(Object r6, long r7, long r9) {
        zzf.zzo(r6, r7, r9);
    }

    static void zzs(Object r1, long r2, Object r4) {
        zzf.zzp(r1, r2, r4);
    }

    static /* bridge */ /* synthetic */ boolean zzt(Object r3, long r4) {
        if (((byte) ((zzf.zzj(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zzu(Object r3, long r4) {
        if (((byte) ((zzf.zzj(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzv(Class r10) {
        int r1 = zzin.zza;
        Class r2 = zzd;     // Catch: Throwable -> L5
        Class r5 = Boolean.TYPE;     // Catch: Throwable -> L5
        r2.getMethod("peekLong", new Class[]{r10, r5});     // Catch: Throwable -> L5
        r2.getMethod("pokeLong", new Class[]{r10, Long.TYPE, r5});     // Catch: Throwable -> L5
        Class r8 = Integer.TYPE;     // Catch: Throwable -> L5
        r2.getMethod("pokeInt", new Class[]{r10, r8, r5});     // Catch: Throwable -> L5
        r2.getMethod("peekInt", new Class[]{r10, r5});     // Catch: Throwable -> L5
        r2.getMethod("pokeByte", new Class[]{r10, Byte.TYPE});     // Catch: Throwable -> L5
        r2.getMethod("peekByte", new Class[]{r10});     // Catch: Throwable -> L5
        r2.getMethod("pokeByteArray", new Class[]{r10, byte[].class, r8, r8});     // Catch: Throwable -> L5
        r2.getMethod("peekByteArray", new Class[]{r10, byte[].class, r8, r8});     // Catch: Throwable -> L5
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
        return zzf.zzh(r1);
    }
}
