package com.facebook.ads.internal.exoplayer2.thirdparty.offline;

import android.net.Uri;
import com.facebook.ads.redexgen.X.C3261Dz;
import com.facebook.ads.redexgen.X.EK;
import com.facebook.ads.redexgen.X.EL;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class DownloadAction {
    public static byte[] A05;
    public static String[] A06;
    public final int A00;
    public final Uri A01;
    public final String A02;
    public final boolean A03;
    public final byte[] A04;

    public static abstract class Deserializer {
        public final int A00;
        public final String A01;

        public abstract DownloadAction A01(int r1, DataInputStream r2) throws IOException;

        public Deserializer(String r1, int r2) {
            this.A01 = r1;
            this.A00 = r2;
        }
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 93);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A05 = new byte[]{-53, -65, -81, -48, -127, -59, -58, -44, -58, -45, -54, -62, -51, -54, -37, -58, -45, -127, -57, -48, -42, -49, -59, -127, -57, -48, -45, -101};
    }

    public abstract EK A07(EL r1);

    public abstract void A08(DataOutputStream r1) throws IOException;

    public abstract boolean A09(DownloadAction r1);

    static {
        A06 = new String[]{"rioDbOPisI2lObkrg", "HqGy0pVWnyd8l", "sDlfjK1mcdTGk7oVG", "mnEvh5174kCJVlEDm0Rw7iq", "ClBBH82fF2jT6vh9l8cKtoXFSGTBjgtf", "NMS2YXe6IaRC3vuTaM57gvmNWhbGPWDq", "1PqTNppN8upa7DaDefT0EtvKqWynEgO8", "Em9wzOZ6oFVi7KZxnKF7BLu26oheixHK"};
        A02();
    }

    public DownloadAction(String r2, int r3, Uri r4, boolean r5, byte[] r6) {
        this.A02 = r2;
        this.A00 = r3;
        this.A01 = r4;
        this.A03 = r5;
        if (r6 == null) goto L6;
    L4:
        this.A04 = r6;
        return;
    L6:
        r6 = new byte[0];
        goto L4
    }

    public static DownloadAction A00(Deserializer[] r7, InputStream r8) throws IOException {
        DataInputStream r6 = new DataInputStream(r8);
        String r5 = r6.readUTF();
        int r4 = r6.readInt();
        int r3 = r7.length;
        int version = 0;
    L3:
        if (version >= r3) goto L11;
        Deserializer r1 = r7[version];
        if (r5.equals(r1.A01) == false) goto L10;
        if (r1.A00 < r4) goto L10;
        return r1.A01(r4, r6);
    L10:
        version = version + 1;
        goto L3
    L11:
        String type = A01(2, 26, 4) + r5 + A01(0, 2, 66) + r4;
        throw new C3261Dz(type);
    }

    public static void A03(DownloadAction r2, OutputStream r3) throws IOException {
        DataOutputStream r1 = new DataOutputStream(r3);
        r1.writeUTF(r2.A02);
        r1.writeInt(r2.A00);
        r2.A08(r1);
        r1.flush();
    }

    public boolean equals(Object r6) {
        if (r6 != null) goto L5;
    L6:
        return false;
    L5:
        if (getClass() != r6.getClass()) goto L6;
        DownloadAction r7 = (DownloadAction) r6;
        if (this.A02.equals(r7.A02) == true) goto L10;
        return false;
    L10:
        if (this.A00 != r7.A00) goto L24;
        boolean r3 = this.A01.equals(r7.A01);
        String[] r2 = A06;
        String r1 = r2[1];
        String r0 = r2[3];
        if (r1.length() == r0.length()) goto L22;
        String[] r4 = A06;
        r4[7] = "4NKYloqF0A4Br3hn5ebth7b5fJZTHePp";
        r4[6] = "zMmkfX235E3rhNvPYqi4qjPXmWI9ghno";
        if (r3 == true) goto L16;
        return false;
    L16:
        if (this.A03 == r7.A03) goto L18;
        return false;
    L18:
        if (Arrays.equals(this.A04, r7.A04) == false) goto L27;
        return true;
    L27:
        return false;
    L22:
        throw new RuntimeException();
    L24:
        return false;
    }

    public int hashCode() {
        return (((this.A01.hashCode() * 31) + (this.A03 ? 1 : 0)) * 31) + Arrays.hashCode(this.A04);
    }
}
