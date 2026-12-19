package com.yy.hiyo.gamelist.home.tag;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class b extends BaseItemBinder.ViewHolder<m> {

    @NotNull
    private final Function1<m, Unit> b;
    private final YYTextView c;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull View r2, @NotNull Function1<? super m, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2);
        this.b = r3;
        this.c = (YYTextView) r2.findViewById(R.id.tagText);
        com.yy.weight.press.c.b(r2);
    }

    public static /* synthetic */ void s(b r0, m r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(b r0, m r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$data");
        r0.b.invoke(r1);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(m r1) {
        t(r1);
    }

    public void t(@NotNull final m r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.c.setText(r3.b());
        this.itemView.setOnClickListener(new a(this, r3));
    }
}
