package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.view.View;
import android.widget.FrameLayout;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.radio.cloudgame.service.RadioCloudGameData;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class RadioCloudGameQuickGiftPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a j = null;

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

    public RadioCloudGameQuickGiftPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.a();
        YYFrameLayout r0 = this.h;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        return;
    }

    @KvoMethodAnnotation(name = "startInfo", sourceClass = RadioCloudGameData.class, thread = 1)
    public final void onGameStatusChanged(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        YYFrameLayout r0 = this.h;
        if (r0 == null) goto L8;
        r0.removeAllViews();
    L8:
        RadioCloudGameData.b r7 = (RadioCloudGameData.b) r6.o();
        if (r7 != null) goto L12;
        return;
    L12:
        if (r7.a() <= 0) goto L17;
        YYFrameLayout r1 = this.h;
        if (r1 == null) goto L18;
        r1.addView(new m(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getChannel(), r7.b()), new FrameLayout.LayoutParams(-1, -2));
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if ((r5 instanceof YYPlaceHolderView) == true) goto L5;
        com.yy.base.logger.m.d("RadioCloudGameQuickGiftPresenter", "setContainer container type error", new Object[0]);
        this.h = (YYFrameLayout) r5;
    L6:
        com.yy.appbase.abtest.i r6 = com.yy.appbase.abtest.newab.d.x0.getTest();
        com.yy.base.logger.m.l("RadioCloudGameQuickGiftPresenter", "setContainer abValue: " + r6, new Object[0]);
        if (Intrinsics.c(r6, com.yy.appbase.abtest.newab.a.f) == false) goto L10;
        this.i.d(((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Zh());
        return;
    L10:
        return;
    L5:
        YYFrameLayout r0 = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r5).c(r0);
        goto L6
    }
}
