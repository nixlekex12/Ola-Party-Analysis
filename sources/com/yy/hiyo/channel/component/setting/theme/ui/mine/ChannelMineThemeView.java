package com.yy.hiyo.channel.component.setting.theme.ui.mine;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.databinding.v3;
import com.yy.hiyo.channel.theme.bean.BackgroundGoodsInfo;
import com.yy.hiyo.channel.theme.bean.ThemeModuleData;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelMineThemeView extends YYFrameLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.theme.callback.a a;

    @NotNull
    private final j b;

    @NotNull
    private v3 c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public ChannelMineThemeView(@NotNull Context r3, @NotNull com.yy.hiyo.channel.component.setting.theme.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r3);
        this.a = r4;
        this.b = k.b(ChannelMineThemeView$service$2.INSTANCE);
        v3 r5 = v3.c(LayoutInflater.from(r3), this, true);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(LayoutInflater.from(context), this, true)");
        this.c = r5;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        hc();
        this.c.b.setCallback(r4);
        this.c.b.setMeTab(true);
    }

    public static /* synthetic */ void gc(View r0) {
        jc(r0);
    }

    private final com.yy.hiyo.channel.theme.a getService() {
        return (com.yy.hiyo.channel.theme.a) this.b.getValue();
    }

    private static final void jc(View r1) {
        v.r().a(com.yy.appbase.a.d.g1);
    }

    @KvoMethodAnnotation(name = "kvp_theme_background_mine", sourceClass = ThemeModuleData.class, thread = 1)
    private final void onBackgroundsChanged(b r2) {
        List<BackgroundGoodsInfo> r3 = (List) r2.o();
        if (r3 != null) goto L5;
        r3 = r.m();
    L5:
        this.c.b.setData(r3);
    }

    @NotNull
    public final com.yy.hiyo.channel.component.setting.theme.callback.a getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void hc() {
        SimpleTitleBar r0 = this.c.c;
        r0.setLeftTitle(x0.k(R.string.tips_theme_my_tittle));
        r0.C3(R.drawable.icon_nav_back, new com.yy.hiyo.channel.component.setting.theme.ui.mine.a());
    }

    @NotNull
    public final View lc() {
        SimpleTitleBar r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.d(getService().getData());
        getService().rG(this.a.x(), null);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.U2();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.a();
    }
}
