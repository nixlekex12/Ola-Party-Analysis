package com.yy.hiyo.screencapturelive.livehandler;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatViewContainer;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.PublicScreenView;
import com.yy.hiyo.screencapturelive.presenters.MovieScreenLivePresenter;
import com.yy.hiyo.screencapturelive.views.ScreenCaptureAudienceContainer;
import com.yy.hiyo.screencapturelive.views.t;
import com.yy.hiyo.screenlive.base.ScreenLiveDataPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class n implements com.yy.hiyo.screenlive.base.e {

    @NotNull
    public static final a i = null;

    @NotNull
    private BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> a;

    @Nullable
    private YYPlaceHolderView b;

    @Nullable
    private e c;

    @NotNull
    private final j d;

    @Nullable
    private ScreenCaptureAudienceContainer e;
    private int f;

    @NotNull
    private final b g;

    @NotNull
    private final c h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements i {
        final /* synthetic */ n a;

        b(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screencapturelive.livehandler.i
        public void a() {
            com.yy.base.logger.m.l("MovieScreenLivePresenter", "fullScreen click", new Object[0]);
            PublicScreenPresenter r1 = (PublicScreenPresenter) this.a.i().getPresenter(PublicScreenPresenter.class);
            ViewGroup r2 = null;
            if (r1 == null) goto L5;
            PublicScreenView r3 = r1.gg();
        L6:
            n.f(this.a).a("CHATVIEW", r3);
            SeatPresenter r4 = (SeatPresenter) this.a.i().getPresenter(SeatPresenter.class);
            if (r4 == null) goto L9;
            SeatViewContainer r5 = r4.Rf();
        L10:
            n.f(this.a).a("SEATVIEW", r5);
            j r6 = n.f(this.a);
            ScreenCaptureAudienceContainer r7 = n.g(this.a);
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

    public static final class c implements com.yy.hiyo.screenlive.base.g {
        final /* synthetic */ n a;

        c(n r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void onPause() {
            ScreenCaptureAudienceContainer r0 = n.g(this.a);
            if (r0 == null) goto L5;
            r0.onPause();
        L5:
            e r1 = n.e(this.a);
            if (r1 == null) goto L9;
            r1.onPause();
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void onStop() {
            ScreenCaptureAudienceContainer r0 = n.g(this.a);
            if (r0 == null) goto L5;
            r0.onStop();
        L5:
            e r1 = n.e(this.a);
            if (r1 == null) goto L9;
            r1.onStop();
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void setPlayContainer(@NotNull ViewGroup r2) {
            Intrinsics.checkNotNullParameter(r2, "container");
            if (n.e(this.a) != null) goto L7;
            ScreenCaptureAudienceContainer r0 = n.g(this.a);
            if (r0 == null) goto L11;
            r0.setPlayContainer(r2);
            return;
        L11:
            return;
        L7:
            e r1 = n.e(this.a);
            if (r1 == null) goto L13;
            r1.setPlayContainer(r2);
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void v() {
            ScreenCaptureAudienceContainer r0 = n.g(this.a);
            if (r0 == null) goto L5;
            r0.v();
        L5:
            e r1 = n.e(this.a);
            if (r1 == null) goto L9;
            r1.v();
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void w(int r2, int r3) {
            if (n.e(this.a) != null) goto L7;
            ScreenCaptureAudienceContainer r0 = n.g(this.a);
            if (r0 == null) goto L11;
            r0.w(r2, r3);
            return;
        L11:
            return;
        L7:
            e r1 = n.e(this.a);
            if (r1 == null) goto L13;
            r1.w(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.screenlive.base.g
        public void w2(int r2, int r3) {
            if (n.e(this.a) != null) goto L7;
            ScreenCaptureAudienceContainer r0 = n.g(this.a);
            if (r0 == null) goto L11;
            r0.w2(r2, r3);
            return;
        L11:
            return;
        L7:
            e r1 = n.e(this.a);
            if (r1 == null) goto L13;
            r1.w2(r2, r3);
            return;
        }
    }

    static {
        i = new a(null);
    }

    public n(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
        this.d = new j();
        this.g = new b(this);
        this.h = new c(this);
    }

    public static final /* synthetic */ e e(n r0) {
        return r0.c;
    }

    public static final /* synthetic */ j f(n r0) {
        return r0.d;
    }

    public static final /* synthetic */ ScreenCaptureAudienceContainer g(n r0) {
        return r0.e;
    }

    private final void h() {
        e r0 = this.c;
        if (r0 == null) goto L5;
        r0.p();
    L5:
        e r1 = this.c;
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        this.c = null;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void a() {
        e r0 = this.c;
        if (r0 == null) goto L7;
        if (r0 == null) goto L8;
        r0.l();
        return;
    L8:
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void b(@NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        if (this.e != null) goto L7;
        Activity r5 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.context");
        ScreenCaptureAudienceContainer r0 = new ScreenCaptureAudienceContainer(r5);
        this.e = r0;
        if ((r4 instanceof YYPlaceHolderView) == false) goto L7;
        ((YYPlaceHolderView) r4).c(r0);
    L7:
        ScreenCaptureAudienceContainer r6 = this.e;
        if (r6 == null) goto L11;
        r6.setFullScreenListener(this.g);
        return;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void c(int r1) {
        this.f = r1;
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
    public void d(boolean r6) {
        e0 r3 = null;
        ViewGroup.LayoutParams r4 = null;
        r4 = null;
        if (r6 == false) goto L60;
        if (this.c != null) goto L7;
        return;
    L7:
        ScreenLiveDataPresenter r7 = (ScreenLiveDataPresenter) this.a.getPresenter(ScreenLiveDataPresenter.class);
        if (r7 == null) goto L14;
        com.yy.hiyo.channel.cbase.context.c r8 = (com.yy.hiyo.channel.cbase.context.c) r7.getMvpContext();
        if (r8 == null) goto L14;
        com.yy.framework.core.m r9 = r8.getEnv();
        if (r9 == null) goto L14;
        Context r10 = r9.getContext();
    L16:
        if ((r10 instanceof AppCompatActivity) == false) goto L18;
        AppCompatActivity r11 = (AppCompatActivity) r10;
    L19:
        if (r11 == null) goto L21;
        t.b(r11, false);
    L21:
        BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r12 = this.a;
        if (r12 == null) goto L26;
        AbsChannelWindow r13 = r12.ef();
        if (r13 == null) goto L26;
        r4 = r13.getLayoutParams();
    L26:
        if (r4 == null) goto L29;
        r4.height = -1;
    L29:
        YYPlaceHolderView r14 = this.b;
        if (r14 != null) goto L32;
    L42:
        h();
        YYPlaceHolderView r15 = this.b;
        if (r15 == null) goto L56;
        if (r15.getParent() == null) goto L56;
        if ((r15.getParent() instanceof ViewGroup) == false) goto L56;
        ViewParent r2 = r15.getParent();     // Catch: Exception -> L50
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L50
        ((ViewGroup) r2).removeView(r15);     // Catch: Exception -> L50
    L50:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L56;
        throw e;
    L56:
        if (this.f == 1) goto L58;
        this.d.c("PLAYVIEW");
    L58:
        this.d.d();
        return;
    L32:
        if (r14.getParent() == null) goto L42;
        if ((r14.getParent() instanceof ViewGroup) == false) goto L42;
        ViewParent r5 = r14.getParent();     // Catch: Exception -> L37
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L37
        ((ViewGroup) r5).removeView(r14);     // Catch: Exception -> L37
    L37:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L42;
        throw e;
    L18:
        r11 = null;
    L14:
        r10 = null;
        goto L16
    L60:
        if (this.c == null) goto L62;
        return;
    L62:
        ScreenLiveDataPresenter r16 = (ScreenLiveDataPresenter) this.a.getPresenter(ScreenLiveDataPresenter.class);
        if (r16 == null) goto L69;
        com.yy.hiyo.channel.cbase.context.c r17 = (com.yy.hiyo.channel.cbase.context.c) r16.getMvpContext();
        if (r17 == null) goto L69;
        com.yy.framework.core.m r18 = r17.getEnv();
        if (r18 == null) goto L69;
        Context r19 = r18.getContext();
    L71:
        if ((r19 instanceof AppCompatActivity) == false) goto L73;
        AppCompatActivity r20 = (AppCompatActivity) r19;
    L74:
        if (r20 == null) goto L76;
        t.a(r20, false);
    L76:
        BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r21 = this.a;
        if (r21 == null) goto L79;
        AbsChannelWindow r22 = r21.ef();
    L80:
        e0 r1 = this.a.getChannel();
        Intrinsics.e(r1);
        Activity r23 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r23, "presenter.channel!!.context");
        YYPlaceHolderView r0 = new YYPlaceHolderView(r23);
        this.b = r0;
        if (r22 == null) goto L85;
        RelativeLayout r24 = r22.getExtLayer();
        if (r24 == null) goto L85;
        r24.addView(r0, new FrameLayout.LayoutParams(-1, -1));
    L85:
        e r25 = new e();
        this.c = r25;
        r25.q(this.d);
        e r26 = this.c;
        if (r26 == null) goto L97;
        BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r27 = this.a;
        if (r27 == null) goto L90;
        r3 = r27.getChannel();
    L90:
        Intrinsics.e(r3);
        BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r28 = this.a;
        Intrinsics.f(r28, "null cannot be cast to non-null type com.yy.hiyo.screencapturelive.presenters.MovieScreenLivePresenter");
        YYPlaceHolderView r29 = this.b;
        Intrinsics.e(r29);
        r26.b(r3, (MovieScreenLivePresenter) r28, r29);
        return;
    L97:
        return;
    L79:
        r22 = null;
        goto L80
    L73:
        r20 = null;
    L69:
        r19 = null;
        goto L71
    }

    @Override // com.yy.hiyo.screenlive.base.e
    @NotNull
    public com.yy.hiyo.screenlive.base.g getView() {
        return this.h;
    }

    @NotNull
    public final BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> i() {
        return this.a;
    }

    @Override // com.yy.hiyo.screenlive.base.e
    public void onDestroy() {
        h();
    }
}
