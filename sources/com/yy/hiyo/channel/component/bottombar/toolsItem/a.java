package com.yy.hiyo.channel.component.bottombar.toolsItem;

import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.r1;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a implements r1 {

    @NotNull
    public static final C1267a d = null;
    public com.yy.hiyo.channel.cbase.context.c<?> a;
    public e0 b;
    public com.yy.appbase.push.pushhiido.a<e> c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.toolsItem.a$a, reason: collision with other inner class name */
    public static final class C1267a {
        private C1267a() {
        }

        public /* synthetic */ C1267a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1267a(null);
    }

    public a() {
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull h r2, @NotNull com.yy.appbase.push.pushhiido.a<e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof com.yy.hiyo.channel.cbase.context.c) == false) goto L6;
        com.yy.hiyo.channel.cbase.context.c<?> r4 = (com.yy.hiyo.channel.cbase.context.c) r2;
        q(r4);
        e0 r5 = r4.getChannel();
        Intrinsics.checkNotNullExpressionValue(r5, "mvpContext.channel");
        p(r5);
        o(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        com.yy.hiyo.channel.cbase.channelhiido.a.a.x3(String.valueOf(r3.f()), String.valueOf(r3.n()));
    }

    protected final int g(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        return (r2.n() * 100) + r2.f().getId();
    }

    @NotNull
    public final com.yy.appbase.push.pushhiido.a<e> h() {
        com.yy.appbase.push.pushhiido.a<e> r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("callback");
        return null;
    }

    @NotNull
    public final e0 i() {
        e0 r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("channel");
        return null;
    }

    @NotNull
    public final com.yy.hiyo.channel.cbase.context.c<?> j() {
        com.yy.hiyo.channel.cbase.context.c<?> r0 = this.a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mvpContext");
        return null;
    }

    @NotNull
    public final <P extends BasePresenter<?>> P k(@NotNull Class<P> r2) {
        Intrinsics.checkNotNullParameter(r2, "clazz");
        return (P) j().getPresenter(r2);
    }

    public final void l() {
        ChannelToolsPresenter r0 = (ChannelToolsPresenter) k(ChannelToolsPresenter.class);
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    protected final boolean m() {
        if (j().Eb(ILunMicPresenter.class) == true) goto L7;
        return false;
    L7:
        return ((ILunMicPresenter) j().getPresenter(ILunMicPresenter.class)).lf();
    }

    protected final boolean n(@NotNull h r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        if (r3.Eb(ILunMicPresenter.class) == false) goto L5;
        ILunMicPresenter r4 = (ILunMicPresenter) r3.getPresenter(ILunMicPresenter.class);
        if (r4.lf() == false) goto L5;
        if (r4.kf() == true) goto L11;
    L13:
        return false;
    L11:
        if (r4.jf() == true) goto L13;
        return true;
    L5:
        return i().t3().N();
    }

    public final void o(@NotNull com.yy.appbase.push.pushhiido.a<e> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void p(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void q(@NotNull com.yy.hiyo.channel.cbase.context.c<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    protected final void r() {
        ((BottomPresenter) k(BottomPresenter.class)).vi();
    }
}
