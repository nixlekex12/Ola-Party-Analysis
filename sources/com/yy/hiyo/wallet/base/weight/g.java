package com.yy.hiyo.wallet.base.weight;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.dialog.z;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class g extends BaseItemBinder.ViewHolder<String> {

    @NotNull
    private final com.yy.hiyo.wallet.base.databinding.b b;

    public g(@NotNull ViewGroup r2, @NotNull com.yy.hiyo.wallet.base.databinding.b r3) {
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

    public /* synthetic */ g(ViewGroup r1, com.yy.hiyo.wallet.base.databinding.b r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = com.yy.hiyo.wallet.base.databinding.b.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2);
    }

    public void s(@NotNull String r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        this.b.b.setText(String.valueOf(getAbsoluteAdapterPosition() + 1));
        SpannableStringBuilder r0 = new SpannableStringBuilder(r11);
        z r1 = new z(1, w0.d(20));
        int r12 = h.h0(r11.toString(), "\n", 0, false, 6, null);
        if (r12 != (-1)) goto L5;
        r12 = r0.length();
    L5:
        r0.setSpan(r1, 0, r12, 17);
        this.b.c.setText(r0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        s(r1);
    }
}
