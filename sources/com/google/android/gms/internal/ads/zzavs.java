package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
final class zzavs {
    static boolean zza;
    static final CountDownLatch zzb = null;
    public static final /* synthetic */ int zzc = 0;
    private static MessageDigest zzd;
    private static final Object zze = null;
    private static final Object zzf = null;

    static {
        zze = new Object();
        zzf = new Object();
        zzb = new CountDownLatch(1);
    }

    static zzaus zza(zzauj r3) {
        zzatp r0 = zzaus.zza();
        r0.zzJ(r3.zza());
        return (zzaus) r0.zzbn();
    }

    static String zzb(byte[] r8, String r9) throws GeneralSecurityException, UnsupportedEncodingException {
        Vector r0 = zzc(r8, 255);
        if (r0 != null) goto L5;
    L11:
        byte[] r10 = zzg(zza(zzauj.zzu).zzaV(), r9, true);
    L13:
        return zzavo.zza(r10, true);
    L5:
        if (r0.isEmpty() == true) goto L11;
        zzavk r2 = zzavl.zza();
        int r3 = r0.size();
        int r5 = 0;
    L8:
        if (r5 >= r3) goto L10;
        r2.zza(zzhac.zzv(zzg((byte[]) r0.get(r5), r9, false), 0, 256));
        r5 = r5 + 1;
        goto L8
    L10:
        byte[] r11 = zzf(r8);
        zzhac r12 = zzhac.zzb;
        r2.zzc(zzhac.zzv(r11, 0, r11.length));
        r10 = ((zzavl) r2.zzbn()).zzaV();
        goto L13
    }

    static Vector zzc(byte[] r7, int r8) {
        int r9 = r7.length;
        if (r9 > 0) goto L5;
        return null;
    L5:
        int r10 = r9 + 254;
        Vector r1 = new Vector();
        int r2 = 0;
    L7:
        if (r2 >= (r10 / 255)) goto L15;
        int r4 = r2 * 255;
        int r5 = r7.length;     // Catch: IndexOutOfBoundsException -> L14
        if ((r5 - r4) <= 255) goto L12;
        r5 = r4 + 255;     // Catch: IndexOutOfBoundsException -> L14
    L12:
        r1.add(Arrays.copyOfRange(r7, r4, r5));     // Catch: IndexOutOfBoundsException -> L14
        r2 = r2 + 1;
    L14:
        return null;
    L15:
        return r1;
    }

    static /* bridge */ /* synthetic */ void zzd(MessageDigest r0) {
        zzd = r0;
    }

    static void zze() {
        Object r0 = zzf;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (zza == true) goto L7;
        zza = true;     // Catch: Throwable -> L9
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new zzavr(null), "\u200bcom.google.android.gms.internal.ads.zzavs", "com.google.android.gms.internal.ads.zzavs#zze"), "\u200bcom.google.android.gms.internal.ads.zzavs").start();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public static byte[] zzf(byte[] r6) throws NoSuchAlgorithmException {
        Object r0 = zze;
        monitor-enter(r0);
        zze();     // Catch: Throwable -> L20
        MessageDigest r1 = null;
        if (zzb.await(2, TimeUnit.SECONDS) == false) goto L14;
        MessageDigest r2 = zzd;     // Catch: Throwable -> L20
        if (r2 == null) goto L14;
        r1 = r2;
    L14:
        if (r1 == null) goto L19;
        r1.reset();     // Catch: Throwable -> L20
        r1.update(r6);     // Catch: Throwable -> L20
        byte[] r7 = zzd.digest();     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r7;
    L19:
        throw new NoSuchAlgorithmException("Cannot compute hash");     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    private static byte[] zzg(byte[] r4, String r5, boolean r6) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        int r0 = r4.length;
        if (true == r6) goto L5;
        int r1 = 255;
    L6:
        if (r0 <= r1) goto L8;
        r4 = zza(zzauj.zzu).zzaV();
    L8:
        int r2 = r1 + 1;
        int r3 = r4.length;
        byte r7 = (byte) r3;
        if (r3 >= r1) goto L11;
        byte[] r8 = new byte[r1 - r3];
        new SecureRandom().nextBytes(r8);
        ByteBuffer r9 = ByteBuffer.allocate(r2).put(r7).put(r4).put(r8);
    L12:
        byte[] r10 = r9.array();
        if (r6 == false) goto L15;
        byte[] r11 = zzf(r10);
        r10 = ByteBuffer.allocate(256).put(r11).put(r10).array();
    L15:
        byte[] r12 = new byte[256];
        zzavt[] r13 = new zzaws().zzcG;
        int r14 = r13.length;
        int r15 = 0;
    L17:
        if (r15 >= 12) goto L19;
        r13[r15].zza(r10, r12);
        r15 = r15 + 1;
        goto L17
    L19:
        if (r5 != null) goto L21;
    L26:
        return r12;
    L21:
        if (r5.length() <= 0) goto L26;
        if (r5.length() <= 32) goto L25;
        r5 = r5.substring(0, 32);
    L25:
        new zzavm(r5.getBytes("UTF-8")).zza(r12);
        goto L26
    L11:
        r9 = ByteBuffer.allocate(r2).put(r7).put(r4);
        goto L12
    L5:
        r1 = 239;
        goto L6
    }
}
