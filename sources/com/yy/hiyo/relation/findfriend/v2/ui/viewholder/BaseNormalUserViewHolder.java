package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.findfriend.v2.data.c;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class BaseNormalUserViewHolder<DATA extends com.yy.hiyo.relation.findfriend.v2.data.c> extends a<DATA> {
    private final CircleImageView b;
    private final YYTextView c;
    private final YYTextView d;
    private final RecycleImageView f;

    public BaseNormalUserViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        this.b = (CircleImageView) r8.findViewById(R.id.iv_avatar);
        this.c = (YYTextView) r8.findViewById(R.id.tv_nick);
        this.d = (YYTextView) r8.findViewById(R.id.tv_desc);
        this.f = (RecycleImageView) r8.findViewById(R.id.iv_online_state);
        k.k(r8, 0, new AnonymousClass1(this), 1, null);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((com.yy.hiyo.relation.findfriend.v2.data.c) r1);
    }

    public void u(@NotNull DATA r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.i(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_male);
        this.c.setText(r8.k());
        this.d.setText(r8.j());
        RecycleImageView r0 = this.f;
        if (r8.l() == false) goto L5;
        int r9 = 0;
    L6:
        r0.setVisibility(r9);
        return;
    L5:
        r9 = 8;
        goto L6
    }
}
