package com.yy.im.parse.item;

import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.im.model.DigestData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.ihago.bbs.srv.entity.PostSecType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class s extends com.yy.im.parse.a {

    @NotNull
    private com.yy.im.parse.b a;

    public s(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void b(com.yy.hiyo.im.base.o r0, Ref$ObjectRef r1, String r2) {
        c(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(com.yy.hiyo.im.base.o r4, Ref$ObjectRef r5, String r6) {
        Intrinsics.checkNotNullParameter(r5, "$postId");
        Intrinsics.checkNotNullParameter(r6, "$pushSource");
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_BBS_TYPE;
        Bundle r1 = new Bundle();
        r1.putString(RemoteMessageConst.Notification.CONTENT, r4.g());
        JSONObject r2 = r4.t();
        if (r2 == null) goto L5;
        String r3 = r2.getString("avatar");
    L6:
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r1.putString("avatar", r3);
        r1.putString("title", r4.i());
        r1.putString("postid", (String) r5.element);
        r1.putInt("jumpType", 1);
        r1.putString("push_source", r6);
        r0.obj = r1;
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        r3 = null;
        goto L6
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@Nullable final com.yy.hiyo.im.base.o r11) {
        if (r11 != null) goto L6;
        return null;
    L6:
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r4 = com.yy.base.utils.json.a.f(r11.h());     // Catch: Exception -> L39
        JSONObject r5 = r11.t();     // Catch: Exception -> L39
        boolean r6 = true;
        if (r4 != null) goto L11;
    L13:
        r6 = false;
    L15:
        if (r6 == false) goto L18;
        if (r5 == null) goto L18;
        DigestData r7 = (DigestData) com.yy.base.utils.json.a.j(r4.getString("post"), DigestData.class);     // Catch: Exception -> L39
        r7.setAvatar(r5.getString("avatar"));     // Catch: Exception -> L39
        r7.setInfo(r5.getString(RemoteMessageConst.Notification.URL));     // Catch: Exception -> L39
        r7.setNick(r5.getString("nick"));     // Catch: Exception -> L39
        r7.setContent(r11.g());     // Catch: Exception -> L39
        r7.setPtype(PostSecType.POST_SEC_TYPE_IMAGES.getValue());     // Catch: Exception -> L39
        r7.setTs(r11.l());     // Catch: Exception -> L39
        r3.k(com.yy.base.utils.json.a.o(r7)).j(r11.l()).z0(r11.l()).y0(false).D(com.yy.base.utils.p1.P(r11.m())).B0(r11.n()).E(42).K0(r11.b());     // Catch: Exception -> L39
    L18:
        String r8 = r11.h();     // Catch: Exception -> L39
        JSONObject r9 = com.yy.base.utils.json.a.f(r8);     // Catch: Exception -> L39
        Intrinsics.checkNotNullExpressionValue(r9, "obtainJSONObject(payloadString)");     // Catch: Exception -> L39
        final String r10 = r9.optString("push_source");     // Catch: Exception -> L39
        Intrinsics.checkNotNullExpressionValue(r10, "pushPayloadJson.optString(\"push_source\")");     // Catch: Exception -> L39
        if (com.yy.base.g.t == true) goto L27;
        if (TextUtils.isEmpty(r8) == false) goto L23;
    L41:
        return r3;
    L23:
        if (r9.has("display_front") == false) goto L25;
        boolean r0 = r9.optBoolean("display_front");     // Catch: Exception -> L39
        this.a.a(r11, r10, r0);     // Catch: Exception -> L39
        goto L41
    L25:
        this.a.a(r11, r10, false);     // Catch: Exception -> L39
        goto L41
    L27:
        if (com.yy.im.utils.a.a() == false) goto L30;
        com.yy.im.utils.a.b(false);     // Catch: Exception -> L39
        return r3;
    L30:
        final Ref$ObjectRef r1 = new Ref$ObjectRef();     // Catch: Exception -> L39
        r1.element = "";     // Catch: Exception -> L39
        if (r9.has("appjump") == false) goto L37;
        JSONObject r2 = r9.getJSONObject("appjump");     // Catch: Exception -> L39
        if (r2.has(RemoteMessageConst.Notification.URL) == false) goto L37;
        ?? r12 = Uri.parse(r2.getString(RemoteMessageConst.Notification.URL)).getQueryParameter("postId");     // Catch: Exception -> L39
        if (r12 == 0) goto L37;
        r1.element = r12;     // Catch: Exception -> L39
    L37:
        com.yy.base.taskexecutor.u.W(new r(r11, r1, r10));     // Catch: Exception -> L39
        goto L41
    L11:
        if (r4.has("post") != true) goto L13;
    L39:
        e = move-exception;
        com.yy.base.logger.m.e("", e);
        goto L41
    }
}
