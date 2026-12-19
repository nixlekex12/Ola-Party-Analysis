package com.ycloud.mediarecord;

import com.ycloud.api.common.g;
import com.ycloud.api.config.ResolutionType;
import com.ycloud.api.videorecord.a;
import com.ycloud.api.videorecord.h;
import com.ycloud.api.videorecord.i;
import com.ycloud.api.videorecord.j;
import com.ycloud.common.d;
import com.ycloud.toolbox.log.c;
import java.util.HashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class RecordConfig {
    public static String TAG = "RecordConfig";
    a mAudioRecordListener;
    private int mBitRate;
    private int mCaptureHeight;
    private int mCaptureWidth;
    private boolean mEnableAudioRecord;
    j mErrorListener;
    public boolean mExposureCompensation;
    private int mFrameRate;
    private HashMap<String, String> mMetadataMap;
    public int mOfDeviceLevel;
    h mPreviewListener;
    private String mRecordFilePath;
    i mRecordListener;
    private float mRecordSpeed;
    private int mVideoGopSize;
    private int mVideoHeight;
    private int mVideoWidth;
    private int mVoiceChangeMode;

    /* JADX INFO: renamed from: com.ycloud.mediarecord.RecordConfig$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ycloud$api$config$ResolutionType = null;

        static {
            int[] r0 = new int[ResolutionType.values().length];
            $SwitchMap$com$ycloud$api$config$ResolutionType = r0;
            r0[ResolutionType.R384X640.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$ycloud$api$config$ResolutionType[ResolutionType.R540P.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$ycloud$api$config$ResolutionType[ResolutionType.R540X720.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$ycloud$api$config$ResolutionType[ResolutionType.R576X1024.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$ycloud$api$config$ResolutionType[ResolutionType.R720P.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$ycloud$api$config$ResolutionType[ResolutionType.R720X960.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    static {
    }

    public RecordConfig() {
        init();
    }

    public a getAudioRecordListener() {
        return this.mAudioRecordListener;
    }

    public int getBitRate() {
        return this.mBitRate;
    }

    public int getCaptureHeight() {
        return this.mCaptureHeight;
    }

    public int getCaptureWidth() {
        return this.mCaptureWidth;
    }

    public boolean getEnableAudioRecord() {
        return this.mEnableAudioRecord;
    }

    public j getErrorListener() {
        return this.mErrorListener;
    }

    public int getFrameRate() {
        return this.mFrameRate;
    }

    public int getOfDeviceLevel() {
        return this.mOfDeviceLevel;
    }

    public h getPreviewListener() {
        return this.mPreviewListener;
    }

    public String getRecordFilePath() {
        return this.mRecordFilePath;
    }

    public i getRecordListener() {
        return this.mRecordListener;
    }

    public float getRecordSpeed() {
        return this.mRecordSpeed;
    }

    public int getVideoGopSize() {
        return this.mVideoGopSize;
    }

    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public int getVoiceChangeMode() {
        return this.mVoiceChangeMode;
    }

    public void init() {
        this.mCaptureWidth = d.d().e().e;
        this.mCaptureHeight = d.d().e().f;
        this.mVideoWidth = d.d().e().g;
        this.mVideoHeight = d.d().e().h;
        if (g.c() == false) goto L5;
        this.mCaptureWidth = d.d().e().a;
        this.mCaptureHeight = d.d().e().b;
        this.mVideoWidth = d.d().e().c;
        this.mVideoHeight = d.d().e().d;
    L5:
        this.mBitRate = d.d().e().i;
        this.mFrameRate = d.d().e().j;
        this.mVideoGopSize = d.d().e().k;
        this.mEnableAudioRecord = true;
        this.mExposureCompensation = false;
        this.mRecordSpeed = 1.0f;
        this.mVoiceChangeMode = 0;
    }

    public void setAudioRecordListener(a r1) {
        this.mAudioRecordListener = r1;
    }

    public void setBitRate(int r1) {
        this.mBitRate = r1;
    }

    public void setCaptureHeight(int r1) {
        this.mCaptureHeight = r1;
    }

    public void setCaptureWidth(int r1) {
        this.mCaptureWidth = r1;
    }

    public void setEnableAudioRecord(boolean r1) {
        this.mEnableAudioRecord = r1;
    }

    public void setErrorListener(j r1) {
        this.mErrorListener = r1;
    }

    public void setFrameRate(int r1) {
        this.mFrameRate = r1;
    }

    public void setOfDeviceLevel(int r1) {
        this.mOfDeviceLevel = r1;
    }

    public void setOutputPath(String r1) {
        this.mRecordFilePath = r1;
    }

    public void setPreviewListener(h r1) {
        this.mPreviewListener = r1;
    }

    public void setRecordListener(i r1) {
        this.mRecordListener = r1;
    }

    public void setRecordSpeed(float r1) {
        this.mRecordSpeed = r1;
    }

    public void setResolutionType(ResolutionType r4) {
        switch(AnonymousClass1.$SwitchMap$com$ycloud$api$config$ResolutionType[r4.ordinal()]) {
            case 1: goto L11;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        c.e(TAG, "ResolutionType unAvaible");
        return;
    L5:
        setVideoWidth(720);
    L10:
        setVideoHeight(960);
        return;
    L6:
        setVideoWidth(720);
        int r5 = 1080;
    L12:
        setVideoHeight(r5);
        return;
    L7:
        setVideoWidth(576);
        r5 = Segment.SHARE_MINIMUM;
        goto L12
    L8:
        setVideoWidth(540);
        setVideoHeight(720);
        return;
    L9:
        setVideoWidth(540);
        goto L10
    L11:
        setVideoWidth(384);
        r5 = 640;
        goto L12
    }

    public void setVideoGopSize(int r1) {
        this.mVideoGopSize = r1;
    }

    public void setVideoHeight(int r1) {
        this.mVideoHeight = r1;
    }

    public void setVideoWidth(int r1) {
        this.mVideoWidth = r1;
    }

    public void setVoiceChangeMode(int r1) {
        this.mVoiceChangeMode = r1;
    }
}
