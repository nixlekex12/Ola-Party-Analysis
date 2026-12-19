package com.yy.hiyo.channel.plugins.pickme.ui.dialog.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.pickme.databinding.e;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.makefriend.CPShowConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class c extends BaseItemBinder.ViewHolder<CPShowConfig> {

    @NotNull
    private final e b;

    public c(@NotNull ViewGroup r2, @NotNull e r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
        YYTextView r4 = r3.f;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.levelItemNumTv");
        k.H(r4);
    }

    public /* synthetic */ c(ViewGroup r1, e r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = e.d(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2);
    }

    public void s(@NotNull CPShowConfig r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.b.f.setText(String.valueOf(r4.level_cp));
        RoundImageView r0 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.levelItemEffectIv");
        k.q(r0, r4.preview_url, 270, 158);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(CPShowConfig r1) {
        s(r1);
    }
}
