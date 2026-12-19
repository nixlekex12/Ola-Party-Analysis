package com.yy.hiyo.channel.module.recommend.v5;

import android.view.View;
import androidx.lifecycle.t;
import com.yy.appbase.deeplink.data.DeepLinkChannelParam;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.module.recommend.v2.main.ChannelListPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyPageDelegate implements com.yy.hiyo.channel.module.recommend.base.h {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final t<Boolean> b;
    private boolean c;

    @NotNull
    private final kotlin.j d;

    @Nullable
    private Function1<? super com.yy.hiyo.channel.module.recommend.base.g, Unit> e;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ PartyPageDelegate a;

        public a(PartyPageDelegate r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PartyPageDelegate.e(this.a).onPageShown();
        }
    }

    public PartyPageDelegate(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
        this.b = new t();
        this.d = k.b(new PartyPageDelegate$partyPage$2(this));
    }

    public static final /* synthetic */ com.yy.hiyo.mvp.base.h d(PartyPageDelegate r0) {
        return r0.a;
    }

    public static final /* synthetic */ PartyPage e(PartyPageDelegate r0) {
        return r0.g();
    }

    private final PartyPage g() {
        return (PartyPage) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.h
    public void A() {
        g().onPageHide();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.h
    @NotNull
    public View B() {
        return g();
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.h
    public void C() {
        g().onAttach(this.c);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.g
    public void a(long r2) {
        g().Ac(r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.g
    public void b(int r11, @Nullable DeepLinkChannelParam r12) {
        if (r12 == null) goto L5;
        long r3 = r12.getTargetChannelTabId();
    L7:
        if (r3 != (-1)) goto L9;
    L11:
        if (r12 == null) goto L13;
        Integer r1 = Integer.valueOf(r12.getTargetChannelTopBar());
    L14:
        if (r1 == null) goto L19;
        if (this.a.isDestroy() == true) goto L19;
        ChannelListPresenter.jf((ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class), r12.getTargetChannelTopBar(), r11, 0, r12.getSubTabIndex(), 4, null);
    L21:
        if (r12 != null) goto L23;
        return;
    L23:
        if (this.a.isDestroy() == true) goto L27;
        g().refreshDataFromCache();
        ((ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class)).tf(r12);
        return;
    L27:
        return;
    L19:
        if (this.a.isDestroy() == true) goto L21;
        ((ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class)).hf(r11);
        goto L21
    L13:
        r1 = null;
        goto L14
    L9:
        if (this.a.isDestroy() == true) goto L11;
        ((ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class)).gf(r3);
        goto L21
    L5:
        r3 = -1;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.g
    public void c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        ((ChannelListPresenter) this.a.getPresenter(ChannelListPresenter.class)).ff(r3);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.g
    public void destroy() {
        PartyPage r0 = g();
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        Function1<com.yy.hiyo.channel.module.recommend.base.g, Unit> r1 = f();
        if (r1 == null) goto L9;
        r1.invoke(this);
        return;
    }

    @Nullable
    public Function1<com.yy.hiyo.channel.module.recommend.base.g, Unit> f() {
        return this.e;
    }

    public void h(@Nullable Function1<? super com.yy.hiyo.channel.module.recommend.base.g, Unit> r1) {
        this.e = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.h
    public void z() {
        g().onPageShow();
        u.X(new a(this), 0);
    }
}
