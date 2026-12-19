package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.notify.NotifyPushToastInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class z0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public z0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    public static /* synthetic */ void b(z0 r0, String r1, String r2, String r3) {
        r0.c(r1, r2, r3);
    }

    private /* synthetic */ void c(String r1, String r2, String r3) {
        d(r1, r2, r3);
    }

    private void d(String r3, String r4, String r5) {
        Message r6 = Message.obtain();
        r6.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r0 = new NotifyPushToastInfo();
        r0.setJumpType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r0.setPushType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r0.setJumpUri(r5);
        r0.setPushTittle(r3);
        r0.setButtonText(com.yy.base.utils.x0.k(R.string.join));
        Bundle r7 = new Bundle();
        r7.putSerializable("base_toast_info_type", r0);
        r6.setData(r7);
        com.yy.framework.core.v.r().v(r6);
        com.yy.im.module.room.utils.f.a.b("push_message_show", r5);
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r12) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r12);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L12;
        com.yy.base.logger.m.l("MsgInnerTxtPic", "parseMsg msgJson = :%s", new Object[]{r1.toString()});
        JSONObject r4 = r1.optJSONObject("notify");
        if (r4 == null) goto L12;
        final String r5 = r4.optString("title");
        final String r7 = r4.optString(RemoteMessageConst.Notification.CONTENT);
        String r8 = r4.optString("button");
        final String r6 = r4.optString("jump_url");
        if (r2 == null) goto L11;
        com.yy.base.logger.m.l("MsgInnerTxtPic", "parseMsg payloadJson = :%s", new Object[]{r2.toString()});
        if (r2.optBoolean("is_float") == false) goto L11;
        com.yy.base.taskexecutor.u.W(new y0(this, r7, r5, r6));
    L11:
        r3.k(r7).j(r12.l()).z0(r12.l()).y0(false).D(com.yy.base.utils.p1.P(r12.m())).B0(r12.n()).l(19).K0(r12.b()).I(r5).H(r8).y(r6);
        r3.E(91);
        this.a.c(r12, r12.g(), "", "10");
    L12:
        return r3;
    }
}
