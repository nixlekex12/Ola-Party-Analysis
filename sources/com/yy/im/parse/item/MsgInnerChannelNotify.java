package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.home.PageType;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class MsgInnerChannelNotify extends com.yy.im.parse.a {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.im.parse.b a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public MsgInnerChannelNotify(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "parseCtlCallback");
        this.a = r2;
        LazyThreadSafetyMode r3 = LazyThreadSafetyMode.NONE;
        this.b = kotlin.k.a(r3, MsgInnerChannelNotify$forbiddenWindowList$2.INSTANCE);
        this.c = kotlin.k.a(r3, MsgInnerChannelNotify$forbiddenHomeTabList$2.INSTANCE);
    }

    private final String b(com.yy.hiyo.im.base.o r2) {
        Pair<JSONObject, JSONObject> r3 = com.yy.hiyo.im.p.c(r2);
        if (r3 == null) goto L5;
        JSONObject r4 = (JSONObject) r3.first;
    L6:
        if (r4 == null) goto L11;
        JSONObject r5 = r4.optJSONObject("notify");
        if (r5 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r5, "nodeJSONObject");
        String r6 = r5.optString("cid");
        Intrinsics.checkNotNullExpressionValue(r6, "nodeJson.optString(KEY_CID)");
        return r6;
    L13:
        return "";
    L11:
        return "";
    L5:
        r4 = null;
        goto L6
    }

    private final ArrayList<PageType> c() {
        return (ArrayList) this.c.getValue();
    }

    private final ArrayList<Integer> d() {
        return (ArrayList) this.b.getValue();
    }

    private final boolean e(com.yy.hiyo.im.base.o r6) {
        Pair<JSONObject, JSONObject> r7 = com.yy.hiyo.im.p.c(r6);
        if (r7 == null) goto L5;
        JSONObject r8 = (JSONObject) r7.first;
    L7:
        if (r8 == null) goto L14;
        JSONObject r9 = r8.optJSONObject("notify");
        if (r9 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r9, "nodeJSONObject");
        if (r9.optLong("type") != 2) goto L16;
        return true;
    L16:
        return false;
    L15:
        return false;
    L14:
        return false;
    L5:
        r8 = null;
        goto L7
    }

    private final boolean f(com.yy.hiyo.im.base.o r8) {
        Pair<JSONObject, JSONObject> r9 = com.yy.hiyo.im.p.c(r8);
        Integer r0 = null;
        if (r9 == null) goto L5;
        JSONObject r10 = (JSONObject) r9.first;
    L6:
        if (r10 == null) goto L26;
        JSONObject r11 = r10.optJSONObject("notify");
        if (r11 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue(r11, "nodeJSONObject");
        long r1 = r11.optLong("type");
        long r3 = r11.optLong("plugin_type");
        if (r1 != 2) goto L29;
        com.yy.hiyo.channel.base.service.j r12 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
        if (r12 == null) goto L18;
        com.yy.hiyo.channel.base.service.plugin.a r13 = r12.R2();
        if (r13 == null) goto L18;
        ChannelPluginData r14 = r13.yf();
        if (r14 == null) goto L18;
        r0 = Integer.valueOf(r14.mode);
    L18:
        new ArrayList().addAll(d());
        if (r0 == null) goto L30;
        r0.intValue();
        if (r0.intValue() == ((int) r3)) goto L23;
        return false;
    L23:
        if (r0.intValue() != 14) goto L32;
        return true;
    L32:
        return false;
    L30:
        return false;
    L29:
        return false;
    L28:
        return false;
    L26:
        return false;
    L5:
        r10 = null;
        goto L6
    }

    private final void g(com.yy.hiyo.im.base.o r5) {
        if (e(r5) == false) goto L10;
        com.yy.hiyo.channel.base.hiido.a r0 = com.yy.hiyo.channel.base.hiido.a.a;
        String r1 = String.valueOf(r5.j());
        if (com.yy.base.g.t == false) goto L7;
        String r2 = "2";
    L8:
        r0.t("push_receive", r1, r2, b(r5));
        return;
    L7:
        r2 = "1";
        goto L8
    }

    private final void h(com.yy.hiyo.im.base.o r12) {
        String r1 = r12.h();
        boolean r2 = false;
        JSONObject r4 = null;
        if (r1 != null) goto L39;
        String r5 = null;
    L16:
        Pair<JSONObject, JSONObject> r0 = com.yy.hiyo.im.p.c(r12);
        if (r0 == null) goto L19;
        r4 = (JSONObject) r0.first;
    L19:
        if (r4 == null) goto L41;
        JSONObject r3 = r4.optJSONObject("notify");
        if (r3 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue(r3, "nodeJSONObject");
        if (com.yy.base.g.t == false) goto L43;
        Message r6 = Message.obtain();
        r6.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r7 = new NotifyPushToastInfo();
        r7.setPushType(4);
        r7.setImgUrl(r3.optString("avatar"));
        r7.setPushTittle(r3.optString("title"));
        r7.setPushContent(r3.optString(RemoteMessageConst.Notification.CONTENT));
        r7.setButtonText(com.yy.base.utils.x0.k(R.string.btn_invite_to_channel_toast_enter));
        r7.setJumpType(1);
        long r8 = r3.optLong("type");
        r7.setExt("cid", r3.optString("cid"));
        if (r8 != 1) goto L27;
        String r9 = "6";
    L28:
        r7.setExt(RemoteMessageConst.FROM, r9);
        if (r8 != 2) goto L31;
        r2 = true;
    L31:
        r7.setExt("isDiyPush", Boolean.valueOf(r2));
        r7.setExt("pushId", Long.valueOf(r12.j()));
        ArrayList r10 = new ArrayList();
        r10.addAll(d());
        if (f(r12) == false) goto L34;
        r10.remove(114);
    L34:
        r7.addShieldWindow(r10);
        r7.addShieldHomeTab(c());
        Bundle r13 = new Bundle(2);
        r13.putSerializable("base_toast_info_type", r7);
        r13.putString("push_source", r5);
        r6.setData(r13);
        com.yy.framework.core.v.r().v(r6);
        return;
    L27:
        r9 = "5";
        goto L28
    L43:
        return;
    L42:
        return;
    L41:
        return;
    L39:
        JSONObject r11 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L12
        r5 = r11.optString("push_source");     // Catch: JSONException -> L12
    L10:
        e = e;
    L14:
        com.yy.base.logger.m.e("MsgInnerChannelNoticeUpdate", e);
        goto L16
    L6:
        if (r11.has("display_front") == false) goto L8;
        this.a.a(r12, r5, r11.optBoolean("display_front"));     // Catch: JSONException -> L10
    L36:
        goto L16
    L8:
        this.a.a(r12, r5, false);     // Catch: JSONException -> L10
    L12:
        e = e;
        r5 = null;
        goto L14
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        g(r6);
        if (com.yy.base.utils.s1.r(r6.l(), com.yy.base.utils.s1.k()) == true) goto L9;
        return null;
    L9:
        if (com.yy.base.g.t == true) goto L11;
    L14:
        h(r6);
        return null;
    L11:
        if (f(r6) == true) goto L14;
        com.yy.base.logger.m.d("MsgInnerChannelNoticeUpdate", "msg is foreground shield: " + r6, new Object[0]);
        return null;
    }
}
