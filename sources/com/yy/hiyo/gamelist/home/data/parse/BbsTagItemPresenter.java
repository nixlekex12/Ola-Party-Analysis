package com.yy.hiyo.gamelist.home.data.parse;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.X2CUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class BbsTagItemPresenter extends com.yy.hiyo.gamelist.home.adapter.item.a<d> {
    public BbsTagItemPresenter() {
    }

    public static final /* synthetic */ void h(BbsTagItemPresenter r0, BbsTagItemData r1, boolean r2) {
        r0.j(r1, r2);
    }

    private final void j(BbsTagItemData r5, boolean r6) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.s.a;
        if (r6 == false) goto L5;
        com.yy.hiyo.bbs.base.bean.w0 r7 = new com.yy.hiyo.bbs.base.bean.w0(r5.getTagBean().getMId(), 1, false);
        r7.f(r5.getPost());
        r7.b().putBoolean("key_need_set_top_post", true);
    L6:
        r0.obj = r7;
        com.yy.framework.core.v.r().v(r0);
        return;
    L5:
        r7 = new com.yy.hiyo.bbs.base.bean.w0(r5.getTagBean().getMId(), 1, false);
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.a
    public /* bridge */ /* synthetic */ com.yy.hiyo.gamelist.home.adapter.item.b g(ViewGroup r1, int r2) {
        return i(r1, r2);
    }

    @NotNull
    public d i(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        if (r4 != 20049) goto L5;
        View r5 = f(r3, R.layout.home_item_bbs_tag_v2);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView");
        return new k(r5, new BbsTagItemPresenter$onCreateViewHolder$1(this));
    L5:
        com.yy.hiyo.gamelist.databinding.i r6 = com.yy.hiyo.gamelist.databinding.i.a(X2CUtils.inflate(r3.getContext(), R.layout.home_item_bbs_tag, r3, false));
        Intrinsics.checkNotNullExpressionValue(r6, "bind(itemView)");
        return new j(r6, new BbsTagItemPresenter$onCreateViewHolder$2(this));
    }
}
