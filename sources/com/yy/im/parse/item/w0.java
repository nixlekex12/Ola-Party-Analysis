package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.live.party.R;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class w0 extends com.yy.im.parse.a {
    public w0() {
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r9) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r9);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r2 == null) goto L12;
        boolean r4 = r2.optBoolean("isShow", false);
        com.yy.base.logger.m.l("IImMsgParse", "未支持的消息类型 isShow=%s", new Object[]{Boolean.valueOf(r4)});
        if (r4 == false) goto L10;
        String r5 = r2.optString("tip");
        if (com.yy.base.utils.p1.E(r5) == false) goto L9;
        r5 = com.yy.base.utils.x0.k(R.string.tip_not_support_message_type);
    L9:
        r3.k(r5).j(r9.l()).z0(r9.l()).y0(false).D(com.yy.base.utils.p1.P(r9.m())).B0(r9.n()).l(1).K0(r9.b());
        goto L12
    L10:
        return null;
    L12:
        return r3;
    }
}
