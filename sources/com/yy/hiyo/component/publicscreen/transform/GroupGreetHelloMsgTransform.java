package com.yy.hiyo.component.publicscreen.transform;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetHelloMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GroupGreetHelloMsgTransform extends d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public GroupGreetHelloMsgTransform() {
    }

    private final void g(String r9, final GroupGreetHelloMsg r10) {
        List<MsgSection> r1 = r10.getSections();
        if (r1 != null) goto L5;
        return;
    L5:
        if ((!r1.isEmpty()) == true) goto L15;
        return;
    L15:
        Iterator<MsgSection> r2 = r1.iterator();     // Catch: JSONException -> L12
    L9:
        if (r2.hasNext() == false) goto L21;
        String r4 = r2.next().getContent();     // Catch: JSONException -> L12
        com.yy.base.logger.m.l("GroupGreetHelloMsgTransform", "hide sys msg content:%s", new Object[]{r4});     // Catch: JSONException -> L12
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L12
        r10.memberUid = r5.optLong("member_uid", 0);     // Catch: JSONException -> L12
        r10.nickName = r5.optString("nick");     // Catch: JSONException -> L12
        r10.content = r5.optString(RemoteMessageConst.Notification.CONTENT, "");     // Catch: JSONException -> L12
        r10.title = r5.optString("title", "");     // Catch: JSONException -> L12
        List<Integer> r6 = com.yy.base.utils.json.a.i(r5.optString("label_ids"), Integer.TYPE);     // Catch: JSONException -> L12
        com.yy.base.logger.m.l("GroupGreetHelloMsgTransform", "labelIds = " + r6, new Object[0]);     // Catch: JSONException -> L12
        com.yy.hiyo.user.base.a r7 = (com.yy.hiyo.user.base.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.a.class);     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "labelIds");     // Catch: JSONException -> L12
        r7.gA(r6, new GroupGreetHelloMsgTransform$transformContent$1(r10));     // Catch: JSONException -> L12
        goto L9
    L21:
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("GroupGreetHelloMsgTransform", "parse hide msg exception!!!content", new Object[0]);
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        GroupGreetHelloMsg r0 = new GroupGreetHelloMsg(r3);
        g(r2, r0);
        return r0;
    }
}
