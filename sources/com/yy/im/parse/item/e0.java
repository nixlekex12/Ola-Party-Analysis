package com.yy.im.parse.item;

import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class e0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public e0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r9) {
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r9).first;
        com.yy.hiyo.im.base.data.f r1 = com.yy.hiyo.im.base.data.f.F();
        if (r0.has("customer_service_notify") == false) goto L5;
        com.yy.base.logger.m.o();
        JSONObject r2 = r0.optJSONObject("customer_service_notify");
        String r3 = r2.optString(RemoteMessageConst.Notification.URL);
        com.yy.base.logger.m.l("MsgInnerCustomerServiceNotify", "url: %s", new Object[]{r3});
        com.yy.base.utils.d1.y("key_customer_service_url" + com.yy.appbase.account.b.n(), r3);
        com.yy.framework.core.v.r().a(com.yy.framework.core.d.SHOW_DRAWER_CUSTOMER_SERVICE_REA_POINT);
        r1.k(com.yy.base.utils.x0.l(R.string.tips_feedback_help_center, new Object[]{com.yy.base.utils.s1.g(r2.optLong("feedback_ts"), "year-mon-day")})).j(r9.l()).z0(r9.l()).y0(false).f0(r3).D(com.yy.base.utils.p1.P(r9.m())).B0(r9.n()).K0(r9.b()).E(44);
        this.a.c(r9, r9.g(), "", "-1");
    L5:
        return r1;
    }
}
