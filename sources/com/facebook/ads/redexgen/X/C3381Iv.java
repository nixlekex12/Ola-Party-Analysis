package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Iv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3381Iv implements AudienceNetworkExportedActivityApi {
    public static byte[] A01;
    public static String[] A02;
    public final Activity A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 97);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        byte[] r3 = {126, 121, 99, 104, 101, 97, 104, 118, 103, 103, 104, 120, 101, 126, 114, 121, 99, 118, 99, 126, 120, 121, 104, 124, 114, 110, 61, 58, 60, 49, 47, 42, 49, 39, 42, 49, 37, 43, 55};
        if (A02[2].charAt(23) != 'q') goto L5;
        A02[2] = "wLiEtUSufX2SvKxRiuuw2ghqe6rTYyXA";
        A01 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A02 = new String[]{"lqcZKkXS6TgOyt76sZ5yjVO68Nd1QdQN", "bQWyI3suGbnh3U5StjCALiPIzXDV3Wa6", "hqk98641WxUvYLytASVEQqAqBzewRvKz", "WJUhx8cI8X6XmYecnMlLMKWkuLUkkXH9", "MP1e4gCZR", "1EPuqCSCyQ9J2YoomIIpPWX0Nb9xTOcz", "0suERcaSwAa0E2CxcbYZCTLc9cS16", "2TigNonfP4HCMPOeSAXXuXDynNOGBzuQ"};
        A01();
    }

    public C3381Iv(Activity r1) {
        this.A00 = r1;
    }

    private void A02(int r2) {
        this.A00.setResult(r2);
        this.A00.finish();
    }

    private boolean A03(C3380Iu r3) {
        String r1 = this.A00.getCallingPackage();
        if (r1 == null) goto L6;
        String callingPackage = r3.A03;
        if (r1.equals(callingPackage) == false) goto L6;
        return true;
    L6:
        A02(12);
        if ((r3.A00 instanceof C3845aT) == false) goto L10;
        ((C3845aT) r3.A00).A0F().A0E().AEj();
    L10:
        if ((r3.A00 instanceof C3842aQ) == false) goto L16;
        ((C3842aQ) r3.A00).A0H().A0E().AEj();
        return false;
    L16:
        return false;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi
    public final void onCreate(Bundle r9) {
        C3780Yn r7 = C30595c.A05(this.A00, UUID.randomUUID().toString());
        if (this.A00.isTaskRoot() == false) goto L6;
        r7.A0E().AEc();
        A02(10);
        return;
    L6:
        String adId = this.A00.getIntent().getStringExtra(A00(26, 13, 15));
        if (adId != null) goto L10;
        r7.A0E().AEf();
        A02(11);
        return;
    L10:
        C3380Iu r5 = VW.A00().A04(adId);
        if (r5 == null) goto L28;
        AnonymousClass23 r4 = r5.A00;
    L14:
        if (A02[6].length() != 29) goto L16;
        A02[6] = "3hvfYctBGPg0BeMvR8jiqRXkEjCpv";
        if (r5 != null) goto L20;
    L24:
        if (r5 == null) goto L38;
        boolean r6 = r4 instanceof C3845aT;
        if (A02[1].charAt(21) != 'i') goto L16;
        A02[2] = "XUW1n7Q8abvbP2RLETYRfIyqCZkI4d7q";
        if (r6 == false) goto L38;
        if (A03(r5) == true) goto L35;
        return;
    L35:
        C3845aT r8 = (C3845aT) r4;
        r8.A0E().A05().A0I(this.A00);
        r8.A0J();
    L36:
        this.A00.setResult(-1);
        this.A00.finish();
        return;
    L38:
        r7.A0E().AF5();
        A02(13);
        return;
    L20:
        if ((r4 instanceof C3842aQ) == false) goto L24;
        if (A03(r5) == true) goto L29;
        return;
    L29:
        C3842aQ r10 = (C3842aQ) r4;
        r10.A0G().A02().A0I(this.A00);
        r10.A0M(this.A00.getIntent().getIntExtra(A00(0, 26, 86), -1), 0);
    L16:
        throw new RuntimeException();
    L28:
        r4 = null;
        goto L14
    }
}
