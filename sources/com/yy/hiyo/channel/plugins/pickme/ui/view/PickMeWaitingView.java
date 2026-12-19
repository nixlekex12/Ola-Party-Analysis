package com.yy.hiyo.channel.plugins.pickme.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.pickme.databinding.j;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PickMeWaitingView extends YYFrameLayout {

    @NotNull
    private final j a;
    private boolean b;

    @Nullable
    private Runnable c;

    @JvmOverloads
    public PickMeWaitingView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        j r7 = j.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Vie…ingStageBinding::inflate)");
        this.a = r7;
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-2, CommonExtensionsKt.d(30).intValue());
        View r0 = r7.getRoot();
        r0.setBackgroundResource(R.drawable.icon_pickme_entrance_bg);
        r0.setLayoutParams(r8);
        r0.setMinimumWidth(CommonExtensionsKt.d(62).intValue());
        YYTextView r9 = r7.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvMemberQueueBtn");
        k.H(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r10 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = j.b(r10, this);
        goto L7
    }

    public /* synthetic */ PickMeWaitingView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(PickMeWaitingView r0) {
        lc(r0);
    }

    private final void hc() {
        View r0 = View.inflate(getContext(), R.layout.dialog_channel_common_guide, null);
        r0.setBackgroundColor(x0.b(R.color.white));
        View r2 = r0.findViewById(R.id.create_bubble_tv);
        Intrinsics.checkNotNullExpressionValue(r2, "createBubbleView.findVie…Id(R.id.create_bubble_tv)");
        BubbleTextView r3 = (BubbleTextView) r2;
        r3.setText(R.string.short_tips_join_guide);
        r3.setFillColor(x0.b(R.color.white));
        r3.setTextColor(x0.b(R.color.color_333333));
        r3.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r1 = new com.yy.weight.bubble.g(r0, r3);
        r1.m(true);
        r1.k(10000);
        r1.r(this.a.getRoot(), BubbleStyle.ArrowDirection.Down, com.yy.appbase.f.B);
        d1.u("key_pick_me_queue_guide", true);
        this.b = true;
    }

    private static final void lc(PickMeWaitingView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(int r3) {
        this.a.c.setText(String.valueOf(r3));
        if (this.c == null) goto L5;
        return;
    L5:
        if (this.b == true) goto L16;
        boolean r0 = false;
        if (d1.g("key_pick_me_queue_guide", false) == false) goto L9;
    L10:
        r0 = true;
    L11:
        this.b = r0;
        if (r0 == true) goto L17;
        Runnable r4 = new g(this);
        this.c = r4;
        u.X(r4, 10000);
        return;
    L17:
        return;
    L9:
        if (com.yy.base.g.f == false) goto L11;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Z(this.c);
        this.c = null;
    }
}
