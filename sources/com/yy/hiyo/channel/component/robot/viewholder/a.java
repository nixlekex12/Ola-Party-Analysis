package com.yy.hiyo.channel.component.robot.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class a extends BaseItemBinder.a<r> {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((r) r1);
    }

    public void v(@NotNull r r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        YYTextView r0 = (YYTextView) this.itemView.findViewById(R.id.mRobotName);
        CircleImageView r1 = (CircleImageView) this.itemView.findViewById(R.id.mRobotIcon);
        ((YYTextView) this.itemView.findViewById(R.id.mRobotDesc)).setText(r5.d);
        r0.setText(r5.c);
        g.K(r1, r5.e, R.drawable.icon_default_photo);
    }
}
