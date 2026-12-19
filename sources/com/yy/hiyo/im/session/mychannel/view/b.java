package com.yy.hiyo.im.session.mychannel.view;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.mychannel.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends BaseItemBinder.ViewHolder<i> {

    @Nullable
    private YYTextView b;

    public b(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_tips);
    }

    public void s(@NotNull i r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        YYTextView r0 = this.b;
        Intrinsics.e(r0);
        r0.setText(x0.l(R.string.title_total_channel_group, new Object[]{Integer.valueOf(r4.a())}));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(i r1) {
        s(r1);
    }
}
