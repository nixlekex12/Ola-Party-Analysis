package com.yy.hiyo.bbs.bussiness.publish.hottag;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c extends BaseItemBinder.a<com.yy.hiyo.bbs.bussiness.publish.data.a> {

    @NotNull
    private YYTextView b;

    @NotNull
    private RadioButton c;

    public c(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.mPublishHotTagTv);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.mPublishHotTagTv)");
        this.b = (YYTextView) r0;
        View r4 = r3.findViewById(R.id.mPublishHotTagTb);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.mPublishHotTagTb)");
        this.c = (RadioButton) r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.bbs.bussiness.publish.data.a) r1);
    }

    public void v(@NotNull com.yy.hiyo.bbs.bussiness.publish.data.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        RadioButton r0 = this.c;
        if (r0.getVisibility() == 8) goto L5;
        r0.setVisibility(8);
    L5:
        this.b.setText(r4.a());
        Drawable r5 = x0.e(R.drawable.bbs_publish_more_topic);
        r5.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        this.b.setCompoundDrawables(r5, null, null, null);
    }
}
