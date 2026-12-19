package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.hiyo.relation.base.friend.data.FriendInfoList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class u0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public u0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r7) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r7);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.base.logger.m.l("IImMsgParse", "NewFriend", new Object[0]);
        JSONObject r3 = r1.optJSONObject("nf");
        com.yy.hiyo.relation.base.friend.a r4 = (com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class);
        if (r3 == null) goto L7;
        long r5 = r3.optLong("uid");
        r3.optInt("ntype");
        if (r4 == null) goto L7;
        r4.mK(r5);
    L7:
        this.a.c(r7, r7.g(), "", "10");
        if (r4 == null) goto L12;
        FriendInfoList r8 = r4.Yh(false);
        com.yy.appbase.thirdreport.h r6 = com.yy.appbase.thirdreport.h.a;
        r6.f(new ThirdTrackEvent(ThirdTrackEvent.f + "_" + r8.getFriendList().size()));
        r6.f(new ThirdTrackEvent(ThirdTrackEvent.g));
        return null;
    L12:
        return null;
    }
}
