package com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import com.yy.hiyo.game.framework.core.base.GameMvpContext;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.proto.r;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameRpcProxyPresent extends BaseGamePresenter implements t {

    @NotNull
    private final ConcurrentHashMap<Long, com.yy.hiyo.proto.a<byte[]>> i;

    public static final class a implements IGameCallAppHandler {

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy.GameRpcProxyPresent$a$a, reason: collision with other inner class name */
        public static final class C1838a extends com.yy.hiyo.proto.callback.b<byte[]> {
            final /* synthetic */ IComGameCallAppCallBack d;
            final /* synthetic */ GameRpcProxyReq f;

            C1838a(IComGameCallAppCallBack r1, GameRpcProxyReq r2) {
                this.d = r1;
                this.f = r2;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public /* bridge */ /* synthetic */ void e(byte[] r1) {
                j(r1);
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean f(boolean r3, @Nullable String r4, int r5) {
                GameRpcProxyRes r6 = new GameRpcProxyRes();
                r6.setCode(-3);
                r6.setMsg("send data error, code: " + r5 + ", reason: " + r4);
                this.d.callGame(r6);
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.b
            public boolean g(boolean r2) {
                GameRpcProxyRes r3 = new GameRpcProxyRes();
                r3.setCode(-2);
                r3.setMsg("send data timeout");
                this.d.callGame(r3);
                return false;
            }

            @Override // com.yy.hiyo.proto.callback.g
            public boolean g0() {
                return false;
            }

            public void j(@Nullable byte[] r4) {
                GameRpcProxyRes r0 = new GameRpcProxyRes();
                GameRpcProxyReq r1 = this.f;
                r0.setCode(0);
                r0.setSName(r1.getSName());
                r0.setMethodName(r1.getMethodName());
                r0.setData(com.yy.base.utils.b.f(r4, 2));
                this.d.callGame(r0);
            }
        }

        public a() {
        }

        public static /* synthetic */ void a(Object r0, a r1, IComGameCallAppCallBack r2) {
            b(r0, r1, r2);
        }

        private static final void b(Object r4, a r5, IComGameCallAppCallBack r6) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$callback");
            GameRpcProxyReq r7 = (GameRpcProxyReq) com.yy.base.utils.json.a.j((String) r4, GameRpcProxyReq.class);
            String r8 = com.yy.appbase.extensions.b.a(r5);
            StringBuilder r0 = new StringBuilder();
            r0.append("透传请求 sname=");
            String r1 = null;
            if (r7 == null) goto L5;
            String r2 = r7.getSName();
        L6:
            r0.append(r2);
            r0.append(", methodName =");
            if (r7 == null) goto L9;
            r1 = r7.getMethodName();
        L9:
            r0.append(r1);
            m.b(r8, r0.toString(), new Object[0]);
            r r9 = r.o();
            String r3 = r7.getSName();
            String r10 = "";
            if (r3 != null) goto L12;
            r3 = "";
        L12:
            String r11 = r7.getMethodName();
            if (r11 == null) goto L16;
            r10 = r11;
        L16:
            r9.L(r3, r10, com.yy.base.utils.b.a(r7.getData(), 2), new C1838a(r6, r7));
            return;
        L5:
            r2 = null;
            goto L6
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(final E r2, @NotNull final IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            if ((r2 instanceof String) == false) goto L6;
            u.q(new com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy.a(r2, this, r3));
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "hg.bizGateWayReq";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getTypeCallback() {
            return "hg.bizGateWayReq.callback";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return true;
        }
    }

    public final class b implements IGameCallAppHandler {
        final /* synthetic */ GameRpcProxyPresent a;

        public static final class a extends com.yy.hiyo.proto.a<byte[]> {
            final /* synthetic */ String a;
            final /* synthetic */ GameRpcProxyPresent b;
            final /* synthetic */ long c;

            a(String r1, GameRpcProxyPresent r2, long r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.proto.a
            public /* bridge */ /* synthetic */ void a(byte[] r1, com.yy.hiyo.proto.a.C2251a r2) {
                b(r1, r2);
            }

            public void b(@NotNull byte[] r5, @NotNull com.yy.hiyo.proto.a.C2251a r6) {
                Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r6, "extra");
                GameRpcProxyNotify r7 = new GameRpcProxyNotify();
                String r0 = this.a;
                long r1 = this.c;
                String r8 = com.yy.base.utils.b.f(r5, 2);
                Intrinsics.checkNotNullExpressionValue(r8, "encodeToString(data, Base64Utils.NO_WRAP)");
                r7.setData(r8);
                Intrinsics.checkNotNullExpressionValue(r0, "sName");
                r7.setSName(r0);
                r7.setListenerId(r1);
                this.b.Ye().a(r7, AppNotifyGameDefine.NotifyGameRpcNotify);
            }

            @Override // com.yy.hiyo.proto.notify.b
            public boolean g0() {
                return false;
            }

            @Override // com.yy.hiyo.proto.notify.b
            @NotNull
            public String h1() {
                String r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r0, "sName");
                return r0;
            }

            @Override // com.yy.hiyo.proto.a, com.yy.hiyo.proto.notify.b
            public boolean od() {
                return true;
            }
        }

        public b(GameRpcProxyPresent r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(Object r0, GameRpcProxyPresent r1) {
            b(r0, r1);
        }

        private static final void b(Object r3, GameRpcProxyPresent r4) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            JSONObject r0 = new JSONObject((String) r3);
            String r5 = r0.optString("sName");
            long r1 = r0.optLong("listenerId");
            if (p1.G(r5) == false) goto L6;
            a r2 = new a(r5, r4, r1);
            Long r6 = Long.valueOf(r1);
            r4.kf().put(r6, r2);
            r.o().C(r2);
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            if ((r2 instanceof String) == false) goto L6;
            final GameRpcProxyPresent r4 = this.a;
            u.q(new com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy.b(r2, r4));
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "hg.registerBizWebNotify";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return false;
        }
    }

    public final class c implements IGameCallAppHandler {
        final /* synthetic */ GameRpcProxyPresent a;

        public c(GameRpcProxyPresent r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(Object r0, GameRpcProxyPresent r1) {
            b(r0, r1);
        }

        private static final void b(Object r3, GameRpcProxyPresent r4) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            JSONObject r0 = new JSONObject((String) r3);
            String r5 = r0.optString("sName");
            long r1 = r0.optLong("listenerId");
            if (p1.G(r5) == false) goto L9;
            com.yy.hiyo.proto.a<byte[]> r6 = r4.kf().get(Long.valueOf(r1));
            if (r6 == null) goto L7;
            r.o().T(r6);
        L7:
            r4.kf().remove(Long.valueOf(r1));
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
            Intrinsics.checkNotNullParameter(r3, "callback");
            if ((r2 instanceof String) == false) goto L6;
            final GameRpcProxyPresent r4 = this.a;
            u.q(new com.yy.hiyo.game.framework.module.common.comhandlers.gamerpcproxy.c(r2, r4));
            return;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEvent() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public CocosProxyType getEventCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public int getPriority() {
            return IGameCallAppHandler.DefaultImpls.getPriority(this);
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @NotNull
        public String getType() {
            return "hg.unRegisterBizWebNotify";
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        @Nullable
        public String getTypeCallback() {
            return null;
        }

        @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
        public boolean isBypass() {
            return false;
        }
    }

    public GameRpcProxyPresent() {
        this.i = new ConcurrentHashMap();
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new a(), new b(this), new c(this)};
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter
    public void hf(@NotNull GameMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.hf(r2);
        z.i().p(com.yy.appbase.notify.a.v, this);
        z.i().p(com.yy.appbase.notify.a.w, this);
    }

    @NotNull
    public final ConcurrentHashMap<Long, com.yy.hiyo.proto.a<byte[]>> kf() {
        return this.i;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        int r4 = r3.a;
        if (r4 != com.yy.appbase.notify.a.w) goto L7;
        JSONObject r5 = new JSONObject();
        int r0 = -1;
    L5:
        r5.put("connect", r0);
        Ye().a(r5.toString(), AppNotifyGameDefine.WebSocketChangeNotify);
        return;
    L7:
        if (r4 != com.yy.appbase.notify.a.v) goto L10;
        r5 = new JSONObject();
        r0 = 0;
        goto L5
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Iterator<Map.Entry<Long, com.yy.hiyo.proto.a<byte[]>>> r0 = this.i.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<Long, com.yy.hiyo.proto.a<byte[]>> r1 = r0.next();
        r.o().T(r1.getValue());
        goto L4
    L6:
        this.i.clear();
        z.i().t(com.yy.appbase.notify.a.w, this);
        z.i().t(com.yy.appbase.notify.a.v, this);
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        hf((GameMvpContext) r1);
    }
}
