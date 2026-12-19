package com.bytedance.sdk.component.icD.pvs.icD;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements Serializable, Comparable<Jd> {
    public static final Charset icD = null;
    static final char[] pvs = null;
    public static final Jd vG = null;
    final byte[] Jd;
    transient int NB;
    transient String sUS;

    static {
        pvs = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        icD = Charset.forName("UTF-8");
        vG = pvs(new byte[0]);
    }

    Jd(byte[] r1) {
        this.Jd = r1;
    }

    static int pvs(String r5, int r6) {
        int r0 = r5.length();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L18;
        if (r2 == r6) goto L5;
        int r3 = r5.codePointAt(r1);
        if (Character.isISOControl(r3) == false) goto L13;
        if (r3 == 10) goto L13;
        if (r3 == 13) goto L13;
        return -1;
    L13:
        if (r3 == 65533) goto L23;
        r2 = r2 + 1;
        r1 = r1 + Character.charCount(r3);
        goto L3
    L23:
        return -1;
    L5:
        return r1;
    L18:
        return r5.length();
    }

    public static Jd pvs(byte... r1) {
        if (r1 == null) goto L6;
        return new Jd((byte[]) r1.clone());
    L6:
        throw new IllegalArgumentException("data == null");
    }

    public byte[] Jd() {
        return (byte[]) this.Jd.clone();
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Jd r1) {
        return pvs(r1);
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof Jd) == false) goto L12;
        Jd r7 = (Jd) r6;
        int r1 = r7.vG();
        byte[] r3 = this.Jd;
        if (r1 != r3.length) goto L12;
        if (r7.pvs(0, r3, 0, r3.length) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        int r0 = this.NB;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = Arrays.hashCode(this.Jd);
        this.NB = r1;
        return r1;
    }

    public String icD() {
        byte[] r0 = this.Jd;
        char[] r1 = new char[r0.length * 2];
        int r2 = r0.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L6;
        byte r5 = r0[r3];
        int r6 = r4 + 1;
        char[] r7 = pvs;
        r1[r4] = r7[(r5 >> 4) & 15];
        r4 = r6 + 1;
        r1[r6] = r7[r5 & 15];
        r3 = r3 + 1;
        goto L3
    L6:
        return new String(r1);
    }

    public byte pvs(int r2) {
        return this.Jd[r2];
    }

    public int pvs(Jd r10) {
        int r0 = vG();
        int r1 = r10.vG();
        int r2 = Math.min(r0, r1);
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L11;
        int r7 = pvs(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r10.pvs(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 != r8) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        if (r7 >= r8) goto L9;
        return -1;
    L9:
        return 1;
    L11:
        if (r0 != r1) goto L13;
        return 0;
    L13:
        if (r0 >= r1) goto L15;
        return -1;
    L15:
        return 1;
    }

    public Jd pvs(int r4, int r5) {
        if (r4 < 0) goto L18;
        byte[] r0 = this.Jd;
        if (r5 > r0.length) goto L16;
        int r1 = r5 - r4;
        if (r1 < 0) goto L14;
        if (r4 == 0) goto L9;
    L11:
        byte[] r6 = new byte[r1];
        System.arraycopy(r0, r4, r6, 0, r1);
        return new Jd(r6);
    L9:
        if (r5 != r0.length) goto L11;
        return this;
    L14:
        throw new IllegalArgumentException("endIndex < beginIndex");
    L16:
        throw new IllegalArgumentException("endIndex > length(" + this.Jd.length + ")");
    L18:
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public String pvs() {
        String r0 = this.sUS;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = new String(this.Jd, icD);
        this.sUS = r1;
        return r1;
    }

    public boolean pvs(int r2, Jd r3, int r4, int r5) {
        return r3.pvs(r4, this.Jd, r2, r5);
    }

    public boolean pvs(int r3, byte[] r4, int r5, int r6) {
        if (r3 < 0) goto L12;
        byte[] r0 = this.Jd;
        if (r3 > (r0.length - r6)) goto L14;
        if (r5 >= 0) goto L7;
        return false;
    L7:
        if (r5 <= (r4.length - r6)) goto L9;
        return false;
    L9:
        if (Mxy.pvs(r0, r3, r4, r5, r6) == false) goto L17;
        return true;
    L17:
        return false;
    L14:
        return false;
    L12:
        return false;
    }

    public String toString() {
        if (this.Jd.length != 0) goto L6;
        return "[size=0]";
    L6:
        String r0 = pvs();
        int r2 = pvs(r0, 64);
        if (r2 == (-1)) goto L9;
        String r1 = r0.substring(0, r2).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (r2 >= r0.length()) goto L19;
        StringBuilder r3 = new StringBuilder("[size=");
        r3.append(this.Jd.length);
        r3.append(" text=");
    L15:
        r3.append(r1);
        r3.append("…]");
    L13:
        return r3.toString();
    L19:
        r3 = new StringBuilder("[text=");
    L11:
        r3.append(r1);
        r3.append("]");
        goto L13
    L9:
        if (this.Jd.length > 64) goto L14;
        r3 = new StringBuilder("[hex=");
        r1 = icD();
        goto L11
    L14:
        r3 = new StringBuilder("[size=");
        r3.append(this.Jd.length);
        r3.append(" hex=");
        r1 = pvs(0, 64).icD();
        goto L15
    }

    public int vG() {
        return this.Jd.length;
    }
}
