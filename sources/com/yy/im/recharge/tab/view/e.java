package com.yy.im.recharge.tab.view;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends BaseItemBinder.ViewHolder<com.yy.im.recharge.tab.entity.b> {

    @Nullable
    private com.yy.im.recharge.tab.listener.a b;

    @NotNull
    private YYTextView c;

    public e(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.text);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.text)");
        this.c = (YYTextView) r0;
        r3.setOnClickListener(new d(this));
    }

    public static /* synthetic */ void s(e r0, View r1) {
        t(r0, r1);
    }

    private static final void t(e r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.recharge.tab.listener.a r3 = r1.b;
        if (r3 == null) goto L6;
        r3.a(r1.getData(), r1.getAdapterPosition());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.im.recharge.tab.entity.b r1) {
        u(r1);
    }

    public void u(@NotNull com.yy.im.recharge.tab.entity.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.c.setText(r2.a());
    }

    public final void v(@Nullable com.yy.im.recharge.tab.listener.a r1) {
        this.b = r1;
    }
}
