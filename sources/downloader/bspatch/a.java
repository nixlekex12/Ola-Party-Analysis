package downloader.bspatch;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public static int a(File r5, File r6, File r7, int r8) throws IOException {
        if (r5 != null) goto L4;
        return 3;
    L4:
        if (r5.length() <= 0) goto L34;
        if (r6 != null) goto L9;
        return 4;
    L9:
        if (r7 != null) goto L11;
        return 2;
    L11:
        if (r7.length() <= 0) goto L33;
        BufferedInputStream r0 = new BufferedInputStream(new FileInputStream(r5));
        int r2 = (int) r7.length();
        byte[] r1 = new byte[r2];
        FileInputStream r3 = new FileInputStream(r7);
        b.d(r3, r1, 0, r2);     // Catch: Throwable -> L22
        r3.close();
        byte[] r9 = b(r0, (int) r5.length(), r1, r8);
        FileOutputStream r10 = new FileOutputStream(r6);
        r10.write(r9);     // Catch: Throwable -> L19
        r10.close();
        return 1;
    L19:
        th = move-exception;
        r10.close();
        throw th;
    L22:
        th = move-exception;
        r3.close();
        throw th;
    L33:
        return 2;
    L34:
        return 3;
    }

    public static byte[] b(InputStream r2, int r3, byte[] r4, int r5) throws IOException {
        byte[] r0 = new byte[r3];
        b.d(r2, r0, 0, r3);
        r2.close();
        return c(r0, r3, r4, r4.length, r5);
    }

    public static byte[] c(byte[] r21, int r22, byte[] r23, int r24, int r25) throws IOException {
        if (r23.length < 32) goto L68;
        int r1 = 0;
        if (r23[0] != 66) goto L66;
        char r2 = 1;
        if (r23[1] != 83) goto L66;
        if (r23[2] != 68) goto L66;
        if (r23[3] != 73) goto L66;
        if (r23[4] != 70) goto L66;
        if (r23[5] != 70) goto L66;
        if (r23[6] != 52) goto L66;
        if (r23[7] != 48) goto L66;
        long r6 = b.b(r23, 8);
        long r8 = b.b(r23, 16);
        long r10 = b.b(r23, 24);
        if (r6 < 0) goto L64;
        if (r8 < 0) goto L64;
        if (r10 < 0) goto L64;
        InputStream r20 = b.c(r23, 32, r6);
        long r7 = r6 + 32;
        InputStream r12 = b.c(r23, r7, r8);
        InputStream r0 = b.c(r23, r7 + r8, -1);
        byte[] r9 = new byte[(int) r10];
        int[] r4 = new int[3];
        byte[] r5 = new byte[8];
        int r11 = 0;
        int r13 = 0;
    L28:
        if (r11 >= r10) goto L61;
        int r14 = 0;
    L30:
        if (r14 > 2) goto L36;
        if (b.a(r20, r5, 0, 8) < 8) goto L35;
        r4[r14] = (int) b.b(r5, r1);
        r14 = r14 + 1;
        goto L30
    L35:
        throw new IOException("Failed to read control data");
    L36:
        int r15 = r4[r1];
        if ((r11 + r15) > r10) goto L60;
        if (b.d(r12, r9, r11, r15) == false) goto L58;
        int r16 = 0;
    L41:
        int r17 = r4[r1];
        if (r16 >= r17) goto L48;
        int r18 = r13 + r16;
        if (r18 < 0) goto L47;
        if (r18 >= r22) goto L47;
        int r19 = r11 + r16;
        r9[r19] = (byte) (r9[r19] + r21[r18]);
    L47:
        r16 = r16 + 1;
        goto L41
    L48:
        int r26 = r11 + r17;
        int r27 = r13 + r17;
        int r28 = r4[r2];
        if ((r26 + r28) > r10) goto L56;
        if (b.d(r0, r9, r26, r28) == false) goto L54;
        r11 = r26 + r4[1];
        r13 = r27 + r4[2];
        r1 = 0;
        r2 = 1;
        goto L28
    L54:
        throw new IOException("Corrupt by wrong patch file.");
    L56:
        throw new IOException("Corrupt by wrong patch file.");
    L58:
        throw new IOException("Corrupt by wrong patch file.");
    L60:
        throw new IOException("Corrupt by wrong patch file.");
    L61:
        r20.close();
        r12.close();
        r0.close();
        return r9;
    L64:
        throw new IOException("Invalid header lengths");
    L66:
        throw new IOException("Invalid header signature");
    L68:
        throw new IOException("Header.len < 32");
    }
}
