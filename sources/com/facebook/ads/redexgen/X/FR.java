package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.huawei.hms.android.HwBuildEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FR extends AbstractC3864am {
    public static byte[] A03;
    public long A00;
    public View A01;
    public EQ A02;

    static {
        A05();
    }

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 12);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A03 = new byte[]{60, 57, 46, 41, 42, 37, 37, 46, 57, 20, 57, 46, 45, 57, 46, 56, 35, 20, Utf8.REPLACEMENT_BYTE, 34, 38, 46, 4, 15, 6, 14, 9, 56, 23, 6, 21, 6, 10, 20, 3, 20, 109, 122, 122, 103, 122, 40, 127, 96, 97, 100, 109, 40, 120, 105, 122, 123, 97, 102, 111, 40, 107, 96, 105, 97, 102, 109, 108, 40, 105, 108, 123, 40, 74, 105, 102, 102, 109, 122};
    }

    public FR(EQ r3, C29751u r4) {
        super(r3, r4);
        this.A00 = 10000;
        this.A02 = r3;
    }

    public static /* synthetic */ View A00(FR r0, View r1) {
        r0.A01 = r1;
        return r1;
    }

    private C3867ap A01(Runnable r2) {
        return new C3867ap(this, r2);
    }

    public static /* synthetic */ EQ A02(FR r0) {
        return r0.A02;
    }

    private List<JSONObject> A04(C29761v r7) {
        ArrayList r4 = new ArrayList();
        JSONObject r5 = r7.A03();
        String r1 = A03(22, 12, 107);
        if (r5.has(r1) == true) goto L14;
        r4.add(r5);
    L13:
        return r4;
    L14:
        this.A00 = r5.getJSONObject(r1).optInt(A03(3, 19, 71), HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: JSONException -> L10
        JSONArray adsArray = r5.getJSONArray(A03(0, 3, 81));     // Catch: JSONException -> L10
        if (adsArray.length() <= 0) goto L13;
        int r2 = 0;
    L8:
        if (r2 >= adsArray.length()) goto L13;
        r4.add((JSONObject) adsArray.get(r2));     // Catch: JSONException -> L10
        r2 = r2 + 1;     // Catch: JSONException -> L10
    L10:
        String r3 = A03(36, 38, 4);
        this.A02.A0P().A4t(C3386Jb.A01(AdErrorType.UNKNOWN_ERROR, r3).A03().getErrorCode(), r3);
        return r4;
    }

    private void A06(C3901bN r12, JSONObject r13, C8T r14) {
        this.A0C = false;
        C3866ao r3 = new C3866ao(this, r12, LJ.A02(r13, A03(34, 2, 108)));
        A0F().postDelayed(r3, r14.A05());
        r12.A0J(this.A02, this.A08, this.A07.A08, A01(r3), r13, r14);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0M() {
        if (this.A01 == null) goto L6;
        this.A02.A0P().A3y();
        this.A06.A0E(this.A01);
        return;
    L6:
        this.A02.A0P().A3z();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0O(InterfaceC29440p r6, C8S r7, C8Q r8, final C29761v r9) {
        this.A02.A0P().A3s();
        final C3901bN r10 = (C3901bN) r6;
        final List<JSONObject> r4 = A04(r9);
        A06(r10, r4.get(0), r9.A01());
        if (r4.size() <= 1) goto L6;
        A0F().postDelayed(new RunnableC29771w(this, r10, r4, r9), this.A00);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0R(String r3) {
        InterfaceC3920bg r1 = this.A02.A0P();
        if (r3 == null) goto L7;
        boolean r0 = true;
    L5:
        r1.A3x(r0);
        super.A0R(r3);
        return;
    L7:
        r0 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0V(boolean r2) {
        super.A0V(r2);
        this.A01 = null;
    }

    public final /* synthetic */ void A0X(C3901bN r3, List r4, C29761v r5) {
        A06(r3, (JSONObject) r4.get(1), r5.A01());
    }
}
