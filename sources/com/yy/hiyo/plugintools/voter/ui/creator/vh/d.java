package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.plugintools.databinding.i0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends BaseItemBinder.ViewHolder<o> {

    @NotNull
    private final i0 b;

    @NotNull
    private final a c;

    public d(@NotNull i0 r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void s(d r0, o r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(d r8, o r9, View r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$data");
        a r1 = r8.c;
        Intrinsics.checkNotNullExpressionValue(r10, "it");
        a.C2248a.a(r1, r10, r9, r8.getBindingAdapterPosition(), null, 8, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(o r1) {
        t(r1);
    }

    public void t(@NotNull final o r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.b.b().setOnClickListener(new c(this, r3));
    }
}
