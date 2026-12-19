package com.yy.hiyo.share.ui;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends BaseItemBinder.ViewHolder<b> {
    private final String b;
    private final YYTextView c;
    private final RoundImageView d;

    public c(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = x1.s(75);
        this.c = (YYTextView) r2.findViewById(R.id.nickName);
        this.d = (RoundImageView) r2.findViewById(R.id.avatar);
    }

    public void s(@NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        RoundImageView r0 = this.d;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.t(r0, r4.a() + this.b, R.drawable.icon_avatar_default_female);
    L5:
        YYTextView r1 = this.c;
        if (r1 == null) goto L10;
        r1.setText(r4.b());
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(b r1) {
        s(r1);
    }
}
