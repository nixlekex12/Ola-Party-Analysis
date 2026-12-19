package com.duowan.hiyo.dress.innner.business.diy.material;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.q1;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends BaseItemBinder.ViewHolder<com.duowan.hiyo.dress.innner.business.diy.bean.a> {

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.diy.callback.b b;

    @NotNull
    private final q1 c;

    public n(@NotNull ViewGroup r2, @NotNull com.duowan.hiyo.dress.innner.business.diy.callback.b r3, @NotNull q1 r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "callBack");
        Intrinsics.checkNotNullParameter(r4, "vb");
        super(r4.b());
        this.b = r3;
        this.c = r4;
        r4.b.setOnClickListener(new m(this));
    }

    public /* synthetic */ n(ViewGroup r1, com.duowan.hiyo.dress.innner.business.diy.callback.b r2, q1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = q1.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(n r0, View r1) {
        t(r0, r1);
    }

    private static final void t(n r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.l();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
    }
}
