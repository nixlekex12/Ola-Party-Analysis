package com.yy.hiyo.gamelist.home.tag;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ClassComment", "ViewConstructor"})
@SourceDebugExtension
public final class TagMainPage extends YYLinearLayout implements com.yy.hiyo.mvp.base.g {

    @NotNull
    private final DefaultWindow a;

    @NotNull
    private final com.yy.hiyo.gamelist.base.bean.f b;
    private r c;
    private boolean d;

    @NotNull
    private final com.yy.hiyo.gamelist.databinding.f f;

    public static final class a implements l {
        final /* synthetic */ TagMainPage a;

        a(TagMainPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.tag.l
        public void a(@Nullable m r2) {
            if (r2 == null) goto L13;
            r r0 = TagMainPage.H(this.a);
            if (r0 != null) goto L6;
            Intrinsics.x("presenter");
            r0 = null;
        L6:
            List<m> r1 = r0.gb().f();
            if (r1 == null) goto L9;
            int r3 = r1.indexOf(r2);
        L10:
            if (r3 < 0) goto L14;
            TagMainPage.J(this.a, r3);
            return;
        L14:
            return;
        L9:
            r3 = -1;
            goto L10
        }

        @Override // com.yy.hiyo.gamelist.home.tag.l
        @Nullable
        public com.yy.hiyo.gamelist.base.bean.f x() {
            return TagMainPage.F(this.a);
        }
    }

    public static final class b extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ TagMainPage a;

        b(TagMainPage r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            super.onPageSelected(r2);
            TagMainPage.J(this.a, r2);
        }
    }

    public static final class c implements com.yy.weight.tablayout.e {
        final /* synthetic */ List<m> a;
        final /* synthetic */ r b;

        c(List<m> r1, r r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r1) {
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r2) {
            List<m> r0 = this.a;
            if (r0 == null) goto L8;
            m r3 = (m) kotlin.collections.r.k0(r0, r2);
            if (r3 == null) goto L9;
            r r1 = this.b;
            com.yy.hiyo.gamelist.home.statistics.f.b(r3.a(), r1.x().a());
            return;
        L9:
            return;
        }
    }

    public TagMainPage(@NotNull DefaultWindow r3, @NotNull com.yy.hiyo.gamelist.base.bean.f r4) {
        Intrinsics.checkNotNullParameter(r3, "window");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        super(r3.getContext());
        this.a = r3;
        this.b = r4;
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.gamelist.databinding.f r7 = com.yy.hiyo.gamelist.databinding.f.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Hom…eTagPageBinding::inflate)");
        this.f = r7;
        setOrientation(1);
        r7.g.setNavigationOnClickListener(new b0(this));
        final a r8 = new a(this);
        r7.c.setOnClickListener(new c0(r8));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.yy.hiyo.gamelist.databinding.f.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void A(a r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void B(List r0, String r1) {
        O(r0, r1);
    }

    private static final void C(TagMainPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Context r2 = r0.getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).onBackPressed();
    }

    private static final void D(a r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        com.yy.framework.core.v.r().e(com.yy.appbase.a.m.b, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.databinding.f E(TagMainPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.base.bean.f F(TagMainPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ r H(TagMainPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ void J(TagMainPage r0, int r1) {
        r0.T(r1);
    }

    private final void K(final r r4) {
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        r4.S4().j(r4.mo770getLifeCycleOwner(), new a0(this, r4));
    }

    private static final void L(final TagMainPage r3, final r r4, final List r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$presenter");
        if (r5 == null) goto L6;
        YYViewPager r0 = r3.f.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.viewPager");
        r0.setAdapter(new s(r5, r0, r3.b));
        r3.f.h.setOffscreenPageLimit(1);
        r3.f.h.addOnPageChangeListener(new b(r3));
        com.yy.hiyo.gamelist.databinding.f r1 = r3.f;
        r1.f.setViewPager(r1.h);
        int r2 = r4.Sa();
        r3.f.h.setCurrentItem(r2, false);
        r3.T(r2);
        r4.vc().j(r4.mo770getLifeCycleOwner(), new d0(r4, r3, r5));
        return;
    }

    private static final void M(r r1, TagMainPage r2, List r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "$presenter");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$it");
        Intrinsics.checkNotNullExpressionValue(r4, "gid");
        if (r4.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        r1.Qa();
        r2.N(r3, r4);
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void N(final List<PageInfo> r2, final String r3) {
        com.yy.base.taskexecutor.u.X(new e0(r2, r3), 2000);
    }

    private static final void O(List r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "$pages");
        Intrinsics.checkNotNullParameter(r2, "$gid");
        PageInfo r3 = (PageInfo) kotlin.collections.r.k0(r1, 0);
        if (r3 == null) goto L8;
        x r4 = r3.b();
        if (r4 == null) goto L9;
        r4.xc(r2);
        return;
    L9:
        return;
    }

    private static final void P(TagMainPage r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L5;
        r1.f.d.showLoading();
        return;
    L5:
        r1.f.d.showContent();
        YYLinearLayout r3 = r1.f.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.contentLayout");
        com.yy.weight.extensions.k.Y(r3);
    }

    private final void T(int r7) {
        r r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("presenter");
        r0 = null;
    L5:
        List<PageInfo> r1 = r0.S4().f();
        if (r1 == null) goto L21;
        int r3 = 0;
        Iterator<T> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L21;
        Object r4 = r2.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L13;
        kotlin.collections.r.v();
    L13:
        PageInfo r6 = (PageInfo) r4;
        if (r3 != r7) goto L19;
        r r8 = this.c;
        if (r8 != null) goto L18;
        Intrinsics.x("presenter");
        r8 = null;
    L18:
        r8.b9(r6);
        r6.g();
    L20:
        r3 = r5;
        goto L9
    L19:
        r6.f();
    L21:
        this.f.f.setCurrentTab(r7);
    }

    public static /* synthetic */ void r(TagMainPage r0, View r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void s(r r0, TagMainPage r1, List r2, String r3) {
        M(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u(TagMainPage r0, Boolean r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void z(TagMainPage r0, r r1, List r2) {
        L(r0, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onShow() {
        r r0 = this.c;
        if (r0 == null) goto L13;
        r r1 = null;
        if (r0 != null) goto L7;
        Intrinsics.x("presenter");
        r0 = null;
    L7:
        K(r0);
        TagMainPage$onShow$observer$1 r2 = new TagMainPage$onShow$observer$1(this);
        r r3 = this.c;
        if (r3 != null) goto L10;
        Intrinsics.x("presenter");
    L11:
        com.yy.hiyo.mvp.base.a.c(r1.gb(), this, r2);
        return;
    L10:
        r1 = r3;
        goto L11
    }

    public void setPresenter(@NotNull final r r5) {
        Intrinsics.checkNotNullParameter(r5, "presenter");
        this.c = r5;
        r5.gb().j(com.yy.hiyo.mvp.base.x.c.a(this), new com.yy.hiyo.mvp.base.a.s(new TagMainPage$setPresenter$$inlined$observe$1(this, r5)));
        r5.W0().j(r5.mo770getLifeCycleOwner(), new z(this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((r) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
