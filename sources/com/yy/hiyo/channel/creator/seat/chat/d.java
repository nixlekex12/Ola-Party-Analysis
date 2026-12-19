package com.yy.hiyo.channel.creator.seat.chat;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.creator.databinding.v;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends l {

    @NotNull
    public static final b h = null;

    @Nullable
    private DefaultWindow a;

    @NotNull
    private com.yy.hiyo.channel.creator.seat.chat.a b;

    @NotNull
    private final v c;

    @Nullable
    private com.yy.hiyo.channel.creator.service.d d;
    private int f;

    @NotNull
    private final c g;

    public static final class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.channel.creator.service.d {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.service.d
        public void vd(int r2) {
            d.W(this.a, r2);
        }
    }

    static {
        h = new b(null);
    }

    public d(@Nullable Context r5) {
        super(r5);
        this.b = new com.yy.hiyo.channel.creator.seat.chat.a();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        v r7 = v.c(r2, this, false);     // Catch: Exception -> L5
    L7:
        this.c = r7;
        c r0 = new c(this);
        this.g = r0;
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(12);
        setContent(r7.b(), r1);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        this.b.d(r0);
        r7.c.setAdapter(this.b);
        r7.c.setOffscreenPageLimit(3);
        r7.c.addOnPageChangeListener(new a());
        r7.d.setViewPager(r7.c);
        r7.b.setOnClickListener(new com.yy.hiyo.channel.creator.seat.chat.c(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = v.c(r8, this, false);
        goto L7
    }

    public static /* synthetic */ void U(d r0, View r1) {
        V(r0, r1);
    }

    private static final void V(d r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.creator.service.d r3 = r1.d;
        if (r3 == null) goto L5;
        r3.vd(r1.f);
    L5:
        r1.X();
    }

    public static final /* synthetic */ void W(d r0, int r1) {
        r0.f = r1;
    }

    private final int getCurTabPos() {
        int r0 = this.f;
        if (r0 != 4) goto L5;
    L7:
        return 1;
    L5:
        if (r0 == 5) goto L7;
        return 0;
    }

    public final void X() {
        DefaultWindow r0 = this.a;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.a = null;
    }

    public final void Y(@NotNull DefaultWindow r2, @NotNull List<Integer> r3, int r4, @Nullable com.yy.hiyo.channel.creator.service.d r5) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r3, "supportList");
        this.a = r2;
        this.d = r5;
        r2.getPanelLayer().xc(this, true);
        showBlackMask(true);
        this.f = r4;
        this.b.e(r3, r4);
        this.b.notifyDataSetChanged();
        this.c.d.setCurrentTab(getCurTabPos());
        this.c.d.r();
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a = null;
    }
}
