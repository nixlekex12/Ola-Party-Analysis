package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.annotation.SuppressLint;
import android.view.View;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.wish.VideoWishPresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.service.RadioCloudGameData;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioCloudGameOperationPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a j = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private YYFrameLayout h;

    @NotNull
    private final com.yy.base.event.kvo.helper.a i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public RadioCloudGameOperationPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    public final void jf(boolean r3) {
        YYFrameLayout r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getChildCount() <= 0) goto L14;
        View r1 = r0.getChildAt(0);
        if ((r1 instanceof g) == false) goto L9;
        g r2 = (g) r1;
    L10:
        if (r2 == null) goto L15;
        r2.setVolumeSelected(r3);
        return;
    L15:
        return;
    L9:
        r2 = null;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.a();
        YYFrameLayout r0 = this.h;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        ((VideoWishPresenter) getPresenter(VideoWishPresenter.class)).setVisible(true);
    }

    @KvoMethodAnnotation(name = "startInfo", sourceClass = RadioCloudGameData.class, thread = 1)
    public final void onGameStatusChanged(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        YYFrameLayout r1 = this.h;
        if (r1 == null) goto L8;
        r1.removeAllViews();
    L8:
        RadioCloudGameData.b r8 = (RadioCloudGameData.b) r7.o();
        if (r8 != null) goto L12;
        return;
    L12:
        if (r8.a() <= 0) goto L17;
        YYFrameLayout r2 = this.h;
        if (r2 == null) goto L16;
        r2.addView(new g(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r8.b(), this));
    L16:
        VideoWishPresenter r9 = (VideoWishPresenter) getPresenter(VideoWishPresenter.class);
        boolean r0 = false;
    L18:
        r9.setVisible(r0);
        return;
    L17:
        r9 = (VideoWishPresenter) getPresenter(VideoWishPresenter.class);
        r0 = true;
        goto L18
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        com.yy.base.logger.m.l("CloudGameOperationPresenter", "setContainer", new Object[0]);
        if ((r5 instanceof YYPlaceHolderView) == true) goto L5;
        com.yy.base.logger.m.d("CloudGameOperationPresenter", "setContainer container type error", new Object[0]);
        this.h = (YYFrameLayout) r5;
    L6:
        this.i.d(((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Zh());
        return;
    L5:
        YYFrameLayout r0 = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r5).c(r0);
        goto L6
    }
}
