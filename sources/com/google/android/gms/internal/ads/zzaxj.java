package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxj {
    private static Cipher zza;
    private static final Object zzb = null;
    private static final Object zzc = null;

    static {
        zzb = new Object();
        zzc = new Object();
    }

    public zzaxj(SecureRandom r1) {
    }

    private static final Cipher zzc() throws NoSuchAlgorithmException, NoSuchPaddingException {
        Object r0 = zzc;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zza = Cipher.getInstance("AES/CBC/PKCS5Padding");     // Catch: Throwable -> L10
    L7:
        Cipher r1 = zza;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    public final String zza(byte[] r5, byte[] r6) throws zzaxi {
        int r0 = r5.length;
        SecretKeySpec r1 = new SecretKeySpec(r5, "AES");     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        Object r7 = zzb;     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        monitor-enter(r7);     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        zzc().init(1, r1, null);     // Catch: Throwable -> L9
        byte[] r8 = zzc().doFinal(r6);     // Catch: Throwable -> L9
        byte[] r2 = zzc().getIV();     // Catch: Throwable -> L9
        monitor-exit(r7);     // Catch: Throwable -> L9
        int r9 = r8.length + r2.length;     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        ByteBuffer r3 = ByteBuffer.allocate(r9);     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        r3.put(r2).put(r8);     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        r3.flip();     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        byte[] r10 = new byte[r9];     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        r3.get(r10);     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
        return zzavo.zza(r10, false);
    L9:
        th = move-exception;
        throw th;     // Catch: BadPaddingException -> L12 NoSuchPaddingException -> L15 IllegalBlockSizeException -> L18 InvalidKeyException -> L21 NoSuchAlgorithmException -> L24
    L21:
        e = move-exception;
        throw new zzaxi(this, e);
    L24:
        e = move-exception;
        throw new zzaxi(this, e);
    L12:
        e = move-exception;
        throw new zzaxi(this, e);
    L18:
        e = move-exception;
        throw new zzaxi(this, e);
    L15:
        e = move-exception;
        throw new zzaxi(this, e);
    }

    public final byte[] zzb(byte[] r6, String r7) throws zzaxi {
        int r0 = r6.length;
        byte[] r8 = zzavo.zzb(r7, false);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        int r1 = r8.length;     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        if (r1 <= 16) goto L14;
        ByteBuffer r2 = ByteBuffer.allocate(r1);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        r2.put(r8);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        r2.flip();     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        byte[] r9 = new byte[16];     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        byte[] r3 = new byte[r1 - 16];     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        r2.get(r9);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        r2.get(r3);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        SecretKeySpec r4 = new SecretKeySpec(r6, "AES");     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        Object r10 = zzb;     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        monitor-enter(r10);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
        zzc().init(2, r4, new IvParameterSpec(r9));     // Catch: Throwable -> L10
        byte[] r11 = zzc().doFinal(r3);     // Catch: Throwable -> L10
        monitor-exit(r10);     // Catch: Throwable -> L10
        return r11;
    L10:
        th = move-exception;
        throw th;     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
    L14:
        throw new zzaxi(this);     // Catch: IllegalArgumentException -> L15 InvalidAlgorithmParameterException -> L18 BadPaddingException -> L21 NoSuchPaddingException -> L24 IllegalBlockSizeException -> L27 InvalidKeyException -> L30 NoSuchAlgorithmException -> L33
    L15:
        e = move-exception;
        throw new zzaxi(this, e);
    L18:
        e = move-exception;
        throw new zzaxi(this, e);
    L30:
        e = move-exception;
        throw new zzaxi(this, e);
    L33:
        e = move-exception;
        throw new zzaxi(this, e);
    L21:
        e = move-exception;
        throw new zzaxi(this, e);
    L27:
        e = move-exception;
        throw new zzaxi(this, e);
    L24:
        e = move-exception;
        throw new zzaxi(this, e);
    }
}
