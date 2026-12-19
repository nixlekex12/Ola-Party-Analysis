package com.duowan.hiyo.dress.innner.business.diy.upload;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.dress.databinding.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends BaseItemBinder.ViewHolder<String> {

    @NotNull
    private final u b;

    public a(@NotNull ViewGroup r2, @NotNull u r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
        YYTextView r4 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.indexTv");
        k.D(r4, FontUtils.FontType.ROBOTO_BOLD);
        YYTextView r5 = r3.c;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.ruleTv");
        k.D(r5, FontUtils.FontType.ROBOTO_MEDIUM);
    }

    public /* synthetic */ a(ViewGroup r1, u r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = u.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    public void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.c.setText(r2);
        this.b.b.setText(String.valueOf(getAdapterPosition() + 1));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        s(r1);
    }
}
