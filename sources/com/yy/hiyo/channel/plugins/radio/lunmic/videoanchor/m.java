package com.yy.hiyo.channel.plugins.radio.lunmic.videoanchor;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends BaseItemBinder.ViewHolder<UserInfoKS> {

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYImageView h;

    public m(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        super(r4);
        View r0 = r4.findViewById(R.id.civ_avatar);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.weight.image.CircleImageView");
        this.b = (CircleImageView) r0;
        View r1 = r4.findViewById(R.id.tv_name);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.c = (YYTextView) r1;
        View r2 = r4.findViewById(R.id.iv_gender);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.d = (YYImageView) r2;
        View r3 = r4.findViewById(R.id.tv_age_location);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.f = (YYTextView) r3;
        View r5 = r4.findViewById(R.id.tv_btn_invite);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.g = (YYTextView) r5;
        View r6 = r4.findViewById(R.id.iv_delete);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.h = (YYImageView) r6;
    }

    @NotNull
    public final YYTextView s() {
        return this.f;
    }

    @NotNull
    public final CircleImageView t() {
        return this.b;
    }

    @NotNull
    public final YYImageView u() {
        return this.h;
    }

    @NotNull
    public final YYTextView v() {
        return this.g;
    }

    @NotNull
    public final YYImageView w() {
        return this.d;
    }

    @NotNull
    public final YYTextView x() {
        return this.c;
    }
}
