package com.yy.hiyo.matchlist.area;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.matchlist.area.ui.f;
import com.yy.hiyo.matchlistbase.screening.FilterConfig;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class FilterAreaWindow extends DefaultWindow {

    @NotNull
    private final com.yy.hiyo.matchlist.area.b a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final com.yy.hiyo.matchlistbase.b c;

    @NotNull
    private final com.yy.hiyo.matchlist.databinding.a d;

    @Nullable
    private com.yy.hiyo.matchlist.area.ui.d f;

    @Nullable
    private f g;

    @Nullable
    private com.yy.hiyo.matchlist.area.ui.b h;

    @Nullable
    private com.yy.hiyo.matchlistbase.screening.b i;

    @NotNull
    private String j;

    public static final class a implements com.yy.hiyo.matchlistbase.screening.b {
        final /* synthetic */ FilterAreaWindow a;

        a(FilterAreaWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.screening.b
        public void a(@NotNull com.yy.hiyo.matchlistbase.screening.a r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            Intrinsics.checkNotNullParameter(r3, "cityType");
            com.yy.hiyo.matchlistbase.screening.b r0 = FilterAreaWindow.wc(this.a);
            if (r0 == null) goto L5;
            r0.a(r2, r3);
        L5:
            this.a.getController().onBack();
        }
    }

    public static final class b implements com.yy.hiyo.matchlistbase.screening.b {
        final /* synthetic */ FilterAreaWindow a;

        b(FilterAreaWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.screening.b
        public void a(@NotNull com.yy.hiyo.matchlistbase.screening.a r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            Intrinsics.checkNotNullParameter(r3, "cityType");
            com.yy.hiyo.matchlistbase.screening.b r0 = FilterAreaWindow.wc(this.a);
            if (r0 == null) goto L5;
            r0.a(r2, r3);
        L5:
            this.a.getController().onBack();
        }
    }

    public static final class c implements com.yy.hiyo.matchlistbase.screening.b {
        final /* synthetic */ FilterAreaWindow a;

        c(FilterAreaWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.matchlistbase.screening.b
        public void a(@NotNull com.yy.hiyo.matchlistbase.screening.a r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            Intrinsics.checkNotNullParameter(r3, "cityType");
            com.yy.hiyo.matchlistbase.screening.b r0 = FilterAreaWindow.wc(this.a);
            if (r0 == null) goto L5;
            r0.a(r2, r3);
        L5:
            this.a.getController().onBack();
        }
    }

    public FilterAreaWindow(@NotNull Context r5, @NotNull com.yy.hiyo.matchlist.area.b r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "controller");
        super(r5, r6, "FilterAreaWindow");
        this.a = r6;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.c = (com.yy.hiyo.matchlistbase.b) ServiceManagerProxy.getService(com.yy.hiyo.matchlistbase.b.class);
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.matchlist.databinding.a r9 = com.yy.hiyo.matchlist.databinding.a.c(r2, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…eaWindowBinding::inflate)");
        this.d = r9;
        this.j = "";
        Bc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.matchlist.databinding.a.c(r10, r7, true);
        goto L7
    }

    private final void Ac(String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L17;
        Iterator<com.yy.hiyo.matchlistbase.screening.a> r0 = this.c.getData().getFilterConfig().getAllCitys().iterator();
    L6:
        if (r0.hasNext() == false) goto L11;
        com.yy.hiyo.matchlistbase.screening.a r1 = r0.next();
        if (Intrinsics.c(r1.a(), r5) == false) goto L6;
    L9:
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        xc(r1);
        return;
    L11:
        Iterator<com.yy.hiyo.matchlistbase.screening.a> r2 = this.c.getData().getFilterConfig().getPopularCitys().iterator();
    L13:
        if (r2.hasNext() == false) goto L24;
        r1 = r2.next();
        if (Intrinsics.c(r1.a(), r5) == false) goto L13;
    L24:
        return;
    }

    private final void Bc() {
        this.b.d(this.c.getData().getFilterConfig());
        this.d.d.setOnClickListener(new com.yy.hiyo.matchlist.area.c(this));
    }

    private static final void Cc(FilterAreaWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private final void Ec() {
        if ((!this.c.getData().getFilterConfig().getPopularCitys().isEmpty()) == true) goto L5;
        return;
    L5:
        if (this.g != null) goto L7;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        f r0 = new f(r1, new c(this));
        this.g = r0;
        YYPlaceHolderView r2 = this.d.h;
        Intrinsics.e(r0);
        r2.c(r0);
    L7:
        f r3 = this.g;
        if (r3 == null) goto L10;
        r3.w3(this.j);
    L10:
        f r4 = this.g;
        if (r4 == null) goto L15;
        r4.v3(this.c.getData().getFilterConfig().getPopularCitys());
        return;
    }

    public static /* synthetic */ void uc(FilterAreaWindow r0, View r1) {
        Cc(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.matchlistbase.screening.b wc(FilterAreaWindow r0) {
        return r0.i;
    }

    private final void xc(com.yy.hiyo.matchlistbase.screening.a r4) {
        if (this.f != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.f = new com.yy.hiyo.matchlist.area.ui.d(r1, new a(this));
    L5:
        YYPlaceHolderView r0 = this.d.f;
        com.yy.hiyo.matchlist.area.ui.d r2 = this.f;
        Intrinsics.e(r2);
        r0.c(r2);
        com.yy.hiyo.matchlist.area.ui.d r3 = this.f;
        if (r3 == null) goto L9;
        r3.s3(r4);
        return;
    }

    @NotNull
    public final com.yy.hiyo.matchlist.area.b getController() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.d.b();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.a();
    }

    public final void setCallback(@NotNull com.yy.hiyo.matchlistbase.screening.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.i = r2;
    }

    public final void setSelectId(@Nullable String r1) {
        if (r1 == null) goto L5;
        this.j = r1;
        Ac(r1);
        Ec();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_filter_all_city_list", sourceClass = FilterConfig.class)
    public final void updateAllCity(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if ((!this.c.getData().getFilterConfig().getAllCitys().isEmpty()) == true) goto L5;
        return;
    L5:
        if (this.h != null) goto L7;
        Context r0 = getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        com.yy.hiyo.matchlist.area.ui.b r4 = new com.yy.hiyo.matchlist.area.ui.b(r0, new b(this));
        this.h = r4;
        YYPlaceHolderView r1 = this.d.b;
        Intrinsics.e(r4);
        r1.c(r4);
    L7:
        com.yy.hiyo.matchlist.area.ui.b r5 = this.h;
        if (r5 == null) goto L12;
        r5.s3(this.c.getData().getFilterConfig().getAllCitys());
        return;
    }

    @KvoMethodAnnotation(name = "kvo_filter_popular_city_list", sourceClass = FilterConfig.class)
    public final void updatePopularCity(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Ec();
    }
}
