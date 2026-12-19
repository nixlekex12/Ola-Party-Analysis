package com.yy.hiyo.channel.component.dragbar.game;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.ani.g;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RoomGamePublicScreenBgPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @Nullable
    private a h;

    public RoomGamePublicScreenBgPresenter() {
    }

    public final void jf() {
        a r0 = this.h;
        if (r0 == null) goto L6;
        r0.r();
        return;
    }

    public final void kf(@Nullable String r2) {
        a r0 = this.h;
        if (r0 == null) goto L6;
        r0.setBgUrl(r2);
        return;
    }

    public final void lf(boolean r6) {
        a r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        if (r6 == false) goto L8;
        ObjectAnimator r7 = g.b(r0, "alpha", new float[]{0.0f, 1.0f});
        TimeInterpolator r1 = new AccelerateDecelerateInterpolator();
    L9:
        r7.setInterpolator(r1);
        r7.setDuration(250);
        r7.start();
        return;
    L8:
        r7 = g.b(r0, "alpha", new float[]{1.0f, 0.0f});
        r1 = new AccelerateInterpolator();
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == false) goto L13;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        if (getChannel().R2().yf().mode != 102) goto L7;
        boolean r2 = true;
    L8:
        a r0 = new a(r1, r2);
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r5).c(r0);
        a r6 = this.h;
        if (r6 == null) goto L14;
        r6.setAlpha(0.0f);
        return;
    L14:
        return;
    L7:
        r2 = false;
        goto L8
    }
}
