package com.yy.im.parse.item;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.im.model.DigestData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.ihago.bbs.srv.entity.PostSecType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class z extends com.yy.im.parse.a {

    @NotNull
    private com.yy.im.parse.b a;

    public z(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    public static /* synthetic */ void b(Ref$ObjectRef r0, String r1, Ref$ObjectRef r2, String r3, String r4) {
        d(r0, r1, r2, r3, r4);
    }

    private final com.yy.hiyo.im.base.data.f c(com.yy.hiyo.im.base.o r6) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r1 = r6.t();
        DigestData r2 = new DigestData();
        String r3 = "";
        if (r1 == null) goto L6;
        String r4 = r1.optString("avatar");
        if (r4 == null) goto L6;
    L7:
        r2.setAvatar(r4);
        if (r1 == null) goto L11;
        String r5 = r1.optString("jump_url");
        if (r5 == null) goto L11;
    L12:
        r2.setInfo(r5);
        if (r1 == null) goto L16;
        String r7 = r1.optString("title");
        if (r7 == null) goto L16;
    L17:
        r2.setNick(r7);
        if (r1 == null) goto L23;
        String r8 = r1.optString(RemoteMessageConst.Notification.CONTENT);
        if (r8 == null) goto L23;
        r3 = r8;
    L23:
        r2.setContent(r3);
        r2.setPtype(PostSecType.POST_SEC_TYPE_IMAGES.getValue());
        r2.setTs(r6.l());
        String r9 = r2.getNick();
        boolean r10 = true;
        if (r9 != null) goto L26;
    L29:
        boolean r11 = true;
    L30:
        if (r11 == true) goto L38;
        String r12 = r2.getContent();
        if (r12 != null) goto L34;
    L37:
        if (r10 == true) goto L38;
    L39:
        r0.k(com.yy.base.utils.json.a.o(r2)).j(r6.l()).z0(r6.l()).y0(false).D(com.yy.base.utils.p1.P(r6.m())).B0(r6.n()).E(42).K0(r6.b());
        Intrinsics.checkNotNullExpressionValue(r0, "messageBuilder");
        return r0;
    L34:
        if (r12.length() == 0) goto L37;
        r10 = false;
    L38:
        r2.setNick(r6.i());
        r2.setContent(r6.g());
        goto L39
    L26:
        if (r9.length() == 0) goto L29;
        r11 = false;
    L16:
        r7 = "";
    L11:
        r5 = "";
    L6:
        r4 = "";
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void d(Ref$ObjectRef r3, String r4, Ref$ObjectRef r5, String r6, String r7) {
        Intrinsics.checkNotNullParameter(r3, "$content");
        Intrinsics.checkNotNullParameter(r5, "$title");
        Intrinsics.checkNotNullParameter(r7, "$pushSource");
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.v;
        Bundle r1 = new Bundle();
        r1.putString(RemoteMessageConst.Notification.CONTENT, (String) r3.element);
        r1.putString("avatar", r4);
        r1.putString("title", (String) r5.element);
        r1.putString(RemoteMessageConst.Notification.URL, r6);
        r1.putString("push_source", r7);
        r0.obj = r1;
        com.yy.framework.core.v.r().v(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r13) {
        Intrinsics.checkNotNullParameter(r13, "item");
        boolean r1 = false;
        com.yy.base.logger.m.d("MsgInnerCertification", r13.toString(), new Object[0]);
        String r2 = r13.h();     // Catch: Exception -> L45
        final String r11 = com.yy.base.utils.json.a.f(r2).optString("push_source");     // Catch: Exception -> L45
        Intrinsics.checkNotNullExpressionValue(r11, "pushPayloadJson.optString(\"push_source\")");     // Catch: Exception -> L45
        boolean r5 = true;
        if (com.yy.base.g.t == true) goto L12;
        if (r2 != null) goto L7;
    L10:
        if (r5 == true) goto L43;
        this.a.a(r13, r11, false);     // Catch: Exception -> L45
    L43:
        return c(r13);
    L7:
        if (r2.length() == 0) goto L10;
        r5 = false;
        goto L10
    L12:
        JSONObject r3 = r13.t();     // Catch: Exception -> L45
        final Ref$ObjectRef r7 = new Ref$ObjectRef();     // Catch: Exception -> L45
        if (r3 == null) goto L15;
        T r4 = r3.optString(RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L45
    L16:
        r7.element = r4;     // Catch: Exception -> L45
        final Ref$ObjectRef r9 = new Ref$ObjectRef();     // Catch: Exception -> L45
        if (r3 == null) goto L19;
        T r6 = r3.optString("title");     // Catch: Exception -> L45
    L20:
        r9.element = r6;     // Catch: Exception -> L45
        if (r3 == null) goto L23;
        final String r10 = r3.optString("jump_url");     // Catch: Exception -> L45
    L24:
        if (r3 == null) goto L26;
        final String r8 = r3.optString("avatar");     // Catch: Exception -> L45
    L27:
        CharSequence r12 = (CharSequence) r9.element;     // Catch: Exception -> L45
        if (r12 != null) goto L30;
    L33:
        boolean r14 = true;
    L34:
        if (r14 == true) goto L41;
        CharSequence r15 = (CharSequence) r7.element;     // Catch: Exception -> L45
        if (r15 != null) goto L38;
    L39:
        r1 = true;
    L40:
        if (r1 == true) goto L41;
    L42:
        com.yy.base.taskexecutor.u.W(new y(r7, r8, r9, r10, r11));     // Catch: Exception -> L45
        goto L43
    L38:
        if (r15.length() != 0) goto L40;
    L41:
        r9.element = r13.i();     // Catch: Exception -> L45
        r7.element = r13.g();     // Catch: Exception -> L45
        goto L42
    L30:
        if (r12.length() == 0) goto L33;
        r14 = false;
        goto L34
    L26:
        r8 = null;
        goto L27
    L23:
        r10 = null;
        goto L24
    L19:
        r6 = 0;
        goto L20
    L15:
        r4 = 0;
    L45:
        e = move-exception;
        com.yy.base.logger.m.e("MsgInnerCertification", e);
        return null;
    }
}
