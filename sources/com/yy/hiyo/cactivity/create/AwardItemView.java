package com.yy.hiyo.cactivity.create;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class AwardItemView extends FrameLayout {

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.b a;

    @JvmOverloads
    public AwardItemView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.cactivity.databinding.b r7 = com.yy.hiyo.cactivity.databinding.b.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, CaA…ItemViewBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.cactivity.databinding.b.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ AwardItemView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.databinding.b a(AwardItemView r0) {
        return r0.a;
    }

    public final void b(@NotNull b0 r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        ChainSpan.b r0 = ChainSpan.h;
        float r5 = 26;
        IChainSpan r3 = ChainSpan.b.c(r0, null, 1, null).append(r8.d()).d().r(r8.c(), w0.d(r5), w0.d(r5));
        StringBuilder r4 = new StringBuilder();
        r4.append('x');
        r4.append(r8.a());
        r3.append(r4.toString()).h(new AwardItemView$setData$1(this));
        float r1 = 20;
        ChainSpan.b.c(r0, null, 1, null).q(R.drawable.icon_diamond_36, com.yy.weight.span.d.a(w0.d(r1), w0.d(r1)), com.yy.weight.span.c.f()).d().append(s0.a.c(r8.a() * r8.b())).h(new AwardItemView$setData$2(this));
    }
}
