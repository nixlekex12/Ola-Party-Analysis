package com.yy.hiyo.channel.component.spaceroomprofile;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.databinding.o5;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f0 extends YYLinearLayout {

    @NotNull
    public static final c g = null;

    @NotNull
    private final String a;

    @NotNull
    private final i b;

    @NotNull
    private final AbsChannelWindow c;

    @NotNull
    private final o5 d;

    @Nullable
    private SpaceRoomProfileInfoView f;

    public static final class a extends PagerAdapter {
        final /* synthetic */ SpaceRoomProfileInfoView h;
        final /* synthetic */ SpaceRoomProfileOnlineView i;

        a(SpaceRoomProfileInfoView r1, SpaceRoomProfileOnlineView r2) {
            this.h = r1;
            this.i = r2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "item");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            if (r3 != 0) goto L6;
            r2.addView(this.h);
            return this.h;
        L6:
            r2.addView(this.i);
            return this.i;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "item");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ SpaceRoomProfileOnlineView a;
        final /* synthetic */ f0 b;
        final /* synthetic */ SpaceRoomProfileInfoView c;

        b(SpaceRoomProfileOnlineView r1, f0 r2, SpaceRoomProfileInfoView r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r10) {
            String r1 = null;
            if (r10 != 1) goto L13;
            this.a.U();
            com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "online_tab_expose").p("room_id", f0.r(this.b));
            com.yy.hiyo.channel.base.service.j r7 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(f0.r(this.b));
            if (r7 == null) goto L11;
            com.yy.hiyo.channel.base.service.plugin.a r8 = r7.R2();
            if (r8 == null) goto L11;
            ChannelPluginData r9 = r8.yf();
            if (r9 == null) goto L11;
            String r11 = r9.getPluginId();
        L12:
            com.yy.yylite.commonbase.hiido.i.O(r6.p("game_id", r11));
        L11:
            r11 = null;
        L13:
            if (r10 != 0) goto L23;
            this.c.m0();
            com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_information_expose").p("room_id", f0.r(this.b));
            com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(f0.r(this.b));
            if (r0 == null) goto L21;
            com.yy.hiyo.channel.base.service.plugin.a r2 = r0.R2();
            if (r2 == null) goto L21;
            ChannelPluginData r3 = r2.yf();
            if (r3 == null) goto L21;
            r1 = r3.getPluginId();
        L21:
            com.yy.yylite.commonbase.hiido.i.O(r12.p("game_id", r1));
            return;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new c(null);
    }

    public f0(@NotNull Context r4, @NotNull String r5, @NotNull i r6, @NotNull AbsChannelWindow r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mCid");
        Intrinsics.checkNotNullParameter(r6, "mListener");
        Intrinsics.checkNotNullParameter(r7, "mWindow");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        o5 r10 = o5.c(r9, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Vie…mProfileBinding::inflate)");
        this.d = r10;
        setOrientation(1);
        SpaceRoomProfileInfoView r11 = new SpaceRoomProfileInfoView(r4, this.a, this.b, this.c);
        this.f = r11;
        SpaceRoomProfileOnlineView r12 = new SpaceRoomProfileOnlineView(r4, this.a, this.b);
        r10.c.setAdapter(new a(r11, r12));
        r10.c.addOnPageChangeListener(new b(r12, this, r11));
        SpaceRoomProfileIndicator r13 = r10.b;
        YYViewPager r14 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r14, "mBinding.vsrpPager");
        r13.setViewPager(r14);
        r10.b.setChannelInfo(this.a);
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_information_expose").p("room_id", this.a);
        com.yy.hiyo.channel.base.service.j r16 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
        if (r16 == null) goto L14;
        com.yy.hiyo.channel.base.service.plugin.a r17 = r16.R2();
        if (r17 == null) goto L14;
        ChannelPluginData r18 = r17.yf();
        if (r18 == null) goto L14;
        String r19 = r18.getPluginId();
    L15:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("game_id", r19));
        return;
    L14:
        r19 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r20 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r20, "from(context)");
        r10 = o5.c(r20, this, true);
        goto L7
    }

    public static final /* synthetic */ String r(f0 r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void s() {
        SpaceRoomProfileInfoView r0 = this.f;
        if (r0 == null) goto L6;
        r0.l0();
        return;
    }
}
