package com.yy.hiyo.channel.component.channellist.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.pushsvc.BuildConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetEndPageRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class DrawerLiveDataLayout extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.subpage.databinding.a d;
    private long f;
    private int g;

    @NotNull
    private final h h;

    public DrawerLiveDataLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public DrawerLiveDataLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.subpage.databinding.a r7 = com.yy.hiyo.channel.subpage.databinding.a.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(\n        …inding::inflate\n        )");
        this.d = r7;
        this.h = new h(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.channel.subpage.databinding.a.b(r8, this);
        goto L7
    }

    private final String B3(int r8) {
        int r0 = r8 / BuildConfig.VERSION_CODE;
        int r1 = (r8 - (r0 * BuildConfig.VERSION_CODE)) / 60;
        int r9 = r8 % 60;
        StringBuilder r2 = new StringBuilder();
        r2.append("");
        if (r0 >= 10) goto L5;
        StringBuilder r6 = new StringBuilder();
        r6.append('0');
    L6:
        r6.append(r0);
        r6.append(':');
        r2.append(r6.toString());
        String r3 = r2.toString();
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        if (r1 >= 10) goto L9;
        StringBuilder r5 = new StringBuilder();
        r5.append('0');
    L10:
        r5.append(r1);
        r5.append(':');
        r4.append(r5.toString());
        String r7 = r4.toString();
        StringBuilder r10 = new StringBuilder();
        r10.append(r7);
        if (r9 >= 10) goto L13;
        StringBuilder r11 = new StringBuilder();
        r11.append('0');
        r11.append(r9);
        String r12 = r11.toString();
    L14:
        r10.append(r12);
        return r10.toString();
    L13:
        r12 = String.valueOf(r9);
        goto L14
    L9:
        r5 = new StringBuilder();
        goto L10
    L5:
        r6 = new StringBuilder();
        goto L6
    }

    private static final void C3(DrawerLiveDataLayout r2, final j0 r3, Pair r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$viewModel");
        if (com.yy.appbase.extension.a.a((Boolean) r4.getFirst()) == false) goto L5;
        com.yy.weight.e.a(r2.d.l, 0, 0, R.drawable.icon_create_room_black_arrow_right, 0);
        r2.d.l.setOnClickListener(new g(r3));
        return;
    L5:
        com.yy.weight.e.a(r2.d.l, 0, 0, 0, 0);
    }

    private static final void D3(j0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewModel");
        r0.qe();
    }

    private static final void H3(j0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewModel");
        r0.x7();
    }

    private static final void J3(j0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewModel");
        r0.x7();
    }

    public static /* synthetic */ void r3(j0 r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void s3(DrawerLiveDataLayout r0, j0 r1, Pair r2) {
        C3(r0, r1, r2);
    }

    private final void setVideoShowTime(int r3) {
        if (r3 > 0) goto L4;
        return;
    L4:
        if (r3 <= this.g) goto L8;
        this.g = r3;
        this.f = System.currentTimeMillis();
        removeCallbacks(this.h);
        post(this.h);
        return;
    }

    public static /* synthetic */ void t3(j0 r0, View r1) {
        H3(r0, r1);
    }

    public static /* synthetic */ void u3(j0 r0, View r1) {
        J3(r0, r1);
    }

    public static final /* synthetic */ String v3(DrawerLiveDataLayout r0, int r1) {
        return r0.B3(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.subpage.databinding.a w3(DrawerLiveDataLayout r0) {
        return r0.d;
    }

    public static final /* synthetic */ int y3(DrawerLiveDataLayout r0) {
        return r0.g;
    }

    public static final /* synthetic */ long z3(DrawerLiveDataLayout r2) {
        return r2.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setEndPageRes(@Nullable GetEndPageRes r4) {
        if (r4 == null) goto L5;
        com.yy.weight.extensions.k.Y(this);
        com.yy.base.logger.m.l("DrawerLiveDataLayout", "setEndPageRes, enterCount:%s, fanCount:%s, videoShowTime:%s", new Object[]{r4.enter_count, r4.fan_count, r4.video_show_time});
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "sidebar_data_center_show"));
        Integer r5 = r4.video_show_time;
        Intrinsics.checkNotNullExpressionValue(r5, "video_show_time");
        setVideoShowTime(r5.intValue());
        return;
    }

    public void setViewModel(@NotNull final j0 r4) {
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        r4.Ge().j(r4.mo770getLifeCycleOwner(), new d(this, r4));
        this.d.p.setOnClickListener(new e(r4));
        this.d.o.setOnClickListener(new f(r4));
    }
}
