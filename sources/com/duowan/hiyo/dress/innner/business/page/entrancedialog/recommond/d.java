package com.duowan.hiyo.dress.innner.business.page.entrancedialog.recommond;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class d extends BaseItemBinder.ViewHolder<c> {
    private final RecycleImageView b;
    private final ImageView c;
    private final TextView d;

    public d(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (RecycleImageView) r2.findViewById(R.id.goodsIcon);
        this.c = (ImageView) r2.findViewById(R.id.priceIcon);
        TextView r3 = (TextView) r2.findViewById(R.id.priceText);
        this.d = r3;
        Intrinsics.checkNotNullExpressionValue(r3, "priceText");
        k.H(r3);
    }

    public void s(@NotNull c r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        float r2 = 70;
        g.C(this.b, r5.a().getIcon(), w0.d(r2), w0.d(r2));
        this.d.setText(s0.a.c(r5.c()));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(c r1) {
        s(r1);
    }
}
