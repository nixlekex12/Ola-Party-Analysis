package com.yy.hiyo.tools.revenue.actweb;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.data.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.tools.revenue.actweb.ui.ActWebWindow;
import com.yy.webservice.webpanel.IWebPanelCallback;
import com.yy.webservice.webpanel.IWebPanelManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class ActsWebController extends k implements com.yy.hiyo.tools.revenue.actweb.c {

    @Nullable
    private com.yy.hiyo.channel.cbase.module.ktv.base.a a;

    @NotNull
    private final j b;

    @NotNull
    private final Queue<Integer> c;
    private int d;

    @NotNull
    private final Map<Integer, com.yy.hiyo.tools.revenue.actweb.a> f;

    @Nullable
    private com.yy.hiyo.channel.cbase.tools.actweb.data.b g;

    @NotNull
    private final j h;

    @NotNull
    private ViewPager.OnPageChangeListener i;

    @NotNull
    private final l.f j;

    public static final class a implements com.yy.appbase.callback.e {
        final /* synthetic */ ActsWebController a;
        final /* synthetic */ com.yy.hiyo.channel.cbase.tools.actweb.data.a b;

        a(ActsWebController r1, com.yy.hiyo.channel.cbase.tools.actweb.data.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "container");
            com.yy.hiyo.tools.revenue.actweb.a r7 = (com.yy.hiyo.tools.revenue.actweb.a) ActsWebController.vO(this.a).get(Integer.valueOf(r6));
            if (r7 != null) goto L8;
            YYFrameLayout r8 = new YYFrameLayout(ActsWebController.xO(this.a));
            r8.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            com.yy.hiyo.tools.revenue.actweb.a r0 = new com.yy.hiyo.tools.revenue.actweb.a(this.b, ActsWebController.uO(this.a, r8), this.a.HO());
            Integer r1 = Integer.valueOf(r6);
            ActsWebController.vO(this.a).put(r1, r0);
            if (this.a.CO() != r6) goto L9;
            this.a.JO(r0);
            return r8;
        L9:
            return r8;
        L8:
            return r7.j().getContainerLayout();
        }
    }

    public static final class b implements IWebPanelCallback {
        final /* synthetic */ ActsWebController a;

        b(ActsWebController r1) {
            this.a = r1;
        }

        @Override // com.yy.webservice.webpanel.IWebPanelCallback
        public void onExitWebView(@NotNull IWebPanelManager r2) {
            Intrinsics.checkNotNullParameter(r2, "webPanelManager");
            this.a.y1();
        }
    }

    public static final class c extends l.f {
        final /* synthetic */ ActsWebController a;

        c(ActsWebController r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(ActsWebController r0) {
            b(r0);
        }

        private static final void b(ActsWebController r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            if ((r3.IO() instanceof DefaultWindow) == false) goto L6;
            com.yy.framework.core.ui.f r0 = ActsWebController.yO(r3);
            Object r4 = r3.IO();
            Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
            r0.p(false, (DefaultWindow) r4);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable l r2) {
            ActsWebController.wO(this.a).a();
            final ActsWebController r3 = this.a;
            u.W(new com.yy.hiyo.tools.revenue.actweb.b(r3));
        }
    }

    public static final class d extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ ActsWebController a;

        d(ActsWebController r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            super.onPageSelected(r3);
            if (r3 != this.a.CO()) goto L5;
            return;
        L5:
            com.yy.hiyo.tools.revenue.actweb.a r0 = (com.yy.hiyo.tools.revenue.actweb.a) ActsWebController.vO(this.a).get(Integer.valueOf(this.a.CO()));
            if (r0 == null) goto L8;
            r0.l();
        L8:
            this.a.KO(r3);
            com.yy.hiyo.tools.revenue.actweb.a r1 = (com.yy.hiyo.tools.revenue.actweb.a) ActsWebController.vO(this.a).get(Integer.valueOf(r3));
            if (r1 == null) goto L11;
            this.a.JO(r1);
        L11:
            ActsWebController.tO(this.a, r3);
        }
    }

    public ActsWebController(@Nullable m r2) {
        super(r2);
        this.b = kotlin.k.b(new ActsWebController$mBinder$2(this));
        this.c = new LinkedList();
        this.d = -1;
        this.f = new LinkedHashMap();
        this.h = kotlin.k.b(new ActsWebController$interceptorBackKeyEventCallback$2(this));
        this.i = new d(this);
        this.j = new c(this);
        z.i().p(com.yy.appbase.notify.a.I, this);
    }

    private final void AO(int r6) {
        this.c.remove(Integer.valueOf(r6));
        this.c.offer(Integer.valueOf(r6));
        int r0 = this.c.size();
        if (r0 < 0) goto L22;
        int r1 = 0;
    L6:
        if (this.c.size() <= 5) goto L25;
        Integer r2 = this.c.poll();
        if (r2 != null) goto L10;
        int r3 = -1;
    L11:
        int r4 = r6 - 1;
        if (r3 > (r6 + 1)) goto L16;
        if (r3 < r4) goto L16;
        this.c.offer(Integer.valueOf(r3));
    L20:
        if (r1 == r0) goto L26;
        r1 = r1 + 1;
        goto L6
    L26:
        return;
    L16:
        com.yy.hiyo.tools.revenue.actweb.a r5 = this.f.get(Integer.valueOf(r3));
        if (r5 == null) goto L19;
        r5.g();
    L19:
        this.f.remove(Integer.valueOf(r3));
        goto L20
    L10:
        r3 = r2.intValue();
        goto L11
    L25:
        return;
    }

    private final IWebPanelManager BO(ViewGroup r3) {
        IWebPanelManager r4 = ((h0) ServiceManagerProxy.getService(h0.class)).ny(r3, new b(this));
        Intrinsics.checkNotNullExpressionValue(r4, "private fun createWebPan…   }\n            })\n    }");
        return r4;
    }

    private final com.yy.base.event.kvo.helper.a FO() {
        return (com.yy.base.event.kvo.helper.a) this.b.getValue();
    }

    private final void NO() {
        if (this.a != null) goto L5;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        this.a = new ActWebWindow(r2, this, this, this.i, this.j);
        checkHideNavBar();
        com.yy.hiyo.channel.cbase.module.ktv.base.a r0 = this.a;
        Intrinsics.e(r0);
        r0.setInterceptorBackKeyEventCallback(DO());
        com.yy.framework.core.ui.f r1 = this.mWindowMgr;
        Object r3 = this.a;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r1.r((DefaultWindow) r3, false);
    L5:
        com.yy.hiyo.channel.cbase.module.ktv.base.a r4 = this.a;
        if (r4 == null) goto L8;
        r4.cb();
    L8:
        com.yy.base.event.kvo.list.a<com.yy.hiyo.wallet.base.bean.c> r5 = ((com.yy.hiyo.channel.cbase.tools.actweb.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.tools.actweb.a.class)).Fn().getAllActWebData();
        com.yy.hiyo.channel.cbase.tools.actweb.data.b r6 = this.g;
        if (r6 == null) goto L12;
        String r7 = r6.a();
        if (r7 == null) goto L12;
    L13:
        OO(r5, r7);
        return;
    L12:
        r7 = "";
        goto L13
    }

    public static final /* synthetic */ void tO(ActsWebController r0, int r1) {
        r0.AO(r1);
    }

    public static final /* synthetic */ IWebPanelManager uO(ActsWebController r0, ViewGroup r1) {
        return r0.BO(r1);
    }

    public static final /* synthetic */ Map vO(ActsWebController r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a wO(ActsWebController r0) {
        return r0.FO();
    }

    public static final /* synthetic */ Context xO(ActsWebController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.f yO(ActsWebController r0) {
        return r0.mWindowMgr;
    }

    private final o zO(com.yy.hiyo.channel.cbase.tools.actweb.data.a r3) {
        return new f.a().e(r3.f()).b(r3.e()).d(String.valueOf(r3.d())).c(r3.g()).f(new a(this, r3)).a();
    }

    protected final int CO() {
        return this.d;
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.c
    public void Co(boolean r3) {
        Iterator<Map.Entry<Integer, com.yy.hiyo.tools.revenue.actweb.a>> r0 = this.f.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().f(r3);
        goto L4
    L6:
        sendMessage(com.yy.hiyo.channel.cbase.d.A);
    }

    @NotNull
    protected final l.d DO() {
        return (l.d) this.h.getValue();
    }

    @NotNull
    protected final l.f EO() {
        return this.j;
    }

    @NotNull
    protected final ViewPager.OnPageChangeListener GO() {
        return this.i;
    }

    @Nullable
    protected final com.yy.hiyo.channel.cbase.tools.actweb.data.b HO() {
        return this.g;
    }

    @Nullable
    protected final com.yy.hiyo.channel.cbase.module.ktv.base.a IO() {
        return this.a;
    }

    public void JO(@NotNull com.yy.hiyo.tools.revenue.actweb.a r2) {
        Intrinsics.checkNotNullParameter(r2, "actWeb");
        r2.m();
    }

    protected final void KO(int r1) {
        this.d = r1;
    }

    protected final void LO(@Nullable com.yy.hiyo.channel.cbase.tools.actweb.data.b r1) {
        this.g = r1;
    }

    protected final void MO(@Nullable com.yy.hiyo.channel.cbase.module.ktv.base.a r1) {
        this.a = r1;
    }

    @Nullable
    protected final Unit OO(@NotNull List<? extends com.yy.hiyo.wallet.base.bean.c> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "it");
        Intrinsics.checkNotNullParameter(r5, "id");
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        com.yy.hiyo.wallet.base.bean.c r1 = (com.yy.hiyo.wallet.base.bean.c) r6.next();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.tools.actweb.data.ActWebData");
        r0.add(zO((com.yy.hiyo.channel.cbase.tools.actweb.data.a) r1));
        goto L4
    L6:
        this.f.clear();
        this.c.clear();
        com.yy.hiyo.channel.cbase.module.ktv.base.a r7 = this.a;
        if (r7 == null) goto L9;
        r7.V3(r0, r5);
        return Unit.a;
    L9:
        return null;
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.c
    public boolean ZL() {
        return false;
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.e
    @Nullable
    public List<Rect> bt() {
        com.yy.hiyo.tools.revenue.actweb.a r0 = this.f.get(Integer.valueOf(this.d));
        if (r0 == null) goto L7;
        IWebPanelManager r1 = r0.j();
        if (r1 == null) goto L7;
        return r1.getTouchAreaList();
    L7:
        return null;
    }

    protected final void checkHideNavBar() {
        AbstractWindow r0 = this.mWindowMgr.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.equals(r0.getName(), "ChannelWindow") == false) goto L11;
        com.yy.hiyo.channel.cbase.module.ktv.base.a r1 = this.a;
        if (r1 == null) goto L12;
        r1.checkHideNavBar(r0.isNeedHideNavigationBar());
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L14;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.channel.cbase.tools.actweb.data.b) == false) goto L12;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.tools.actweb.data.OpenWebPanelParam");
        this.g = (com.yy.hiyo.channel.cbase.tools.actweb.data.b) r5;
        NO();
        return;
    L12:
        com.yy.base.logger.m.d("ActsWebController", "open web param error", new Object[0]);
        return;
    L14:
        return;
    L5:
        if (r4.what != com.yy.hiyo.channel.cbase.d.y) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        super.notify(r4);
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L18;
        com.yy.hiyo.channel.cbase.module.ktv.base.a r6 = this.a;
        if (r6 != null) goto L12;
    L14:
        r0 = false;
    L15:
        if (r0 == false) goto L19;
        y1();
        return;
    L19:
        return;
    L12:
        if (r6.B1() != true) goto L14;
    L18:
        return;
    L5:
        if (r4.a != com.yy.appbase.notify.a.I) goto L7;
        r5 = true;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        Iterator<Map.Entry<Integer, com.yy.hiyo.tools.revenue.actweb.a>> r3 = this.f.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().getValue().g();
        goto L4
    L6:
        this.f.clear();
        this.c.clear();
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(@Nullable AbstractWindow r2) {
        super.onWindowHidden(r2);
        com.yy.hiyo.tools.revenue.actweb.a r3 = this.f.get(Integer.valueOf(this.d));
        if (r3 == null) goto L8;
        IWebPanelManager r4 = r3.j();
        if (r4 == null) goto L9;
        r4.onHidden();
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r4, @Nullable KeyEvent r5) {
        if (AbstractWindow.isHaveKeyDownEvent() == false) goto L25;
        com.yy.hiyo.tools.revenue.actweb.a r0 = this.f.get(Integer.valueOf(this.d));
        boolean r1 = false;
        if (r0 == null) goto L9;
        IWebPanelManager r2 = r0.j();
        if (r2 == null) goto L9;
        boolean r3 = r2.canWebBack();
    L10:
        if (r3 == false) goto L19;
        com.yy.hiyo.tools.revenue.actweb.a r6 = this.f.get(Integer.valueOf(this.d));
        if (r6 == null) goto L16;
        IWebPanelManager r7 = r6.j();
        if (r7 == null) goto L16;
        r1 = r7.onKeyEvent(r4, r5);
    L16:
        if (r1 == false) goto L19;
        return true;
    L19:
        com.yy.hiyo.channel.cbase.module.ktv.base.a r8 = this.a;
        if (r8 == null) goto L23;
        return r8.onKeyEvent(r4, r5);
    L23:
        return super.onWindowKeyEvent(r4, r5);
    L9:
        r3 = false;
        goto L10
    L25:
        return super.onWindowKeyEvent(r4, r5);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r2) {
        super.onWindowShown(r2);
        com.yy.hiyo.tools.revenue.actweb.a r3 = this.f.get(Integer.valueOf(this.d));
        if (r3 == null) goto L8;
        IWebPanelManager r4 = r3.j();
        if (r4 == null) goto L9;
        r4.onShown();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.actweb.c
    public void y1() {
        com.yy.base.logger.m.l("ActsWebController", "closeAllWeb", new Object[0]);
        Object r1 = this.a;
        if ((r1 instanceof DefaultWindow) == false) goto L6;
        com.yy.framework.core.ui.f r2 = this.mWindowMgr;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.framework.core.ui.DefaultWindow");
        r2.p(false, (DefaultWindow) r1);
        return;
    }
}
