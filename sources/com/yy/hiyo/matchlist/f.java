package com.yy.hiyo.matchlist;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.matchlist.filter.SexType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class f extends com.yy.framework.core.ui.l {

    @NotNull
    public static final a f = null;

    @NotNull
    private final g a;

    @Nullable
    private DefaultWindow b;
    private long c;

    @NotNull
    private final com.yy.hiyo.matchlist.databinding.b d;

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

    public f(@NotNull Context r4, @NotNull g r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.a = r5;
        this.c = SexType.BOTH.getValue();
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r1 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.matchlist.databinding.b r8 = com.yy.hiyo.matchlist.databinding.b.c(r1, this, false);     // Catch: Exception -> L5
    L7:
        this.d = r8;
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r9.addRule(12);
        if (r6 != 1) goto L10;
        r8.b().setBackground(x0.e(R.drawable.bg_filter_soul_batch));
        YYTextView r10 = r8.b;
        int r0 = R.drawable.bg_filter_soul_ok_btn;
    L17:
        r10.setBackground(x0.e(r0));
    L18:
        setContent(r8.b(), r9);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L10:
        if (r6 != 2) goto L12;
        r8.b().setBackground(x0.e(R.drawable.bg_filter_nearby_batch));
        r10 = r8.b;
        r0 = R.drawable.bg_filter_nearby_ok_btn;
        goto L17
    L12:
        if (r6 != 3) goto L18;
        r8.b().setBackground(x0.e(R.drawable.bg_filter_mask_batch));
        r10 = r8.b;
        r0 = R.drawable.bg_filter_mask_ok_btn;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.hiyo.matchlist.databinding.b.c(r11, this, false);
        goto L7
    }

    public static /* synthetic */ void U(f r0, View r1) {
        c0(r0, r1);
    }

    public static /* synthetic */ void V(f r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void W(f r0, View r1) {
        Z(r0, r1);
    }

    public static /* synthetic */ void X(f r0, View r1) {
        d0(r0, r1);
    }

    private static final void Z(f r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c = SexType.MALE.getValue();
        r2.h0();
    }

    private static final void b0(f r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c = SexType.FEMALE.getValue();
        r2.h0();
    }

    private static final void c0(f r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.c = SexType.BOTH.getValue();
        r2.h0();
    }

    private static final void d0(f r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.a.a(r2.c);
        r2.Y();
    }

    private final void g0(YYTextView r1, boolean r2) {
        if (r2 == false) goto L4;
        r1.setBackground(x0.e(R.drawable.bg_filter_sex_select_item));
        int r3 = 1;
    L5:
        r1.setTypeface(Typeface.defaultFromStyle(r3));
        return;
    L4:
        r1.setBackground(x0.e(R.drawable.bg_filter_sex_unselect_item));
        r3 = 0;
        goto L5
    }

    private final void h0() {
        long r0 = this.c;
        if (r0 != SexType.MALE.getValue()) goto L7;
        YYTextView r1 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvTypeMale");
        g0(r1, true);
        YYTextView r2 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvTypeFemale");
        g0(r2, false);
    L5:
        YYTextView r3 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.tvTypeBoth");
        g0(r3, false);
        return;
    L7:
        if (r0 != SexType.FEMALE.getValue()) goto L10;
        YYTextView r4 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvTypeMale");
        g0(r4, false);
        YYTextView r5 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvTypeFemale");
        g0(r5, true);
        goto L5
    L10:
        if (r0 != SexType.BOTH.getValue()) goto L14;
        YYTextView r6 = this.d.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tvTypeMale");
        g0(r6, false);
        YYTextView r7 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvTypeFemale");
        g0(r7, false);
        YYTextView r8 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tvTypeBoth");
        g0(r8, true);
        return;
    }

    private final void initView() {
        this.d.g.setOnClickListener(new b(this));
        this.d.f.setOnClickListener(new c(this));
        this.d.d.setOnClickListener(new d(this));
        this.d.b.setOnClickListener(new e(this));
        h0();
    }

    public final void Y() {
        DefaultWindow r0 = this.b;
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this, true);
    L7:
        this.b = null;
    }

    public final void f0(@NotNull DefaultWindow r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.c = r3;
        h0();
        this.b = r2;
        r2.getPanelLayer().xc(this, true);
    }

    @NotNull
    public final g getCallback() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
