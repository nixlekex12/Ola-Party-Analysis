package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import com.bumptech.glide.load.DataSource;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.mvp.base.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class TagRankPage extends YYFrameLayout implements b {

    @NotNull
    private final String a;

    @NotNull
    private final List<e> b;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.e c;

    public static final class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ TagRankPage a;

        a(TagRankPage r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            RecycleImageView r4 = TagRankPage.mc(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.headerCover");
            com.yy.weight.extensions.k.Y(r4);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            RecycleImageView r3 = TagRankPage.mc(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.headerCover");
            com.yy.weight.extensions.k.Y(r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    @JvmOverloads
    public TagRankPage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public TagRankPage(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        String r6 = x1.v(w0.i(), CommonExtensionsKt.d(140).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r6, "getThumbnailPostfixPx(\n …, 140.dp2Px(), true\n    )");
        this.a = r6;
        this.b = new ArrayList();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.databinding.e r9 = com.yy.hiyo.bbs.databinding.e.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Bbs…eTagRankBinding::inflate)");
        this.c = r9;
        CollapsingToolbarLayout r10 = r9.c;
        if (e0.f() == false) goto L10;
        int r11 = 19;
    L11:
        r10.setCollapsedTitleGravity(r11);
        return;
    L10:
        r11 = 21;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r12 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r9 = com.yy.hiyo.bbs.databinding.e.c(r12, this, true);
        goto L7
    }

    public /* synthetic */ TagRankPage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private final void Ac(d r4) {
        this.c.b.addOnOffsetChangedListener(new j(this));
        this.c.k.setTitle(r4.d());
        this.c.c.setExpandedTitleColor(-1);
        this.c.c.setContentScrimColor(-1);
        this.c.c.setCollapsedTitleTextColor(-16777216);
        this.c.g.setText(r4.c());
        if (r4.a().length() <= 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        this.c.d.setText(r4.a());
        YYTextView r1 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.headerBottomText");
        com.yy.weight.extensions.k.Y(r1);
    L10:
        com.yy.base.imageloader.g.s0(this.c.f, r4.b() + this.a).i(x0.e(R.drawable.yylite_launcher)).v(new a(this)).m();
        return;
    L9:
        YYTextView r2 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.headerBottomText");
        com.yy.weight.extensions.k.E(r2);
        goto L10
    L5:
        r0 = false;
        goto L7
    }

    private static final void Bc(TagRankPage r1, AppBarLayout r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.getTotalScrollRange() <= 0) goto L5;
        float r4 = (Math.abs(r3) * 1.0f) / r2.getTotalScrollRange();
    L6:
        r1.uc(r4);
        return;
    L5:
        r4 = 0.0f;
        goto L6
    }

    public static /* synthetic */ void gc(TagRankPage r0, AppBarLayout r1, int r2) {
        Bc(r0, r1, r2);
    }

    public static /* synthetic */ void hc(TagRankPage r0) {
        setPresenter$lambda$9(r0);
    }

    public static /* synthetic */ void jc(com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a r0, int r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void lc(com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a r0, com.scwang.smartrefresh.layout.api.i r1) {
        xc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.databinding.e mc(TagRankPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ List pc(TagRankPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void qc(TagRankPage r0, d r1) {
        r0.Ac(r1);
    }

    private static final void setPresenter$lambda$9(TagRankPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.b.isEmpty() == false) goto L6;
        r1.c.j.showLoading();
        return;
    }

    private final void uc(float r3) {
        YYToolBar r0 = this.c.k;
        if (r3 <= 0.5f) goto L5;
        int r4 = R.drawable.nav_back_black;
    L6:
        r0.setNavigationIcon(r4);
        return;
    L5:
        r4 = R.drawable.nav_back_white;
        goto L6
    }

    private static final void wc(com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$presenter");
        r0.loadMore();
    }

    private static final void xc(com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "$presenter");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.loadMore();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setPresenter(@NotNull final com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a r7) {
        Intrinsics.checkNotNullParameter(r7, "presenter");
        final me.drakeet.multitype.f r0 = new me.drakeet.multitype.f(this.b);
        this.c.h.setAdapter(r0);
        r0.w(e.class, new AnonymousClass1(r7));
        this.c.j.setRequestCallback(new g(r7));
        this.c.i.R(new h(r7));
        this.c.i.J(true);
        LiveData<d> r1 = r7.ae();
        x.a r2 = x.c;
        r1.j(r2.a(this), new com.yy.hiyo.mvp.base.a.f(new TagRankPage$setPresenter$$inlined$observe$1(this)));
        r7.M8().j(r2.a(this), new com.yy.hiyo.mvp.base.a.f(new TagRankPage$setPresenter$$inlined$observe$2(this, r0)));
        r7.Me().j(r2.a(this), new com.yy.hiyo.mvp.base.a.f(new TagRankPage$setPresenter$$inlined$observe$3(this)));
        r7.J8().j(r2.a(this), new com.yy.hiyo.mvp.base.a.f(new TagRankPage$setPresenter$$inlined$observe$4(this, r0)));
        postDelayed(new i(this), 1000);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank.a) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }
}
