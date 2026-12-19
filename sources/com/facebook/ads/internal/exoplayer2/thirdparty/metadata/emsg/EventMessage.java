package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.redexgen.X.C3245Da;
import com.facebook.ads.redexgen.X.IF;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class EventMessage implements Metadata.Entry {
    public static byte[] A07;
    public static String[] A08;
    public static final Parcelable.Creator<EventMessage> CREATOR = null;
    public int A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final String A04;
    public final String A05;
    public final byte[] A06;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 83);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A07 = new byte[]{109, 97, 40, 37, 124, 99, 111, 57, 46, 35, 58, 42, 114, 110, 102, 120, 108, 17, 11, 88, 72, 67, 78, 70, 78, 22};
    }

    static {
        A08 = new String[]{"zkRD1caujdk1JoVOjr6tUdIaVpu", "", "POdYObXd0ULzJifiNOA3", "yHrusy44er6P1jq6MI5ki6tB98jtOUqf", "uxWpqD63G6sASgu", "0Di1TCitrCmUCOaKu", "kjBXWMgfCYwufEyzh3ESsLKVum8z1Gam", "aSUpUrMrA6iV2Bzb23QA3UniMcduWhH2"};
        A01();
        CREATOR = new C3245Da();
    }

    public EventMessage(Parcel r3) {
        this.A04 = r3.readString();
        this.A05 = r3.readString();
        this.A03 = r3.readLong();
        this.A01 = r3.readLong();
        this.A02 = r3.readLong();
        this.A06 = r3.createByteArray();
    }

    public EventMessage(String r1, String r2, long r3, long r5, byte[] r7, long r8) {
        this.A04 = r1;
        this.A05 = r2;
        this.A01 = r3;
        this.A02 = r5;
        this.A06 = r7;
        this.A03 = r8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r9.getClass()) goto L9;
        EventMessage r10 = (EventMessage) r9;
        if (this.A03 != r10.A03) goto L25;
        long r3 = this.A01;
        long r1 = r10.A01;
        String[] r6 = A08;
        String r5 = r6[4];
        String r0 = r6[5];
        if (r5.length() == r0.length()) goto L27;
        A08[6] = "nKObtZcMkxK4vEK0bm4gZxc2MVOzYmgY";
        if (r3 != r1) goto L25;
        if (this.A02 != r10.A02) goto L25;
        if (IF.A0g(this.A04, r10.A04) == false) goto L25;
        if (IF.A0g(this.A05, r10.A05) == false) goto L25;
        if (Arrays.equals(this.A06, r10.A06) == false) goto L25;
        return true;
    L27:
        throw new RuntimeException();
    L25:
        return false;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L13;
        int r1 = 17 * 31;
        String r0 = this.A04;
        int r5 = 0;
        if (r0 == null) goto L15;
        int result = r0.hashCode();
    L7:
        int r4 = (r1 + result) * 31;
        String r3 = this.A05;
        String[] r2 = A08;
        String r6 = r2[1];
        String r7 = r2[0];
        int result2 = r6.length();
        if (result2 == r7.length()) goto L17;
        A08[6] = "JTjMuJ7sW1HkMJoigpA3xgRLiNezyPpc";
        if (r3 == null) goto L12;
        r5 = r3.hashCode();
    L12:
        long r8 = this.A03;
        int result3 = (int) (r8 ^ (r8 >>> 32));
        long r9 = this.A01;
        int r10 = (((((r4 + r5) * 31) + result3) * 31) + ((int) (r9 ^ (r9 >>> 32)))) * 31;
        long r11 = this.A02;
        int result4 = (int) (r11 ^ (r11 >>> 32));
        int result5 = (r10 + result4) * 31;
        this.A00 = result5 + Arrays.hashCode(this.A06);
        goto L13
    L17:
        throw new RuntimeException();
    L15:
        result = 0;
    L13:
        int result6 = this.A00;
        return result6;
    }

    public final String toString() {
        return A00(13, 13, 120) + this.A04 + A00(0, 5, 18) + this.A02 + A00(5, 8, 28) + this.A05;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeString(this.A04);
        r3.writeString(this.A05);
        r3.writeLong(this.A03);
        r3.writeLong(this.A01);
        r3.writeLong(this.A02);
        r3.writeByteArray(this.A06);
    }
}
