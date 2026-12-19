package com.yy.hiyo.bbs.bussiness.location;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.callback.q;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.common.h0;
import com.yy.hiyo.bbs.bussiness.common.s;
import com.yy.hiyo.bbs.bussiness.common.t;
import com.yy.hiyo.bbs.bussiness.common.w;
import com.yy.hiyo.bbs.databinding.n3;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LocationDetailWindow extends LifecycleWindow implements com.yy.appbase.common.event.b, q {

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.location.a c;

    @NotNull
    private String d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final n3 g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    public static final class a implements AppBarLayout.OnOffsetChangedListener {
        final /* synthetic */ LocationDetailWindow a;

        a(LocationDetailWindow r1) {
            this.a = r1;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(@Nullable AppBarLayout r5, int r6) {
            if (r5 == null) goto L13;
            LocationDetailWindow r0 = this.a;
            double r7 = Math.abs((r6 * 1.0f) / r5.getTotalScrollRange());
            n3 r8 = LocationDetailWindow.Bc(r0);
            if (r7 > 0.5d) goto L6;
            String r9 = "";
            r8.c.setTitle("");
            if (Intrinsics.c(LocationDetailWindow.Bc(r0).j.getNavigationIcon(), LocationDetailWindow.Ec(r0)) == true) goto L15;
            LocationDetailWindow.Bc(r0).j.setNavigationIcon(LocationDetailWindow.Ec(r0));
            YYTextView r10 = LocationDetailWindow.Bc(r0).k;
        L11:
            r10.setText(r9);
            return;
        L15:
            return;
        L6:
            if (Intrinsics.c(r8.j.getNavigationIcon(), LocationDetailWindow.Cc(r0)) == true) goto L14;
            LocationDetailWindow.Bc(r0).j.setNavigationIcon(LocationDetailWindow.Cc(r0));
            r10 = LocationDetailWindow.Bc(r0).k;
            r9 = r0.getCity();
            goto L11
        L14:
            return;
        }
    }

    public LocationDetailWindow(@NotNull Context r3, @NotNull g0 r4, @NotNull com.yy.hiyo.bbs.bussiness.location.a r5, @NotNull com.yy.hiyo.mvp.base.h r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "uiCallback");
        Intrinsics.checkNotNullParameter(r5, "locationDetailCallback");
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "city");
        super(r6, r4, "LocationDetailWindow");
        this.c = r5;
        this.d = r7;
        this.f = kotlin.k.a(LazyThreadSafetyMode.NONE, LocationDetailWindow$blackNavDrawable$2.INSTANCE);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        n3 r10 = n3.c(r9);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(WindowLoc…onDetailBinding::inflate)");
        this.g = r10;
        this.h = kotlin.k.b(LocationDetailWindow$whiteNavDrawable$2.INSTANCE);
        this.i = kotlin.k.b(new LocationDetailWindow$thisEventHandlerProvider$2(this));
        getBaseLayer().addView(r10.b());
        r10.d.setOnClickListener(new k(this));
        r10.i.setText(this.d);
        Kc();
        Ic();
        Jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = n3.c(r11);
        goto L7
    }

    private static final void Ac(LocationDetailWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.G0();
    }

    public static final /* synthetic */ n3 Bc(LocationDetailWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ Drawable Cc(LocationDetailWindow r0) {
        return r0.getBlackNavDrawable();
    }

    public static final /* synthetic */ Drawable Ec(LocationDetailWindow r0) {
        return r0.getWhiteNavDrawable();
    }

    private final void Ic() {
        this.g.c.setContentScrimColor(x0.b(R.color.white));
        this.g.c.setExpandedTitleTextAppearance(R.style.toolbar_expand_text_style);
        this.g.c.setCollapsedTitleTextAppearance(R.style.toolbar_text_style);
        if (e0.i() == false) goto L6;
        this.g.c.setCollapsedTitleGravity(8388613);
        this.g.c.setExpandedTitleGravity(8388693);
        return;
    }

    private final void Jc() {
        CommonPostListView r0 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.postListView");
        CommonPostListView.G0(r0, 8, null, 2, null);
        this.g.h.setEventHandlerProvider(getThisEventHandlerProvider());
        this.g.h.setCallback(this);
        this.g.h.setEnterPostDetailParam(16);
        this.g.h.setPostAttachType(19);
        this.g.h.setAutoActivityPause(true);
    }

    private final void Kc() {
        if ((getContext() instanceof AppCompatActivity) == false) goto L5;
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ((AppCompatActivity) r0).setSupportActionBar(this.g.j);
    L5:
        this.g.j.setNavigationIcon(getBlackNavDrawable());
        this.g.c.setContentScrimColor(x0.b(R.color.white));
        this.g.j.setNavigationOnClickListener(new l(this));
        this.g.b.addOnOffsetChangedListener(new a(this));
    }

    private static final void Mc(LocationDetailWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.onBack();
    }

    public static /* synthetic */ void Vc(LocationDetailWindow r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        r0.Uc(r1);
    }

    private final Drawable getBlackNavDrawable() {
        return (Drawable) this.f.getValue();
    }

    private final LocationDetailWindow$thisEventHandlerProvider$2.a getThisEventHandlerProvider() {
        return (LocationDetailWindow$thisEventHandlerProvider$2.a) this.i.getValue();
    }

    private final Drawable getWhiteNavDrawable() {
        return (Drawable) this.h.getValue();
    }

    public static /* synthetic */ void wc(LocationDetailWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void xc(LocationDetailWindow r0, View r1) {
        Mc(r0, r1);
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void C() {
        this.c.C();
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.e0 Fc(int r2) {
        return this.g.h.o0(r2);
    }

    public final void Nc(@NotNull com.yy.hiyo.bbs.base.bean.e0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.g.h.x1(new t(r3));
        this.g.h.d1(0, true);
    }

    public final void Oc(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        this.g.h.x1(new com.yy.hiyo.bbs.bussiness.common.a(r3, r4));
    }

    public final void Sc(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        this.g.h.x1(new s(r3, r4));
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void T() {
        this.c.T();
    }

    public final void Tc(boolean r2) {
        if (r2 == false) goto L4;
        RecycleImageView r3 = this.g.d;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.g.d;
        r0 = 8;
        goto L5
    }

    public final void Uc(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "tips");
        this.g.h.x1(new com.yy.hiyo.bbs.bussiness.common.g0(r3));
    }

    public final void Yc(@Nullable Long r5) {
        if (r5 == null) goto L5;
        this.g.g.setText(x0.l(R.string.short_tips_post_count, new Object[]{r5}));
        return;
    }

    public final void ad(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "currentCity");
        this.d = r2;
        this.g.i.setText(r2);
    }

    public final void bd(@NotNull com.yy.hiyo.bbs.base.bean.e0 r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.g.h.x1(new w(r3));
    }

    @NotNull
    public final String getCity() {
        return this.d;
    }

    @NotNull
    public final com.yy.hiyo.bbs.bussiness.location.a getLocationDetailCallback() {
        return this.c;
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void h() {
        this.c.h();
    }

    public final void hide() {
        this.g.h.hide();
    }

    @Override // com.yy.hiyo.bbs.base.callback.q
    public void i() {
        this.c.i();
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.g.h.W0();
    }

    public final void setCity(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void show() {
        this.g.h.show();
    }

    public final void showLoading() {
        this.g.h.showLoading();
    }

    public final void showNoData() {
        this.g.h.x1(new h0());
    }
}
