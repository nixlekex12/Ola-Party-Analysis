package com.yy.hiyo.tools.revenue.actweb.actrecharge;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.f;
import com.yy.hiyo.channel.cbase.d;
import com.yy.hiyo.tools.revenue.actweb.ActsWebController;
import com.yy.hiyo.tools.revenue.actweb.actrecharge.ui.ActRevenueWebWindow;
import com.yy.hiyo.wallet.base.bean.ActRevenueData;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends ActsWebController {

    @NotNull
    public static final a k = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public c(@Nullable m r1) {
        super(r1);
    }

    private final void NO() {
        if (IO() != null) goto L5;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        MO(new ActRevenueWebWindow(r2, this, this, GO(), EO()));
        checkHideNavBar();
        com.yy.hiyo.channel.cbase.module.ktv.base.a r0 = IO();
        Intrinsics.e(r0);
        r0.setInterceptorBackKeyEventCallback(DO());
        f r1 = this.mWindowMgr;
        Object r3 = IO();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r1.r((DefaultWindow) r3, false);
    L5:
        com.yy.hiyo.channel.cbase.module.ktv.base.a r4 = IO();
        if (r4 == null) goto L8;
        r4.cb();
    L8:
        ActRevenueData r5 = ((com.yy.hiyo.wallet.base.b) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.b.class)).M();
        com.yy.hiyo.wallet.base.bean.c r6 = (com.yy.hiyo.wallet.base.bean.c) r.k0(r5.getActWebData(), CO());
        if (r6 == null) goto L11;
        Integer r7 = Integer.valueOf(r6.a());
    L12:
        if (r7 != null) goto L14;
        String r8 = "";
    L15:
        OO(r5.getActWebData(), r8);
        return;
    L14:
        r8 = String.valueOf(r7);
        goto L15
    L11:
        r7 = null;
        goto L12
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ActsWebController
    public void JO(@NotNull com.yy.hiyo.tools.revenue.actweb.a r3) {
        Intrinsics.checkNotNullParameter(r3, "actWeb");
        super.JO(r3);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.G0(String.valueOf(r3.h().d()), r3.h().f());
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.ActsWebController, com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        if (r4 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L14;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.channel.cbase.tools.actweb.data.b) == false) goto L12;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.tools.actweb.data.OpenWebPanelParam");
        LO((com.yy.hiyo.channel.cbase.tools.actweb.data.b) r5);
        NO();
        return;
    L12:
        com.yy.base.logger.m.d("ActRevenueWebController", "open web param error", new Object[0]);
        return;
    L14:
        return;
    L5:
        if (r4.what != d.z) goto L7;
        r1 = true;
        goto L8
    }
}
