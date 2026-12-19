package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends RecyclerView.a0 {

    @NotNull
    private CircleImageView b;

    @NotNull
    private YYTextView c;

    @NotNull
    private YYTextView d;

    @NotNull
    private RecycleImageView f;

    public j(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iv_header);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_header)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.tv_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_name)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_age);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_age)");
        this.d = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.iv_sex);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_sex)");
        this.f = (RecycleImageView) r4;
    }

    @NotNull
    public final CircleImageView s() {
        return this.b;
    }

    @NotNull
    public final RecycleImageView t() {
        return this.f;
    }

    @NotNull
    public final YYTextView u() {
        return this.d;
    }

    @NotNull
    public final YYTextView v() {
        return this.c;
    }
}
