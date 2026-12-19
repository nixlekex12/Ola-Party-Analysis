package androidx.multidex;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: classes.dex */
final class b {

    static class a {
        long a;
        long b;

        a() {
        }
    }

    static long a(RandomAccessFile r9, a r10) throws IOException {
        CRC32 r0 = new CRC32();
        long r1 = r10.b;
        r9.seek(r10.a);
        int r11 = (int) Math.min(16384, r1);
        byte[] r5 = new byte[16384];
    L3:
        int r12 = r9.read(r5, 0, r11);
        if (r12 == (-1)) goto L10;
        r0.update(r5, 0, r12);
        r1 = r1 - ((long) r12);
        if (r1 == 0) goto L10;
        r11 = (int) Math.min(16384, r1);
    L10:
        return r0.getValue();
    }

    static a b(RandomAccessFile r7) throws IOException, ZipException {
        long r0 = r7.length() - 22;
        long r2 = 0;
        if (r0 < 0) goto L19;
        long r4 = r0 - 65536;
        if (r4 < 0) goto L8;
        r2 = r4;
    L8:
        int r5 = Integer.reverseBytes(101010256);
    L9:
        r7.seek(r0);
        if (r7.readInt() == r5) goto L11;
        r0 = r0 - 1;
        if (r0 >= r2) goto L9;
        throw new ZipException("End Of Central Directory signature not found");
    L11:
        r7.skipBytes(2);
        r7.skipBytes(2);
        r7.skipBytes(2);
        r7.skipBytes(2);
        a r1 = new a();
        r1.b = ((long) Integer.reverseBytes(r7.readInt())) & 4294967295L;
        r1.a = ((long) Integer.reverseBytes(r7.readInt())) & 4294967295L;
        return r1;
    L19:
        throw new ZipException("File too short to be a zip file: " + r7.length());
    }

    static long c(File r3) throws IOException {
        RandomAccessFile r0 = new RandomAccessFile(r3, "r");
        long r1 = a(r0, b(r0));     // Catch: Throwable -> L6
        r0.close();
        return r1;
    L6:
        th = move-exception;
        r0.close();
        throw th;
    }
}
