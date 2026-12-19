package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.home.PageType;
import java.util.ArrayList;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class MsgInnerRadioChannelNotify extends com.yy.im.parse.a {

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

    public MsgInnerRadioChannelNotify(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "parseCtlCallback");
        this.a = r2;
        LazyThreadSafetyMode r3 = LazyThreadSafetyMode.NONE;
        this.b = kotlin.k.a(r3, MsgInnerRadioChannelNotify$forbiddenWindowList$2.INSTANCE);
        this.c = kotlin.k.a(r3, MsgInnerRadioChannelNotify$forbiddenHomeTabList$2.INSTANCE);
    }

    private final ArrayList<PageType> b() {
        return (ArrayList) this.c.getValue();
    }

    private final ArrayList<String> c() {
        return (ArrayList) this.b.getValue();
    }

    private final void d(com.yy.hiyo.im.base.o r10) {
        String r1 = r10.h();
        JSONObject r3 = null;
        if (r1 != null) goto L33;
        String r4 = null;
    L16:
        Pair<JSONObject, JSONObject> r11 = com.yy.hiyo.im.p.c(r10);
        if (r11 == null) goto L19;
        r3 = (JSONObject) r11.first;
    L19:
        if (r3 == null) goto L35;
        JSONObject r12 = r3.optJSONObject("radio");
        if (r12 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue(r12, "nodeJSONObject");
        if (com.yy.base.g.t == false) goto L37;
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r2 = new NotifyPushToastInfo();
        r2.setPushType(5);
        r2.setImgUrl(r12.optString("avatar"));
        r2.setPushTittle(r12.optString("title"));
        r2.setPushContent(r12.optString(RemoteMessageConst.Notification.CONTENT));
        r2.setButtonText(com.yy.base.utils.x0.k(R.string.btn_invite_to_channel_toast_enter));
        r2.setJumpType(4);
        long r5 = r12.optLong("type");
        r2.setExt("cid", r12.optString("cid"));
        if (r5 != 1) goto L27;
        String r13 = "6";
    L28:
        r2.setExt(RemoteMessageConst.FROM, r13);
        r2.addShieldWindowName(c());
        r2.addShieldHomeTab(b());
        Bundle r14 = new Bundle(2);
        r14.putSerializable("base_toast_info_type", r2);
        r14.putString("push_source", r4);
        r0.setData(r14);
        com.yy.framework.core.v.r().v(r0);
        return;
    L27:
        r13 = "5";
        goto L28
    L37:
        return;
    L36:
        return;
    L35:
        return;
    L33:
        JSONObject r6 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L12
        r4 = r6.optString("push_source");     // Catch: JSONException -> L12
    L10:
        e = e;
    L14:
        com.yy.base.logger.m.e("IImMsgParse", e);
        goto L16
    L6:
        if (r6.has("display_front") == false) goto L8;
        this.a.a(r10, r4, r6.optBoolean("display_front"));     // Catch: JSONException -> L10
    L30:
        goto L16
    L8:
        this.a.a(r10, r4, false);     // Catch: JSONException -> L10
    L12:
        e = e;
        r4 = null;
        goto L14
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable com.yy.hiyo.im.base.o r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        d(r2);
        return null;
    }
}
