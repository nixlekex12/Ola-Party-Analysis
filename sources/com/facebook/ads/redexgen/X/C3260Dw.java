package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3260Dw {
    public static byte[] A02;
    public final C3338Hc A00;
    public final File A01;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 44);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A02 = new byte[]{-101, -76, -71, -69, -74, -74, -75, -72, -70, -85, -86, 102, -89, -87, -70, -81, -75, -76, 102, -84, -81, -78, -85, 102, -68, -85, -72, -71, -81, -75, -76, -128, 102};
    }

    public C3260Dw(File r2) {
        this.A01 = r2;
        this.A00 = new C3338Hc(r2);
    }

    public final void A02(DownloadAction... r5) throws IOException {
        DataOutputStream r3 = null;
        r3 = new DataOutputStream(this.A00.A03());     // Catch: Throwable -> L9
        int r2 = 0;
        r3.writeInt(0);     // Catch: Throwable -> L9
        r3.writeInt(r5.length);     // Catch: Throwable -> L9
        int r1 = r5.length;     // Catch: Throwable -> L9
    L4:
        if (r2 >= r1) goto L6;
        DownloadAction.A03(r5[r2], r3);     // Catch: Throwable -> L9
        r2 = r2 + 1;     // Catch: Throwable -> L9
        goto L4
    L6:
        this.A00.A06(r3);     // Catch: Throwable -> L9
        IF.A0X(null);
        return;
    L9:
        th = move-exception;
        IF.A0X(r3);
        throw th;
    }

    public final DownloadAction[] A03(DownloadAction.Deserializer... r8) throws IOException {
        if (this.A01.exists() == true) goto L19;
        return new DownloadAction[0];
    L19:
        InputStream r4 = this.A00.A04();     // Catch: Throwable -> L16
        DataInputStream r6 = new DataInputStream(r4);     // Catch: Throwable -> L16
        int r5 = r6.readInt();     // Catch: Throwable -> L16
        if (r5 > 0) goto L15;
        int actionCount = r6.readInt();     // Catch: Throwable -> L16
        DownloadAction[] r2 = new DownloadAction[actionCount];     // Catch: Throwable -> L16
        int r1 = 0;
    L10:
        if (r1 >= actionCount) goto L12;
        r2[r1] = DownloadAction.A00(r8, r6);     // Catch: Throwable -> L16
        r1 = r1 + 1;     // Catch: Throwable -> L16
        goto L10
    L12:
        IF.A0X(r4);
        return r2;
    L15:
        throw new IOException(A00(0, 33, 26) + r5);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        IF.A0X(null);
        throw th;
    }
}
