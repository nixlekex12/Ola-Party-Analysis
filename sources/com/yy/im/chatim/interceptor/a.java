package com.yy.im.chatim.interceptor;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.im.base.data.c;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.d;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements d {

    @NotNull
    public static final C2556a b = null;

    @NotNull
    private final IMContext a;

    /* JADX INFO: renamed from: com.yy.im.chatim.interceptor.a$a, reason: collision with other inner class name */
    public static final class C2556a {
        private C2556a() {
        }

        public /* synthetic */ C2556a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C2556a(null);
    }

    public a(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
    }

    private final void c(ImMessageDBBean r4) {
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.getMsgType() != 19) goto L23;
        JSONObject r1 = com.yy.base.utils.json.a.f(r4.getReserve3());     // Catch: JSONException -> L18
        if (r1.has("gameId") == false) goto L24;
        String r0 = r1.optString("gameId");     // Catch: JSONException -> L18
        c0 r2 = ServiceManagerProxy.d();     // Catch: JSONException -> L18
        if (r2 == null) goto L14;
        i r3 = (i) r2.U(i.class);     // Catch: JSONException -> L18
        if (r3 == null) goto L14;
        GameInfo r5 = r3.getGameInfoByGid(r0);     // Catch: JSONException -> L18
    L15:
        if (r5 == null) goto L25;
        r4.setImageUrl(r5.getIconUrl());     // Catch: JSONException -> L18
        return;
    L25:
        return;
    L14:
        r5 = null;
        goto L15
    L24:
        return;
    L18:
        e = move-exception;
        m.e("GameMsgInterceptor", e);
        return;
    }

    @Override // com.yy.im.chatim.d
    public void a(@NotNull List<c> r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r2, "imList");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        d.a.a(this, r2, r3);
        c(r3.a());
    }

    @Override // com.yy.im.chatim.d
    public void b(@NotNull List<c> r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "imList");
        if (this.a.isDestroy() == false) goto L5;
        return;
    L5:
        this.a.p().sg();
    }
}
