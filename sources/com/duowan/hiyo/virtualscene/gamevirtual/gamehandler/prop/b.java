package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import com.yy.hiyo.wallet.base.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop.b$b, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC0290b implements Runnable {
        final /* synthetic */ String a;

        public RunnableC0290b(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JSONObject r0 = com.yy.base.utils.json.a.f(this.a);
            JSONObject r1 = r0.getJSONObject("giftData");
            long r6 = r0.optLong("sendUid");
            ArrayList r8 = new ArrayList();
            JSONArray r2 = r0.optJSONArray("recvUids");
            if (r2 == null) goto L7;
            Intrinsics.checkNotNullExpressionValue(r2, "optJSONArray(\"recvUids\")");
            int r3 = r2.length();
            int r4 = 0;
        L5:
            if (r4 >= r3) goto L7;
            r8.add(Long.valueOf(r2.getLong(r4)));
            r4 = r4 + 1;
        L7:
            if (r1 == null) goto L11;
            k r5 = (k) ServiceManagerProxy.c().U(k.class);
            if (r5 == null) goto L14;
            Intrinsics.checkNotNullExpressionValue(r5, "getService(IGiftService::class.java)");
            r5.Zb(r1.toString(), new c(r5, this.a, r6, r8));
            return;
        L14:
            return;
        L11:
            m.d("GameMulPropAnimFinishHandler", "giftData is empty " + this.a, new Object[0]);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ k a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ List<Long> d;

        c(k r1, String r2, long r3, List<Long> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.d("GameMulPropAnimFinishHandler", "onFail giftData is empty " + this.b, new Object[0]);
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.gift.bean.d r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 == null) goto L5;
            k r6 = this.a;
            com.yy.hiyo.wallet.base.revenue.gift.bean.d.b r7 = r4.c();
            Intrinsics.checkNotNullExpressionValue(r7, "data.builder");
            com.yy.hiyo.wallet.base.revenue.gift.bean.c r0 = new com.yy.hiyo.wallet.base.revenue.gift.bean.c(r7);
            long r1 = this.c;
            List<Long> r8 = this.d;
            r0.G(r1);
            r0.F(r8);
            r6.Up(r0);
            return;
        L5:
            m.d("GameMulPropAnimFinishHandler", "onSuccess giftData is empty " + this.b, new Object[0]);
        }
    }

    static {
        c = new a(null);
    }

    public b(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    private final void b(int r2, String r3, IComGameCallAppCallBack r4) {
        r4.callGame(JsonParam.Companion.b(r2, r3));
    }

    private final void c(IComGameCallAppCallBack r3) {
        r3.callGame(JsonParam.Companion.c(""));
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r12, @NotNull IComGameCallAppCallBack r13) {
        Intrinsics.checkNotNullParameter(r12, "reqJson");
        Intrinsics.checkNotNullParameter(r13, "callback");
        if (this.b.isDestroy() == false) goto L7;
        m.d("GameMulPropAnimFinishHandler", "isDestroy", new Object[0]);
        return;
    L7:
        if (TextUtils.isEmpty(r12) == false) goto L28;
        b(-1, "paramJson is empty", r13);
        return;
    L28:
    L25:
        e = move-exception;
        StringBuilder r0 = new StringBuilder();
        r0.append("e: ");
        e.printStackTrace();
        r0.append(Unit.a);
        m.d("GameMulPropAnimFinishHandler", r0.toString(), new Object[0]);
        b(-3, "unknow error", r13);
        return;
    L11:
        if (u.O() == false) goto L13;
        u.S(new RunnableC0290b(r12));     // Catch: Exception -> L25
    L23:
        c(r13);     // Catch: Exception -> L25
        return;
    L13:
        JSONObject r1 = com.yy.base.utils.json.a.f(r12);     // Catch: Exception -> L25
        JSONObject r3 = r1.getJSONObject("giftData");     // Catch: Exception -> L25
        long r8 = r1.optLong("sendUid");     // Catch: Exception -> L25
        ArrayList r10 = new ArrayList();     // Catch: Exception -> L25
        JSONArray r2 = r1.optJSONArray("recvUids");     // Catch: Exception -> L25
        if (r2 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue(r2, "optJSONArray(\"recvUids\")");     // Catch: Exception -> L25
        int r4 = r2.length();     // Catch: Exception -> L25
        int r5 = 0;
    L16:
        if (r5 >= r4) goto L18;
        r10.add(Long.valueOf(r2.getLong(r5)));     // Catch: Exception -> L25
        r5 = r5 + 1;     // Catch: Exception -> L25
    L18:
        if (r3 == null) goto L22;
        k r6 = (k) ServiceManagerProxy.c().U(k.class);     // Catch: Exception -> L25
        if (r6 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r6, "getService(IGiftService::class.java)");     // Catch: Exception -> L25
        r6.Zb(r3.toString(), new c(r6, r12, r8, r10));     // Catch: Exception -> L25
        goto L23
    L22:
        m.d("GameMulPropAnimFinishHandler", "giftData is empty " + r12, new Object[0]);     // Catch: Exception -> L25
        goto L23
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
    @NotNull
    public String getType() {
        return "hg.gameMulGiftAnimFinish";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.gameMulGiftAnimFinish.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
