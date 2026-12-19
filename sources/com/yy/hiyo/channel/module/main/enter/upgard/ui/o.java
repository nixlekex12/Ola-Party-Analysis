package com.yy.hiyo.channel.module.main.enter.upgard.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends RecyclerView.a0 {

    @Nullable
    private YYTextView b;

    @Nullable
    private RecycleImageView c;

    @Nullable
    private RecycleImageView d;

    @Nullable
    private YYTextView f;

    public o(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_upgard_channel_name);
        this.c = (RecycleImageView) r2.findViewById(R.id.rv_private);
        this.d = (RecycleImageView) r2.findViewById(R.id.rv_select);
        this.f = (YYTextView) r2.findViewById(R.id.tv_upgard_number);
    }

    @Nullable
    public final YYTextView getTvTitle() {
        return this.b;
    }

    @Nullable
    public final RecycleImageView s() {
        return this.c;
    }

    @Nullable
    public final RecycleImageView t() {
        return this.d;
    }

    @Nullable
    public final YYTextView u() {
        return this.f;
    }
}
