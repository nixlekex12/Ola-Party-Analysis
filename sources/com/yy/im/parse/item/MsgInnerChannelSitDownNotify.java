package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.home.PageType;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class MsgInnerChannelSitDownNotify extends com.yy.im.parse.a {

    @NotNull
    private final com.yy.im.parse.b a;

    @NotNull
    private final String b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    public static final class a extends MsgInnerChannelSitDownNotify {
        public a(@NotNull com.yy.im.parse.b r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            super(r3, "anchor", null);
        }
    }

    public static final class b extends MsgInnerChannelSitDownNotify {
        public b(@NotNull com.yy.im.parse.b r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            super(r3, "friend", null);
        }
    }

    private MsgInnerChannelSitDownNotify(com.yy.im.parse.b r1, String r2) {
        this.a = r1;
        this.b = r2;
        LazyThreadSafetyMode r3 = LazyThreadSafetyMode.NONE;
        this.c = kotlin.k.a(r3, MsgInnerChannelSitDownNotify$forbiddenWindowList$2.INSTANCE);
        this.d = kotlin.k.a(r3, MsgInnerChannelSitDownNotify$forbiddenHomeTabList$2.INSTANCE);
    }

    public /* synthetic */ MsgInnerChannelSitDownNotify(com.yy.im.parse.b r1, String r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    private final ArrayList<PageType> b() {
        return (ArrayList) this.d.getValue();
    }

    private final ArrayList<Integer> c() {
        return (ArrayList) this.c.getValue();
    }

    private final void d(com.yy.hiyo.im.base.o r20) {
        Pair<JSONObject, JSONObject> r5 = com.yy.hiyo.im.p.c(r20);
        if (r5 == null) goto L5;
        JSONObject r6 = (JSONObject) r5.first;
    L6:
        int r7 = -1;
        String r8 = "";
        String r9 = r20.h();
        if (r9 != null) goto L64;
        String r3 = null;
        String r10 = null;
    L37:
        if (r6 == null) goto L68;
        JSONObject r0 = r6.optJSONObject(this.b);
        if (r0 == null) goto L69;
        Intrinsics.checkNotNullExpressionValue(r0, "nodeJSONObject");
        if (com.yy.base.g.t == false) goto L70;
        Message r4 = Message.obtain();
        r4.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r11 = new NotifyPushToastInfo();
        r11.setPushType(3);
        r11.setImgUrl(r0.optString("avatar"));
        r11.setPushTittle(r0.optString("nick"));
        r11.setPushContent(r0.optString(RemoteMessageConst.Notification.CONTENT));
        r11.setButtonText(com.yy.base.utils.x0.k(R.string.btn_invite_to_channel_toast_enter));
        r11.setJumpType(1);
        long r15 = r0.optLong("other");
        if (Intrinsics.c(this.b, "anchor") == false) goto L49;
        if (r15 != 1) goto L47;
        String r12 = "3";
    L52:
        r11.setExt(RemoteMessageConst.FROM, r12);
        r11.setExt("cid", r0.optString("cid"));
        r11.setExt("fromUid", String.valueOf(r20.b()));
        r11.setExt("push_type", String.valueOf(r7));
        r11.setExt("other", Long.valueOf(r0.optLong("other")));
        r11.setExt("goback", r8);
        if (TextUtils.isEmpty(r10) == false) goto L66;
        r11.addShieldWindow(c());
        r11.addShieldHomeTab(b());
    L59:
        Bundle r1 = new Bundle(2);
        r1.putSerializable("base_toast_info_type", r11);
        r1.putString("push_source", r3);
        r4.setData(r1);
        com.yy.framework.core.v.r().v(r4);
        return;
    L66:
        List<String> r2 = com.yy.base.utils.json.a.i(r10, String.class);     // Catch: Exception -> L56
        Intrinsics.checkNotNullExpressionValue(r2, "parseJsonList(shieldWind…Json, String::class.java)");     // Catch: Exception -> L56
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(r11), "showNotifyToast " + r10, new Object[0]);     // Catch: Exception -> L56
        r11.addShieldWindowName(r2);     // Catch: Exception -> L56
    L56:
        e = move-exception;
        e.printStackTrace();
        goto L59
    L47:
        r12 = "1";
        goto L52
    L49:
        if (r15 != 1) goto L51;
        r12 = "4";
        goto L52
    L51:
        r12 = "2";
        goto L52
    L70:
        return;
    L69:
        return;
    L68:
        return;
    L64:
        JSONObject r16 = com.yy.base.utils.json.a.f(r9);     // Catch: JSONException -> L31
        if (r16.has("scenes_black_and") == false) goto L12;
        String r13 = r16.optString("scenes_black_and");     // Catch: JSONException -> L31
    L62:
    L29:
        e = e;
        r10 = r13;
    L33:
        String r17 = null;
    L34:
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "payload %s", e, new Object[]{r9});
    L35:
        r3 = r17;
        goto L37
    L14:
        if (r16.has("push_type") == false) goto L17;
        r7 = r16.optInt("push_type");     // Catch: JSONException -> L29
    L17:
        if (r16.has("channel") == false) goto L21;
        JSONObject r14 = r16.optJSONObject("channel");     // Catch: JSONException -> L29
        if (r14 == null) goto L21;
        String r18 = r14.optString("goback");     // Catch: JSONException -> L29
        Intrinsics.checkNotNullExpressionValue(r18, "channelJson.optString(\"goback\")");     // Catch: JSONException -> L29
        r8 = r18;
    L21:
        String r19 = r16.optString("push_source");     // Catch: JSONException -> L29
    L27:
        e = e;
        r17 = r19;
        r10 = r13;
        goto L34
    L23:
        if (r16.has("display_front") == false) goto L25;
        this.a.a(r20, r19, r16.optBoolean("display_front"));     // Catch: JSONException -> L27
    L26:
        r17 = r19;
        r10 = r13;
        goto L35
    L25:
        this.a.a(r20, r19, false);     // Catch: JSONException -> L27
        goto L26
    L12:
        r13 = null;
    L31:
        e = e;
        r10 = null;
        goto L33
    L5:
        r6 = null;
        goto L6
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (com.yy.base.utils.s1.r(r6.l(), com.yy.base.utils.s1.k()) == true) goto L9;
        return null;
    L9:
        if (com.yy.base.g.t == false) goto L12;
        com.yy.base.logger.m.d("PushShowLimitManager.TAG", "msg is foreground shield: " + r6, new Object[0]);
        return null;
    L12:
        d(r6);
        return null;
    }
}
