package com.yy.transvod.player.mediafilter;

import android.content.Context;
import com.yy.transvod.player.common.MediaAllocator;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.opengles.DummyRender;
import com.yy.transvod.player.opengles.IVideoRender;

/* JADX INFO: loaded from: classes10.dex */
public class DummyOutputFilter extends MediaFilter {
    private int mVideoID;
    private IVideoRender render;

    public DummyOutputFilter(Context r2, Object r3, int r4, QualityMonitor r5) {
        this.mVideoID = -1;
        DummyRender r0 = new DummyRender(r2, r4, r5);
        this.render = r0;
        r0.init(r3);
    }

    public IVideoRender getRender() {
        return this.render;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r6) {
        super.processMediaSample(r6);
        int r0 = r6.avFrame.videoID;
        if (r0 == this.mVideoID) goto L5;
        this.mVideoID = r0;
        r6.firstVideoRenderFrame = true;
        MediaInfo r1 = r6.info;
        notifyFirstFrame(r6, r1.width, r1.height);
    L5:
        TransVodStatistic.plant(r6, 11, 2);
        TransVodStatistic.plant(r6, 10);
        if (this.render.available() == true) goto L8;
    L11:
        boolean r2 = true;
    L12:
        r6.ignoreJank = r2;
        statisticReport(r6, true);
        MediaAllocator.getInstance().free(r6);
        return;
    L8:
        if (shouldIgnoreJankForBackground() == true) goto L11;
        r2 = false;
        goto L12
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        super.release();
        IVideoRender r0 = this.render;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
    }
}
