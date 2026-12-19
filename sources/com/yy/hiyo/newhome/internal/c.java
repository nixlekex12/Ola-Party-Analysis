package com.yy.hiyo.newhome.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.e;
import com.scwang.smartrefresh.layout.api.f;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends l {

    @NotNull
    private static final a d = null;
    private boolean a;
    private boolean b;

    @Nullable
    private DefaultWindow c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
        SmartRefreshLayout.setDefaultRefreshHeaderCreator(new com.yy.hiyo.newhome.internal.a());
        SmartRefreshLayout.setDefaultRefreshFooterCreator(new b());
    }

    public c(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    public static /* synthetic */ f tO(Context r0, i r1) {
        return vO(r0, r1);
    }

    public static /* synthetic */ e uO(Context r0, i r1) {
        return wO(r0, r1);
    }

    private static final f vO(Context r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "<anonymous parameter 1>");
        return new com.yy.hiyo.newhome.internal.ui.e(r1);
    }

    private static final e wO(Context r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "<anonymous parameter 1>");
        return new com.yy.hiyo.newhome.internal.ui.a(r1);
    }

    private final void yO() {
        if (d1.g("key_had_report_app_open", false) == false) goto L5;
        return;
    L5:
        String r1 = d1.o("hyhdid");
        String r2 = d1.o("key_firebase_app_install_id");
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131930").e("app_open").p("hdid", r1).p("app_instance_id", r2));
        d1.u("key_had_report_app_open", true);
        return;
    }

    public void AO(@NotNull DefaultWindow r9) {
        Intrinsics.checkNotNullParameter(r9, "window");
        v.r().m(com.yy.hiyo.mixmodule.base.b.f, r9);
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        Context r0 = r9.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        r2.setTranslucent((Activity) r0, r9, true, 0, null);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        HGHomeWindow r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.what);
    L6:
        int r2 = com.yy.hiyo.mixmodule.base.b.z;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L19;
        DefaultWindow r3 = this.c;
        if ((r3 instanceof HGHomeWindow) == false) goto L14;
        r0 = (HGHomeWindow) r3;
    L14:
        if (r0 == null) goto L20;
        Object r5 = r4.obj;
        if ((r5 instanceof String) == false) goto L21;
        r0.Ec((String) r5);
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.mixmodule.base.b.b) goto L10;
        if ((this.mWindowMgr.e() instanceof HGSplashWindow) == true) goto L8;
        xO();
    L8:
        return Boolean.TRUE;
    L10:
        if (r0 != com.yy.hiyo.mixmodule.base.b.c) goto L17;
        if ((this.mWindowMgr.e() instanceof HGHomeWindow) == true) goto L14;
        zO();
    L15:
        ((com.yy.appbase.service.userguide.a) ServiceManagerProxy.getService(com.yy.appbase.service.userguide.a.class)).LG();
    L25:
        return super.handleMessageSync(r3);
    L14:
        this.mWindowMgr.m(false);
        goto L15
    L17:
        if (r0 != com.yy.hiyo.mixmodule.base.b.y) goto L25;
        if (Intrinsics.c(this.mWindowMgr.f(), this.c) == false) goto L25;
        DefaultWindow r1 = this.c;
        if (r1 == null) goto L23;
        r1.setBackgroundColor(x0.b(R.color.color_white));
    L23:
        this.b = true;
        goto L25
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r2) {
        super.onWindowHidden(r2);
        if (Intrinsics.c(r2, this.c) == true) goto L5;
        return;
    L5:
        if (this.b == false) goto L12;
        DefaultWindow r3 = this.c;
        if (r3 == null) goto L9;
        r3.setBackgroundColor(0);
    L9:
        this.b = false;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, @Nullable KeyEvent r4) {
        if (r3 == 4) goto L5;
        return false;
    L5:
        if (r4 != null) goto L7;
    L9:
        boolean r5 = false;
    L10:
        if (r5 == true) goto L12;
        return false;
    L12:
        if (AbstractWindow.isHaveKeyDownEvent() == true) goto L14;
        return false;
    L14:
        if (this.mDialogLinkManager.m() == false) goto L20;
        this.mDialogLinkManager.a();
        return true;
    L20:
        return false;
    L7:
        if (r4.getAction() != 1) goto L9;
        r5 = true;
        goto L10
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r2) {
        super.onWindowShown(r2);
        if (Intrinsics.c(r2, this.c) == true) goto L5;
        return;
    L5:
        if (this.b == false) goto L12;
        DefaultWindow r3 = this.c;
        if (r3 == null) goto L9;
        r3.setBackgroundColor(0);
    L9:
        this.b = false;
        return;
    }

    public void xO() {
        com.yy.base.logger.m.l("HomeController", "createRootWindow hasCreateRootStack: " + this.a, new Object[0]);
        if (this.a == false) goto L5;
        return;
    L5:
        Context r1 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.context");
        HGSplashWindow r0 = new HGSplashWindow(r1, this);
        this.a = true;
        this.mWindowMgr.c(r0);
        AO(r0);
        com.yy.hiyo.home.base.d.X7.b(true);
    }

    public void zO() {
        long r0 = System.currentTimeMillis();
        Context r2 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "environment.context");
        m r3 = getEnvironment();
        Intrinsics.checkNotNullExpressionValue(r3, "environment");
        HGHomeWindow r4 = new HGHomeWindow(r2, this, r3);
        this.c = r4;
        r4.Ac();
        this.mWindowMgr.v(r4);
        com.yy.base.logger.m.l("HomeController", "showHomeWindow " + (System.currentTimeMillis() - r0) + " ms", new Object[0]);
        StatusBarManager r5 = StatusBarManager.INSTANCE;
        Context r1 = r4.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        r5.setTranslucent((Activity) r1, r4, true, 0, (View) r4.Cc());
        yO();
    }
}
