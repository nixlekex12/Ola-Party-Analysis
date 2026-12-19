package com.facebook.ads.redexgen.X;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HR {
    public static byte[] A05;
    public static String[] A06;
    public C3699Vh A00;
    public boolean A01;
    public final int A02;
    public final String A03;
    public final TreeSet<C3697Vf> A04;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A06[6].charAt(21) != 'N') goto L6;
        A06[6] = "ipIPz5SC6v0GmkIAozZhwN70MrudeMSU";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) - 100);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        byte[] r3 = {-79, -9, -14, -6, -3, -10, -11, -65, -77, 7, 2, -77, 42, 61, 70, 57, 69, 65, 70, Utf8.REPLACEMENT_BYTE, -8, 71, 62, -8};
        String[] r2 = A06;
        String r1 = r2[4];
        String r4 = r2[3];
        if (r1.charAt(2) != r4.charAt(2)) goto L5;
        A06[5] = "8leR2nWms8A7PmFgrtQ6nLfJYqb68GHr";
        A05 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"j9EfDvchdu1KqySqOAnBSG3JWHZdS12U", "q23SQ5AypNqS8oaKOX4z", "zGl30nZzPzoLIdVG6oXXe73jwI6SvYzS", "XO0PMOb8qpQh9emdWW7Vnqfuo5cp8yJy", "hg0Ynef21ksm7drJYvbGXc6C6VdsLqYq", "sq8Z8cDX36Rb5yN4ZHuInHWL1DTNPmF7", "lpBmIRRiri9NKyd9o68rlNPCbyzvIw2I", "eicGPlwUgu"};
        A02();
    }

    public HR(int r2, String r3) {
        this.A02 = r2;
        this.A03 = r3;
        this.A00 = C3699Vh.A04;
        this.A04 = new TreeSet();
    }

    public static HR A00(int r4, DataInputStream r5) throws IOException {
        HR r3 = new HR(r5.readInt(), r5.readUTF());
        if (r4 >= 2) goto L6;
        long r1 = r5.readLong();
        HW r0 = new HW();
        HV.A05(r0, r1);
        r3.A0F(r0);
    L5:
        return r3;
    L6:
        r3.A00 = C3699Vh.A00(r5);
        goto L5
    }

    public final int A03(int r7) {
        int result = this.A02;
        int r1 = result * 31;
        int result2 = this.A03.hashCode();
        int result3 = r1 + result2;
        if (r7 >= 2) goto L7;
        long r4 = HV.A00(this.A00);
        return (result3 * 31) + ((int) ((r4 >>> 32) ^ r4));
    L7:
        return (result3 * 31) + this.A00.hashCode();
    }

    public final long A04(long r10, long r12) {
        C3697Vf r6 = A06(r10);
        if (r6.A01() == true) goto L5;
        long r7 = r10 + r12;
        long r2 = r6.A02 + r6.A01;
        if (r2 >= r7) goto L22;
        TreeSet<C3697Vf> r5 = this.A04;
        if (A06[1].length() != 20) goto L15;
        A06[1] = "RgZ5bXDLk5KqdLdfFSHI";
        Iterator<C3697Vf> r8 = r5.tailSet(r6, false).iterator();
    L18:
        if (r8.hasNext() == false) goto L22;
        C3697Vf r9 = r8.next();
        if (r9.A02 > r2) goto L22;
        r2 = Math.max(r2, r9.A02 + r9.A01);
        if (r2 < r7) goto L18;
    L15:
        throw new RuntimeException();
    L22:
        return Math.min(r2 - r10, r12);
    L5:
        if (r6.A02() == false) goto L9;
        long r0 = Long.MAX_VALUE;
    L8:
        return -Math.min(r0, r12);
    L9:
        r0 = r6.A01;
        goto L8
    }

    public final C3699Vh A05() {
        return this.A00;
    }

    public final C3697Vf A06(long r7) {
        C3697Vf r4 = C3697Vf.A01(this.A03, r7);
        C3697Vf r5 = this.A04.floor(r4);
        if (r5 != null) goto L5;
    L7:
        TreeSet<C3697Vf> r3 = this.A04;
        String[] r2 = A06;
        String r1 = r2[2];
        String r6 = r2[0];
        if (r1.charAt(22) != r6.charAt(22)) goto L10;
        A06[6] = "nd2bgBSeUAsM9albd5et6NmdTACtd3AP";
        C3697Vf lookupSpan = r3.ceiling(r4);
        if (lookupSpan != null) goto L16;
        return C3697Vf.A02(this.A03, r7);
    L16:
        return C3697Vf.A03(this.A03, r7, lookupSpan.A02 - r7);
    L10:
        throw new RuntimeException();
    L5:
        if ((r5.A02 + r5.A01) <= r7) goto L7;
        return r5;
    }

    public final C3697Vf A07(C3697Vf r6) throws HI {
        AbstractC3336Ha.A04(this.A04.remove(r6));
        C3697Vf r4 = r6.A08(this.A02);
        if (r6.A03.renameTo(r4.A03) == false) goto L7;
        this.A04.add(r4);
        return r4;
    L7:
        throw new HI(A01(12, 12, 116) + r6.A03 + A01(8, 4, 47) + r4.A03 + A01(0, 8, 45));
    }

    public final TreeSet<C3697Vf> A08() {
        return this.A04;
    }

    public final void A09(C3697Vf r2) {
        this.A04.add(r2);
    }

    public final void A0A(DataOutputStream r2) throws IOException {
        r2.writeInt(this.A02);
        r2.writeUTF(this.A03);
        this.A00.A09(r2);
    }

    public final void A0B(boolean r1) {
        this.A01 = r1;
    }

    public final boolean A0C() {
        return this.A04.isEmpty();
    }

    public final boolean A0D() {
        return this.A01;
    }

    public final boolean A0E(HO r2) {
        if (this.A04.remove(r2) == false) goto L6;
        r2.A03.delete();
        return true;
    L6:
        return false;
    }

    public final boolean A0F(HW r3) {
        C3699Vh r1 = this.A00;
        C3699Vh oldMetadata = this.A00.A08(r3);
        this.A00 = oldMetadata;
        return !oldMetadata.equals(r1);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        HR r6 = (HR) r5;
        if (this.A02 == r6.A02) goto L13;
    L19:
        return false;
    L13:
        if (this.A03.equals(r6.A03) == false) goto L19;
        if (this.A04.equals(r6.A04) == false) goto L19;
        if (this.A00.equals(r6.A00) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int result = A03(Integer.MAX_VALUE);
        int r1 = result * 31;
        int result2 = this.A04.hashCode();
        return r1 + result2;
    }
}
