package com.yy.hiyo.game.framework.module.common.comhandlers.share;

import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.hiyo.share.base.g;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements IGameCallAppHandler {

    public static final class a implements g {
        final /* synthetic */ IComGameCallAppCallBack a;
        final /* synthetic */ HagoShareData b;

        a(IComGameCallAppCallBack r1, HagoShareData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.share.base.g
        public void a(@NotNull g.a r4) {
            Intrinsics.checkNotNullParameter(r4, "result");
            JSONObject r0 = com.yy.base.utils.json.a.e();
            int r2 = 1;
            if (r4.a() == 1) goto L6;
            r2 = 0;
        L6:
            r0.put("shareCode", r2);
            IComGameCallAppCallBack r5 = this.a;
            if (r5 == null) goto L9;
            r5.callGame(r0.toString());
        L9:
            CEventReportService r6 = CEventReportService.a;
            HagoShareData r1 = this.b;
            if (r1 == null) goto L12;
            String r3 = r1.getId();
        L13:
            r6.l(false, r3, ShareChannelIdDef.c(13));
            return;
        L12:
            r3 = null;
            goto L13
        }
    }

    public b() {
    }

    public static /* synthetic */ void a(Object r0, IComGameCallAppCallBack r1) {
        b(r0, r1);
    }

    private static final void b(Object r3, IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        HagoShareData r5 = (HagoShareData) com.yy.base.utils.json.a.j((String) r3, HagoShareData.class);
        ShareData r0 = ShareData.builder().d(r5).b();
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).IC(13, r0, new a(r4, r5));
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "start_game_invite_click");
        if (r5 == null) goto L5;
        String r7 = r5.getId();
    L6:
        i.O(r6.p("gid", r7).p("invite_source", "3").p("invite_type", "2"));
        return;
    L5:
        r7 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        u.q(new com.yy.hiyo.game.framework.module.common.comhandlers.share.a(r2, r3));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.nativeShare;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.nativeShareCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.hagoShare";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.hagoShare.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
