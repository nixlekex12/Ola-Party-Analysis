package com.yy.im.parse.item;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.live.party.R;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class f1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public f1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @NonNull
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r23) {
        String r1 = "parseMsg %s";
        String r2 = "MsgInnerRecharge";
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r23);
        JSONObject r4 = (JSONObject) r0.first;
        JSONObject r3 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r5 = com.yy.hiyo.im.base.data.f.F();
        if (r4 == null) goto L49;
        com.yy.base.logger.m.l("MsgInnerRecharge", "parseMsg msgJson=%s", new Object[]{r4});     // Catch: Exception -> L44
        JSONObject r6 = r4.optJSONObject("recharge");     // Catch: Exception -> L44
        com.yy.base.utils.json.a.f(r23.h()).optString("push_source");     // Catch: JSONException -> L8 Exception -> L44
    L10:
        String r8 = r6.optString("order_id");     // Catch: Exception -> L44
        String r9 = r6.optString("pay_channel");     // Catch: Exception -> L44
        int r10 = r6.optInt("status");     // Catch: Exception -> L44
        Double r13 = Double.valueOf(r6.optDouble("currency_amount", 0.0d));     // Catch: Exception -> L44
        Double r14 = Double.valueOf(r6.optDouble("amount", 0.0d));     // Catch: Exception -> L44
        String r15 = r6.optString("original", "");     // Catch: Exception -> L44
        boolean r16 = r6.optBoolean("is_convert", false);     // Catch: Exception -> L44
        long r7 = r6.optLong("create_time", 0);     // Catch: Exception -> L44
        r6.optLong("finish_time", 0);     // Catch: Exception -> L44
        int r12 = r6.optInt("currency_type", 0);     // Catch: Exception -> L44
        boolean r11 = r6.optBoolean("is_show_amount", false);     // Catch: Exception -> L44
        String r17 = r6.optString("expand", "");     // Catch: Exception -> L44
        Double r18 = Double.valueOf(0.0d);     // Catch: Exception -> L44
        JSONObject r19 = com.yy.base.utils.json.a.f(r17);     // Catch: JSONException -> L20 Exception -> L44
        Double r110 = r14;
        String r111 = r15;
        r18 = Double.valueOf(r19.optDouble("unitPrice", 0.0d));     // Catch: JSONException -> L18 Exception -> L44
        String r112 = r19.optString("srcCurrencySymbol", "");     // Catch: JSONException -> L18 Exception -> L44
        String r20 = r19.optString("realPayChannel", "");     // Catch: JSONException -> L16 Exception -> L44
    L25:
        if (TextUtils.isEmpty(r112) == false) goto L27;
        Double r113 = r110;
    L28:
        if (TextUtils.isEmpty(r20) == false) goto L60;
        r20 = r9;
    L60:
        r1 = r1;
        com.yy.hiyo.im.base.data.f r21 = r5;
        com.yy.hiyo.im.base.data.f r22 = r5.K0(r23.b()).B0(r23.n()).E(26).l(1).i(1).E0(0).j(r23.l()).R(r12).I0(r23.b()).K(r13.intValue()).L(r10).z0(r23.l()).J(r112).k(String.format(com.yy.base.utils.x0.k(R.string.short_tip_recharge_receipt), new Object[0])).U(r8).V(r113.doubleValue()).M(r7).h(r20).o0(2);     // Catch: Exception -> L40
        if (r16 == false) goto L37;
        String r24 = "isConvert";
    L38:
        r22.m0(r24).i0(r111).k0(r11 + "");     // Catch: Exception -> L40
        return r21;
    L37:
        r24 = "";
    L40:
        e = e;
    L47:
        com.yy.base.logger.m.l(r2, r1, new Object[]{e});
        return r21;
    L42:
        e = e;
    L46:
        r21 = r5;
        goto L47
    L27:
        r113 = r18;
    L16:
        e = e;
    L23:
        com.yy.base.logger.m.l("MsgInnerRecharge", "expandJSONObject %s", new Object[]{e});     // Catch: Exception -> L44
        r20 = "";
        r18 = r18;
    L18:
        e = e;
    L22:
        r112 = "";
    L20:
        e = e;
        r110 = r14;
        r111 = r15;
        goto L22
    L8:
        e = move-exception;
        com.yy.base.logger.m.l("MsgInnerRecharge", "parseMsg %s", new Object[]{e});     // Catch: Exception -> L44
    L44:
        e = e;
        r2 = "MsgInnerRecharge";
        goto L46
    L49:
        return r5;
    }
}
