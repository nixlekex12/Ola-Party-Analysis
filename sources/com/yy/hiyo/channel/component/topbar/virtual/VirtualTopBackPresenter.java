package com.yy.hiyo.channel.component.topbar.virtual;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class VirtualTopBackPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private b h;
    private boolean i;

    @NotNull
    private final a j;

    public static final class a implements com.yy.hiyo.channel.component.topbar.a {
        final /* synthetic */ VirtualTopBackPresenter a;

        a(VirtualTopBackPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void a() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.g(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void b() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void c() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void clickBack() {
            this.a.jf();
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void d() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void e() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.i(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void f() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void g(@NotNull String r1) {
            com.yy.hiyo.channel.component.topbar.a.C1373a.e(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void h() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.l(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void i() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void j() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void k() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.topbar.a
        public void l() {
            com.yy.hiyo.channel.component.topbar.a.C1373a.h(this);
        }
    }

    public VirtualTopBackPresenter() {
        this.j = new a(this);
    }

    public final void jf() {
        ((BaseVirtualTopPresenter) getPresenter(BaseVirtualTopPresenter.class)).Ef();
    }

    public final void kf(boolean r2) {
        this.i = r2;
        b r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == null) goto L12;
        if (r2 == false) goto L9;
        int r3 = 0;
    L10:
        r0.setVisibility(r3);
        return;
    L9:
        r3 = 8;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        b r0 = new b(r1);
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        b r5 = this.h;
        if (r5 == null) goto L8;
        r5.setOnViewClickListener(this.j);
    L8:
        b r6 = this.h;
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");
        StatusBarManager r2 = StatusBarManager.INSTANCE;
        Context r3 = r6.getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        r2.offsetView((Activity) r3, r6, ef());
        b r7 = this.h;
        if (r7 == null) goto L11;
        r7.t3();
    L11:
        b r8 = this.h;
        if (r8 != null) goto L15;
        return;
    L15:
        if (this.i == false) goto L17;
        int r9 = 0;
    L18:
        r8.setVisibility(r9);
        return;
    L17:
        r9 = 8;
        goto L18
    }
}
