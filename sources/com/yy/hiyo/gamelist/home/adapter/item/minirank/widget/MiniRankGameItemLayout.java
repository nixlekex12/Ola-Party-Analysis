package com.yy.hiyo.gamelist.home.adapter.item.minirank.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.framework.extension.c;
import com.yy.hiyo.gamelist.databinding.l;
import com.yy.hiyo.gamelist.home.adapter.item.minirank.MiniRankGameData;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MiniRankGameItemLayout extends YYRelativeLayout {

    @Nullable
    private MiniRankGameData a;

    @Nullable
    private Function2<? super MiniRankGameItemLayout, ? super MiniRankGameData, Unit> b;

    @NotNull
    private final l c;

    @NotNull
    private final b d;

    public MiniRankGameItemLayout(@Nullable Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l r7 = l.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Hom…meLayoutBinding::inflate)");
        this.c = r7;
        YYTextView r8 = r7.i;
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r8, FontUtils.b(r0));
        FontUtils.d(r7.h, FontUtils.b(r0));
        setOnClickListener(new a(this));
        this.d = new b(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = l.c(r9, this, true);
        goto L7
    }

    public MiniRankGameItemLayout(@Nullable Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        l r8 = l.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Hom…meLayoutBinding::inflate)");
        this.c = r8;
        YYTextView r9 = r8.i;
        FontUtils.FontType r10 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r9, FontUtils.b(r10));
        FontUtils.d(r8.h, FontUtils.b(r10));
        setOnClickListener(new a(this));
        this.d = new b(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r6, e);
        LayoutInflater r11 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = l.c(r11, this, true);
        goto L7
    }

    public static /* synthetic */ void S(MiniRankGameItemLayout r0, View r1) {
        T(r0, r1);
    }

    private static final void T(MiniRankGameItemLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        MiniRankGameData r3 = r1.a;
        if (r3 == null) goto L8;
        Function2<? super MiniRankGameItemLayout, ? super MiniRankGameData, Unit> r0 = r1.b;
        if (r0 == null) goto L9;
        r0.invoke(r1, r3);
        return;
    L9:
        return;
    }

    public static final /* synthetic */ l U(MiniRankGameItemLayout r0) {
        return r0.c;
    }

    public final void V(int r3, @NotNull MiniRankGameData r4) {
        Intrinsics.checkNotNullParameter(r4, "gameData");
        this.a = r4;
        if (r3 != 0) goto L5;
        this.c.h.setBackgroundResource(R.drawable.home_list_mini_rank_icon_rank1);
        this.c.h.setText("");
        YYTextView r5 = this.c.i;
        int r0 = -1;
    L6:
        r5.setTextColor(r0);
        this.c.g.setTextColor(r0);
        this.c.g.setText(r4.title);
        this.c.i.setText(r4.getScore());
        if (r4.getScore() == null) goto L9;
        float r6 = p1.U(r4.getScore());
        this.c.d.setRate(r6);
    L9:
        g.Q(this.c.b, r4.getGameCover());
        this.c.c.setData(r4);
        this.c.c.setMDownloadStateChangeListener(this.d);
        return;
    L5:
        this.c.h.setBackgroundDrawable(null);
        this.c.h.setText(String.valueOf(r3 + 1));
        r5 = this.c.i;
        r0 = -13421773;
        goto L6
    }

    @Nullable
    public final MiniRankGameData getGameData() {
        return this.a;
    }

    @Nullable
    public final Function2<MiniRankGameItemLayout, MiniRankGameData, Unit> getMPlayBtnClickListener() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setGameData(@Nullable MiniRankGameData r1) {
        this.a = r1;
    }

    public final void setMPlayBtnClickListener(@Nullable Function2<? super MiniRankGameItemLayout, ? super MiniRankGameData, Unit> r1) {
        this.b = r1;
    }
}
