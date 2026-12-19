package com.facebook.ads.redexgen.X;

import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.util.activity.AdActivityIntent;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.29, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass29 extends Handler {
    public static byte[] A0A;
    public static String[] A0B;
    public Messenger A00;
    public boolean A01;
    public boolean A02;
    public final ServiceConnection A03;
    public final Handler A04;
    public final Messenger A05;
    public final AbstractC3852aa A06;
    public final C3780Yn A07;
    public final C3779Ym A08;
    public final KT A09;

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 112);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A07() {
        A0A = new byte[]{106, 109, 119, 124, 113, 117, 124, 98, 115, 115, 124, 108, 113, 106, 102, 109, 119, 98, 119, 106, 108, 109, 124, 104, 102, 122, 124, 75, 67, 65, 90, 75, 14, 93, 75, 92, 88, 71, 77, 75, 14, 75, 92, 92, 65, 92, 0, 1, 6, 0, 13, 19, 22, 13, 27, 22, 13, 25, 23, 11, 0, 31, 19, 1, 34, 15, 6, 19};
    }

    static {
        A0B = new String[]{"gcJlMo3lQ2pvKCdW2p1sJtuziP4vmf3g", "UeVkxUw", "", "mK9oSbAokt8TQ0dXUmD3wWyanMNanYZS", "2sppJEO", "qJx5aWB0ThxzYc01mDGkt7c3QG7aYNlh", "VEMLINTEzdP6zY82lzj", "ayakGQouLRgcgrHEvJCPTB1FEKY99m"};
        A07();
    }

    public AnonymousClass29(C3780Yn r3, AbstractC3852aa r4) {
        super(Looper.getMainLooper());
        this.A04 = new Handler(Looper.getMainLooper());
        this.A03 = new AnonymousClass28(this);
        this.A07 = r3;
        this.A08 = r3.A01();
        this.A05 = new Messenger(this);
        this.A06 = r4;
        this.A09 = new C3838aM(this);
    }

    public static /* synthetic */ Handler A00(AnonymousClass29 r0) {
        return r0.A04;
    }

    public static /* synthetic */ AbstractC3852aa A01(AnonymousClass29 r0) {
        return r0.A06;
    }

    public static /* synthetic */ C3780Yn A02(AnonymousClass29 r0) {
        return r0.A07;
    }

    public static /* synthetic */ KT A03(AnonymousClass29 r0) {
        return r0.A09;
    }

    private void A05() {
        if (this.A01 == false) goto L9;
        A0C();
        if (A0B[0].charAt(10) != 'p') goto L7;
        A0B[0] = "nLMfglhqWUp8cQyLFKCyrpcnfEaexaDa";
        this.A00 = null;
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        this.A06.A09();
    }

    private void A06() {
        this.A00 = null;
        A0C();
        if (this.A06.A03().A5v() != AnonymousClass20.A07) goto L5;
    L6:
        this.A07.A0E().AEm();
        this.A06.A0B(10, AdErrorType.INTERNAL_ERROR, null);
        return;
    L5:
        if (this.A06.A03().A5w() == AnonymousClass20.A08) goto L6;
        if (this.A06.A03().A5v() != AnonymousClass20.A06) goto L11;
        this.A07.A0E().AEs();
        this.A06.A03().AG0(new AdError(AdError.REMOTE_ADS_SERVICE_ERROR, A04(26, 21, 94)));
        return;
    }

    private void A08(Messenger r7, int r8, Bundle r9) throws RemoteException {
        Message r5 = Message.obtain(null, r8);
        r5.replyTo = this.A05;
        if (r9 == null) goto L5;
        r5.setData(r9);
    L5:
        Bundle r4 = r5.getData();
        String r3 = this.A06.A04();
        r4.putString(A04(47, 13, 34), r3);
        r7.send(r5);
    }

    public static /* synthetic */ void A09(AnonymousClass29 r0) {
        r0.A05();
    }

    public static /* synthetic */ void A0A(AnonymousClass29 r0) {
        r0.A06();
    }

    public static void A0B(C3780Yn r2) {
        r2.A0E().AEg();
        C2F adModel = (C2F) r2.A0G();
        if (adModel == null) goto L10;
        Object adModelObj = adModel.A01();
        if (adModelObj == null) goto L11;
        Object adModelObj2 = adModel.A00();
        if (adModelObj2 == null) goto L12;
        adModel.A01().onError(adModel.A00(), AdError.AD_PRESENTATION_ERROR);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void A0C() {
        if (this.A01 == false) goto L6;
        this.A07.A0E().AF3();
        this.A01 = false;
        this.A08.unbindService(this.A03);
        return;
    }

    public final void A0D(C3780Yn r6, int r7) {
        this.A07.A0E().AF2();
        AdActivityIntent r4 = C3418Kj.A04(r6);
        r4.putExtra(A04(60, 8, 6), KB.A0E);
        String r3 = this.A06.A04();
        r4.putExtra(A04(47, 13, 34), r3);
        r4.putExtra(A04(0, 26, 83), r7);
    L6:
        A0B(r6);
        return;
    L4:
        if (C3418Kj.A0E(r6, r4) == true) goto L10;
        A0B(r6);     // Catch: C3416Kh -> L6
        return;
    }

    public final void A0E(boolean r5) {
        boolean r0 = C2A.A04(this.A08, r5, this.A03);
        this.A01 = r0;
        if (r0 == false) goto L6;
        this.A07.A0E().AEi();
        this.A04.postDelayed(this.A09, AbstractC3371Ik.A00(this.A08));
        return;
    L6:
        this.A07.A0E().AEq();
        this.A02 = false;
        this.A06.A09();
    }

    public final boolean A0F(int r3, Bundle r4) {
        Messenger service = this.A00;     // Catch: RemoteException -> L6
        if (service == null) goto L12;
        A08(service, r3, r4);     // Catch: RemoteException -> L6
        return true;
    L12:
        return false;
    L6:
        e = move-exception;
        A0C();
        this.A07.A0E().AEl(e);
        return false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r7) {
        if (KL.A02(this) == false) goto L42;
        return;
    L42:
    L39:
        th = move-exception;
        KL.A00(th, this);
        return;
    L7:
        if (r7.what != 3) goto L10;
        return;
    L10:
        if (r7.what == 20) goto L16;
        if (r7.what == 30) goto L16;
        if (r7.what == 40) goto L16;
        String adId = r7.getData().getString(A04(47, 13, 34));     // Catch: Throwable -> L39
        if (this.A06.A04().equals(adId) == true) goto L26;
        this.A07.A0E().AF4();     // Catch: Throwable -> L39
        return;
    L26:
        if (r7.what == 2001) goto L37;
        int r5 = r7.what;     // Catch: Throwable -> L39
        if (A0B[7].length() == 29) goto L36;
        A0B[6] = "2Ci3XLBIg3EoaCOidfd";
        if (r5 == 1011) goto L37;
        this.A07.A0E().AEr(r7.what);     // Catch: Throwable -> L39
        this.A06.A0C(r7);     // Catch: Throwable -> L39
        return;
    L36:
        throw new RuntimeException();
    L37:
        C2A.A02(this.A08, r7);     // Catch: Throwable -> L39
        return;
    L16:
        if (r7.what != 20) goto L19;
        this.A07.A0E().AEz();     // Catch: Throwable -> L39
        AbstractC3371Ik.A06(this.A08);     // Catch: Throwable -> L39
    L18:
        A05();     // Catch: Throwable -> L39
        return;
    L19:
        this.A07.A0E().AEy();     // Catch: Throwable -> L39
        goto L18
    }
}
