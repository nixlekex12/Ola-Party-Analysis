package com.yy.hiyo.user.interest.ui;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends BaseItemBinder.ViewHolder<com.yy.hiyo.user.interest.b> {

    @NotNull
    private final YYTextView b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final View f;

    public g(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        super(r4);
        View r0 = r4.findViewById(R.id.tv_select_frame);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.b = (YYTextView) r0;
        View r1 = r4.findViewById(R.id.riv_label_icon);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.base.imageloader.view.RecycleImageView");
        this.c = (RecycleImageView) r1;
        View r2 = r4.findViewById(R.id.tv_label_name);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.d = (YYTextView) r2;
        View r5 = r4.findViewById(R.id.background);
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.View");
        this.f = r5;
    }

    @NotNull
    public final View s() {
        return this.f;
    }

    @NotNull
    public final RecycleImageView t() {
        return this.c;
    }

    @NotNull
    public final YYTextView u() {
        return this.d;
    }

    @NotNull
    public final YYTextView v() {
        return this.b;
    }
}
