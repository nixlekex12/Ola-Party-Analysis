package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.i;
import com.yy.base.utils.p;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorLevelItemView extends YYRelativeLayout {

    @NotNull
    private final com.yy.hiyo.channel.databinding.a a;
    private boolean b;

    @JvmOverloads
    public AnchorLevelItemView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public AnchorLevelItemView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.a r8 = com.yy.hiyo.channel.databinding.a.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Anc…emLayoutBinding::inflate)");
        this.a = r8;
        this.b = true;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = com.yy.hiyo.channel.databinding.a.b(r9, this);
        goto L7
    }

    public /* synthetic */ AnchorLevelItemView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.databinding.a S(AnchorLevelItemView r0) {
        return r0.a;
    }

    public final void T(@NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "current");
        Intrinsics.checkNotNullParameter(r10, "total");
        if (this.b == false) goto L5;
        int r0 = R.color.white;
    L6:
        int r1 = x0.b(r0);
        ChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        TextAppearanceSpan r4 = com.yy.weight.span.f.d().c(r1).b();
        Intrinsics.checkNotNullExpressionValue(r4, "of().color(darkColor).build()");
        IChainSpan r3 = r2.w("(", new Object[]{r4});
        TextAppearanceSpan r5 = com.yy.weight.span.f.d().c(x0.b(R.color.color_ffc102)).b();
        Intrinsics.checkNotNullExpressionValue(r5, "of().color(ResourceUtils…or.color_ffc102)).build()");
        TextAppearanceSpan r6 = com.yy.weight.span.f.d().c(r1).b();
        Intrinsics.checkNotNullExpressionValue(r6, "of().color(darkColor).build()");
        r3.w(r9, new Object[]{r5}).w('/' + r10 + ')', new Object[]{r6}).n(new AnchorLevelItemView$setPercentText$1(this)).build();
        return;
    L5:
        r0 = R.color.color_999999;
        goto L6
    }

    public final void U(int r2, int r3) {
        this.a.c.setMax(r3);
        this.a.c.setProgress(r2);
    }

    public final boolean getDark() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setDark(boolean r1) {
        this.b = r1;
    }

    public final void setDarkStyle(boolean r2) {
        this.b = r2;
        if (r2 == false) goto L5;
        this.a.d.setTextColor(i.e("#ffffff"));
        YYProgressBar r3 = this.a.c;
        int r0 = R.drawable.end_page_progressbar_bg;
    L6:
        r3.setProgressDrawable(p.a(r0));
        return;
    L5:
        this.a.d.setTextColor(i.e("#333333"));
        r3 = this.a.c;
        r0 = R.drawable.channel_anchor_level_item_pb_light;
        goto L6
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a.d.setText(r2);
    }
}
