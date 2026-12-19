package com.facebook.ads.redexgen.X;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PH extends InputStream {
    public static byte[] A04;
    public static String[] A05;
    public MessageDigest A00;
    public final C3779Ym A01;
    public final PG A02;
    public final FileInputStream A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A05[7].charAt(24) == 'i') goto L13;
        A05[7] = "wkBtkBfOXubsKwfKzYpxBJzZI93GSJMw";
        if (r7 >= r8) goto L11;
        byte r9 = r3[r7];
        String[] r2 = A05;
        if (r2[0].charAt(11) == r2[3].charAt(11)) goto L13;
        String[] r10 = A05;
        r10[1] = "6MRboz4pfSS0DylRcsmX7nz";
        r10[6] = "Z3yJOYkAPU5AGas9ZlGFYfEzislvm9u";
        r3[r7] = (byte) ((r9 - r6) - 45);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L13:
        throw new RuntimeException();
    }

    public static void A01() {
        A04 = new byte[]{-104, -113, -128, 11, 26, 19};
    }

    static {
        A05 = new String[]{"5FxkjmViipfuOEmeGZRh1rWuAhi58BIY", "P0uDFh8HOwAWvDVGkGeATzc", "FQ2HPVuJ9Fju5P7EfteSFhbDkCSiUGCr", "lMnDCDrcSzZtU6RMhKfYe1rO633Hkzz8", "BZaCeAJ4mpNw1z6aTzzGkvXJAvKgKDg7", "gl5vlYV0aCgrCc0s0sEnhviYHRKbo8Yg", "Tgc0UJMQxUN8PgOF6KJ9ZKrej2a3tpw", "OSPCme8ftb56UzOVrw2bgiBSvmZFYlRk"};
        A01();
    }

    public PH(C3779Ym r4, FileInputStream r5, PG r6) {
        this.A03 = r5;
        this.A02 = r6;
        this.A01 = r4;
        this.A00 = MessageDigest.getInstance(A00(0, 3, 30));     // Catch: NoSuchAlgorithmException -> L4
        return;
    L4:
        this.A00 = null;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.A03.available();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        byte[] b = new byte[1];
        return read(b);
    }

    @Override // java.io.InputStream
    public final int read(byte[] r8, int r9, int r10) throws IOException {
        int r6 = this.A03.read(r8, r9, r10);
        MessageDigest r4 = this.A00;
        if (r4 != null) goto L5;
    L16:
        return r6;
    L5:
        if (A05[7].charAt(24) == 'i') goto L13;
        A05[2] = "wFnf9K6AarqF2rYbRIkm3wGElU25UaCd";
        if (r6 <= 0) goto L10;
        r4.update(r8, r9, r6);     // Catch: Exception -> L14
    L17:
        goto L16
    L10:
        if (r6 != (-1)) goto L16;
        String hash = LG.A05(r4.digest());     // Catch: Exception -> L14
        this.A02.A8d(hash);     // Catch: Exception -> L14
        this.A00 = null;     // Catch: Exception -> L14
    L14:
        e = move-exception;
        this.A00 = null;
        AnonymousClass89 r5 = this.A01.A07();
        int r7 = C8A.A13;
        C8B r3 = new C8B(e);
        r5.AA2(A00(3, 3, 122), r7, r3);
        goto L16
    L13:
        throw new RuntimeException();
    }

    @Override // java.io.InputStream
    public final long skip(long r8) throws IOException {
        int actuallyRead = (int) r8;
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];
        long r2 = 0;
    L3:
        if (actuallyRead <= 0) goto L6;
        int bytesToRead = read(r4, 0, Math.min(actuallyRead, Segment.SHARE_MINIMUM));
        if (bytesToRead <= 0) goto L6;
        actuallyRead = actuallyRead - bytesToRead;
        r2 = r2 + ((long) bytesToRead);
    L6:
        return r2;
    }
}
