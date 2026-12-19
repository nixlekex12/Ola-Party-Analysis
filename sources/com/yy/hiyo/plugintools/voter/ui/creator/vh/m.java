package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.plugintools.databinding.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends BaseItemBinder.ViewHolder<v> {

    @NotNull
    private final f0 b;

    @NotNull
    private final a c;

    public m(@NotNull f0 r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "listener");
        super(r2.b());
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ void s(m r0, v r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(m r2, v r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        a r0 = r2.c;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r0.a(r4, r3, r2.getBindingAdapterPosition(), r3.c());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(v r1) {
        t(r1);
    }

    public void t(@NotNull final v r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.b.b().setOnClickListener(new l(this, r3));
        this.b.b.setText(r3.b());
        this.b.c.setText(r3.a());
    }
}
