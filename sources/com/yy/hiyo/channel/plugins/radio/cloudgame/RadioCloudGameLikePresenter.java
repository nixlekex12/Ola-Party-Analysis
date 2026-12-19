package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.view.View;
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
public final class RadioCloudGameLikePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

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

    public RadioCloudGameLikePresenter() {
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
        if (r7.a() <= 0) goto L27;
        YYFrameLayout r1 = this.h;
        if (r1 == null) goto L16;
        r1.addView(new b(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getChannel(), r7.b()));
    L16:
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("60133308").p("function_id", "Cloud_game_like_show").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        int r3 = getChannel().R2().yf().mode;
        if (r3 != 1) goto L19;
    L24:
        String r4 = "3";
    L25:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("scence", r4).p("roomid", getChannel().e()).p("game_type", r7.b()));
        return;
    L19:
        if (r3 != 14) goto L21;
        r4 = "1";
        goto L25
    L21:
        if (r3 == 15) goto L24;
        r4 = "2";
        goto L25
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        com.yy.base.logger.m.d("RadioCloudGameLikePresenter", "setContainer container type error", new Object[0]);
        this.h = (YYFrameLayout) r4;
    L6:
        this.i.d(((com.yy.hiyo.channel.plugins.radio.cloudgame.service.a) getChannel().c3(com.yy.hiyo.channel.plugins.radio.cloudgame.service.a.class)).Zh());
        return;
    L5:
        YYFrameLayout r0 = new YYFrameLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.h = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        goto L6
    }
}
