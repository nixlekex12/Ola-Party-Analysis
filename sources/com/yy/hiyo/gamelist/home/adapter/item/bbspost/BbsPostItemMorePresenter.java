package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class BbsPostItemMorePresenter extends com.yy.hiyo.gamelist.home.adapter.item.a<f> {
    public BbsPostItemMorePresenter() {
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return h(r1, r2);
    }

    @NotNull
    public f h(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        View r6 = X2CUtils.inflate(r4.getContext(), R.layout.home_item_bbs_post_more, r4, false);
        Intrinsics.checkNotNullExpressionValue(r6, "inflate(parent.context, …post_more, parent, false)");
        return new f(r6, BbsPostItemMorePresenter$onCreateViewHolder$1.INSTANCE);
    }
}
