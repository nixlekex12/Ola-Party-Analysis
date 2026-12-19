package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3766Xz implements InterfaceC3192As {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3765Xy A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[5].length() == 27) goto L11;
        A02[5] = "3SKjhf7gYf6c2NzhB";
        if (r8 >= r3) goto L9;
        r7[r8] = (byte) ((r7[r8] ^ r6) ^ 109);
        r8 = r8 + 1;
        goto L3
    L9:
        return new String(r7);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A01 = new byte[]{109, 97, 92, 104, 121, 116, 114, 73, 111, 124, 126, 118, 18, 60, 53, 52, 41, 50, 53, 60, 123, 50, 54, 43, 52, 40, 40, 50, 57, 55, 34, 123, 55, 58, 41, 60, 62, 123, 58, 46, Utf8.REPLACEMENT_BYTE, 50, 52, 123, 55, 58, 47, 62, 53, 56, 34, 97, 123, 35, 0, 5, 2, 25, 31, 5, 3, 80, 17, 5, 20, 25, 31, 80, 4, 25, 29, 21, 3, 4, 17, 29, 0, 80, 88, 22, 2, 17, 29, 21, 80, 0, 31, 3, 25, 4, 25, 31, 30, 80, 29, 25, 3, 29, 17, 4, 19, 24, 89, 74, 80, 79, 108, 105, 110, 117, 115, 105, 111, 60, 125, 105, 120, 117, 115, 60, 104, 117, 113, 121, 111, 104, 125, 113, 108, 60, 52, 111, 101, 111, 104, 121, 113, 60, 127, 112, 115, 127, 119, 60, 113, 117, 111, 113, 125, 104, 127, 116, 53, 38, 60};
    }

    static {
        A02 = new String[]{"uFnK", "23brwyJGPu3ZknDoMNdw3hVXVLFEULQy", "FtMR8ROvDO4Zz8SuhvbrIDHAZ1hbcqSx", "4tDbtxEkY45WyXaQwFKWRvOHK17MthWz", "P3L0", "jQPyzSgXTRUrKPul", "L4bq6z2eevSU7Qg95t0o6YCr4fHdh5", "Io3idew6HPzrUVEIzO8xEfp6xkmYSMtW"};
        A01();
    }

    public C3766Xz(C3765Xy r1) {
        this.A00 = r1;
    }

    public /* synthetic */ C3766Xz(C3765Xy r1, C3195Av r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3192As
    public final void ABv(long r5) {
        Log.w(A00(2, 10, 112), A00(12, 41, 54) + r5);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3192As
    public final void ACi(long r6, long r8, long r10, long r12) {
        StringBuilder r4 = new StringBuilder().append(A00(53, 52, 29)).append(r6);
        String r3 = A00(0, 2, 44);
        String r5 = r4.append(r3).append(r8).append(r3).append(r10).append(r3).append(r12).append(r3).append(C3765Xy.A0B(this.A00)).append(r3).append(C3765Xy.A0C(this.A00)).toString();
        if (C3765Xy.A0q == true) goto L7;
        String message = A00(2, 10, 112);
        Log.w(message, r5);
        return;
    L7:
        throw new C3198Ay(r5, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3192As
    public final void ADH(long r8, long r10, long r12, long r14) {
        StringBuilder r4 = new StringBuilder().append(A00(LocationRequest.PRIORITY_NO_POWER, 50, 113)).append(r8);
        String r3 = A00(0, 2, 44);
        String r5 = r4.append(r3).append(r10).append(r3).append(r12).append(r3).append(r14).append(r3).append(C3765Xy.A0B(this.A00)).append(r3).append(C3765Xy.A0C(this.A00)).toString();
        if (C3765Xy.A0q == true) goto L11;
        String[] r2 = A02;
        String r1 = r2[4];
        String message = r2[0];
        if (r1.length() != message.length()) goto L7;
        A02[3] = "q4b4TTgkvPPQBYTsQFxk23ASltXkXf65";
        String message2 = A00(2, 10, 112);
        Log.w(message2, r5);
        return;
    L7:
        throw new RuntimeException();
    L11:
        throw new C3198Ay(r5, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3192As
    public final void ADQ(int r7, long r8) {
        if (C3765Xy.A0H(this.A00) == null) goto L6;
        long r4 = SystemClock.elapsedRealtime() - C3765Xy.A0A(this.A00);
        C3765Xy.A0H(this.A00).ADR(r7, r8, r4);
        return;
    }
}
