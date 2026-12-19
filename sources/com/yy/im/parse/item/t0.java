package com.yy.im.parse.item;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.yy.appbase.push.tips.PushPermissionTipManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import net.ihago.room.srv.follow.EPath;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class t0 extends com.yy.im.parse.a {
    public t0() {
    }

    private void b() {
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("add_friend"));
        PushPermissionTipManager.e(PushPermissionTipManager.Source.ADD_FRIEND);
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r10) {
        Pair<JSONObject, JSONObject> r11 = com.yy.hiyo.im.p.c(r10);
        JSONObject r0 = (JSONObject) r11.first;
        JSONObject r12 = (JSONObject) r11.second;
        JSONObject r13 = r0.optJSONObject("mf");
        if (r13 == null) goto L7;
        long r7 = r13.optLong("uid");
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.relation.base.a.class)).Bd(r7, EPath.PATH_OTHER.getValue(), null, null);
        b();
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.appbase.notify.a.z, Long.valueOf(r7)));
        return null;
    L7:
        return null;
    }
}
