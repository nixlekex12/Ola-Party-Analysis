package com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.b0;
import com.yy.hiyo.game.service.p;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements IGameCallAppHandler {

    public static final class a implements com.yy.appbase.callback.b<GetMySubAccountInfoResp> {
        final /* synthetic */ String a;
        final /* synthetic */ f b;
        final /* synthetic */ IComGameCallAppCallBack c;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg.f$a$a, reason: collision with other inner class name */
        public static final class C1839a implements b0 {
            final /* synthetic */ f a;
            final /* synthetic */ IComGameCallAppCallBack b;

            C1839a(f r1, IComGameCallAppCallBack r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.game.service.b0
            public void onFailed(int r3, @Nullable String r4) {
                f.b(this.a, r3, this.b, r4);
            }

            @Override // com.yy.hiyo.game.service.b0
            public void onSuccess() {
                f.d(this.a, 0, this.b, null, 4, null);
            }
        }

        a(String r1, f r2, IComGameCallAppCallBack r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetMySubAccountInfoResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            f.b(this.b, r2, this.c, r3);
        }

        public void a(@Nullable GetMySubAccountInfoResp r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r8, "ext");
            if (r7 != null) goto L5;
            f.b(this.b, -1, this.c, "can not get account info");
            return;
        L5:
            if (r7.member.__isDefaultInstance() == true) goto L12;
            c0 r9 = ServiceManagerProxy.d();
            if (r9 == null) goto L11;
            p r10 = (p) r9.U(p.class);
            if (r10 == null) goto L11;
            String r11 = r7.member.sub_account_id;
            Intrinsics.checkNotNullExpressionValue(r11, "data.member.sub_account_id");
            String r0 = this.a;
            Intrinsics.checkNotNullExpressionValue(r0, "gameId");
            r10.It(r11, r0, new C1839a(this.b, this.c));
        L11:
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035553").p("function_id", "official_msg_back_click").p("gid", this.a));
            return;
        L12:
            f.d(this.b, 1000, this.c, null, 4, null);
        }
    }

    public f() {
    }

    public static /* synthetic */ void a(int r0, String r1, IComGameCallAppCallBack r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void b(f r0, int r1, IComGameCallAppCallBack r2, String r3) {
        r0.c(r1, r2, r3);
    }

    private final void c(final int r2, final IComGameCallAppCallBack r3, final String r4) {
        u.q(new e(r2, r4, r3));
    }

    static /* synthetic */ void d(f r0, int r1, IComGameCallAppCallBack r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "";
    L5:
        r0.c(r1, r2, r3);
    }

    private static final void e(int r2, String r3, IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("code", r2);
        r0.put(RemoteMessageConst.MessageBody.MSG, r3);
        r4.callGame(r0.toString());
    }

    private final void f(String r4, IComGameCallAppCallBack r5) {
        String r6 = com.yy.base.utils.json.a.f(r4).getString("gameId");
        if (p1.G(r6) == false) goto L10;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        p r2 = (p) r1.U(p.class);
        if (r2 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r6, "gameId");
        r2.zw(r6, new a(r6, this, r5));
        return;
    L12:
        return;
    L11:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        f((String) r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.unSubscribeOfficialMsg;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.unSubscribeOfficialMsgCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.unsubscribeGame";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.unsubscribeGame.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
