package com.yy.transvod.player.mediafilter;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import androidx.collection.f;
import com.yy.transvod.player.core.TransVodMisc;
import com.yy.transvod.player.core.TransVodProxy;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaSampleLruCache;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class MediaController implements IController {
    private static final String TAG = "MediaController";
    private long appStateUpdateTime;
    private boolean avAlignEnable;
    private int avSyncStrategy;
    private boolean isAppBackground;
    private CopyOnWriteArrayList<MediaFilter> mAudioFilterList;
    private AtomicBoolean mAudioSetuped;
    private AtomicInteger mCurrentState;
    private Handler mHandler;
    private long mPlayStartTimeMs;
    private final int mTransVodStatTrackId;
    private CopyOnWriteArrayList<MediaFilter> mVideoFilterList;
    private AtomicBoolean mVideoSetuped;
    private TransVodMisc mVodMisc;
    private WeakReference<TransVodProxy> mVodProxy;
    private TransVodStatistic mVodStatistic;
    private f<Long, MediaSample> mediaSampleCache;
    private int videoFrameRate;

    static {
    }

    public MediaController() {
        this.mVodMisc = new TransVodMisc();
        this.mVideoFilterList = new CopyOnWriteArrayList();
        this.mAudioFilterList = new CopyOnWriteArrayList();
        this.mCurrentState = new AtomicInteger(2);
        this.mVodProxy = null;
        this.mVideoSetuped = new AtomicBoolean(false);
        this.mAudioSetuped = new AtomicBoolean(false);
        this.mediaSampleCache = new MediaSampleLruCache(50);
        this.mPlayStartTimeMs = 0;
        this.isAppBackground = false;
        this.appStateUpdateTime = 0;
        this.videoFrameRate = 25;
        this.avSyncStrategy = 0;
        this.avAlignEnable = false;
    }

    public MediaController addFilter(int r2, MediaFilter r3) {
        r3.setTrackId(r2);
        r3.setController(this);
        if (r2 != 0) goto L7;
        CopyOnWriteArrayList<MediaFilter> r4 = this.mVideoFilterList;
    L5:
        r4.add(r3);
    L9:
        return this;
    L7:
        if (r2 != 1) goto L9;
        r4 = this.mAudioFilterList;
        goto L5
    }

    public void appStateChange(boolean r3) {
        this.isAppBackground = r3;
        this.appStateUpdateTime = SystemClock.elapsedRealtime();
    }

    public void clear() {
        this.mVideoFilterList.clear();
        this.mAudioFilterList.clear();
        this.mediaSampleCache.evictAll();
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void connect() {
        Iterator<MediaFilter> r0 = this.mVideoFilterList.iterator();
        MediaFilter r2 = null;
        if (r0.hasNext() == false) goto L5;
        MediaFilter r1 = r0.next();
    L7:
        if (r0.hasNext() == false) goto L9;
        MediaFilter r3 = r0.next();
        r1.connect(r3);
        r1 = r3;
        goto L7
    L9:
        Iterator<MediaFilter> r4 = this.mAudioFilterList.iterator();
        if (r4.hasNext() == false) goto L13;
        r2 = r4.next();
    L13:
        if (r4.hasNext() == false) goto L15;
        MediaFilter r5 = r4.next();
        r2.connect(r5);
        r2 = r5;
        goto L13
    L15:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void disconnect() {
        Iterator<MediaFilter> r0 = this.mVideoFilterList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().disconnect();
        goto L4
    L6:
        Iterator<MediaFilter> r1 = this.mAudioFilterList.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().disconnect();
        goto L8
    }

    public long getAppStateUpdateTime() {
        return this.appStateUpdateTime;
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public int getAvSyncStrategy() {
        return this.avSyncStrategy;
    }

    public final Handler getHandler() {
        return this.mHandler;
    }

    public final f<Long, MediaSample> getMediaSampleCache() {
        return this.mediaSampleCache;
    }

    public long getPlayStartTime() {
        return this.mPlayStartTimeMs;
    }

    public final TransVodStatistic getStatistic() {
        return this.mVodStatistic;
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public final int getStatus() {
        return this.mCurrentState.get();
    }

    public int getVideoFrameRate() {
        return this.videoFrameRate;
    }

    public final TransVodMisc getVodMisc() {
        return this.mVodMisc;
    }

    public final TransVodProxy getVodProxy() {
        return this.mVodProxy.get();
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void handlerror(int r3) {
        if (r3 != (-2)) goto L5;
        this.mCurrentState.set(7);
    L5:
        Iterator<MediaFilter> r0 = this.mVideoFilterList.iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        r0.next().handlerror(r3);
        goto L7
    L9:
        Iterator<MediaFilter> r1 = this.mAudioFilterList.iterator();
    L11:
        if (r1.hasNext() == false) goto L13;
        r1.next().handlerror(r3);
        goto L11
    }

    public void init(Handler r1, TransVodProxy r2, Context r3) {
        if (r1 == null) goto L9;
        if (r2 == null) goto L7;
        this.mHandler = r1;
        this.mVodProxy = new WeakReference(r2);
        this.mVodStatistic = new TransVodStatistic(this.mVodProxy.get(), r3);
        this.mVodMisc.init(this.mVodProxy.get());
        return;
    L7:
        throw new RuntimeException("proxy MUST not be null.");
    L9:
        throw new RuntimeException("handler MUST not be null.");
    }

    public boolean isAppBackground() {
        return this.isAppBackground;
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public boolean isAuidoSetuped() {
        return this.mAudioSetuped.get();
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public boolean isAvAlignEnabled() {
        return this.avAlignEnable;
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public boolean isVideoSetuped() {
        return this.mVideoSetuped.get();
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void release() {
        Iterator<MediaFilter> r0 = this.mVideoFilterList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().release();
        goto L4
    L6:
        Iterator<MediaFilter> r1 = this.mAudioFilterList.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().release();
        goto L8
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void setAvAlignEnable(boolean r1) {
        this.avAlignEnable = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void setAvSyncStrategy(int r3) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        this.avSyncStrategy = r3;
        return;
    }

    public void setPlayStartTime(long r1) {
        this.mPlayStartTimeMs = r1;
    }

    public void setVideoFrameRate(int r1) {
        this.videoFrameRate = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void setup() {
        this.mCurrentState.set(4);
        Iterator<MediaFilter> r0 = this.mVideoFilterList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().setup();
        goto L4
    L6:
        Iterator<MediaFilter> r1 = this.mAudioFilterList.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().setup();
        goto L8
    L10:
        this.mVideoSetuped.set(true);
        this.mAudioSetuped.set(true);
    }

    @Override // com.yy.transvod.player.mediafilter.IController
    public void stop() {
        this.mCurrentState.set(1);
        Iterator<MediaFilter> r0 = this.mVideoFilterList.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().stop();
        goto L4
    L6:
        Iterator<MediaFilter> r1 = this.mAudioFilterList.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().stop();
        goto L8
    L10:
        this.mVideoSetuped.set(false);
        this.mAudioSetuped.set(false);
        TransVodStatistic r2 = this.mVodStatistic;
        if (r2 == null) goto L13;
        r2.reset();
    L13:
        TransVodMisc r3 = this.mVodMisc;
        if (r3 == null) goto L19;
        r3.reset();
        return;
    }
}
