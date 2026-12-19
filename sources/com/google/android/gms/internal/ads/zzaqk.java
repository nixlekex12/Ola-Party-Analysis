package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqk {
    public static X509Certificate[][] zza(String r17) throws zzaqh, SecurityException, IOException {
        RandomAccessFile r1 = new RandomAccessFile(r17, "r");
        Pair r0 = zzaql.zzc(r1);     // Catch: Throwable -> L89
        if (r0 == null) goto L88;
        ByteBuffer r11 = (ByteBuffer) r0.first;     // Catch: Throwable -> L89
        long r9 = ((Long) r0.second).longValue();     // Catch: Throwable -> L89
        long r2 = (-20) + r9;     // Catch: Throwable -> L89
        if (r2 < 0) goto L10;
        r1.seek(r2);     // Catch: Throwable -> L89
        if (r1.readInt() != 1347094023) goto L10;
        throw new zzaqh("ZIP64 APK not supported");     // Catch: Throwable -> L89
    L10:
        long r7 = zzaql.zza(r11);     // Catch: Throwable -> L89
        if (r7 >= r9) goto L84;
        if ((zzaql.zzb(r11) + r7) != r9) goto L82;
        if (r7 < 32) goto L80;
        ByteBuffer r3 = ByteBuffer.allocate(24);     // Catch: Throwable -> L89
        ByteOrder r4 = ByteOrder.LITTLE_ENDIAN;     // Catch: Throwable -> L89
        r3.order(r4);     // Catch: Throwable -> L89
        r1.seek(r7 - ((long) r3.capacity()));     // Catch: Throwable -> L89
        r1.readFully(r3.array(), r3.arrayOffset(), r3.capacity());     // Catch: Throwable -> L89
        if (r3.getLong(8) != 2334950737559900225L) goto L78;
        if (r3.getLong(16) != 3617552046287187010L) goto L78;
        int r6 = 0;
        long r12 = r3.getLong(0);     // Catch: Throwable -> L89
        if (r12 < r3.capacity()) goto L76;
        if (r12 > 2147483639) goto L76;
        int r5 = (int) (8 + r12);     // Catch: Throwable -> L89
        long r14 = r7 - ((long) r5);     // Catch: Throwable -> L89
        if (r14 < 0) goto L74;
        ByteBuffer r8 = ByteBuffer.allocate(r5);     // Catch: Throwable -> L89
        r8.order(r4);     // Catch: Throwable -> L89
        r1.seek(r14);     // Catch: Throwable -> L89
        r1.readFully(r8.array(), r8.arrayOffset(), r8.capacity());     // Catch: Throwable -> L89
        long r10 = r8.getLong(0);     // Catch: Throwable -> L89
        if (r10 != r12) goto L72;
        Pair r13 = Pair.create(r8, Long.valueOf(r14));     // Catch: Throwable -> L89
        ByteBuffer r15 = (ByteBuffer) r13.first;     // Catch: Throwable -> L89
        long r16 = ((Long) r13.second).longValue();     // Catch: Throwable -> L89
        if (r15.order() != r4) goto L70;
        int r18 = r15.capacity() - 24;     // Catch: Throwable -> L89
        if (r18 < 8) goto L68;
        int r19 = r15.capacity();     // Catch: Throwable -> L89
        if (r18 > r15.capacity()) goto L66;
        int r20 = r15.limit();     // Catch: Throwable -> L89
        int r21 = r15.position();     // Catch: Throwable -> L89
        r15.position(0);     // Catch: Throwable -> L62
        r15.limit(r18);     // Catch: Throwable -> L62
        r15.position(8);     // Catch: Throwable -> L62
        ByteBuffer r22 = r15.slice();     // Catch: Throwable -> L62
        r22.order(r15.order());     // Catch: Throwable -> L62
        r15.position(0);     // Catch: Throwable -> L89
        r15.limit(r20);     // Catch: Throwable -> L89
        r15.position(r21);     // Catch: Throwable -> L89
    L38:
        if (r22.hasRemaining() == false) goto L61;
        r6 = r6 + 1;     // Catch: Throwable -> L89
        if (r22.remaining() < 8) goto L59;
        long r23 = r22.getLong();     // Catch: Throwable -> L89
        if (r23 < 4) goto L57;
        if (r23 > 2147483647L) goto L57;
        int r24 = (int) r23;     // Catch: Throwable -> L89
        int r25 = r22.position() + r24;     // Catch: Throwable -> L89
        if (r24 > r22.remaining()) goto L55;
        if (r22.getInt() == 1896449818) goto L50;
        r22.position(r25);     // Catch: Throwable -> L89
        goto L38
    L50:
        X509Certificate[][] r26 = zzl(r1.getChannel(), new zzaqg(zze(r22, r24 - 4), r16, r7, r9, r11, null));     // Catch: Throwable -> L89
        r1.close();     // Catch: Throwable -> L89
        r1.close();     // Catch: IOException -> L92
    L52:
        return r26;
    L55:
        throw new zzaqh("APK Signing Block entry #" + r6 + " size out of range: " + r24 + ", available: " + r22.remaining());     // Catch: Throwable -> L89
    L57:
        throw new zzaqh("APK Signing Block entry #" + r6 + " size out of range: " + r23);     // Catch: Throwable -> L89
    L59:
        throw new zzaqh("Insufficient data to read size of APK Signing Block entry #" + r6);     // Catch: Throwable -> L89
    L61:
        throw new zzaqh("No APK Signature Scheme v2 block in APK Signing Block");     // Catch: Throwable -> L89
    L62:
        th = move-exception;
        r15.position(0);     // Catch: Throwable -> L89
        r15.limit(r20);     // Catch: Throwable -> L89
        r15.position(r21);     // Catch: Throwable -> L89
        throw th;     // Catch: Throwable -> L89
    L66:
        throw new IllegalArgumentException("end > capacity: " + r18 + " > " + r19);     // Catch: Throwable -> L89
    L68:
        throw new IllegalArgumentException("end < start: " + r18 + " < 8");     // Catch: Throwable -> L89
    L70:
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");     // Catch: Throwable -> L89
    L72:
        throw new zzaqh("APK Signing Block sizes in header and footer do not match: " + r10 + " vs " + r12);     // Catch: Throwable -> L89
    L74:
        throw new zzaqh("APK Signing Block offset out of range: " + r14);     // Catch: Throwable -> L89
    L76:
        throw new zzaqh("APK Signing Block size out of range: " + r12);     // Catch: Throwable -> L89
    L78:
        throw new zzaqh("No APK Signing Block before ZIP Central Directory");     // Catch: Throwable -> L89
    L80:
        throw new zzaqh("APK too small for APK Signing Block. ZIP Central Directory offset: " + r7);     // Catch: Throwable -> L89
    L82:
        throw new zzaqh("ZIP Central Directory is not immediately followed by End of Central Directory");     // Catch: Throwable -> L89
    L84:
        throw new zzaqh("ZIP Central Directory offset out of range: " + r7 + ". ZIP End of Central Directory offset: " + r9);     // Catch: Throwable -> L89
    L88:
        throw new zzaqh("Not an APK file: ZIP End of Central Directory record not found in file with " + r1.length() + " bytes");     // Catch: Throwable -> L89
    L89:
        th = move-exception;
        r1.close();     // Catch: IOException -> L93
    L91:
        throw th;
    }

    private static int zzb(int r3) {
        if (r3 != 1) goto L5;
        return 32;
    L5:
        if (r3 != 2) goto L9;
        return 64;
    L9:
        throw new IllegalArgumentException("Unknown content digest algorthm: " + r3);
    }

    private static int zzc(int r2) {
        if (r2 != 513) goto L5;
        return 1;
    L5:
        if (r2 != 514) goto L7;
        return 2;
    L7:
        if (r2 == 769) goto L16;
        switch(r2) {
            case 257: goto L17;
            case 258: goto L15;
            case 259: goto L17;
            case 260: goto L15;
            default: goto L10;
        };
    L15:
        return 2;
    L17:
        return 1;
    L10:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(r2))));
    L16:
        return 1;
    }

    private static String zzd(int r3) {
        if (r3 != 1) goto L5;
        return "SHA-256";
    L5:
        if (r3 != 2) goto L9;
        return "SHA-512";
    L9:
        throw new IllegalArgumentException("Unknown content digest algorthm: " + r3);
    }

    private static ByteBuffer zze(ByteBuffer r3, int r4) throws BufferUnderflowException {
        int r0 = r3.limit();
        int r1 = r3.position();
        int r5 = r4 + r1;
        if (r5 < r1) goto L13;
        if (r5 > r0) goto L13;
        r3.limit(r5);
        ByteBuffer r2 = r3.slice();     // Catch: Throwable -> L9
        r2.order(r3.order());     // Catch: Throwable -> L9
        r3.position(r5);     // Catch: Throwable -> L9
        r3.limit(r0);
        return r2;
    L9:
        th = move-exception;
        r3.limit(r0);
        throw th;
    L13:
        throw new BufferUnderflowException();
    }

    private static ByteBuffer zzf(ByteBuffer r4) throws IOException {
        if (r4.remaining() < 4) goto L15;
        int r0 = r4.getInt();
        if (r0 < 0) goto L13;
        if (r0 > r4.remaining()) goto L11;
        return zze(r4, r0);
    L11:
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + r0 + ", remaining: " + r4.remaining());
    L13:
        throw new IllegalArgumentException("Negative length");
    L15:
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + r4.remaining());
    }

    private static void zzg(int r1, byte[] r2, int r3) {
        r2[1] = (byte) (r1 & 255);
        r2[2] = (byte) ((r1 >>> 8) & 255);
        r2[3] = (byte) ((r1 >>> 16) & 255);
        r2[4] = (byte) (r1 >> 24);
    }

    private static void zzh(Map r11, FileChannel r12, long r13, long r15, long r17, ByteBuffer r19) throws SecurityException {
        if (r11.isEmpty() == true) goto L21;
        zzaqe r0 = new zzaqe(r12, 0, r13);
        zzaqe r1 = new zzaqe(r12, r15, r17 - r15);
        ByteBuffer r2 = r19.duplicate();
        r2.order(ByteOrder.LITTLE_ENDIAN);
        zzaql.zzd(r2, r13);
        zzaqc r3 = new zzaqc(r2);
        int r4 = r11.size();
        int[] r5 = new int[r4];
        Iterator r6 = r11.keySet().iterator();
        int r7 = 0;
        int r8 = 0;
    L6:
        if (r6.hasNext() == false) goto L22;
        r5[r8] = ((Integer) r6.next()).intValue();
        r8 = r8 + 1;
        goto L6
    L22:
        byte[][] r9 = zzk(r5, new zzaqd[]{r0, r1, r3});     // Catch: DigestException -> L17
    L10:
        if (r7 >= r4) goto L16;
        int r10 = r5[r7];
        if (MessageDigest.isEqual((byte[]) r11.get(Integer.valueOf(r10)), r9[r7]) == false) goto L15;
        r7 = r7 + 1;
        goto L10
    L15:
        throw new SecurityException(zzd(r10).concat(" digest of contents did not verify"));
    L16:
        return;
    L17:
        e = move-exception;
        throw new SecurityException("Failed to compute digest(s) of contents", e);
    L21:
        throw new SecurityException("No digests provided");
    }

    private static byte[] zzi(ByteBuffer r4) throws IOException {
        int r0 = r4.getInt();
        if (r0 < 0) goto L11;
        if (r0 > r4.remaining()) goto L9;
        byte[] r1 = new byte[r0];
        r4.get(r1);
        return r1;
    L9:
        throw new IOException("Underflow while reading length-prefixed value. Length: " + r0 + ", available: " + r4.remaining());
    L11:
        throw new IOException("Negative length");
    }

    private static X509Certificate[] zzj(ByteBuffer r22, Map r23, CertificateFactory r24) throws SecurityException, IOException {
        ByteBuffer r0 = zzf(r22);
        ByteBuffer r1 = zzf(r22);
        byte[] r2 = zzi(r22);
        ArrayList r3 = new ArrayList();
        byte[] r6 = null;
        byte[] r9 = null;
        int r7 = -1;
        int r8 = 0;
    L4:
        if (r1.hasRemaining() == false) goto L27;
        r8 = r8 + 1;
        ByteBuffer r10 = zzf(r1);     // Catch: Throwable -> L22 IOException -> L24
        if (r10.remaining() < 8) goto L21;
        int r5 = r10.getInt();     // Catch: Throwable -> L22 IOException -> L24
        r3.add(Integer.valueOf(r5));     // Catch: Throwable -> L22 IOException -> L24
        if (r5 == 513) goto L14;
        if (r5 == 514) goto L14;
        if (r5 == 769) goto L14;
        switch(r5) {
            case 257: goto L14;
            case 258: goto L14;
            case 259: goto L14;
            case 260: goto L14;
            default: goto L4;
        };     // Catch: Throwable -> L22 IOException -> L24
    L14:
        if (r7 == (-1)) goto L19;
        int r11 = zzc(r5);     // Catch: Throwable -> L22 IOException -> L24
        int r12 = zzc(r7);     // Catch: Throwable -> L22 IOException -> L24
        if (r11 == 1) goto L4;
        if (r12 != 1) goto L4;
    L19:
        r9 = zzi(r10);     // Catch: Throwable -> L22 IOException -> L24
        r7 = r5;
        goto L4
    L21:
        throw new SecurityException("Signature record too short");     // Catch: Throwable -> L22 IOException -> L24
    L22:
        e = move-exception;
        throw new SecurityException("Failed to parse signature record #" + r8, e);
    L27:
        if (r7 != (-1)) goto L35;
        if (r8 != 0) goto L33;
        throw new SecurityException("No signatures found");
    L33:
        throw new SecurityException("No supported signatures found");
    L35:
        if (r7 == 513) goto L43;
        if (r7 == 514) goto L43;
        if (r7 == 769) goto L42;
        switch(r7) {
            case 257: goto L41;
            case 258: goto L41;
            case 259: goto L41;
            case 260: goto L41;
            default: goto L40;
        };
    L41:
        String r4 = "RSA";
    L44:
        if (r7 == 513) goto L58;
        if (r7 == 514) goto L57;
        if (r7 == 769) goto L56;
        switch(r7) {
            case 257: goto L54;
            case 258: goto L53;
            case 259: goto L51;
            case 260: goto L50;
            default: goto L49;
        };
    L50:
        String r13 = "SHA512withRSA";
    L52:
        Pair r14 = Pair.create(r13, null);
    L59:
        String r15 = (String) r14.first;
        AlgorithmParameterSpec r16 = (AlgorithmParameterSpec) r14.second;
        PublicKey r17 = KeyFactory.getInstance(r4).generatePublic(new X509EncodedKeySpec(r2));     // Catch: Throwable -> L113 InvalidAlgorithmParameterException -> L115 InvalidKeyException -> L117 InvalidKeySpecException -> L119 NoSuchAlgorithmException -> L121
        Signature r18 = Signature.getInstance(r15);     // Catch: Throwable -> L113 InvalidAlgorithmParameterException -> L115 InvalidKeyException -> L117 InvalidKeySpecException -> L119 NoSuchAlgorithmException -> L121
        r18.initVerify(r17);     // Catch: Throwable -> L113 InvalidAlgorithmParameterException -> L115 InvalidKeyException -> L117 InvalidKeySpecException -> L119 NoSuchAlgorithmException -> L121
        if (r16 == null) goto L63;
        r18.setParameter(r16);     // Catch: Throwable -> L113 InvalidAlgorithmParameterException -> L115 InvalidKeyException -> L117 InvalidKeySpecException -> L119 NoSuchAlgorithmException -> L121
    L63:
        r18.update(r0);     // Catch: Throwable -> L113 InvalidAlgorithmParameterException -> L115 InvalidKeyException -> L117 InvalidKeySpecException -> L119 NoSuchAlgorithmException -> L121
        if (r18.verify(r9) == false) goto L112;
        r0.clear();
        ByteBuffer r19 = zzf(r0);
        ArrayList r20 = new ArrayList();
        int r21 = 0;
    L67:
        if (r19.hasRemaining() == false) goto L82;
        r21 = r21 + 1;
        ByteBuffer r25 = zzf(r19);     // Catch: Throwable -> L76 IOException -> L78
        if (r25.remaining() < 8) goto L75;
        int r26 = r25.getInt();     // Catch: Throwable -> L76 IOException -> L78
        r20.add(Integer.valueOf(r26));     // Catch: Throwable -> L76 IOException -> L78
        if (r26 != r7) goto L67;
        r6 = zzi(r25);     // Catch: Throwable -> L76 IOException -> L78
        goto L67
    L75:
        throw new IOException("Record too short");     // Catch: Throwable -> L76 IOException -> L78
    L76:
        e = move-exception;
        throw new IOException("Failed to parse digest record #" + r21, e);
    L82:
        if (r3.equals(r20) == false) goto L110;
        int r27 = zzc(r7);
        byte[] r28 = (byte[]) r23.put(Integer.valueOf(r27), r6);
        if (r28 != null) goto L86;
    L90:
        ByteBuffer r29 = zzf(r0);
        ArrayList r30 = new ArrayList();
        int r31 = 0;
    L92:
        if (r29.hasRemaining() == false) goto L100;
        r31 = r31 + 1;
        byte[] r32 = zzi(r29);
        r30.add(new zzaqi((X509Certificate) r24.generateCertificate(new ByteArrayInputStream(r32)), r32));
    L96:
        e = move-exception;
        throw new SecurityException("Failed to decode certificate #" + r31, e);
    L100:
        if (r30.isEmpty() == true) goto L108;
        if (Arrays.equals(r2, ((X509Certificate) r30.get(0)).getPublicKey().getEncoded()) == false) goto L106;
        return (X509Certificate[]) r30.toArray(new X509Certificate[r30.size()]);
    L106:
        throw new SecurityException("Public key mismatch between certificate and signature record");
    L108:
        throw new SecurityException("No certificates listed");
    L86:
        if (MessageDigest.isEqual(r28, r6) == true) goto L90;
        throw new SecurityException(zzd(r27).concat(" contents digest does not match the digest specified by a preceding signer"));
    L110:
        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
    L112:
        throw new SecurityException(String.valueOf(r15).concat(" signature did not verify"));
    L113:
        e = move-exception;
        throw new SecurityException("Failed to verify " + r15 + " signature", e);
    L51:
        r13 = "SHA256withRSA";
        goto L52
    L53:
        PSSParameterSpec r33 = new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1);
        String r34 = "SHA512withRSA/PSS";
    L55:
        r14 = Pair.create(r34, r33);
        goto L59
    L54:
        r33 = new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1);
        r34 = "SHA256withRSA/PSS";
        goto L55
    L49:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(r7))));
    L56:
        r13 = "SHA256withDSA";
        goto L52
    L57:
        r13 = "SHA512withECDSA";
        goto L52
    L58:
        r13 = "SHA256withECDSA";
        goto L52
    L40:
        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(r7))));
    L42:
        r4 = "DSA";
    L43:
        r4 = "EC";
        goto L44
    }

    private static byte[][] zzk(int[] r27, zzaqd[] r28) throws DigestException {
        long r1 = 0;
        int r3 = 0;
        long r5 = 0;
        int r4 = 0;
    L3:
        long r7 = 1048576;
        int r9 = 3;
        if (r4 >= 3) goto L7;
        r5 = r5 + ((r28[r4].zza() + 1048575) / 1048576);
        r4 = r4 + 1;
        goto L3
    L7:
        if (r5 >= 2097151) goto L55;
        byte[][] r6 = new byte[r27.length][];
        int r10 = 0;
    L9:
        int r11 = r27.length;
        if (r10 >= r11) goto L12;
        int r12 = (int) r5;
        byte[] r13 = new byte[(zzb(r27[r10]) * r12) + 5];
        r13[0] = 90;
        zzg(r12, r13, 1);
        r6[r10] = r13;
        r10 = r10 + 1;
        goto L9
    L12:
        byte[] r8 = new byte[5];
        r8[0] = -91;
        MessageDigest[] r14 = new MessageDigest[r11];
        int r15 = 0;
    L14:
        if (r15 >= r27.length) goto L21;
        String r16 = zzd(r27[r15]);
        r14[r15] = MessageDigest.getInstance(r16);     // Catch: NoSuchAlgorithmException -> L18
        r15 = r15 + 1;
    L18:
        e = move-exception;
        throw new RuntimeException(r16.concat(" digest not supported"), e);
    L21:
        int r17 = 0;
        int r18 = 0;
    L22:
        if (r17 >= r9) goto L44;
        zzaqd r19 = r28[r17];
        long r110 = r1;
        long r111 = r19.zza();
    L25:
        if (r111 <= r1) goto L43;
        int r2 = (int) Math.min(r111, r7);
        zzg(r2, r8, 1);
        int r20 = 0;
    L27:
        if (r20 >= r11) goto L29;
        r14[r20].update(r8);
        r20 = r20 + 1;
        goto L27
    L29:
        long r21 = r110;
        r19.zzb(r14, r21, r2);     // Catch: IOException -> L40
        byte[] r112 = r8;
        int r22 = 0;
    L33:
        if (r22 >= r27.length) goto L39;
        int r23 = r27[r22];
        zzaqd r24 = r19;
        byte[] r25 = r6[r22];
        int r26 = zzb(r23);
        int r29 = r11;
        MessageDigest r113 = r14[r22];
        MessageDigest[] r210 = r14;
        int r30 = r113.digest(r25, (r18 * r26) + 5, r26);
        if (r30 != r26) goto L38;
        r22 = r22 + 1;
        r19 = r24;
        r11 = r29;
        r14 = r210;
        goto L33
    L38:
        throw new RuntimeException("Unexpected output size of " + r113.getAlgorithm() + " digest: " + r30);
    L39:
        long r31 = r2;
        long r32 = r21 + r31;
        r111 = r111 - r31;
        r18 = r18 + 1;
        r1 = 0;
        r7 = 1048576;
        r8 = r112;
        r110 = r32;
        r14 = r14;
    L40:
        e = move-exception;
        throw new DigestException("Failed to digest chunk #" + r18 + " of section #" + r3, e);
    L43:
        r3 = r3 + 1;
        r17 = r17 + 1;
        r1 = 0;
        r7 = 1048576;
        r9 = 3;
        goto L22
    L44:
        byte[][] r33 = new byte[r27.length][];
        int r34 = 0;
    L46:
        if (r34 >= r27.length) goto L53;
        int r35 = r27[r34];
        byte[] r36 = r6[r34];
        String r37 = zzd(r35);
        r33[r34] = MessageDigest.getInstance(r37).digest(r36);
        r34 = r34 + 1;
    L50:
        e = move-exception;
        throw new RuntimeException(r37.concat(" digest not supported"), e);
    L53:
        return r33;
    L55:
        throw new DigestException("Too many chunks: " + r5);
    }

    private static X509Certificate[][] zzl(FileChannel r10, zzaqg r11) throws SecurityException {
        HashMap r0 = new HashMap();
        ArrayList r9 = new ArrayList();
        CertificateFactory r1 = CertificateFactory.getInstance("X.509");     // Catch: CertificateException -> L30
        ByteBuffer r2 = zzf(zzaqg.zze(r11));     // Catch: IOException -> L27
        int r3 = 0;
    L7:
        if (r2.hasRemaining() == false) goto L18;
        r3 = r3 + 1;
        r9.add(zzj(zzf(r2), r0, r1));     // Catch: Throwable -> L11 BufferUnderflowException -> L13 IOException -> L15
    L11:
        e = move-exception;
        throw new SecurityException("Failed to parse/verify signer #" + r3 + " block", e);
    L18:
        if (r3 <= 0) goto L26;
        if (r0.isEmpty() == true) goto L24;
        zzh(r0, r10, zzaqg.zza(r11), zzaqg.zzb(r11), zzaqg.zzc(r11), zzaqg.zzd(r11));
        return (X509Certificate[][]) r9.toArray(new X509Certificate[r9.size()][]);
    L24:
        throw new SecurityException("No content digests found");
    L26:
        throw new SecurityException("No signers found");
    L27:
        e = move-exception;
        throw new SecurityException("Failed to read list of signers", e);
    L30:
        e = move-exception;
        throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e);
    }
}
