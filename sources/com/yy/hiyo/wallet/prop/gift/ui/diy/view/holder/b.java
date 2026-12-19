package com.yy.hiyo.wallet.prop.gift.ui.diy.view.holder;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.databinding.o;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import com.yy.weight.extensions.k;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends BaseItemBinder.ViewHolder<GetPropsPartsResult.PropsPart> {

    @NotNull
    private final c b;

    @NotNull
    private final o c;

    public b(@NotNull ViewGroup r2, @NotNull c r3, @NotNull o r4) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "onItemCallback");
        Intrinsics.checkNotNullParameter(r4, "vb");
        super(r4.b());
        this.b = r3;
        this.c = r4;
        this.itemView.setOnClickListener(new a(this));
    }

    public /* synthetic */ b(ViewGroup r1, c r2, o r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = o.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(b r0, View r1) {
        t(r0, r1);
    }

    private static final void t(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.v();
    }

    private final String u(Map<String, String> r4) {
        String r0 = SystemUtils.f();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        String r1 = null;
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L14;
        if (r4.containsKey("en") == false) goto L14;
        r1 = r4.get("en");
    L14:
        if (TextUtils.isEmpty(r1) == false) goto L16;
        r1 = (String) r.i0(r4.values());
    L16:
        if (r1 != null) goto L19;
        return "";
    L19:
        return r1;
    L5:
        if (r4.containsKey(r0) == false) goto L7;
        r1 = r4.get(r0);
        goto L9
    }

    private final void v() {
        c r0 = this.b;
        GetPropsPartsResult.PropsPart r1 = getData();
        Intrinsics.checkNotNullExpressionValue(r1, RemoteMessageConst.DATA);
        View r2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r2, "itemView");
        r0.b(r1, r2);
        this.itemView.setSelected(true);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GetPropsPartsResult.PropsPart r1) {
        w(r1);
    }

    @SuppressLint({"SetTextI18n"})
    public void w(@NotNull GetPropsPartsResult.PropsPart r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        g.C(this.c.c, r4.getIcon(), 80, 80);
        this.c.f.setText(u(r4.getPartName()));
        if (r4.getPrice() <= 0) goto L5;
        YYImageView r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.ivDiamond");
        k.Y(r0);
        this.c.h.setText(String.valueOf(r4.getPrice()));
        this.c.h.setTextColor(i.e("#80FFFFFF"));
    L7:
        if (r4.getNum() <= 0) goto L9;
        YYTextView r1 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.tvPackCount");
        k.Y(r1);
        YYTextView r2 = this.c.g;
        StringBuilder r3 = new StringBuilder();
        r3.append('x');
        r3.append(r4.getNum());
        r2.setText(r3.toString());
    L11:
        if (this.b.a() == true) goto L13;
        return;
    L13:
        if (getAdapterPosition() != 0) goto L17;
        v();
        return;
    L17:
        return;
    L9:
        YYTextView r5 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.tvPackCount");
        k.E(r5);
        goto L11
    L5:
        YYImageView r6 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.ivDiamond");
        k.E(r6);
        this.c.h.setTextColor(x0.b(R.color.color_ffef16));
        this.c.h.setText(x0.k(R.string.short_tips_free));
        goto L7
    }
}
