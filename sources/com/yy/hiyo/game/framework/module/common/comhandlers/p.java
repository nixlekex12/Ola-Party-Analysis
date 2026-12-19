package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class p implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.framework.core.player.u a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> {
        final /* synthetic */ p a;
        final /* synthetic */ String b;
        final /* synthetic */ IComGameCallAppCallBack c;

        b(p r1, String r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public static /* synthetic */ void d(com.yy.hiyo.wallet.base.pay.bean.c r0, p r1, String r2, IComGameCallAppCallBack r3) {
            f(r0, r1, r2, r3);
        }

        private static final void f(com.yy.hiyo.wallet.base.pay.bean.c r16, p r17, String r18, IComGameCallAppCallBack r19) {
            Intrinsics.checkNotNullParameter(r17, "this$0");
            Intrinsics.checkNotNullParameter(r19, "$callAppCallBack");
            if (r16 != null) goto L5;
            Intrinsics.checkNotNullExpressionValue(r18, "gid");
            String r0 = p.b(r17, new Object[]{"code", 1, RemoteMessageConst.MessageBody.MSG, "success but recharge info is null", "gameId", r18});
        L6:
            r19.callGame(r0);
            return;
        L5:
            Intrinsics.checkNotNullExpressionValue(r18, "gid");
            String r3 = r16.e();
            Intrinsics.checkNotNullExpressionValue(r3, "data.chOrderId");
            r0 = p.b(r17, new Object[]{"code", 1, RemoteMessageConst.MessageBody.MSG, "success", "gameId", r18, "amount", Double.valueOf(r16.b()), "currencyType", Integer.valueOf(r16.h()), "currencyAmount", Long.valueOf(r16.g()), "orderId", r3});
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.pay.bean.c r1) {
            e(r1);
        }

        public void e(@Nullable final com.yy.hiyo.wallet.base.pay.bean.c r5) {
            final p r0 = this.a;
            final String r1 = this.b;
            final IComGameCallAppCallBack r2 = this.c;
            com.yy.base.taskexecutor.u.q(new q(r5, r0, r1, r2));
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            this.c.callGame(p.b(this.a, new Object[]{"code", Integer.valueOf(r6), RemoteMessageConst.MessageBody.MSG, r7}));
        }
    }

    static {
        b = new a(null);
    }

    public p(@NotNull com.yy.hiyo.game.framework.core.player.u r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(String r0, p r1, IComGameCallAppCallBack r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ String b(p r0, Object... r1) {
        return r0.c(r1);
    }

    private final String c(Object... r8) {
        if (r8.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L10;
        return "{}";
    L10:
        if ((r8.length % 2) != 0) goto L12;
        boolean r1 = true;
    L13:
        if (r1 == false) goto L24;
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L20
        int r4 = 0;
    L16:
        if (r4 >= (r8.length - 1)) goto L18;
        r2.put(r8[r4].toString(), r8[r4 + 1]);     // Catch: JSONException -> L20
        r4 = r4 + 2;     // Catch: JSONException -> L20
        goto L16
    L18:
        String r9 = r2.toString();     // Catch: JSONException -> L20
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.toString()");     // Catch: JSONException -> L20
        return r9;
    L20:
        e = move-exception;
        com.yy.base.logger.m.c("GameRechargeHandler", "formatJson", e, new Object[0]);
        return "{}";
    L24:
        throw new IllegalArgumentException("format json params is illegal".toString());
    L12:
        r1 = false;
        goto L13
    L5:
        r0 = false;
        goto L7
    }

    private final void d(final String r2, final IComGameCallAppCallBack r3) {
        com.yy.base.taskexecutor.u.q(new o(r2, this, r3));
    }

    private static final void e(String r9, p r10, IComGameCallAppCallBack r11) {
        Intrinsics.checkNotNullParameter(r9, "$reqJson");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$callAppCallBack");
        JSONObject r0 = new JSONObject(r9);
        String r1 = r0.optString("gameId");
        if (r0.has(RemoteMessageConst.FROM) == false) goto L5;
        int r2 = r0.optInt(RemoteMessageConst.FROM);
    L6:
        if (r2 > 0) goto L8;
        r2 = 2;
    L8:
        int r3 = r0.optInt("pointX", 0);
        int r5 = r0.optInt("pointY", 0);
        boolean r4 = r0.optBoolean("crystalTab", false);
        b r6 = new b(r10, r1, r11);
        Message r12 = Message.obtain();
        Bundle r7 = new Bundle();
        r7.putString("gid", r1);
        if (TextUtils.isEmpty(r1) == false) goto L17;
        com.yy.hiyo.game.service.bean.j r8 = r10.a.s();
        if (r8 == null) goto L16;
        GameInfo r13 = r8.getGameInfo();
        if (r13 == null) goto L16;
        r1 = r13.gid;
        if (r1 != null) goto L17;
    L16:
        r1 = "";
    L17:
        r7.putString("gameId", r1);
        r7.putInt("fromType", r2);
        r7.putInt("point_x", r3);
        r7.putInt("point_y", r5);
        if (r0.has("actId") == false) goto L22;
        String r14 = r0.optString("actId");
        if (TextUtils.isEmpty(r14) == true) goto L22;
        r7.putString("actId", r14);
    L22:
        com.yy.hiyo.game.service.bean.j r15 = r10.a.s();
        com.yy.hiyo.channel.base.service.j r16 = null;
        if (r15 == null) goto L25;
        String r17 = r15.cid;
    L27:
        if (TextUtils.isEmpty(r17) == true) goto L35;
        r7.putString("roomId", r17);
        com.yy.appbase.service.c0 r18 = ServiceManagerProxy.d();
        if (r18 == null) goto L33;
        com.yy.hiyo.channel.base.l r19 = (com.yy.hiyo.channel.base.l) r18.U(com.yy.hiyo.channel.base.l.class);
        if (r19 == null) goto L33;
        r16 = r19.tm(r17);
    L33:
        if (r16 == null) goto L35;
        ChannelDefine.a(r16.R2().yf().mode);
        r7.putInt("plugin_type", r16.R2().yf().mode);
        r7.putBoolean("is_on_seat", r16.T2().W8());
    L35:
        r7.putBoolean("crystal_tab", r4);
        r12.setData(r7);
        r12.what = com.yy.appbase.a.a;
        r12.obj = r6;
        com.yy.framework.core.v.r().v(r12);
        return;
    L25:
        r17 = null;
        goto L27
    L5:
        r2 = 0;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        d((String) r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.recharge;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.rechargeCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.recharge";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.recharge.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
