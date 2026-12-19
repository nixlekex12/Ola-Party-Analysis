package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemBinder.ViewHolder<UserInfoKS> {

    @NotNull
    private final YYImageView b;

    @NotNull
    private final YYTextView c;

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "view");
        super(r3);
        View r0 = r3.findViewById(R.id.add_identify_img);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.b = (YYImageView) r0;
        View r4 = r3.findViewById(R.id.desc_tv);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.c = (YYTextView) r4;
    }

    @NotNull
    public final YYImageView s() {
        return this.b;
    }

    @NotNull
    public final YYTextView t() {
        return this.c;
    }
}
