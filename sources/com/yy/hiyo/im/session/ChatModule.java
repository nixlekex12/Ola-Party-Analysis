package com.yy.hiyo.im.session;

import android.content.Context;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.im.session.base.RedPoint;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ChatModule implements IHomeTabModule {

    @Nullable
    private com.yy.hiyo.im.session.base.interfaces.a a;

    @NotNull
    private final com.yy.hiyo.im.session.base.b b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final IHomeTabModule.RedDotData d;

    @NotNull
    private final IHomeTabModule.TabStatus f;

    @NotNull
    private final kotlin.j g;

    static final class a implements com.yy.appbase.kvomodule.e.a {
        final /* synthetic */ ChatModule a;

        a(ChatModule r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.kvomodule.e.a
        public final void a() {
            ChatModule.b(this.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ChatModule a;

        public b(ChatModule r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (com.yy.appbase.kvomodule.e.o() == false) goto L5;
            ChatModule.b(this.a);
            return;
        L5:
            com.yy.appbase.kvomodule.e.a(new a(this.a));
        }
    }

    public ChatModule() {
        com.yy.hiyo.im.session.base.b r0 = (com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class);
        this.b = r0;
        com.yy.base.event.kvo.helper.a r1 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r1;
        IHomeTabModule.RedDotData r2 = new IHomeTabModule.RedDotData(9999);
        this.d = r2;
        this.f = new IHomeTabModule.TabStatus(HomeNaviType.CHAT, r2);
        com.yy.base.taskexecutor.u.X(new b(this), 2000);
        r1.d(r0.M().getTotalRedPoint());
        this.g = kotlin.k.b(ChatModule$canReleasePage$2.INSTANCE);
    }

    public static /* synthetic */ void a() {
        g();
    }

    public static final /* synthetic */ void b(ChatModule r0) {
        r0.f();
    }

    private final boolean c() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    private final void f() {
        com.yy.base.taskexecutor.u.U(new c());
    }

    private static final void g() {
        Object r0 = com.yy.framework.core.v.r().i(com.yy.hiyo.im.m.f);
        if ((r0 instanceof com.yy.hiyo.im.session.base.interfaces.a) == false) goto L5;
        com.yy.hiyo.im.session.base.interfaces.a r1 = (com.yy.hiyo.im.session.base.interfaces.a) r0;
    L6:
        if (r1 == null) goto L9;
        r1.Tr();
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void h() {
        RedPoint r0 = this.b.M().getTotalRedPoint();
        if (r0.getType() != RedPoint.Type.COUNT) goto L11;
        if (r0.getRedCount() <= 0) goto L8;
        this.d.setRedDotCount(r0.getRedCount());
        return;
    L8:
        if (r0.getShowRedPoint() == true) goto L16;
    L15:
        this.d.setRedDotCount(-1);
        return;
    L16:
        this.d.setRedDotCount(0);
        return;
    L11:
        if (r0.getRedCount() > 0) goto L16;
        if (r0.getShowRedPoint() == false) goto L15;
        goto L15
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public String currentSubTabId() {
        return IHomeTabModule.a.a(this);
    }

    public void d(@Nullable View r1) {
        IHomeTabModule.a.b(this, r1);
    }

    public void e(@Nullable View r1) {
        IHomeTabModule.a.c(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public IHomeTabModule.TabStatus getTabStatus() {
        return this.f;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    @NotNull
    public View getView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (this.a != null) goto L5;
        Object r3 = com.yy.framework.core.v.r().i(com.yy.hiyo.im.m.f);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.im.session.base.interfaces.IChatSessionController");
        this.a = (com.yy.hiyo.im.session.base.interfaces.a) r3;
    L5:
        com.yy.hiyo.im.session.base.interfaces.a r4 = this.a;
        Intrinsics.e(r4);
        View r5 = r4.Tr().getView();
        Intrinsics.checkNotNullExpressionValue(r5, "chatController!!.chatSessionPage.view");
        return r5;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public boolean onBackPress() {
        return IHomeTabModule.a.d(this);
    }

    @KvoMethodAnnotation(name = "kvo_show_red_point", sourceClass = RedPoint.class)
    public final void onRedPoint(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        h();
    }

    @KvoMethodAnnotation(name = "kvo_red_point_count", sourceClass = RedPoint.class)
    public final void onRedPointCount(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        h();
    }

    @KvoMethodAnnotation(name = "kvo_red_point_type", sourceClass = RedPoint.class)
    public final void onRedPointType(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        h();
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabClick(boolean r1) {
        IHomeTabModule.a.e(this, r1);
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabHide(boolean r5) {
        com.yy.hiyo.im.session.base.interfaces.a r6 = this.a;
        if (r6 == null) goto L5;
        r6.onHide();
    L5:
        com.yy.hiyo.im.session.base.interfaces.a r7 = this.a;
        if (r7 == null) goto L15;
        Intrinsics.e(r7);
        d(r7.Tr().getView());
        com.yy.hiyo.im.session.base.interfaces.a r8 = this.a;
        Intrinsics.e(r8);
        if (r8.Tr() == null) goto L16;
        com.yy.hiyo.im.session.base.interfaces.a r9 = this.a;
        Intrinsics.e(r9);
        if (r9.Tr().getView() != null) goto L12;
        return;
    L12:
        if (com.yy.base.utils.g.e() == false) goto L18;
        com.yy.appbase.util.u r2 = com.yy.appbase.util.u.a;
        com.yy.hiyo.im.session.base.interfaces.a r3 = this.a;
        Intrinsics.e(r3);
        View r4 = r3.Tr().getView();
        Intrinsics.e(r4);
        com.yy.base.logger.m.l("ChatSessionPage", "onTabHide views:%d", new Object[]{Integer.valueOf(r2.C(r4, true))});
        return;
    L18:
        return;
    L16:
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTabShow(boolean r1) {
        com.yy.hiyo.im.session.base.interfaces.a r2 = this.a;
        if (r2 == null) goto L5;
        r2.onShow();
    L5:
        com.yy.hiyo.im.session.base.interfaces.a r3 = this.a;
        if (r3 == null) goto L9;
        Intrinsics.e(r3);
        e(r3.Tr().getView());
        return;
    }

    @Override // com.yy.hiyo.newhome.v5.IHomeTabModule
    public void onTrimMemory() {
        if (c() == false) goto L9;
        com.yy.base.logger.m.l("HomeChatModule", "release", new Object[0]);
        com.yy.hiyo.im.session.base.interfaces.a r0 = this.a;
        if (r0 == null) goto L7;
        r0.Xv();
    L7:
        this.a = null;
        return;
    }
}
