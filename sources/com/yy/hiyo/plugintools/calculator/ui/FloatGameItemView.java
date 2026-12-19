package com.yy.hiyo.plugintools.calculator.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.calculator.callback.CalculatorType;
import com.yy.hiyo.plugintools.databinding.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.calculator.SpinGame;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class FloatGameItemView extends YYScrollView implements com.yy.hiyo.plugintools.calculator.callback.c {

    @NotNull
    private final com.yy.hiyo.plugintools.calculator.callback.b d;

    @NotNull
    private k f;

    @NotNull
    private final String[] g;

    @NotNull
    private final List<SpinGame> h;

    @NotNull
    private final j i;

    @NotNull
    private String j;

    @SourceDebugExtension
    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            RecyclerView.a0 r6 = r4.findContainingViewHolder(r3);
            if (r6 == null) goto L5;
            int r7 = r6.getAdapterPosition();
        L7:
            if (r7 != 0) goto L9;
            int r8 = 17;
        L10:
            r2.set(w0.d(r8), 0, 0, 0);
            return;
        L9:
            r8 = 27;
            goto L10
        L5:
            r7 = -1;
            goto L7
        }
    }

    public FloatGameItemView(@NotNull Context r8, @NotNull com.yy.hiyo.plugintools.calculator.callback.b r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r9, "callback");
        super(r8);
        this.d = r9;
        k r10 = k.c(LayoutInflater.from(r8), this, true);
        Intrinsics.checkNotNullExpressionValue(r10, "inflate(LayoutInflater.from(context), this, true)");
        this.f = r10;
        String[] r11 = {"{[img1]}"};
        this.g = r11;
        this.h = new ArrayList();
        this.i = kotlin.k.b(new FloatGameItemView$mAdapter$2(this));
        this.j = "";
        SpannableStringBuilder r1 = new SpannableStringBuilder(x0.l(R.string.tips_float_game_select_content, new Object[]{r11[0]}));
        Resources r3 = this.f.g.getResources();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ruleContentTv.resources");
        com.yy.weight.utils.f r0 = new com.yy.weight.utils.f(r8, r3);
        int r4 = r11.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r0.l(r11[r5], r1, R.drawable.icon_calculator_float_game);
        r5 = r5 + 1;
        goto L3
    L5:
        this.f.g.setText(r1);
        getMAdapter().w(SpinGame.class, FloatGameIteHolder.j.a(this.d));
        this.f.b.setAdapter(getMAdapter());
        LinearLayoutManager r12 = new LinearLayoutManager(r8);
        r12.setOrientation(0);
        this.f.b.setLayoutManager(r12);
        this.f.b.addItemDecoration(new a());
        this.f.c.setOnClickListener(new c(this));
    }

    public static /* synthetic */ void b(FloatGameItemView r0, View r1) {
        c(r0, r1);
    }

    private static final void c(FloatGameItemView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0.j);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.g3();
    }

    public static final /* synthetic */ List d(FloatGameItemView r0) {
        return r0.h;
    }

    private final me.drakeet.multitype.f getMAdapter() {
        return (me.drakeet.multitype.f) this.i.getValue();
    }

    public final void e(@NotNull String r2, @NotNull List<SpinGame> r3) {
        Intrinsics.checkNotNullParameter(r2, "jumpUrl");
        Intrinsics.checkNotNullParameter(r3, "gameList");
        this.j = r2;
        this.h.clear();
        this.h.addAll(r3);
        getMAdapter().notifyDataSetChanged();
    }

    @NotNull
    public final com.yy.hiyo.plugintools.calculator.callback.b getCallback() {
        return this.d;
    }

    @Override // com.yy.hiyo.plugintools.calculator.callback.c
    @NotNull
    public CalculatorType getViewType() {
        return CalculatorType.FLOAT_GAME_TYPE;
    }

    @Override // com.yy.base.memoryrecycle.views.YYScrollView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
