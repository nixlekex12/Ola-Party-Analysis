package com.duowan.hiyo.soloshow.page.dress;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.soloshow.bean.b;
import com.duowan.hiyo.soloshow.databinding.a;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressRecommendItemVH extends BaseItemBinder.ViewHolder<b> {

    @NotNull
    private final a b;

    public DressRecommendItemVH(@NotNull ViewGroup r7, @NotNull final Function1<? super String, Unit> r8, @NotNull a r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "onClickSuitButton");
        Intrinsics.checkNotNullParameter(r9, "vb");
        super(r9.b());
        this.b = r9;
        k.k(r9.b, 0, new AnonymousClass1(r8, this), 1, null);
    }

    public /* synthetic */ DressRecommendItemVH(ViewGroup r1, Function1 r2, a r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = a.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(LayoutInflater.f….context), parent, false)");
    L5:
        this(r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "suit_expose").p("dress_id", String.valueOf(getData().c())).p("dress_pos", String.valueOf(getAdapterPosition() + 1)));
    }

    public void s(@NotNull b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        RoundImageView r0 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r0, "vb.dressItemBg");
        String r5 = r4.a();
        HgImageLoader.t(r0).l(r5).y(w0.d(158), w0.d(250)).m();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(b r1) {
        s(r1);
    }
}
