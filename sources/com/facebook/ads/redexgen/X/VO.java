package com.facebook.ads.redexgen.X;

import android.content.SharedPreferences;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class VO extends KT {
    public static byte[] A01;
    public final /* synthetic */ C31087f A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 51);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A01 = new byte[]{111, 99, 97, 34, 106, 109, 111, 105, 110, 99, 99, 103, 34, 109, 104, 127, 34, 64, 67, 79, 77, 64, 83, 79, 67, 89, 66, 88, 73, 94, 95, 88, 91, 87, 85, 88, 107, 87, 91, 65, 90, 64, 81, 70, 71, 84, 92, 88, 74, 76, 75, 92, 93, 102, 74, 92, 74, 74, 80, 86, 87, 102, 80, 93, 108, 100, 96, 114, 116, 115, 100, 101, 94, 114, 100, 114, 114, 104, 110, 111, 94, 117, 104, 108, 100};
    }

    public VO(C31087f r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        SharedPreferences r5 = null;
        r5 = this.A00.getApplicationContext().getSharedPreferences(ProcessUtils.getProcessSpecificName(A00(0, 31, 63), this.A00), 0);     // Catch: JSONException -> L7
        Map<String, ?> r2 = r5.getAll();     // Catch: JSONException -> L7
        if (r2.size() <= 1) goto L6;
        C31087f r1 = this.A00;     // Catch: JSONException -> L7
        JD.A07(r1, C3591Rc.A00(r1), r2);     // Catch: JSONException -> L7
    L6:
        r5.edit().clear().apply();     // Catch: JSONException -> L7
        r5.edit().putString(A00(45, 19, 10), this.A00.A08().A02()).putString(A00(64, 21, 50), C3438Lf.A02(this.A00.A08().A01())).apply();     // Catch: JSONException -> L7
    L10:
        monitor-enter(JD.class);
        SharedPreferences.Editor r3 = r5.edit();     // Catch: Throwable -> L18
        Iterator r4 = JD.A02().entrySet().iterator();     // Catch: Throwable -> L18
    L13:
        if (r4.hasNext() == false) goto L15;
        Map.Entry r0 = (Map.Entry) r4.next();     // Catch: Throwable -> L18
        r3.putInt((String) r0.getKey(), ((Integer) r0.getValue()).intValue());     // Catch: Throwable -> L18
        goto L13
    L15:
        r3.apply();     // Catch: Throwable -> L18
        JD.A03().set(2);     // Catch: Throwable -> L18
        monitor-exit(JD.class);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    L7:
        e = move-exception;
        this.A00.A07().A9a(A00(31, 14, 7), 3502, new C8B(e));
        r5.edit().clear().apply();
        goto L10
    }
}
