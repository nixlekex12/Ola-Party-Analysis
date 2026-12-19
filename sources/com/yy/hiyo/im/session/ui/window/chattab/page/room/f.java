package com.yy.hiyo.im.session.ui.window.chattab.page.room;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends BaseItemBinder.ViewHolder<e> {

    @NotNull
    private YYTextView b;

    public f(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r3 = r2.findViewById(R.id.tvTitle);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tvTitle)");
        this.b = (YYTextView) r3;
    }

    public void s(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.setText(r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(e r1) {
        s(r1);
    }
}
