package com.yy.hiyo.channel.plugins.radio.lunmic.topcard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import biz.ChannelCarouselType;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.x1;
import com.yy.hiyo.dyres.api.DyResLoader;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicTopCardView extends YYConstraintLayout implements com.yy.hiyo.channel.cbase.context.pagelifecycle.d {
    private boolean d;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a f;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.i g;

    public static final class a implements b {
        final /* synthetic */ LoopMicTopCardView a;

        a(LoopMicTopCardView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.topcard.b
        public void a(int r2, boolean r3) {
            LoopMicTopCardView.v3(this.a, r2, r3);
        }
    }

    @JvmOverloads
    public LoopMicTopCardView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LoopMicTopCardView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.lunmic.databinding.i r8 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.i.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…cTopCardBinding::inflate)");
        this.g = r8;
        YYTextView r9 = r8.h;
        FontUtils.FontType r10 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r9, FontUtils.b(r10));
        FontUtils.d(r8.i, FontUtils.b(r10));
        setOnClickListener(new d(this));
        r8.g.setOnClickListener(new e(this));
        r8.d.setRoomFollowListener(new a(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.i.c(r11, this, true);
        goto L7
    }

    public /* synthetic */ LoopMicTopCardView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(LoopMicTopCardView r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(LoopMicTopCardView r0, View r1) {
        u3(r0, r1);
    }

    private final void setView(c r5) {
        if (Intrinsics.c(r5.b(), this.g.f.getTag(R.id.lcrlp_logo)) == true) goto L5;
        com.yy.base.imageloader.g.Q(this.g.f, r5.b() + x1.s(75));
        this.g.f.setTag(R.id.lcrlp_logo, r5.b());
    L5:
        this.g.i.setText(r5.c());
        if (this.d == true) goto L18;
        RecycleImageView r0 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ivIcon");
        if (r0.getVisibility() == 8) goto L10;
        r0.setVisibility(8);
    L10:
        YYView r1 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bgCount");
        if (r1.getVisibility() == 8) goto L13;
        r1.setVisibility(8);
    L13:
        YYTextView r2 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvCount");
        if (r2.getVisibility() == 8) goto L16;
        r2.setVisibility(8);
    L16:
        this.g.d.J3(r5);
        return;
    }

    private static final void t3(LoopMicTopCardView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    private static final void u3(LoopMicTopCardView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.e();
        return;
    }

    public static final /* synthetic */ void v3(LoopMicTopCardView r0, int r1, boolean r2) {
        r0.z3(r1, r2);
    }

    private final void w3() {
        DyResLoader r0 = DyResLoader.a;
        RecycleImageView r1 = this.g.c;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.radio.lunmic.a.c;
        Intrinsics.checkNotNullExpressionValue(r2, "labor_bg");
        r0.f(r1, r2);
    }

    private final void y3() {
        DyResLoader r0 = DyResLoader.a;
        RecycleImageView r1 = this.g.c;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.radio.lunmic.a.e;
        Intrinsics.checkNotNullExpressionValue(r2, "official_bg");
        r0.f(r1, r2);
    }

    private final void z3(int r5, boolean r6) {
        int r3 = 0;
        if (this.g.d.getVisibility() == 0) goto L10;
        YYTextView r7 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvName");
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
        if (r8 == null) goto L9;
    L6:
        ConstraintLayout.LayoutParams r9 = (ConstraintLayout.LayoutParams) r8;
        r9.setMarginEnd(r3);
        r7.setLayoutParams(r9);
        return;
    L9:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L10:
        if (r5 == 0) goto L12;
        this.g.i.setVisibility(0);
    L16:
        r7 = this.g.i;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvName");
        r8 = r7.getLayoutParams();
        if (r8 != null) goto L6;
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L12:
        YYTextView r10 = this.g.i;
        if (r6 == false) goto L15;
        r10.setVisibility(4);
        goto L16
    L15:
        r10.setVisibility(0);
        r3 = com.yy.appbase.f.C;
        goto L16
    }

    public final void B3(long r6) {
        if (r6 <= 0) goto L16;
        RecycleImageView r2 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.ivIcon");
        if (r2.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L15;
        YYTextView r4 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvCount");
        if (r4.getVisibility() == 0) goto L12;
        r4.setVisibility(0);
    L12:
        YYView r1 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.bgCount");
        if (r1.getVisibility() == 0) goto L15;
        r1.setVisibility(0);
    L15:
        this.g.h.setText(String.valueOf(r6));
        RecycleImageView r7 = this.g.g;
        int r8 = R.drawable.icon_had_live;
    L23:
        com.yy.base.imageloader.g.P(r7, r8);
        return;
    L7:
        r3 = false;
        goto L8
    L16:
        YYTextView r9 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvCount");
        if (r9.getVisibility() == 8) goto L19;
        r9.setVisibility(8);
    L19:
        YYView r10 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.bgCount");
        if (r10.getVisibility() == 8) goto L22;
        r10.setVisibility(8);
    L22:
        this.g.h.setText("");
        r7 = this.g.g;
        r8 = R.drawable.icon_no_live;
        goto L23
    }

    public final void C3(@NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "info");
        if (r3.d() != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L5;
        y3();
    L6:
        setView(r3);
        return;
    L5:
        ChannelCarouselType.CCT_UNION.getValue();
        w3();
        goto L6
    }

    public final void D3(boolean r7) {
        this.d = r7;
        if (r7 == true) goto L16;
        RecycleImageView r8 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ivIcon");
        if (r8.getVisibility() == 8) goto L7;
        r8.setVisibility(8);
    L7:
        YYView r9 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.bgCount");
        if (r9.getVisibility() == 8) goto L10;
        r9.setVisibility(8);
    L10:
        YYTextView r10 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvCount");
        if (r10.getVisibility() == 8) goto L13;
        r10.setVisibility(8);
    L13:
        LoopMicTopFollowView r11 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.followView");
        if (r11.getVisibility() == 0) goto L28;
        r11.setVisibility(0);
    L28:
        z3(this.g.d.getContainerVisibility(), this.g.d.N3());
        return;
    L16:
        RecycleImageView r12 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.ivIcon");
        if (r12.getVisibility() == 0) goto L19;
        r12.setVisibility(0);
    L19:
        YYView r13 = this.g.b;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.bgCount");
        if (r13.getVisibility() == 0) goto L22;
        r13.setVisibility(0);
    L22:
        YYTextView r14 = this.g.h;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.tvCount");
        if (r14.getVisibility() == 0) goto L25;
        r14.setVisibility(0);
    L25:
        LoopMicTopFollowView r15 = this.g.d;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.followView");
        if (r15.getVisibility() == 8) goto L28;
        r15.setVisibility(8);
        goto L28
    }

    @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.d
    public void ec() {
        this.g.i.setText("");
        com.yy.base.imageloader.g.s0(this.g.f, "").m();
        this.g.f.setTag(R.id.lcrlp_logo, null);
        D3(false);
        com.yy.weight.extensions.k.E(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setClickListener(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.topcard.a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f = r2;
        this.g.d.setClickListener(r2);
    }
}
