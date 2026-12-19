package com.yy.hiyo.bbs.bussiness.tag.search;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.bbs.databinding.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends RecyclerView.a0 {

    @NotNull
    private final y b;

    @Nullable
    private Function2<? super Integer, ? super View, Unit> c;

    public b(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, "itemBinding");
        super(r2.b());
        this.b = r2;
        this.itemView.setOnClickListener(new a(this));
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        Function2<? super Integer, ? super View, Unit> r0 = r2.c;
        if (r0 == null) goto L9;
        Integer r4 = Integer.valueOf(r2.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.invoke(r4, r3);
        return;
    }

    public final void u(@Nullable Function2<? super Integer, ? super View, Unit> r1) {
        this.c = r1;
    }

    public final void v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.b.b.setText(r2);
    }
}
