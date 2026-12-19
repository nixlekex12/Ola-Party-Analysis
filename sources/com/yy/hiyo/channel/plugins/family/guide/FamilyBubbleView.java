package com.yy.hiyo.channel.plugins.family.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleFrameLayout;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyBubbleView extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.a a;

    @NotNull
    private final BubbleFrameLayout b;

    @JvmOverloads
    public FamilyBubbleView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public FamilyBubbleView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.a r8 = com.yy.hiyo.channel.plugins.family.databinding.a.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Cha…deBubbleBinding::inflate)");
        this.a = r8;
        BubbleFrameLayout r9 = r8.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.bubbleLayout");
        this.b = r9;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.plugins.family.databinding.a.c(r10, this, true);
        goto L7
    }

    public /* synthetic */ FamilyBubbleView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(Function0 r0, View r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(Function0 r0, View r1) {
        e(r0, r1);
    }

    private static final void d(Function0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$onSkip");
        r0.invoke();
    }

    private static final void e(Function0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$onNext");
        r0.invoke();
    }

    public final void c(@NotNull String r2, @NotNull String r3, @NotNull String r4, boolean r5, @NotNull final Function0<Unit> r6, @NotNull final Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r2, "title");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r4, "nextText");
        Intrinsics.checkNotNullParameter(r6, "onSkip");
        Intrinsics.checkNotNullParameter(r7, "onNext");
        this.a.g.setText(r2);
        this.a.c.setText(r3);
        this.a.d.setText(r4);
        YYTextView r8 = this.a.f;
        if (r5 == false) goto L5;
        int r9 = 8;
    L6:
        r8.setVisibility(r9);
        this.a.f.setOnClickListener(new a(r6));
        this.a.d.setOnClickListener(new b(r7));
        return;
    L5:
        r9 = 0;
        goto L6
    }

    @NotNull
    public final BubbleFrameLayout getBubbleLayout() {
        return this.b;
    }

    public final void setArrowTo(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        this.a.b.setArrowTo(r2);
    }
}
