package com.yy.appbase.ui.widget.imagelistview;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends BaseItemBinder.ViewHolder<ImageListView.b> {

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final RecycleImageView c;

    @NotNull
    private final YYTextView d;

    public b(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3);
        View r0 = r3.findViewById(R.id.civ_bg);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.weight.image.CircleImageView");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.riv_icon);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.base.imageloader.view.RecycleImageView");
        this.c = (RecycleImageView) r1;
        View r4 = r3.findViewById(R.id.tv_number);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        YYTextView r5 = (YYTextView) r4;
        this.d = r5;
        k.D(r5, FontUtils.FontType.HagoNumber);
    }

    @NotNull
    public final CircleImageView s() {
        return this.b;
    }

    @NotNull
    public final RecycleImageView t() {
        return this.c;
    }

    @NotNull
    public final YYTextView u() {
        return this.d;
    }
}
