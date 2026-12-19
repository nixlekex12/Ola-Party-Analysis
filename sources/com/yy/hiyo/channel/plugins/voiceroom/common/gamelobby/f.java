package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.widget.LinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends h {
    public f(@NotNull IGameChannelFollowView.ViewType r2) {
        Intrinsics.checkNotNullParameter(r2, "viewTypw");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.h
    public void n() {
        GameDownloadingView r0 = k();
        if (r0 == null) goto L5;
        r0.setProgressBarWidth(w0.d(90.0f));
    L5:
        GameDownloadingView r1 = k();
        if (r1 == null) goto L8;
        r1.setProgressBarHeight(w0.d(32.0f));
    L8:
        RoundImageView r2 = l();
        if (r2 == null) goto L12;
        r2.setLayoutParams(new LinearLayout.LayoutParams(w0.d(16.0f), w0.d(16.0f)));
    L12:
        YYTextView r3 = m();
        if (r3 == null) goto L17;
        r3.setTextSize(10.0f);
        return;
    }
}
