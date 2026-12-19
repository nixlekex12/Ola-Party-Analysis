package com.yy.hiyo.channel.plugins.radio.lunmic.notice;

import android.view.View;
import com.yy.hiyo.channel.component.announcement.ui.NoticeView;
import com.yy.hiyo.channel.plugins.radio.video.top.RadioNoticePresenter;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicNoticePresenter extends RadioNoticePresenter {
    public LoopMicNoticePresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.top.RadioNoticePresenter
    public void Gf(boolean r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.top.RadioNoticePresenter, com.yy.hiyo.channel.component.announcement.NoticePresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if ((r2 instanceof NoticeView) == false) goto L6;
        k.E(r2);
        return;
    }
}
