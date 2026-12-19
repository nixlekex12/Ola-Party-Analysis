package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.module.recommend.databinding.h2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class NationFilterItemView extends YYConstraintLayout {

    @NotNull
    private final h2 d;
    private boolean f;

    public NationFilterItemView(@Nullable Context r2) {
        this(r2, null);
    }

    public NationFilterItemView(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NationFilterItemView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        h2 r7 = h2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Nat…ItemViewBinding::inflate)");
        this.d = r7;
        this.f = true;
        setItemSelected(false);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = h2.b(r8, this);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void r3() {
        this.d.c.setText("");
        this.d.b.setImageResource(0);
        setOnClickListener(null);
        setItemSelected(false);
    }

    public final void setData(@NotNull com.yy.appbase.nation.a r3) {
        Intrinsics.checkNotNullParameter(r3, "nation");
        this.d.c.setText(r3.c());
        com.yy.base.imageloader.g.Q(this.d.b, r3.b() + x1.s(20));
    }

    public final void setFlagVisible(boolean r2) {
        this.f = r2;
        RecycleImageView r0 = this.d.b;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void setItemSelected(boolean r2) {
        if (r2 == false) goto L4;
        int r0 = R.drawable.shape_nation_filter_item_bg_selected;
    L5:
        setBackground(x0.e(r0));
        YYTextView r1 = this.d.c;
        if (r2 == false) goto L8;
        int r3 = -1;
    L9:
        r1.setTextColor(r3);
        return;
    L8:
        r3 = -16777216;
        goto L9
    L4:
        r0 = R.drawable.shape_nation_filter_item_bg_unselect;
        goto L5
    }
}
