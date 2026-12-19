package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.im.model.DigestData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class l0 extends com.yy.im.parse.a {

    @NotNull
    private com.yy.im.parse.b a;

    public l0(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void b(String r0, Ref$ObjectRef r1, String r2, Ref$ObjectRef r3, Ref$ObjectRef r4) {
        d(r0, r1, r2, r3, r4);
    }

    private final com.yy.hiyo.im.base.data.f c(com.yy.hiyo.im.base.o r14) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r1 = r14.t();
        boolean r3 = true;
        if (r1 != null) goto L5;
    L7:
        r3 = false;
    L8:
        if (r3 == false) goto L19;
        JSONArray r2 = r1.optJSONArray("friends");
        if (r2 == null) goto L22;
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        int r6 = r2.length();
        int r7 = 0;
    L12:
        if (r7 >= r6) goto L14;
        String r8 = r2.getJSONObject(r7).optString("avatar");
        Intrinsics.checkNotNullExpressionValue(r8, "friends.getJSONObject(i).optString(\"avatar\")");
        r4.add(r8);
        String r9 = r2.getJSONObject(r7).optString("nick");
        Intrinsics.checkNotNullExpressionValue(r9, "friends.getJSONObject(i).optString(\"nick\")");
        r5.add(new com.yy.appbase.data.e(r9, r2.getJSONObject(r7).optLong("uid"), r2.getJSONObject(r7).optInt("type")));
        r7 = r7 + 1;
        goto L12
    L14:
        DigestData r10 = new DigestData();
        r10.setTs(r14.l());
        r10.setContent(r14.g());
        r10.setInviteAvatar(com.yy.base.utils.json.a.o(r4));
        r10.setInviteFriendData(com.yy.base.utils.json.a.o(r5));
        r10.setType(10);
        JSONObject r11 = com.yy.base.utils.json.a.f(r14.h());
        if (r11.has("appjump") == false) goto L17;
        r10.setJumpUrl(com.yy.base.utils.t1.a(r11.optJSONObject("appjump").optString(RemoteMessageConst.Notification.URL), "backToAddFriend", "false"));
    L17:
        r0.k(com.yy.base.utils.json.a.o(r10)).j(r14.l()).z0(r14.l()).y0(false).D(com.yy.base.utils.p1.P(r14.m())).B0(r14.n()).E(42).l(17).K0(r14.b());
        return r0;
    L22:
        return null;
    L19:
        return null;
    L5:
        if (r1.has("friends") != true) goto L7;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void d(String r3, Ref$ObjectRef r4, String r5, Ref$ObjectRef r6, Ref$ObjectRef r7) {
        Intrinsics.checkNotNullParameter(r4, "$avatar");
        Intrinsics.checkNotNullParameter(r6, "$url");
        Intrinsics.checkNotNullParameter(r7, "$pushSource");
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.w;
        Bundle r1 = new Bundle();
        r1.putString(RemoteMessageConst.Notification.CONTENT, r3);
        r1.putString("avatar", (String) r4.element);
        r1.putString("title", r5);
        r1.putString(RemoteMessageConst.Notification.URL, (String) r6.element);
        r1.putString("push_source", (String) r7.element);
        r0.obj = r1;
        com.yy.framework.core.v.r().v(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.String] */
    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r13) {
        Intrinsics.checkNotNullParameter(r13, "item");
        com.yy.base.logger.m.l("MsgInnerFriendInvite", r13.toString(), new Object[0]);
        String r2 = r13.h();     // Catch: Exception -> L28
        final Ref$ObjectRef r11 = new Ref$ObjectRef();     // Catch: Exception -> L28
        JSONObject r4 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L28
        r11.element = r4.optString("push_source");     // Catch: Exception -> L28
        boolean r7 = true;
        if (com.yy.base.g.t == true) goto L12;
        if (r2 != null) goto L7;
    L10:
        if (r7 == true) goto L26;
        this.a.a(r13, (String) r11.element, false);     // Catch: Exception -> L28
    L26:
        return c(r13);
    L7:
        if (r2.length() == 0) goto L10;
        r7 = false;
        goto L10
    L12:
        JSONObject r3 = r13.t();     // Catch: Exception -> L28
        final Ref$ObjectRef r10 = new Ref$ObjectRef();     // Catch: Exception -> L28
        r10.element = "";     // Catch: Exception -> L28
        final Ref$ObjectRef r8 = new Ref$ObjectRef();     // Catch: Exception -> L28
        r8.element = "";     // Catch: Exception -> L28
        if (r4.has("appjump") == false) goto L16;
        ?? r0 = r4.optJSONObject("appjump").optString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r0, "appJump.optString(\"url\")");     // Catch: Exception -> L28
        r10.element = r0;     // Catch: Exception -> L28
    L16:
        if (r3 != null) goto L18;
    L20:
        r7 = false;
    L21:
        if (r7 == false) goto L25;
        JSONArray r1 = r3.optJSONArray("friends");     // Catch: Exception -> L28
        if (r1 == null) goto L25;
        ?? r5 = r1.getJSONObject(0).optString("avatar");     // Catch: Exception -> L28
        Intrinsics.checkNotNullExpressionValue(r5, "friends.getJSONObject(0).optString(\"avatar\")");     // Catch: Exception -> L28
        r8.element = r5;     // Catch: Exception -> L28
    L25:
        final String r9 = r13.i();     // Catch: Exception -> L28
        final String r12 = r13.g();     // Catch: Exception -> L28
        com.yy.base.taskexecutor.u.W(new k0(r12, r8, r9, r10, r11));     // Catch: Exception -> L28
        goto L26
    L18:
        if (r3.has("friends") != true) goto L20;
    L28:
        e = move-exception;
        com.yy.base.logger.m.e("MsgInnerFriendInvite", e);
        return null;
    }
}
