package com.yy.hiyo.channel.component.setting.theme.ui.tabs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.databinding.s;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import java.util.Collection;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelThemeViewPager extends YYConstraintLayout {

    @NotNull
    public static final a j = null;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.theme.callback.a d;

    @NotNull
    private s f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @NotNull
    private final com.yy.hiyo.channel.theme.a h;

    @NotNull
    private final j i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ChannelThemeViewPager a;

        public b(ChannelThemeViewPager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ChannelThemeViewPager.y3(this.a).getData().getTabs().isEmpty() == true) goto L5;
            return;
        L5:
            if (ChannelThemeViewPager.w3(this.a).d.isShowLoading() == true) goto L9;
            ChannelThemeViewPager.w3(this.a).d.showLoading();
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ChannelThemeViewPager a;

        public c(ChannelThemeViewPager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ChannelThemeViewPager.y3(this.a).getData().getTabs().isEmpty() == false) goto L6;
            ChannelThemeViewPager.w3(this.a).d.showError();
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ ChannelThemeViewPager a;

        public d(ChannelThemeViewPager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ChannelThemeViewPager.w3(this.a).d.showError();
        }
    }

    static {
        j = new a(null);
    }

    public ChannelThemeViewPager(@NotNull final Context r2, @NotNull com.yy.hiyo.channel.component.setting.theme.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.d = r3;
        s r4 = s.b(LayoutInflater.from(r2), this);
        Intrinsics.checkNotNullExpressionValue(r4, "inflate(LayoutInflater.from(context), this)");
        this.f = r4;
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.h = (com.yy.hiyo.channel.theme.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.theme.a.class);
        this.i = k.b(new ChannelThemeViewPager$tabsAdapter$2(r2, this));
        this.f.getRoot().setBackgroundColor(x0.b(R.color.white));
        this.f.h.setAdapter(getTabsAdapter());
        this.f.h.f(false);
        this.f.g.setOnClickListener(new com.yy.hiyo.channel.component.setting.theme.ui.tabs.a());
        this.f.h.addOnPageChangeListener(getTabsAdapter());
        s r5 = this.f;
        r5.b.setViewPager(r5.h);
        this.f.d.setRequestCallback(new com.yy.hiyo.channel.component.setting.theme.ui.tabs.b(this));
        z3();
    }

    private static final void B3(View r1) {
        v.r().a(com.yy.appbase.a.d.f1);
    }

    private final com.yy.hiyo.channel.component.setting.theme.b getTabsAdapter() {
        return (com.yy.hiyo.channel.component.setting.theme.b) this.i.getValue();
    }

    @KvoMethodAnnotation(name = "kvp_theme_background_tab", sourceClass = ThemeModuleData.class)
    private final void onTabsChanged(com.yy.base.event.kvo.b r4) {
        List<com.yy.hiyo.channel.theme.bean.a> r0 = (List) r4.o();
        if (r0 != null) goto L5;
        r0 = r.m();
    L5:
        getTabsAdapter().d(r0);
        this.f.b.r();
        if (r0.isEmpty() == false) goto L18;
        Collection r5 = (Collection) r4.p();
        if (r5 != null) goto L10;
    L13:
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        u.X(new b(this), 500);
        long r1 = 2000;
        Runnable r7 = new c(this);
    L17:
        u.X(r7, r1);
    L20:
        if (r0.size() >= 2) goto L22;
        SlidingTabLayout r8 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.channelSlidingTabs");
        com.yy.weight.extensions.k.E(r8);
        YYView r9 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.divideLine");
        com.yy.weight.extensions.k.E(r9);
        return;
    L22:
        SlidingTabLayout r10 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.channelSlidingTabs");
        com.yy.weight.extensions.k.Y(r10);
        YYView r11 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.divideLine");
        com.yy.weight.extensions.k.Y(r11);
        return;
    L16:
        r1 = 0;
        r7 = new d(this);
        goto L17
    L10:
        if (r5.isEmpty() == true) goto L13;
        r6 = false;
        goto L14
    L18:
        this.f.d.showContent();
        goto L20
    }

    public static /* synthetic */ void r3(ChannelThemeViewPager r0, int r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        B3(r0);
    }

    public static /* synthetic */ void t3(View r0) {
        u3(r0);
    }

    private static final void u3(View r1) {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.T2();
        v.r().a(com.yy.appbase.a.d.h1);
    }

    private static final void v3(ChannelThemeViewPager r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.d.showLoading();
        r0.d.sl(false);
    }

    public static final /* synthetic */ s w3(ChannelThemeViewPager r0) {
        return r0.f;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.theme.a y3(ChannelThemeViewPager r0) {
        return r0.h;
    }

    @NotNull
    public final View C3() {
        SimpleTitleBar r0 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.theme.callback.a getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.hiyo.channel.theme.a.C1776a.b(this.h, null, 1, null);
        this.g.d(this.h.getData());
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getTabsAdapter().destroy();
    }

    public final void z3() {
        SimpleTitleBar r0 = this.f.f;
        r0.setLeftTitle(x0.k(R.string.title_channel_atmosphere));
        r0.C3(R.drawable.icon_nav_back, new com.yy.hiyo.channel.component.setting.theme.ui.tabs.c());
    }
}
