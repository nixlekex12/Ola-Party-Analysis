package com.yy.hiyo.user.profile.widget;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.user.profile.bean.a> {

    @Nullable
    private YYTextView b;

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.channel_count_tv);
    }

    public void s(@NotNull com.yy.hiyo.user.profile.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        YYTextView r0 = this.b;
        Intrinsics.e(r0);
        r0.setText(x0.l(R.string.title_channel_counnt, new Object[]{String.valueOf(Integer.valueOf(r4.a()))}));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.user.profile.bean.a r1) {
        s(r1);
    }
}
