package com.google.android.gms.internal.auth;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzhi {
    static final boolean zza = false;
    private static final Unsafe zzb = null;
    private static final Class zzc = null;
    private static final boolean zzd = false;
    private static final zzhh zze = null;
    private static final boolean zzf = false;
    private static final boolean zzg = false;

    static {
        Unsafe r7 = zzg();
        zzb = r7;
        zzc = zzdr.zza();
        Class<?> r8 = Long.TYPE;
        boolean r9 = zzs(r8);
        zzd = r9;
        boolean r10 = zzs(Integer.TYPE);
        zzhh r11 = null;
        if (r7 == null) goto L9;
        if (r9 == false) goto L7;
        r11 = new zzhg(r7);
        goto L9
    L7:
        if (r10 == false) goto L9;
        r11 = new zzhf(r7);
    L9:
        zze = r11;
        boolean r12 = true;
        if (r11 != null) goto L40;
    L11:
        boolean r13 = false;
    L19:
        zzf = r13;
        zzhh r14 = zze;
        if (r14 != null) goto L38;
    L21:
        boolean r6 = false;
    L27:
        zzg = r6;
        zzw(byte[].class);
        zzw(boolean[].class);
        zzx(boolean[].class);
        zzw(int[].class);
        zzx(int[].class);
        zzw(long[].class);
        zzx(long[].class);
        zzw(float[].class);
        zzx(float[].class);
        zzw(double[].class);
        zzx(double[].class);
        zzw(Object[].class);
        zzx(Object[].class);
        Field r0 = zzy();
        if (r0 == null) goto L33;
        zzhh r1 = zze;
        if (r1 == null) goto L33;
        r1.zzk(r0);
    L33:
        if (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN) goto L36;
        r12 = false;
    L36:
        zza = r12;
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
        if (zzy() == null) goto L11;
        r13 = true;
    L17:
        th = move-exception;
        zzh(th);
        goto L11
    }

    private zzhi() {
    }

    static double zza(Object r1, long r2) {
        return zze.zza(r1, r2);
    }

    static float zzb(Object r1, long r2) {
        return zze.zzb(r1, r2);
    }

    static int zzc(Object r1, long r2) {
        return zze.zzi(r1, r2);
    }

    static long zzd(Object r1, long r2) {
        return zze.zzj(r1, r2);
    }

    static Object zze(Class r1) {
        return zzb.allocateInstance(r1);
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    static Object zzf(Object r1, long r2) {
        return zze.zzl(r1, r2);
    }

    static Unsafe zzg() {
        return (Unsafe) AccessController.doPrivileged(new zzhe());
    L4:
        return null;
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable r4) {
        Logger.getLogger(zzhi.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(r4.toString()));
    }

    static /* synthetic */ void zzi(Object r4, long r5, boolean r7) {
        long r0 = (-4) & r5;
        zzhh r2 = zze;
        int r3 = r2.zzi(r4, r0);
        int r6 = ((~((int) r5)) & 3) << 3;
        int r8 = (~(255 << r6)) & r3;
        r2.zzm(r4, r0, ((r7 ? 1 : 0) << r6) | r8);
    }

    static /* synthetic */ void zzj(Object r4, long r5, boolean r7) {
        long r0 = (-4) & r5;
        zzhh r2 = zze;
        int r3 = r2.zzi(r4, r0);
        int r6 = (((int) r5) & 3) << 3;
        int r8 = (~(255 << r6)) & r3;
        r2.zzm(r4, r0, ((r7 ? 1 : 0) << r6) | r8);
    }

    static void zzk(Object r1, long r2, boolean r4) {
        zze.zzc(r1, r2, r4);
    }

    static void zzl(Object r6, long r7, double r9) {
        zze.zzd(r6, r7, r9);
    }

    static void zzm(Object r1, long r2, float r4) {
        zze.zze(r1, r2, r4);
    }

    static void zzn(Object r1, long r2, int r4) {
        zze.zzm(r1, r2, r4);
    }

    static void zzo(Object r6, long r7, long r9) {
        zze.zzn(r6, r7, r9);
    }

    static void zzp(Object r1, long r2, Object r4) {
        zze.zzo(r1, r2, r4);
    }

    static /* bridge */ /* synthetic */ boolean zzq(Object r3, long r4) {
        if (((byte) ((zze.zzi(r3, (-4) & r4) >>> ((int) (((~r4) & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ boolean zzr(Object r3, long r4) {
        if (((byte) ((zze.zzi(r3, (-4) & r4) >>> ((int) ((r4 & 3) << 3))) & 255)) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzs(Class r10) {
        int r1 = zzdr.zza;
        Class r2 = zzc;     // Catch: Throwable -> L5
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

    static boolean zzt(Object r1, long r2) {
        return zze.zzf(r1, r2);
    }

    static boolean zzu() {
        return zzg;
    }

    static boolean zzv() {
        return zzf;
    }

    private static int zzw(Class r1) {
        if (zzg == true) goto L5;
        return -1;
    L5:
        return zze.zzg(r1);
    }

    private static int zzx(Class r1) {
        if (zzg == true) goto L5;
        return -1;
    L5:
        return zze.zzh(r1);
    }

    private static Field zzy() {
        int r0 = zzdr.zza;
        Field r1 = zzz(Buffer.class, "effectiveDirectAddress");
        if (r1 != null) goto L11;
        Field r2 = zzz(Buffer.class, "address");
        if (r2 != null) goto L7;
    L9:
        return null;
    L7:
        if (r2.getType() != Long.TYPE) goto L9;
        return r2;
    L11:
        return r1;
    }

    private static Field zzz(Class r0, String r1) {
        return r0.getDeclaredField(r1);
    L4:
        return null;
    }
}
