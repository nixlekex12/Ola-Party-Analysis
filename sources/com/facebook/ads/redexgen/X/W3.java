package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.util.Base64;
import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W3 implements InterfaceC3331Gu {
    public static byte[] A03;
    public static String[] A04;
    public int A00;
    public C3335Gy A01;
    public byte[] A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A04;
        String r1 = r2[5];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L11;
        String[] r9 = A04;
        r9[0] = "HPeuzqUxaD1vBlGbyXeTZfZGNJglEGHQ";
        r9[2] = "qkhW3lOqTV0ckWqWQ8OcwzSw2chzxPMS";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 53);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A03 = new byte[]{127, 114, 43, 40, 58, 44, 127, 125, 24, 47, 47, 50, 47, 125, 42, 53, 52, 49, 56, 125, 45, 60, 47, 46, 52, 51, 58, 125, 31, 60, 46, 56, 107, 105, 125, 56, 51, 62, 50, 57, 56, 57, 125, 46, 41, 47, 52, 51, 58, 103, 125, 110, 104, 22, 122, 104, 120, 114, 114, 95, 100, 111, 114, 122, 111, 105, 126, 111, 110, 42, 95, 88, 67, 42, 108, 101, 120, 103, 107, 126, 48, 42, 55, 12, 17, 23, 18, 18, 13, 16, 22, 7, 6, 66, 17, 1, 10, 7, 15, 7, 88, 66, 1, 4, 17, 4};
    }

    static {
        A04 = new String[]{"Qh9bmuunZVNjCxMfQqp1TPZ6eQf7WY7l", "EJ3Pv4RmuS56E2GEtVJWqE7", "JL6QL60SCyNREhkJiPjX9lCI5sSEdh3E", "fY9V1T4K", "nskea9", "zswUenOt1n5zUjvxlDGbljbldmkP", "RjSf", "SzU1Hp8PCROGflUtYYCmDG"};
        A01();
    }

    public W3() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        C3335Gy r0 = this.A01;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r7) throws IOException {
        this.A01 = r7;
        Uri r4 = r7.A04;
        String r5 = r4.getScheme();
        if (A00(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 4, 80).equals(r5) == false) goto L17;
        String[] uriParts = IF.A0l(r4.getSchemeSpecificPart(), A00(0, 1, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY));
        if (uriParts.length != 2) goto L15;
        String r6 = uriParts[1];
        String dataString = uriParts[0];
        if (dataString.contains(A00(1, 7, 124)) == true) goto L19;
        this.A02 = URLDecoder.decode(r6, A00(51, 8, 14)).getBytes();
    L14:
        return this.A02.length;
    L19:
        this.A02 = Base64.decode(r6, 0);     // Catch: IllegalArgumentException -> L9
    L9:
        e = move-exception;
        String scheme = A00(8, 43, LocationRequest.PRIORITY_LOW_POWER) + r6;
        throw new C31699v(scheme, e);
    L15:
        String scheme2 = A00(59, 23, 63) + r4;
        throw new C31699v(scheme2);
    L17:
        String scheme3 = A00(82, 20, 87) + r5;
        throw new C31699v(scheme3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws IOException {
        this.A01 = null;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r4, int r5, int r6) {
        if (r6 != 0) goto L5;
        return 0;
    L5:
        int r1 = this.A02.length - this.A00;
        if (r1 != 0) goto L9;
        return -1;
    L9:
        int r2 = Math.min(r6, r1);
        byte[] r3 = this.A02;
        int remainingBytes = this.A00;
        System.arraycopy(r3, remainingBytes, r4, r5, r2);
        int remainingBytes2 = this.A00;
        this.A00 = remainingBytes2 + r2;
        return r2;
    }
}
