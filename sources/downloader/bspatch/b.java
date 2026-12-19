package downloader.bspatch;

import com.inmobi.ads.controllers.PublisherCallbacks;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public static long a(InputStream r6, byte[] r7, long r8, long r10) throws IOException {
        long r0 = 0;
    L4:
        if (r0 >= r10) goto L10;
        int r2 = r6.read(r7, (int) (r8 + r0), (int) (r10 - r0));
        if (r2 == (-1)) goto L9;
        r0 = r0 + ((long) r2);
        goto L4
    L9:
        throw new IOException("Bzip2 EOF");
    L10:
        return r10;
    }

    public static long b(byte[] r6, int r7) {
        int r8 = r7 + 7;
        byte r0 = r6[r8];
        long r1 = r0 & 127;
        if ((r0 & 128) == 0) goto L5;
        boolean r2 = true;
    L6:
        int r3 = 6;
    L7:
        if (r3 < 0) goto L9;
        r8 = r8 - 1;
        r1 = (r1 * 256) + ((long) e(r6[r8]));
        r3 = r3 - 1;
        goto L7
    L9:
        if (r2 == true) goto L11;
        return r1;
    L11:
        return -r1;
    L5:
        r2 = false;
        goto L6
    }

    public static InputStream c(byte[] r3, long r4, long r6) throws IOException {
        if (r6 != (-1)) goto L6;
        r6 = ((long) r3.length) - r4;
    L6:
        return new downloader.bspatch.bzip2.a(new ByteArrayInputStream(r3, (int) r4, (int) r6));
    }

    public static final boolean d(InputStream r4, byte[] r5, int r6, int r7) throws IOException {
        int r1 = 0;
    L3:
        if (r1 >= r7) goto L8;
        int r2 = r4.read(r5, r6 + r1, r7 - r1);
        if (r2 < 0) goto L6;
        r1 = r1 + r2;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public static short e(byte r0) {
        if (r0 < 0) goto L6;
        return r0;
    L6:
        return (short) (r0 + PublisherCallbacks.NORMAL_FLOW);
    }
}
