package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.facebook.ads.AdError;
import com.facebook.ads.RewardData;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ix, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HandlerC3383Ix extends Handler {
    public static byte[] A02;
    public static final String A03 = null;
    public final Context A00;
    public final VW A01;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 41);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        A02 = new byte[]{101, 93, 96, 102, 93, 95, -105, -92, -92, -95, -76, -98, -88, -76, -101, -86, -93, -93, -102, -95, -76, -95, -92, -100, -100, -102, -103, -11, -10, -12, 1, -29, -26, 1, -21, -26, 1, -19, -25, -5, -118, -117, -119, -106, -118, 124, -119, -115, -128, 122, 124, -106, 124, -113, -117, -119, 120, -118, -59, -58, -60, -47, -59, -73, -60, -56, -69, -75, -73, -47, -59, -74, -67, -47, -56, -73, -60, -59, -69, -63, -64};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // android.os.Handler
    public final void handleMessage(Message r11) {
        if (KL.A02(this) == false) goto L61;
        return;
    L61:
        Messenger r5 = r11.replyTo;     // Catch: Throwable -> L58
        if (r11.what != 1) goto L11;
        if (r5 == null) goto L62;
        VW.A00().A07(2, null, A00(), r5);     // Catch: Throwable -> L58
        return;
    L62:
        return;
    L11:
        String r6 = r11.getData().getString(A03(27, 13, 121));     // Catch: Throwable -> L58
        if (r6 != null) goto L14;
        return;
    L14:
        C3780Yn r2 = C30595c.A05(this.A00, r6);     // Catch: Throwable -> L58
        r2.A0E().AG1(r11.getData().getBoolean(A03(6, 21, 44), false));     // Catch: Throwable -> L58
        String r3 = null;
        if (Build.VERSION.SDK_INT < 21) goto L19;
        PackageManager r1 = this.A00.getPackageManager();     // Catch: Throwable -> L58
        if (r1 == null) goto L19;
        r3 = r1.getNameForUid(r11.sendingUid);     // Catch: Throwable -> L58
    L19:
        if (r3 != null) goto L25;
        if (r5 == null) goto L22;
        VW.A00().A07(20, r6, null, r5);     // Catch: Throwable -> L58
    L22:
        r2.A0E().AEk();     // Catch: Throwable -> L58
        return;
    L25:
        switch(r11.what) {
            case 1010: goto L45;
            case 1012: goto L44;
            case 2000: goto L32;
            case 2002: goto L44;
            case 2003: goto L27;
            default: goto L57;
        };     // Catch: Throwable -> L58
    L27:
        AnonymousClass23 r4 = VW.A00().A03(r6);     // Catch: Throwable -> L58
        if ((r4 instanceof C3842aQ) == false) goto L63;
        RewardData r0 = C2M.A01(r11.getData());     // Catch: Throwable -> L58
        C3842aQ r7 = (C3842aQ) r4;     // Catch: Throwable -> L58
        if (r0 == null) goto L64;
        r7.A0I(r0);     // Catch: Throwable -> L58
        return;
    L64:
        return;
    L63:
        return;
    L32:
        if (r5 != null) goto L34;
        return;
    L34:
        C3380Iu r8 = VW.A00().A04(r6);     // Catch: Throwable -> L58
        if (r8 != null) goto L37;
        r8 = VW.A00().A05(r6, r5, r3);     // Catch: Throwable -> L58
    L37:
        C2F r9 = C2L.A05(r2, r11.getData(), r3);     // Catch: Throwable -> L58
        if (r8.A00 != null) goto L42;
        r8.A00 = A02(r9, r6);     // Catch: Throwable -> L58
    L40:
        VW.A00().A07(AdError.INTERNAL_ERROR_CODE, r6, A00(), r5);     // Catch: Throwable -> L58
        return;
    L42:
        if ((r8.A00 instanceof C3842aQ) == false) goto L40;
        ((C3842aQ) r8.A00).A0J(r9.A05, r9.A02, r9.A08);     // Catch: Throwable -> L58
        goto L40
    L44:
        VW.A00().A08(r6);     // Catch: Throwable -> L58
        return;
    L45:
        if (r5 != null) goto L47;
        return;
    L47:
        C3380Iu r10 = VW.A00().A04(r6);     // Catch: Throwable -> L58
        if (r10 != null) goto L50;
        r10 = VW.A00().A05(r6, r5, r3);     // Catch: Throwable -> L58
    L50:
        AnonymousClass26 r12 = C2L.A04(r2, r11.getData(), r3);     // Catch: Throwable -> L58
        if (r10.A00 != null) goto L55;
        r10.A00 = A01(r12, r6);     // Catch: Throwable -> L58
    L53:
        VW.A00().A07(1011, r6, A00(), r5);     // Catch: Throwable -> L58
        return;
    L55:
        if ((r10.A00 instanceof C3845aT) == false) goto L53;
        ((C3845aT) r10.A00).A0G(r12.A0B(), r12.A07());     // Catch: Throwable -> L58
        goto L53
    L57:
        return;
    L58:
        th = move-exception;
        KL.A00(th, this);
    }

    static {
        A04();
        A03 = HandlerC3383Ix.class.getSimpleName();
    }

    public HandlerC3383Ix(Context r2) {
        super(Looper.getMainLooper());
        this.A00 = r2;
        this.A01 = VW.A00();
    }

    public static Bundle A00() {
        Bundle r4 = new Bundle();
        r4.putString(A03(58, 23, 73), A03(0, 6, 6));
        String r3 = new JSONObject().toString();
        r4.putString(A03(40, 18, 14), r3);
        return r4;
    }

    private C3845aT A01(AnonymousClass26 r4, String r5) {
        C3845aT r2 = new C3845aT(r4, this.A01, r5);
        r2.A0G(r4.A0B(), r4.A07());
        return r2;
    }

    private C3842aQ A02(C2F r5, String r6) {
        C3842aQ r3 = new C3842aQ(r5, this.A01, r6);
        r3.A0J(r5.A05, r5.A02, r5.A08);
        return r3;
    }
}
