package com.facebook.ads.redexgen.X;

import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class P6 extends WebChromeClient {
    public static byte[] A01;
    public final /* synthetic */ PB A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 107);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{-41, -44, -39, -48, -71, -32, -40, -51, -48, -35, 83, 75, 89, 89, 71, 77, 75, 68, 64, 70, 67, 52, 54, 26, 53};
    }

    public P6(PB r1) {
        this.A00 = r1;
    }

    public /* synthetic */ P6(PB r1, P4 r2) {
        this(r1);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage r5) {
        if (r5.messageLevel() != ConsoleMessage.MessageLevel.ERROR) goto L8;
        JSONObject r3 = new JSONObject();
        r3.put(A00(10, 7, 123), r5.message());     // Catch: JSONException -> L9
        r3.put(A00(0, 10, 0), r5.lineNumber());     // Catch: JSONException -> L9
        r3.put(A00(17, 8, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), r5.sourceId());     // Catch: JSONException -> L9
    L6:
        String r4 = r3.toString();
        PB.A04(this.A00).A04(J9.A0N, null);
        PB.A05(this.A00).A04(C8A.A14, r4);
        PB.A03(this.A00).A0E().A5K(r4);
    L8:
        return super.onConsoleMessage(r5);
    }
}
