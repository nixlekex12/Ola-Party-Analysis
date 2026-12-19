package com.facebook.ads.redexgen.X;

import android.content.pm.PackageManager;
import android.util.Base64;
import com.facebook.ads.internal.protocol.AdErrorType;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3686Uu extends KT {
    public static byte[] A02;
    public final /* synthetic */ K1 A00;
    public final /* synthetic */ K4 A01;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 119);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{10, 75, 89, 68, 71, 72, 72, 67, 84, 89, 77, 67, 95, 101, 68, 11, 69, 78, 95, 92, 68, 89, 64, 11, 72, 68, 69, 69, 78, 72, 95, 66, 68, 69};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        if (AbstractC3436Ld.A00(K4.A01(this.A01)) != EnumC3435Lc.A07) goto L6;
        K4.A0E(this.A01);
        AdErrorType r2 = AdErrorType.NETWORK_ERROR;
        String r7 = A00(13, 21, 92);
        K4.A01(this.A01).A0E().A2v(C3438Lf.A01(K4.A00(this.A01)), r2.getErrorCode(), r7, r2.isPublicError());
        K4.A0G(this.A01, new C3386Jb(r2, r7));
        return;
    L6:
        C8J.A08(K4.A01(this.A01));
        C6E.A07(K4.A01(this.A01));
        boolean r3 = true;
        Map<String, String> r4 = this.A00.A09(C31358l.A00().A01(K4.A01(this.A01), true).A6w(this.A00.A05()));
        K4.A08(this.A01, r4);
        PackageManager r8 = K4.A01(this.A01).getPackageManager();     // Catch: Exception -> L23
        if (r8 == null) goto L26;
        r4.put(A00(1, 12, 113), new String(Base64.encode((K4.A01(this.A01).getPackageName() + A00(0, 1, 93) + r8.getInstallerPackageName(K4.A01(this.A01).getPackageName())).getBytes(), 2)));     // Catch: Exception -> L23
    L26:
    L20:
        e = move-exception;
        AdErrorType r5 = AdErrorType.AD_REQUEST_FAILED;
        String r9 = e.getMessage();
        K4.A01(this.A01).A0E().A2v(C3438Lf.A01(K4.A00(this.A01)), r5.getErrorCode(), r9, r5.isPublicError());
        K4.A0G(this.A01, C3386Jb.A01(r5, r9));
        return;
    L11:
        if (this.A00.A06() != EnumC3390Jg.A03) goto L13;
    L18:
        C3591Rc.A02(r3, K4.A01(this.A01)).AE0(K4.A06(this.A01), new RY().A05(K4.A07(this.A01)).A08(), K4.A04(this.A01, C3438Lf.A00(), this.A00));     // Catch: Exception -> L20
        return;
    L13:
        if (this.A00.A06() == EnumC3390Jg.A05) goto L18;
        if (this.A00.A06() == EnumC3390Jg.A04) goto L18;
        if (this.A00.A06() == null) goto L18;
        r3 = false;
        goto L18
    }

    public C3686Uu(K4 r1, K1 r2) {
        this.A01 = r1;
        this.A00 = r2;
    }
}
