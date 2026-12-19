package com.yy.hiyo.channel.component.seat;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.e0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.DR;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadingView extends YYRelativeLayout {
    private ProgressBar a;
    private SVGAImageView b;
    private boolean c;

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ DownloadingView a;

        a(DownloadingView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (DownloadingView.S(this.a) == false) goto L5;
            return;
        L5:
            if (this.a.getVisibility() != 0) goto L10;
            DownloadingView.T(this.a).A();
            return;
        }
    }

    public DownloadingView(Context r1, AttributeSet r2) {
        super(r1, r2);
        U(r2);
    }

    public DownloadingView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        U(r2);
    }

    static /* synthetic */ boolean S(DownloadingView r0) {
        return r0.c;
    }

    static /* synthetic */ SVGAImageView T(DownloadingView r0) {
        return r0.b;
    }

    public void U(@Nullable AttributeSet r2) {
        View.inflate(getContext(), R.layout.seat_game_downloading_channel, this);
        this.a = (ProgressBar) findViewById(R.id.download_progress_bar);
        this.b = (SVGAImageView) findViewById(R.id.progress_bubble);
    }

    public void destroy() {
        this.c = true;
        SVGAImageView r0 = this.b;
        if (r0 == null) goto L6;
        r0.I();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.I();
    }

    public void setProgress(@IntRange int r4) {
        if (this.c == false) goto L5;
        return;
    L5:
        this.b.A();
        if (this.a.getProgress() == r4) goto L13;
        this.a.setProgress(r4);
        SVGAImageView r0 = this.b;
        if (e0.f() == false) goto L10;
        int r1 = 1;
    L11:
        r0.setTranslationX(((r1 * getWidth()) * r4) / 100.0f);
        return;
    L10:
        r1 = -1;
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void setVisibility(int r4) {
        super.setVisibility(r4);
        if (this.c == false) goto L5;
        return;
    L5:
        if (r4 != 0) goto L7;
        DyResLoader.a.k(this.b, DR.download_bubble, new a(this));
        return;
    L7:
        this.b.I();
    }
}
