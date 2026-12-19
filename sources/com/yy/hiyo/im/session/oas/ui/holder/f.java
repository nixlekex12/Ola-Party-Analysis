package com.yy.hiyo.im.session.oas.ui.holder;

import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends d<com.yy.hiyo.im.session.oas.data.msg.c> {

    @NotNull
    private final TextView h;

    @NotNull
    private final TextView i;

    @NotNull
    private final TextView j;

    public f(@NotNull View r2, @NotNull com.yy.hiyo.im.session.oas.ui.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.title)");
        this.h = (TextView) r4;
        View r5 = r2.findViewById(R.id.detailContent);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.detailContent)");
        this.i = (TextView) r5;
        View r6 = r2.findViewById(R.id.button);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.button)");
        this.j = (TextView) r6;
    }

    public void B(@NotNull com.yy.hiyo.im.session.oas.data.msg.c r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.z(r3);
        this.h.setText(r3.r());
        this.i.setText(r3.q());
        this.j.setText(r3.o());
    }

    @Override // com.yy.hiyo.im.session.oas.ui.holder.d, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        B((com.yy.hiyo.im.session.oas.data.msg.c) r1);
    }

    @Override // com.yy.hiyo.im.session.oas.ui.holder.d
    public /* bridge */ /* synthetic */ void z(com.yy.hiyo.im.session.oas.data.msg.a r1) {
        B((com.yy.hiyo.im.session.oas.data.msg.c) r1);
    }
}
