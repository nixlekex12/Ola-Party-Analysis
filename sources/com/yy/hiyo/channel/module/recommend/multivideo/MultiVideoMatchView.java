package com.yy.hiyo.channel.module.recommend.multivideo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.module.recommend.databinding.j0;
import com.yy.weight.extensions.l;
import com.yy.weight.press.d;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class MultiVideoMatchView extends YYFrameLayout implements View.OnClickListener {

    @NotNull
    public static final a f = null;

    @NotNull
    private final j0 a;
    private int b;

    @Nullable
    private Function2<? super Integer, ? super Integer, Unit> c;

    @Nullable
    private Function1<? super Integer, Unit> d;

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

    @JvmOverloads
    public MultiVideoMatchView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public MultiVideoMatchView(@NotNull final Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        j0 r9 = j0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Cha…atchViewBinding::inflate)");
        this.a = r9;
        this.b = 1;
        int r10 = r9.g.getChildCount();
        int r2 = 0;
    L8:
        if (r2 >= r10) goto L14;
        View r3 = this.a.g.getChildAt(r2);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.multivideo.MatchTabView");
        MatchTabView r4 = (MatchTabView) r3;
        if (this.b != r2) goto L12;
        boolean r11 = true;
    L13:
        r4.jc(r11, false);
        r4.setTag(Integer.valueOf(r2));
        r4.setOnClickListener(this);
        r2 = r2 + 1;
        goto L8
    L12:
        r11 = false;
        goto L13
    L14:
        this.c = new AnonymousClass1(this, r5);
        d.d(this.a.b, true);
        this.a.b.setOnClickListener(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r9 = j0.c(r12, this, true);
        goto L7
    }

    public /* synthetic */ MultiVideoMatchView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ j0 gc(MultiVideoMatchView r0) {
        return r0.a;
    }

    private final MatchTabView getSelectedTab() {
        return hc(this.b);
    }

    private final MatchTabView hc(int r2) {
        View r3 = this.a.g.getChildAt(r2);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.multivideo.MatchTabView");
        return (MatchTabView) r3;
    }

    @Nullable
    public final Function1<Integer, Unit> getOnGotoMatchClickListener() {
        return this.d;
    }

    public final int getSelectedType() {
        return getSelectedTab().getMatchType();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r9) {
        Integer r1 = null;
        if ((r9 instanceof MatchTabView) == false) goto L9;
        Object r0 = ((MatchTabView) r9).getTag();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Int");
        int r2 = ((Integer) r0).intValue();
        int r3 = this.b;
        if (r3 == r2) goto L9;
        this.b = r2;
        YYConstraintLayout r4 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tabContainer");
        View r5 = l.a(r4, r3);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.multivideo.MatchTabView");
        MatchTabView.lc((MatchTabView) r5, false, false, 2, null);
        YYConstraintLayout r6 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.tabContainer");
        View r7 = l.a(r6, r2);
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.module.recommend.multivideo.MatchTabView");
        MatchTabView.lc((MatchTabView) r7, true, false, 2, null);
        Function2<? super Integer, ? super Integer, Unit> r8 = this.c;
        if (r8 == null) goto L9;
        r8.invoke(Integer.valueOf(r3), Integer.valueOf(r2));
    L9:
        if (r9 == null) goto L12;
        r1 = Integer.valueOf(r9.getId());
    L12:
        if (r1 != null) goto L15;
        return;
    L15:
        if (r1.intValue() != R.id.btn_goto_match) goto L20;
        Function1<? super Integer, Unit> r10 = this.d;
        if (r10 == null) goto L21;
        r10.invoke(Integer.valueOf(getSelectedType()));
        return;
    L21:
        return;
    }

    public final void setOnGotoMatchClickListener(@Nullable Function1<? super Integer, Unit> r1) {
        this.d = r1;
    }
}
