package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class v1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public v1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r9) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r9);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L10;
        JSONObject r4 = r1.optJSONObject("voice");
        if (r4 == null) goto L8;
        String r5 = r4.optString(RemoteMessageConst.Notification.URL);
        long r6 = r4.optLong("duration");
        r3.k(r5).j(r9.l()).z0(r9.l()).y0(false).D(com.yy.base.utils.p1.P(r9.m())).B0(r9.n()).l(14).K0(r9.b()).m(new VoiceChatInfo(r5, r6)).k0("" + r6);
        r3.E(41);
    L8:
        if (com.yy.base.utils.r.e(r1.optString("post")) == true) goto L10;
        com.yy.im.parse.e.a(r3, r1.optString("post"));
    L10:
        return r3;
    }
}
