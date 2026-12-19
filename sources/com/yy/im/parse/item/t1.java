package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.notify.NotifyPushToastInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class t1 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public t1(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    public static /* synthetic */ void b(t1 r0, String r1, String r2, String r3) {
        r0.d(r1, r2, r3);
    }

    private String c(String r4) {
        if (r4.contains("?") == false) goto L5;
        String r0 = r4 + ContainerUtils.FIELD_DELIMITER + UriProvider.e();
    L6:
        com.yy.base.logger.m.l("MsgInnerTxtPic", "parseMsg appendCommonParams, jumpUrl = %s, toUrl %s", new Object[]{r4, r0});
        return r0;
    L5:
        r0 = r4 + "?" + UriProvider.e();
        goto L6
    }

    private /* synthetic */ void d(String r1, String r2, String r3) {
        e(r1, r2, r3);
    }

    private void e(String r4, String r5, String r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r1 = new NotifyPushToastInfo();
        r1.setJumpType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.setPushType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.setJumpUri(r6);
        r1.setImgUrl(r5);
        r1.setPushTittle(r4);
        r1.setButtonText(com.yy.base.utils.x0.k(R.string.join));
        Bundle r7 = new Bundle();
        r7.putSerializable("base_toast_info_type", r1);
        r0.setData(r7);
        com.yy.framework.core.v.r().v(r0);
        com.yy.im.module.room.utils.f.a.b("push_message_show", r6);
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r13) {
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r13);
        JSONObject r1 = (JSONObject) r0.first;
        JSONObject r2 = (JSONObject) r0.second;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        if (r1 == null) goto L45;
        int r4 = 1;
        com.yy.base.logger.m.l("MsgInnerTxtPic", "parseMsg msgJson = :%s", new Object[]{r1.toString()});
        JSONObject r5 = r1.optJSONObject("pictxt");
        if (r5 == null) goto L45;
        final String r6 = r5.optString("txt");
        final String r7 = r5.optString(RemoteMessageConst.Notification.URL);
        final String r8 = r5.optString("jump_url");
        if (r2 == null) goto L36;
        com.yy.base.logger.m.l("MsgInnerTxtPic", "parseMsg payloadJson = :%s", new Object[]{r2.toString()});
        if (com.yy.base.utils.p1.m(r2.optString("source"), "callact") == true) goto L11;
    L13:
        boolean r9 = false;
    L14:
        if (r9 == false) goto L34;
        r3.k0(r2.optString("theme_id"));
        r3.l0(r2.optString("start_at"));
        if (r2.optBoolean("is_official") == false) goto L18;
        String r10 = "isOfficial";
    L19:
        r3.m0(r10);
        if (r2.optBoolean("is_award") == false) goto L22;
        String r11 = "1";
    L23:
        r3.n0(r11);
        if (com.yy.base.utils.r.e(r8) == true) goto L29;
        if (r8.contains("receiveActivityAward") == false) goto L29;
        r3.H(com.yy.base.utils.x0.k(R.string.ca_award_receive_im_btn));
    L29:
        if (com.yy.base.utils.r.e(r8) == true) goto L34;
        if (r8.startsWith("http") == false) goto L34;
        r8 = c(r8);
        goto L34
    L22:
        r11 = "0";
        goto L23
    L18:
        r10 = "none";
    L34:
        if (r2.optBoolean("is_float") == false) goto L37;
        com.yy.base.taskexecutor.u.W(new s1(this, r6, r7, r8));
    L37:
        r3.k(r6).j(r13.l()).z0(r13.l()).y0(false).D(com.yy.base.utils.p1.P(r13.m())).B0(r13.n()).l(7).K0(r13.b()).s(r7).y(r8);
        if (r9 == false) goto L42;
        r4 = 97;
    L40:
        r3.E(r4);
        this.a.c(r13, r13.g(), "", "10");
        goto L45
    L42:
        if (com.yy.hiyo.im.u.c(r13.b()) == true) goto L40;
        r3.E(29);
        goto L45
    L11:
        if (r13.b() != 17) goto L13;
        r9 = true;
        goto L14
    L36:
        r9 = false;
    L45:
        return r3;
    }
}
