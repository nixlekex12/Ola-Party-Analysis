package com.yy.mobile.framework.revenuesdk.payservice.revenueservice.response;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.mobile.framework.revenuesdk.payapi.bean.e;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.d;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.f;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.h;
import com.yy.mobile.framework.revenuesdk.payapi.callbackresult.j;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.g;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.i;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.k;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.m;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.o;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.q;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.s;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.u;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.w;
import com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.y;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {
    public b() {
    }

    private final c c(int r7, String r8, Object r9) {
        return d(r7, r8, r9, 1, "");
    }

    private final c d(int r10, String r11, Object r12, int r13, String r14) {
        c r8 = new c(r10, r11, r13, r14, null, 16, null);
        r8.e(r12);
        return r8;
    }

    private final com.yy.mobile.framework.revenuesdk.payapi.bean.a e(String r2) {
        return f(new JSONObject(r2));
    L4:
        return null;
    }

    private final com.yy.mobile.framework.revenuesdk.payapi.bean.a f(JSONObject r4) {
        if (r4 == null) goto L5;
        com.yy.mobile.framework.revenuesdk.payapi.bean.a r0 = new com.yy.mobile.framework.revenuesdk.payapi.bean.a();
        r0.a = r4.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        r0.b = r4.optLong("uid");
        r0.c = r4.optInt("usedChannel");
        r0.d = r4.optInt("currencyType");
        r0.e = r4.optLong("amount");
        r0.f = r4.optLong("currencyAmount");
        r0.g = r4.optString("expand");
        return r0;
    L5:
        return null;
    }

    private final com.yy.mobile.framework.revenuesdk.payapi.bean.c g(String r2) {
        return h(new JSONObject(r2));
    L4:
        return null;
    }

    private final e i(String r4) {
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.e("ProtocolDecoder", "parseCurrencyChargeMessage:" + r4, new Object[0]);
        return j(new JSONObject(r4));
    L5:
        return null;
    }

    private final e j(JSONObject r4) {
        if (r4 == null) goto L5;
        e r0 = new e();
        r0.a = r4.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID);
        r0.b = r4.optLong("uid");
        r0.c = r4.optInt("usedChannel");
        r0.d = r4.optInt("currencyType");
        r0.e = r4.optLong("amount");
        r0.f = r4.optLong("currencyAmount");
        r0.g = r4.optString("orderId");
        r0.h = r4.optString("expand");
        return r0;
    L5:
        return null;
    }

    @Nullable
    public final c a(int r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.DATA);
        switch(r14) {
            case 2005: goto L38;
            case 2021: goto L36;
            case 2022: goto L34;
            case 2025: goto L32;
            case 2026: goto L30;
            case 2045: goto L28;
            case 2046: goto L26;
            case 2047: goto L24;
            case 2052: goto L22;
            case 2054: goto L20;
            case 2060: goto L18;
            case 2061: goto L16;
            case 40423235: goto L10;
            case 40423898: goto L9;
            case 40424536: goto L7;
            default: goto L4;
        };
    L4:
        d0 r5 = d0.a;
        String r2 = String.format("decode null(cmd=%d)", Arrays.copyOf(new Object[]{Integer.valueOf(r14)}, 1));
        Intrinsics.checkNotNullExpressionValue(r2, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("ProtocolDecoder", r2);
        return b(r14, "", -1, r15);
    L10:
        com.yy.mobile.framework.revenuesdk.payapi.bean.c r16 = g(r15);
        if (r16 == null) goto L13;
        String r0 = r16.b;
    L15:
        return c(40423235, r0, r16);
    L13:
        r0 = null;
        goto L15
    L16:
        m r17 = new m(r15);
        return d(1061, r17.d(), r17.b(), r17.c(), r17.a());
    L18:
        i r18 = new i(r15);
        f r19 = new f(r18.e, r18.f);
        d0 r1 = d0.a;
        String r3 = String.format("GetChargeCurrencyConfigByChannelsResponse response.seq = %s", Arrays.copyOf(new Object[]{r18.c}, 1));
        Intrinsics.checkNotNullExpressionValue(r3, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("ProtocolDecoder", r3);
        return c(1060, r18.c, r19);
    L20:
        w r110 = new w(r15);
        return d(1054, r110.d(), r110.b(), r110.c(), r110.a());
    L22:
        g r111 = new g(r15);
        return d(1052, r111.c, new com.yy.mobile.framework.revenuesdk.payapi.callbackresult.a(r111.g, r111.h), r111.e, r111.f);
    L24:
        u r112 = new u(r15);
        return d(1047, r112.c, new j(r112.g, r112.h), r112.e, r112.f);
    L26:
        q r113 = new q(r15);
        return d(1046, r113.c, new com.yy.mobile.framework.revenuesdk.payapi.callbackresult.i(r113.g, r113.h), r113.e, r113.f);
    L28:
        y r114 = new y(r15);
        return d(1045, r114.c, new h(r114.f, r114.g, r114.h), r114.d, r114.e);
    L30:
        o r115 = new o(r15);
        return d(1026, r115.c, new com.yy.mobile.framework.revenuesdk.payapi.callbackresult.c(r115.f, r115.g, r115.h, r115.i, r115.j, r115.k), r115.d, r115.e);
    L32:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.e r116 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.e(r15);
        return d(1025, r116.d(), r116.b(), r116.c(), r116.a());
    L34:
        com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.b r117 = new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.b(r15);
        com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e r118 = new com.yy.mobile.framework.revenuesdk.payapi.callbackresult.e(r117.f, r117.h, r117.k, r117.g, r117.l, r117.m, r117.j);
        d0 r4 = d0.a;
        String r6 = String.format("ChargeCurrencyResponse response.seq = %s", Arrays.copyOf(new Object[]{r117.d}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("ProtocolDecoder", r6);
        return d(1022, r117.d, r118, r117.f, r117.n);
    L36:
        k r119 = new k(r15);
        f r120 = new f(r119.e, r119.f);
        d0 r7 = d0.a;
        String r8 = String.format("GetChargeCurrencyConfigResponse response.seq = %s", Arrays.copyOf(new Object[]{r119.c}, 1));
        Intrinsics.checkNotNullExpressionValue(r8, "java.lang.String.format(format, *args)");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("ProtocolDecoder", r8);
        return c(1021, r119.c, r120);
    L38:
        s r121 = new s(r15);
        return d(1005, r121.a, new d(new com.yy.mobile.framework.revenuesdk.payapi.bean.g(r121.f, r121.g, r121.e)), r121.c, r121.d);
    L7:
        return c(40424536, "", e(r15));
    L9:
        return c(40423898, "", i(r15));
    }

    @NotNull
    public final c b(int r7, @NotNull String r8, int r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r8, "seq");
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        return d(new com.yy.mobile.framework.revenuesdk.payservice.revenueservice.protocol.c(r10).a, r8, null, r9, "revenue sdk respone parse error");
    }

    @Nullable
    public final com.yy.mobile.framework.revenuesdk.payapi.bean.c h(@Nullable JSONObject r8) {
        if (r8 == null) goto L4;
        com.yy.mobile.framework.revenuesdk.payapi.bean.c r0 = new com.yy.mobile.framework.revenuesdk.payapi.bean.c();
        r0.a = r8.optInt("result", -1);
        r0.b = r8.optString("seq", "");
        r0.c = r8.optLong("uid", 0);
        r0.d = r8.optString("user_yy_num", "");
        r0.e = r8.optString("user_nick_name", "");
        r0.f = r8.optLong("recv_uid", 0);
        r0.g = r8.optString("recv_yy_num", "");
        r0.h = r8.optString("recv_nick_name", "");
        r0.i = r8.optInt("business_type", 0);
        r0.j = r8.optInt("props_id", 0);
        r0.k = r8.optInt("props_count", 0);
        r0.l = r8.optInt("props_buy_count", 0);
        r0.m = r8.optInt("props_buy_currency_type", 0);
        r0.n = r8.optDouble("props_buy_currency_amount", 0.0d);
        r0.o = r8.optInt("version", 0);
        r0.p = r8.optString("expand", "");
        r0.q = r8.optInt(HiAnalyticsConstant.HaKey.BI_KEY_APPID, 0);
        return r0;
    L4:
        return null;
    }
}
