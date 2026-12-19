package com.yy.hiyo.channel.component.channellist.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import kotlin.Pair;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
final class PartyDataLayout extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.subpage.databinding.d d;

    @JvmOverloads
    public PartyDataLayout(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PartyDataLayout(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.subpage.databinding.d r8 = com.yy.hiyo.channel.subpage.databinding.d.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…taLayoutBinding::inflate)");
        this.d = r8;
        setBackgroundColor(-1);
        r8.b.setOnClickListener(new z(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.subpage.databinding.d.b(r9, this);
        goto L7
    }

    public /* synthetic */ PartyDataLayout(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(PartyDataLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P3();
    }

    private final Pair<View, BubbleTextView> C3(String r4) {
        View r0 = View.inflate(getContext(), R.layout.dialog_bena_pop, null);
        r0.setBackgroundColor(x0.b(R.color.color_cc000000));
        BubbleTextView r2 = (BubbleTextView) r0.findViewById(R.id.create_bubble_tv);
        r2.setText(r4);
        r2.setFillColor(x0.b(R.color.color_cc000000));
        r2.setTextColor(x0.b(R.color.white));
        r2.setCornerRadius(w0.d(5.0f));
        return new Pair(r0, r2);
    }

    private final String D3(int r4, long r5, int r7) {
        if (r5 <= 0) goto L5;
        String r6 = p1.o(x0.k(r4), new Object[]{p1.t(r5, r7)});
        Intrinsics.checkNotNullExpressionValue(r6, "{\n            StringUtil…)\n            )\n        }");
        return r6;
    L5:
        return "---";
    }

    static /* synthetic */ String H3(PartyDataLayout r0, int r1, long r2, int r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r4 = 1;
    L6:
        return r0.D3(r1, r2, r4);
    }

    private static final void J3(PartyDataLayout r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (r3.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        r2.d.h.setText(x0.k(R.string.channel_drawer_title_party_data) + '(' + r3 + ')');
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void K3(PartyDataLayout r8, Integer r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.d.d.setText(H3(r8, R.string.channel_common_plus_with_string, r9.intValue(), 0, 4, null));
    }

    private static final void L3(PartyDataLayout r4, Integer r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.d.j.setText(r4.D3(R.string.channel_common_plus_with_string, r5.intValue(), 3));
    }

    private static final void M3(PartyDataLayout r8, Integer r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.d.f.setText(H3(r8, R.string.channel_common_plus_with_string, r9.intValue(), 0, 4, null));
    }

    private static final void N3(PartyDataLayout r2, final j0 r3, Pair r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$viewModel");
        if (com.yy.appbase.extension.a.a((Boolean) r4.getFirst()) == false) goto L5;
        com.yy.weight.e.a(r2.d.h, 0, 0, R.drawable.icon_create_room_black_arrow_right, 0);
        r2.d.h.setOnClickListener(new g0(r3));
        return;
    L5:
        com.yy.weight.e.a(r2.d.h, 0, 0, 0, 0);
    }

    private static final void O3(j0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$viewModel");
        r0.qe();
    }

    private final void P3() {
        String r0 = x0.k(R.string.drawer_bean_bubble_tips);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.drawer_bean_bubble_tips)");
        Pair<View, BubbleTextView> r1 = C3(r0);
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r1.getFirst(), r1.getSecond());
        r2.setFocusable(false);
        r2.m(true);
        r2.k(8000);
        r2.setOnDismissListener(new a0());
        r2.r(this.d.b, BubbleStyle.ArrowDirection.Up, 0);
    }

    private static final void Q3() {
    }

    public static /* synthetic */ void r3() {
        Q3();
    }

    public static /* synthetic */ void s3(PartyDataLayout r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void t3(PartyDataLayout r0, Integer r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void u3(PartyDataLayout r0, Integer r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void v3(j0 r0, View r1) {
        O3(r0, r1);
    }

    public static /* synthetic */ void w3(PartyDataLayout r0, String r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void y3(PartyDataLayout r0, Integer r1) {
        M3(r0, r1);
    }

    public static /* synthetic */ void z3(PartyDataLayout r0, j0 r1, Pair r2) {
        N3(r0, r1, r2);
    }

    @SuppressLint({"SetTextI18n"})
    public final void setViewModel(@NotNull final j0 r4) {
        Intrinsics.checkNotNullParameter(r4, "viewModel");
        r4.getTimeZone().j(r4.mo770getLifeCycleOwner(), new b0(this));
        r4.s3().j(r4.mo770getLifeCycleOwner(), new c0(this));
        r4.d2().j(r4.mo770getLifeCycleOwner(), new d0(this));
        r4.ic().j(r4.mo770getLifeCycleOwner(), new e0(this));
        r4.Ge().j(r4.mo770getLifeCycleOwner(), new f0(this, r4));
    }
}
