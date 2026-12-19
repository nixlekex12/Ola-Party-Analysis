package com.yy.hiyo.user.interest.ui;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.user.interest.b> {

    @NotNull
    private final View b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3);
        View r0 = r3.findViewById(R.id.divider);
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.View");
        this.b = r0;
        View r1 = r3.findViewById(R.id.tv_title);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.c = (YYTextView) r1;
        View r4 = r3.findViewById(R.id.tv_no_data);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.d = (YYTextView) r4;
    }

    @NotNull
    public final View s() {
        return this.b;
    }

    @NotNull
    public final YYTextView t() {
        return this.d;
    }

    @NotNull
    public final YYTextView u() {
        return this.c;
    }
}
