package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WY extends DownloadAction {
    public static byte[] A01;
    public static String[] A02;
    public static final DownloadAction.Deserializer A03 = null;
    public final String A00;

    public static String A05(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A02;
        String r1 = r2[7];
        String r9 = r2[4];
        if (r1.charAt(4) != r9.charAt(4)) goto L6;
        String[] r10 = A02;
        r10[5] = "QG69phFI";
        r10[0] = "e1bZ87VO";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 84);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A06() {
        A01 = new byte[]{20, 22, 11, 3, 22, 1, 23, 23, 13, 18, 1};
    }

    static {
        A02 = new String[]{"46KZlysh", "v5JbI1zn9NtFmtUSNw1LX8qgRoLlRTf2", "7hsTeREa3OQkhlUjYSFE7Yjn3OMopZtq", "bIH7uFzN8pwIBPvvAc6jvDp34yKHOPZU", "2wsaknzvnlzVc88IfTqAZxXmGFxrjXmK", "D0CHBscM", "uBnM1bOV2oDm3jLZQVjZSmaYperPVq3J", "bW98koNIZcc09K7QNnn8hDaxiQx7kOVn"};
        A06();
        A03 = new WZ(A05(0, 11, 48), 0);
    }

    public WY(Uri r7, boolean r8, byte[] r9, String r10) {
        super(A05(0, 11, 48), 0, r7, r8, r9);
        this.A00 = r10;
    }

    private final WX A02(EL r4) {
        return new WX(this.A01, this.A00, r4);
    }

    private String A04() {
        String r0 = this.A00;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return HQ.A01(this.A01);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction
    public final /* bridge */ /* synthetic */ EK A07(EL r2) {
        return A02(r2);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction
    public final void A08(DataOutputStream r5) throws IOException {
        r5.writeUTF(this.A01.toString());
        r5.writeBoolean(this.A03);
        r5.writeInt(this.A04.length);
        r5.write(this.A04);
        if (this.A00 == null) goto L11;
        boolean r3 = true;
    L5:
        r5.writeBoolean(r3);
        if (A02[2].charAt(20) == 'J') goto L13;
        A02[6] = "acUvI36WXCZycPiwDJpirJRaYqE7nyij";
        if (r3 == false) goto L14;
        r5.writeUTF(this.A00);
        return;
    L14:
        return;
    L13:
        throw new RuntimeException();
    L11:
        r3 = false;
        goto L5
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction
    public final boolean A09(DownloadAction r3) {
        if ((r3 instanceof WY) == true) goto L5;
    L8:
        return false;
    L5:
        if (A04().equals(((WY) r3).A04()) == false) goto L8;
        return true;
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction
    public final boolean equals(Object r5) {
        if (this != r5) goto L10;
        if (A02[6].charAt(28) == 'H') goto L8;
        String[] r2 = A02;
        r2[1] = "v5mwaZUoOiBJC9mXljSIGj8i3GxyffA1";
        r2[3] = "RcK60WiDeUlnnWyZ6eoupL9HUr6ECWiO";
        return true;
    L8:
        throw new RuntimeException();
    L10:
        if (super.equals(r5) == true) goto L14;
        return false;
    L14:
        return IF.A0g(this.A00, ((WY) r5).A00);
    }

    @Override // com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction
    public final int hashCode() {
        int result = super.hashCode();
        int r1 = result * 31;
        String r0 = this.A00;
        if (r0 == null) goto L7;
        int result2 = r0.hashCode();
    L6:
        return r1 + result2;
    L7:
        result2 = 0;
        goto L6
    }
}
