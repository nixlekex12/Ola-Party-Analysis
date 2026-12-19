package com.yy.hiyo.channel.plugins.teamup.screenlive.land;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class AnchorGoneView extends YYRelativeLayout {

    @Nullable
    private RecycleImageView a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private ObjectAnimator c;

    public AnchorGoneView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public AnchorGoneView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        initView();
    }

    private final void initView() {
        View.inflate(getContext(), R.layout.layout_team_up_screen_live_pause_view, this);
        this.a = (RecycleImageView) findViewById(R.id.iv_cover);
        this.b = (RecycleImageView) findViewById(R.id.iv_movie);
    }

    public final void S() {
        com.yy.weight.extensions.k.F(this);
        ObjectAnimator r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.c = null;
    }

    public final void T(@Nullable String r3) {
        com.yy.weight.extensions.k.Z(this);
        com.yy.base.imageloader.g.Q(this.a, r3);
        ObjectAnimator r4 = this.c;
        if (r4 == null) goto L5;
        r4.cancel();
    L5:
        ObjectAnimator r5 = ObjectAnimator.ofFloat(this.b, View.ROTATION.getName(), new float[]{0.0f, 360.0f}).setDuration(10000);
        this.c = r5;
        if (r5 == null) goto L9;
        r5.setRepeatCount(-1);
    L9:
        ObjectAnimator r6 = this.c;
        if (r6 == null) goto L13;
        r6.start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
