package com.yy.hiyo.channel.plugins.teamup.screenlive;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.SeatViewContainer;
import com.yy.hiyo.channel.plugins.teamup.screenlive.land.n;
import com.yy.hiyo.channel.plugins.teamup.screenlive.land.o;
import com.yy.hiyo.channel.plugins.teamup.screenlive.top.ScreenTopSeatPresenter;
import com.yy.hiyo.channel.plugins.teamup.screenlive.view.AudiencePanelView;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.PublicScreenView;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import com.yy.hiyo.screenlive.base.g;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b implements com.yy.hiyo.screenlive.base.e {

    @NotNull
    private BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> a;

    @Nullable
    private AudiencePanelView b;
    private int c;

    @NotNull
    private final n d;

    @Nullable
    private com.yy.hiyo.channel.plugins.teamup.screenlive.land.e e;

    @Nullable
    private YYPlaceHolderView f;

    @NotNull
    private final a g;

    @NotNull
    private final C1656b h;

    public static final class a implements c {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.c
        public void a() {
            m.l("AudiencePresenter", "onEnterFullScreen", new Object[0]);
            PublicScreenPresenter r1 = (PublicScreenPresenter) this.a.i().getPresenter(PublicScreenPresenter.class);
            ViewGroup r2 = null;
            if (r1 == null) goto L5;
            PublicScreenView r3 = r1.gg();
        L6:
            b.f(this.a).a("CHATVIEW", r3);
            ScreenTopSeatPresenter r4 = (ScreenTopSeatPresenter) this.a.i().getPresenter(ScreenTopSeatPresenter.class);
            if (r4 == null) goto L9;
            SeatViewContainer r5 = r4.Rf();
        L10:
            b.f(this.a).a("SEATVIEW", r5);
            n r6 = b.f(this.a);
            AudiencePanelView r7 = b.g(this.a);
            if (r7 == null) goto L13;
            r2 = r7.getPlayContainer();
        L13:
            r6.a("PLAYVIEW", r2);
            Activity r8 = this.a.i().getChannel().getContext();
            if (r8 == null) goto L18;
            r8.setRequestedOrientation(0);
            return;
        L18:
            return;
        L9:
            r5 = null;
            goto L10
        L5:
            r3 = null;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.teamup.screenlive.b$b, reason: collision with other inner class name */
    public static final class C1656b implements g {
        final /* synthetic */ b a;

        C1656b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void onPause() {
            AudiencePanelView r0 = b.g(this.a);
            if (r0 == null) goto L5;
            r0.onPause();
        L5:
            com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = b.e(this.a);
            if (r1 == null) goto L9;
            r1.onPause();
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void onStop() {
            AudiencePanelView r0 = b.g(this.a);
            if (r0 == null) goto L5;
            r0.onStop();
        L5:
            com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = b.e(this.a);
            if (r1 == null) goto L9;
            r1.onStop();
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void setPlayContainer(@NotNull ViewGroup r2) {
            Intrinsics.checkNotNullParameter(r2, "container");
            if (b.e(this.a) != null) goto L7;
            AudiencePanelView r0 = b.g(this.a);
            if (r0 == null) goto L11;
            r0.setPlayContainer(r2);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = b.e(this.a);
            if (r1 == null) goto L13;
            r1.setPlayContainer(r2);
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void v() {
            AudiencePanelView r0 = b.g(this.a);
            if (r0 == null) goto L5;
            r0.v();
        L5:
            com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = b.e(this.a);
            if (r1 == null) goto L9;
            r1.v();
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void w(int r2, int r3) {
            AudiencePanelView r0 = b.g(this.a);
            if (r0 == null) goto L5;
            r0.w(r2, r3);
        L5:
            com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = b.e(this.a);
            if (r1 == null) goto L9;
            r1.w(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void w2(int r2, int r3) {
            if (b.e(this.a) != null) goto L7;
            AudiencePanelView r0 = b.g(this.a);
            if (r0 == null) goto L11;
            r0.w2(r2, r3);
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = b.e(this.a);
            if (r1 == null) goto L13;
            r1.w2(r2, r3);
            return;
        }
    }

    public b(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
        this.d = new n();
        this.g = new a(this);
        this.h = new C1656b(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.teamup.screenlive.land.e e(b r0) {
        return r0.e;
    }

    public static final /* synthetic */ n f(b r0) {
        return r0.d;
    }

    public static final /* synthetic */ AudiencePanelView g(b r0) {
        return r0.b;
    }

    private final void h() {
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r0 = this.e;
        if (r0 == null) goto L5;
        r0.p();
    L5:
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r1 = this.e;
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        this.e = null;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void a() {
        m.l("AudiencePresenter", "exitFullScreen", new Object[0]);
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r0 = this.e;
        if (r0 == null) goto L7;
        if (r0 == null) goto L8;
        r0.l();
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void b(@NotNull j r8, @NotNull View r9) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        Intrinsics.checkNotNullParameter(r9, "holder");
        m.l("AudiencePresenter", "onInit", new Object[0]);
        if (this.b != null) goto L7;
        Activity r2 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.context");
        AudiencePanelView r0 = new AudiencePanelView(r2, null, 0, 6, null);
        this.b = r0;
        if ((r9 instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) r9).addView(r0, new ViewGroup.LayoutParams(-1, -1));
    L7:
        AudiencePanelView r10 = this.b;
        if (r10 == null) goto L11;
        r10.setFullScreenListener(this.g);
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void c(int r4) {
        m.l("AudiencePresenter", "onLiveStatusChange status = " + r4, new Object[0]);
        this.c = r4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.hiyo.screenlive.base.e
    public void d(boolean r5) {
        m.l("AudiencePresenter", "onOrientationChange isPortrait = " + r5, new Object[0]);
        e0 r2 = null;
        AppCompatActivity r3 = null;
        if (r5 == false) goto L38;
        if (this.e != null) goto L7;
        return;
    L7:
        com.yy.framework.core.m r6 = this.a.getMvpContext().getEnv();
        if (r6 == null) goto L10;
        Context r7 = r6.getContext();
    L12:
        if ((r7 instanceof AppCompatActivity) == false) goto L14;
        r3 = (AppCompatActivity) r7;
    L14:
        if (r3 == null) goto L16;
        o.b(r3, false);
    L16:
        ViewGroup.LayoutParams r8 = this.a.ef().getLayoutParams();
        if (r8 == null) goto L20;
        r8.height = -1;
    L20:
        YYPlaceHolderView r9 = this.f;
        if (r9 != null) goto L23;
    L33:
        h();
        if (this.c == 1) goto L36;
        this.d.c("PLAYVIEW");
    L36:
        this.d.d();
        return;
    L23:
        if (r9.getParent() == null) goto L33;
        if ((r9.getParent() instanceof ViewGroup) == false) goto L33;
        ViewParent r0 = r9.getParent();     // Catch: Exception -> L28
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L28
        ((ViewGroup) r0).removeView(r9);     // Catch: Exception -> L28
    L28:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L33;
        throw e;
    L10:
        r7 = null;
        goto L12
    L38:
        if (this.e == null) goto L40;
        return;
    L40:
        com.yy.framework.core.m r10 = this.a.getMvpContext().getEnv();
        if (r10 == null) goto L43;
        Context r11 = r10.getContext();
    L45:
        if ((r11 instanceof AppCompatActivity) == false) goto L47;
        AppCompatActivity r12 = (AppCompatActivity) r11;
    L48:
        if (r12 == null) goto L50;
        o.a(r12, false);
    L50:
        e0 r1 = this.a.getChannel();
        Intrinsics.e(r1);
        Activity r4 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "presenter.channel!!.context");
        YYPlaceHolderView r13 = new YYPlaceHolderView(r4);
        this.f = r13;
        RelativeLayout r14 = this.a.ef().getExtLayer();
        if (r14 == null) goto L53;
        r14.addView(r13, new FrameLayout.LayoutParams(-1, -1));
    L53:
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r15 = new com.yy.hiyo.channel.plugins.teamup.screenlive.land.e();
        this.e = r15;
        r15.q(this.d);
        com.yy.hiyo.channel.plugins.teamup.screenlive.land.e r16 = this.e;
        if (r16 == null) goto L63;
        BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r17 = this.a;
        if (r17 == null) goto L58;
        r2 = r17.getChannel();
    L58:
        Intrinsics.e(r2);
        BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r18 = this.a;
        Intrinsics.f(r18, "null cannot be cast to non-null type com.yy.hiyo.screenlive.base.ScreenLivePresenter");
        YYPlaceHolderView r19 = this.f;
        Intrinsics.e(r19);
        r16.b(r2, (ScreenLivePresenter) r18, r19);
        return;
    L63:
        return;
    L47:
        r12 = null;
        goto L48
    L43:
        r11 = null;
        goto L45
    }

    @Override // com.yy.hiyo.screenlive.base.e
    @NotNull
    public g getView() {
        return this.h;
    }

    @NotNull
    public final BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> i() {
        return this.a;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void onDestroy() {
        m.l("AudiencePresenter", "onDestroy", new Object[0]);
        h();
    }
}
