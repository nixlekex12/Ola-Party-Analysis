package com.yy.hiyo.game.framework.module.common.comhandlers.share;

import android.text.TextUtils;
import com.yy.appbase.cevent.CEventReportService;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.module.share.g;
import com.yy.hiyo.share.base.ShareChannelIdDef;
import com.yy.socialplatformbase.callback.l;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @Nullable
    private final GameInfo a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l {
        final /* synthetic */ f a;
        final /* synthetic */ g b;
        final /* synthetic */ HagoShareData c;

        b(f r1, g r2, HagoShareData r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.l
        public void a(int r4, @NotNull ShareData.b r5, @NotNull Function1<? super ShareData, Unit> r6) {
            Intrinsics.checkNotNullParameter(r5, "builder");
            Intrinsics.checkNotNullParameter(r6, "doShare");
            if (r4 == 13) goto L5;
            f r0 = this.a;
            g r1 = this.b;
            Intrinsics.checkNotNullExpressionValue(r1, "outerPram");
            ShareData r7 = f.d(r0, r4, r5, r1);
        L6:
            Intrinsics.checkNotNullExpressionValue(r7, "shareData");
            r6.invoke(r7);
            CEventReportService r8 = CEventReportService.a;
            GameInfo r2 = this.a.h();
            if (r2 == null) goto L9;
            String r3 = r2.gid;
        L10:
            r8.l(false, r3, ShareChannelIdDef.c(r4));
            return;
        L9:
            r3 = null;
            goto L10
        L5:
            r7 = r5.d(this.c).h(this.c.getContent()).i(this.c.getTitle()).c(this.c.getJumpUrl()).e(this.c.getImage()).b();
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public f(@Nullable GameInfo r1) {
        this.a = r1;
    }

    public static /* synthetic */ String a(f r0) {
        return g(r0);
    }

    public static /* synthetic */ void b(f r0, g r1, HagoShareData r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void c(Object r0, f r1) {
        e(r0, r1);
    }

    public static final /* synthetic */ ShareData d(f r0, int r1, ShareData.b r2, g r3) {
        return r0.i(r1, r2, r3);
    }

    private static final void e(Object r2, final f r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        JSONObject r4 = com.yy.base.utils.json.a.f((String) r2);
        String r0 = r4.optString("innerShare");
        String r5 = r4.optString("outerShare");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L10;
        final HagoShareData r1 = (HagoShareData) com.yy.base.utils.json.a.j(r0, HagoShareData.class);
        final g r6 = (g) com.yy.base.utils.json.a.j(r5, g.class);
        u.W(new d(r3, r6, r1));
        return;
    }

    private static final void f(final f r3, g r4, HagoShareData r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ((com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class)).fH(new e(r3), new b(r3, r4, r5), null);
    }

    private static final String g(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        GameInfo r2 = r1.a;
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.gid;
    }

    private final ShareData i(int r7, ShareData.b r8, g r9) {
        if (TextUtils.isEmpty(r9.f()) == true) goto L7;
        if (h.P(r9.f(), "http", false, 2, null) == true) goto L7;
    L11:
        r8.k(r9.j());
        r8.j(r9.i());
        r8.h(r9.b());
        r8.c(r9.k());
        r8.i(r9.h());
        if (TextUtils.isEmpty(r9.f()) == false) goto L14;
        String r0 = r9.d();
    L15:
        r8.e(r0);
        r8.g(r9.l());
        r8.l(r9.a());
        switch(r7) {
            case 0: goto L29;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L17;
            case 5: goto L22;
            case 6: goto L21;
            case 7: goto L17;
            case 8: goto L17;
            case 9: goto L22;
            case 10: goto L20;
            case 11: goto L19;
            default: goto L17;
        };
    L17:
        ShareData r10 = r8.b();
        String r11 = "{\n                builder.build()\n            }";
    L18:
        Intrinsics.checkNotNullExpressionValue(r10, r11);
        return r10;
    L19:
        r10 = r8.k(2).b();
        r11 = "{\n                builde…NK).build()\n            }";
        goto L18
    L20:
        StringBuilder r12 = new StringBuilder();
    L30:
        r12.append(r9.h());
        r12.append('\n');
        r12.append(r9.b());
        r12.append(' ');
        r12.append(r9.k());
        ShareData r13 = r8.h(r12.toString()).b();
        Intrinsics.checkNotNullExpressionValue(r13, "{\n                builde…}\").build()\n            }");
        return r13;
    L21:
        ShareData.b r14 = r8.j(1).h(r9.b() + ' ' + r9.k());
    L28:
        ShareData r15 = r14.b();
        Intrinsics.checkNotNullExpressionValue(r15, "{\n                builde…   .build()\n            }");
        return r15;
    L22:
        r14 = r8.k(2).j(2);
        goto L28
    L23:
        ShareData.b r16 = r8.h(r9.h() + '\n' + r9.b() + ' ' + r9.k());
    L27:
        r14 = r16.g(true);
        goto L28
    L24:
        ShareData.b r17 = r8.j(2);
        StringBuilder r18 = new StringBuilder();
        r18.append(r9.h());
        r18.append('\n');
        r18.append(r9.b());
        r18.append('\n');
    L26:
        r18.append(r9.k());
        r16 = r17.h(r18.toString());
        goto L27
    L25:
        r17 = r8.j(1);
        r18 = new StringBuilder();
        r18.append(r9.b());
        r18.append(' ');
        goto L26
    L29:
        r12 = new StringBuilder();
        goto L30
    L14:
        r0 = r9.f();
    L7:
        if (TextUtils.isEmpty(r9.e()) == true) goto L11;
        String r1 = com.yy.base.utils.e.b(r9.e(), "webShareImage");
        if (TextUtils.isEmpty(r1) == true) goto L11;
        Intrinsics.checkNotNullExpressionValue(r1, "imagePath");
        r9.m(r1);
        goto L11
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if ((r3 instanceof String) == false) goto L6;
        m.l("SharePanelHandler", "reqJson=" + r3, new Object[0]);
        u.q(new c(r3, this));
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
        return "hg.showSharePanel";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Nullable
    public final GameInfo h() {
        return this.a;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
