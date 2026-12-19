package com.yy.hiyo.bbs.bussiness.tag.search;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.bbs.databinding.o2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends RecyclerView.a0 {

    @NotNull
    private final o2 b;

    @Nullable
    private Function2<? super Integer, ? super View, Unit> c;

    public d(@NotNull o2 r2) {
        Intrinsics.checkNotNullParameter(r2, "itemBinding");
        super(r2.b());
        this.b = r2;
        this.itemView.setOnClickListener(new c(this));
    }

    public static /* synthetic */ void s(d r0, View r1) {
        t(r0, r1);
    }

    private static final void t(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        Function2<? super Integer, ? super View, Unit> r0 = r2.c;
        if (r0 == null) goto L9;
        Integer r4 = Integer.valueOf(r2.getAdapterPosition());
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.invoke(r4, r3);
        return;
    }

    public final void u(boolean r2) {
        if (r2 == false) goto L5;
        RecycleImageView r3 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r3, "itemBinding.groupIcon");
        com.yy.weight.extensions.k.Y(r3);
        return;
    L5:
        RecycleImageView r4 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r4, "itemBinding.groupIcon");
        com.yy.weight.extensions.k.E(r4);
    }

    public final void v(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        com.yy.base.imageloader.g.R(this.b.c, r3, R.drawable.bba_tag_cover_default);
    }

    public final void w(@Nullable Function2<? super Integer, ? super View, Unit> r1) {
        this.c = r1;
    }

    public final void x(long r4, long r6) {
        this.b.f.setText(this.itemView.getContext().getString(R.string.title_bbs_tag_square_item_post_follow, new Object[]{Long.valueOf(r4), Long.valueOf(r6)}));
    }

    public final void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.b.g.setText(r2);
    }
}
