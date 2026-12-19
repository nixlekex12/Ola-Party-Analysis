package com.yy.hiyo.screencapturelive.presenters;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.topbar.g;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.screencapturelive.views.ScreenCaptureTopView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class MovieScreenLiveTopPresenter extends AssistGameTopPresenter {
    public MovieScreenLiveTopPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter, com.yy.hiyo.channel.component.topbar.TopPresenter
    @NotNull
    protected g Cf() {
        FragmentActivity r1 = ((c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new ScreenCaptureTopView(r1, null, 0, 6, null);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((c) r1);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.toppresenter.AssistGameTopPresenter, com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
    }
}
