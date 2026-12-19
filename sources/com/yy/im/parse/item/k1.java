package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class k1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public k1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r22) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r22);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L16;
        String r4 = r1.optString("info");
        String r5 = r1.optString("explain");
        boolean r6 = r1.optBoolean("isreporter");
        String r7 = r1.optString("title");
        String r8 = r1.optString(RemoteMessageConst.Notification.CONTENT);
        String r9 = r1.optString("reported_nick");
        String r10 = r1.optString("resason");
        long r11 = r1.optLong(CrashHianalyticsData.TIME);
        String r12 = r1.optString("punishment");
        String r13 = r1.optString("note");
        String r14 = r1.optString("serial");
        String r15 = r1.optString("against_source");
        String r16 = "";
        String r17 = r1.optString("against_desc");
        String r18 = r1.optString("detail_url");
        String r19 = r1.optString("next_punish_note");
        JSONArray r20 = r1.optJSONArray("cur_punish");
        JSONArray r21 = r1.optJSONArray("next_punish");
        if (r20 == null) goto L11;
        com.yy.hiyo.report.base.a r23 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        String r24 = r20.toString();
        if (r21 == null) goto L9;
        String r25 = r21.toString();
    L10:
        r23.gh(r24, r25);
        goto L11
    L9:
        r25 = r16;
    L11:
        com.yy.hiyo.im.base.data.f r26 = r3.k(r4).j(r22.l()).z0(r22.l()).y0(false).D(com.yy.base.utils.p1.P(r22.m())).B0(r22.n()).l(9).K0(r22.b()).e0(r7).Y(r8).Z(r9).c0(r10).t0(r19).d0(r11).b0(r12).a0(r13).X(r15).W(r17);
        if (r6 == false) goto L14;
        int r27 = 8;
    L15:
        r26.E(r27).n(r5).A0(r14).f0(r18);
    L17:
        this.a.c(r22, r22.g(), r16, "10");
        return r3;
    L14:
        r27 = 10;
        goto L15
    L16:
        r16 = "";
        goto L17
    }
}
