package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VW implements C2K {
    public static VW A01;
    public static byte[] A02;
    public static String[] A03;
    public static final String A04 = null;
    public final LinkedHashMap<String, C3380Iu> A00;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{19, 4, 31, 21, 29, 20, 14, 20, 9, 5, 3, 16, 2, 14, 26, 20, 8, 66, 99, 117, 114, 116, 105, 127, 99, 98, 38, 71, 98, 38, 84, 83, 85, 88, 70, 67, 88, 78, 67, 88, 76, 66, 94};
    }

    static {
        A03 = new String[]{"F9VPCRzHFTAYh6WHGcx0Jd90Enb3hSh2", "fH8nu2kqsRdgHbOq", "0ARAQCTuMPQjF7tJb0MjvB18yGPry4Qu", "N48QVONPfFEZdhqNPTKHT8FFB7x206Ht", "sPSH6DBrw2hyfCGwQm6LEVZ2ITL2jpSj", "gRA8laRbRDS4iSEHtkOaasMfi52gbS0", "x", "ATQcDE"};
        A02();
        A04 = VW.class.getSimpleName();
    }

    public VW() {
        this.A00 = new LinkedHashMap();
    }

    public static VW A00() {
        VW r3 = A01;
        if (A03[3].charAt(18) != 'K') goto L5;
        A03[1] = "1qA3QfWMYYAsctqz";
        if (r3 != null) goto L9;
        A01 = new VW();
    L9:
        VW r4 = A01;
        String[] r2 = A03;
        String r1 = r2[5];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L14;
        A03[3] = "jddXnAGVDmATkeoPPEKFEO5X5Iu6IeIG";
        return r4;
    L14:
        throw new RuntimeException();
    L5:
        throw new RuntimeException();
    }

    public final AnonymousClass23 A03(String r2) {
        C3380Iu adRecord = this.A00.get(r2);
        if (adRecord != null) goto L5;
        return null;
    L5:
        return adRecord.A00;
    }

    public final C3380Iu A04(String r2) {
        return this.A00.get(r2);
    }

    public final C3380Iu A05(String r3, Messenger r4, String r5) {
        C3380Iu r1 = new C3380Iu(r3, r4, r5);
        this.A00.put(r3, r1);
        return r1;
    }

    public final void A06() {
        Iterator<Map.Entry<String, C3380Iu>> r4 = this.A00.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L13;
        Map.Entry<String, C3380Iu> r3 = r4.next();
        if (A03[0].charAt(11) == 'O') goto L12;
        A03[1] = "vlvRe5nph1i3Qvfj";
        AnonymousClass23 r0 = r3.getValue().A00;
        if (r0 == null) goto L10;
        r0.destroy();
    L10:
        r4.remove();
        goto L4
    L12:
        throw new RuntimeException();
    }

    public final void A07(int r6, String r7, Bundle r8, Messenger r9) {
        Message r4 = Message.obtain(null, r6);     // Catch: RemoteException -> L9
        if (r7 == null) goto L6;
        r4.getData().putString(A01(30, 13, 6), r7);     // Catch: RemoteException -> L9
    L6:
        if (r8 == null) goto L8;
        r4.getData().putBundle(A01(0, 17, 80), r8);     // Catch: RemoteException -> L9
    L8:
        r9.send(r4);     // Catch: RemoteException -> L9
        return;
    L9:
        if (r7 == null) goto L15;
        A08(r7);
        return;
    }

    public final void A08(String r6) {
        C3380Iu r4 = this.A00.get(r6);
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.A00 == null) goto L9;
        String r0 = A01(17, 13, 7) + r6;
        r4.A00.destroy();
        this.A00.remove(r6);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C2K
    public final void ACJ(int r5, String r6, Bundle r7) {
        C3380Iu adRecord = A04(r6);
        if (adRecord == null) goto L5;
        A07(r5, r6, r7, adRecord.A01);
    L5:
        Iterator<Map.Entry<String, C3380Iu>> r3 = this.A00.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        C3380Iu r2 = r3.next().getValue();
        Message r1 = Message.obtain(null, 3);     // Catch: RemoteException -> L10
        r2.A01.send(r1);     // Catch: RemoteException -> L10
    L10:
        A08(r2.A02);
        goto L7
    }
}
