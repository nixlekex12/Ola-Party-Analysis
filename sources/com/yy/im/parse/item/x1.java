package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class x1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public x1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r14) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r14);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r4 = r1.optJSONObject("winner");
        int r5 = r4.optInt("price");
        long r6 = r4.optLong(CrashHianalyticsData.TIME);
        JSONArray r7 = r4.optJSONArray("gift");
        StringBuilder r8 = new StringBuilder();
        StringBuilder r9 = new StringBuilder();
        if (r7 == null) goto L10;
        int r10 = r7.length();
        int r11 = 0;
    L5:
        if (r11 >= r10) goto L10;
        JSONObject r12 = r7.optJSONObject(r11);
        if (r12 == null) goto L9;
        r8.append(r12.optString("giftid") + ",");
        r9.append(r12.optInt("cnt") + ",");
    L9:
        r11 = r11 + 1;
    L10:
        r3.k(com.yy.base.utils.x0.k(R.string.tips_wealth_im_content)).j(r14.l()).z0(r14.l()).y0(false).D(com.yy.base.utils.p1.P(r14.m())).B0(r14.n()).l(1).K0(r14.b()).f0(r5 + "").g0((r6 * 1000) + "").h0(r8.toString()).i0(r9.toString());
        r3.E(31);
        return r3;
    }
}
