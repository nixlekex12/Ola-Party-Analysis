package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdSettings;
import com.facebook.ads.RewardData;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Q7 {
    public static byte[] A05;
    public static String[] A06;
    public Executor A00;
    public final C3780Yn A01;
    public final MC A02;
    public final InterfaceC3468Mj A03;
    public final String A04;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A05, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 42);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A04() {
        byte[] r3 = {99, 114, 114, 107, 102, 104, 116, 116, 112, 115, 58, 47, 47, 119, 119, 119, 46, 37, 115, 46, 102, 97, 99, 101, 98, 111, 111, 107, 46, 99, 111, 109, 47, 97, 117, 100, 105, 101, 110, 99, 101, 95, 110, 101, 116, 119, 111, 114, 107, 47, 115, 101, 114, 118, 101, 114, 95, 115, 105, 100, 101, 95, 114, 101, 119, 97, 114, 100, 76, 80, 80, 84, 87, 30, 11, 11, 83, 83, 83, 10, 66, 69, 71, 65, 70, 75, 75, 79, 10, 71, 75, 73, 11, 69, 81, 64, 77, 65, 74, 71, 65, 123, 74, 65, 80, 83, 75, 86, 79, 11, 87, 65, 86, 82, 65, 86, 123, 87, 77, 64, 65, 123, 86, 65, 83, 69, 86, 64, 67, 80, 120, 124, 97, 108, 97, 100, 120, 117};
        String[] r2 = A06;
        String r1 = r2[4];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L5;
        String[] r4 = A06;
        r4[0] = "UxdDTxCBISRzTQMngmIIdhyBS5kV";
        r4[5] = "aUHRRDOUc27Pb9";
        A05 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"4IoXmskrHF1p6dXqKQn3apqXXvi8", "1tZtBqJSVjxeNtOdqegUYYfHC8", "yIG7nuwjW", "6uVpGgk4XMyp6iT3bnZwHJmMch5uofQt", "GVQj", "RdXauxF0SpMDtL", "yOCZ", "m5Wr6psr3K5zQ"};
        A04();
    }

    public Q7(C3780Yn r2, InterfaceC3468Mj r3, String r4, MC r5) {
        this.A00 = ExecutorC3452Lt.A06;
        this.A01 = r2;
        this.A03 = r3;
        this.A04 = r4;
        this.A02 = r5;
    }

    public static /* synthetic */ MC A00(Q7 r0) {
        return r0.A02;
    }

    public static /* synthetic */ InterfaceC3468Mj A01(Q7 r0) {
        return r0.A03;
    }

    public static String A03(RewardData r5, String r6, String r7) {
        if (r5 == null) goto L11;
        String serverSideProxyURL = AdSettings.getUrlPrefix();
        if (serverSideProxyURL != null) goto L6;
    L7:
        String urlPrefix = A02(68, 60, 14);
    L8:
        Uri r1 = AbstractC3431Ky.A00(urlPrefix);
        Uri.Builder uriBuilder = new Uri.Builder();
        String urlPrefix2 = r1.getScheme();
        uriBuilder.scheme(urlPrefix2);
        String urlPrefix3 = r1.getAuthority();
        uriBuilder.authority(urlPrefix3);
        String urlPrefix4 = r1.getPath();
        uriBuilder.path(urlPrefix4);
        String urlPrefix5 = r1.getQuery();
        uriBuilder.query(urlPrefix5);
        String urlPrefix6 = r1.getFragment();
        uriBuilder.fragment(urlPrefix6);
        String serverSideProxyURL2 = A02(134, 4, 59);
        String urlPrefix7 = r5.getUserID();
        uriBuilder.appendQueryParameter(serverSideProxyURL2, urlPrefix7);
        String serverSideProxyURL3 = A02(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 2, 25);
        String urlPrefix8 = r5.getCurrency();
        uriBuilder.appendQueryParameter(serverSideProxyURL3, urlPrefix8);
        String urlPrefix9 = A02(130, 4, 34);
        uriBuilder.appendQueryParameter(urlPrefix9, r6);
        String urlPrefix10 = A02(0, 5, 40);
        uriBuilder.appendQueryParameter(urlPrefix10, r7);
        String urlPrefix11 = uriBuilder.build().toString();
        return urlPrefix11;
    L6:
        if (serverSideProxyURL.isEmpty() == true) goto L7;
        String urlPrefix12 = A02(5, 63, 42);
        urlPrefix = String.format(Locale.US, urlPrefix12, new Object[]{serverSideProxyURL});
        goto L8
    L11:
        return null;
    }

    public final void A05() {
        if (TextUtils.isEmpty(this.A04) == true) goto L6;
        AsyncTaskC3593Re r4 = new AsyncTaskC3593Re(this.A01, new HashMap());
        r4.A07(new SJ(this));
        r4.executeOnExecutor(this.A00, new String[]{this.A04});
        return;
    }
}
