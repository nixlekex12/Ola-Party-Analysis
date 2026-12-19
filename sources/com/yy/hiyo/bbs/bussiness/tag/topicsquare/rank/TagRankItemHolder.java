package com.yy.hiyo.bbs.bussiness.tag.topicsquare.rank;

import android.annotation.SuppressLint;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x1;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class TagRankItemHolder extends BaseItemBinder.ViewHolder<e> {

    @NotNull
    private final com.yy.hiyo.bbs.databinding.c b;

    @NotNull
    private final Function1<e, Unit> c;

    @NotNull
    private final Function1<Long, Unit> d;

    @NotNull
    private final Integer[] f;
    private final String g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final YYTextView j;

    @NotNull
    private final RoundImageView[] k;

    @NotNull
    private final TagCreatorHolder l;

    /* JADX WARN: Multi-variable type inference failed */
    public TagRankItemHolder(@NotNull com.yy.hiyo.bbs.databinding.c r7, @NotNull Function1<? super e, Unit> r8, @NotNull Function1<? super Long, Unit> r9) {
        Intrinsics.checkNotNullParameter(r7, "itemBinding");
        Intrinsics.checkNotNullParameter(r8, "onItemClick");
        Intrinsics.checkNotNullParameter(r9, "onAvatarClick");
        super(r7.b());
        this.b = r7;
        this.c = r8;
        this.d = r9;
        this.f = new Integer[]{Integer.valueOf(R.drawable.bbs_icon_tag_rank_0), Integer.valueOf(R.drawable.bbs_icon_tag_rank_1), Integer.valueOf(R.drawable.bbs_icon_tag_rank_2), Integer.valueOf(R.drawable.bbs_icon_tag_rank_n)};
        this.g = x1.s(75);
        YYTextView r10 = r7.i;
        Intrinsics.checkNotNullExpressionValue(r10, "itemBinding.rankText");
        this.h = r10;
        YYTextView r0 = r7.k;
        Intrinsics.checkNotNullExpressionValue(r0, "itemBinding.title");
        this.i = r0;
        YYTextView r1 = r7.j;
        Intrinsics.checkNotNullExpressionValue(r1, "itemBinding.subTitle");
        this.j = r1;
        this.k = new RoundImageView[]{r7.b, r7.c, r7.d, r7.f};
        YYPlaceHolderView r11 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r11, "itemBinding.creatorHolder");
        this.l = new TagCreatorHolder(r11);
        com.yy.weight.extensions.k.I(r10);
        this.itemView.setOnClickListener(new f(this));
    }

    public static /* synthetic */ void s(TagRankItemHolder r0, View r1) {
        t(r0, r1);
    }

    private static final void t(TagRankItemHolder r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function1<e, Unit> r3 = r1.c;
        e r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.invoke(r4);
    }

    public static final /* synthetic */ Function1 u(TagRankItemHolder r0) {
        return r0.d;
    }

    private final void x() {
        this.l.d(getAdapterPosition(), getData().d(), getData().b(), getData().c(), new TagRankItemHolder$updateCreator$1(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void onPartialUpdate(e r1, List r2) {
        v(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(e r1) {
        w(r1);
    }

    public void v(@NotNull e r2, @NotNull List<Object> r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Intrinsics.checkNotNullParameter(r3, "payloads");
        super.onPartialUpdate(r2, r3);
        if (r3.contains("CREATOR") == false) goto L6;
        x();
        return;
    }

    @SuppressLint({"SetTextI18n"})
    public void w(@NotNull e r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        YYTextView r0 = this.h;
        int r1 = getAdapterPosition();
        Integer[] r2 = this.f;
        if (r1 < (r2.length - 1)) goto L5;
        Integer r3 = r2[r2.length - 1];
    L6:
        r0.setBackgroundResource(r3.intValue());
        this.h.setText(String.valueOf(getAdapterPosition() + 1));
        this.i.setText(r5.g());
        this.j.setText(r5.f());
        x();
        int r4 = 0;
        Iterator<T> r6 = r5.a().iterator();
    L8:
        if (r6.hasNext() == false) goto L16;
        Object r7 = r6.next();
        int r8 = r4 + 1;
        if (r4 >= 0) goto L12;
        r.v();
    L12:
        String r9 = (String) r7;
        RoundImageView r10 = this.k[r4];
        if (r10 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r10, "covers[index]");
        com.yy.weight.extensions.k.t(r10, r9 + this.g, R.drawable.yylite_launcher);
    L15:
        r4 = r8;
        goto L8
    L16:
        return;
    L5:
        r3 = r2[getAdapterPosition()];
        goto L6
    }
}
