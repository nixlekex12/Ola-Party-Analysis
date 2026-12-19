package com.yy.transvod.player.mediafilter;

import com.yy.transvod.player.common.VodConst;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;

/* JADX INFO: loaded from: classes10.dex */
public final class MediaInputFilter extends MediaFilter {
    private final String mTag;

    public MediaInputFilter() {
        this.mTag = "MediaInputFilter";
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r3) {
        int r0 = this.mController.getStatus();
        if (r0 != 7) goto L5;
        freeSample(r3);
        TLog.error(this, "fatal error, ignore all frames. mCurrentState:" + VodConst.PLAYER_STATE_TXT[r0]);
        return;
    L5:
        Object r1 = this.mLock;
        monitor-enter(r1);
        IMediaFilter r2 = this.mDownStream;     // Catch: Throwable -> L12
        if (r2 == null) goto L10;
        r2.processMediaSample(r3);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
    }
}
