package com.yy.hiyo.record.base;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes9.dex */
public class AudioPlayInfo extends e {
    private AudioDownloadInfo downloadInfo;
    public a error;
    private String filePath;
    public boolean isProgress;
    private String localId;
    public long progressInterval;
    private String recordId;
    private String recordUrl;

    @KvoFieldAnnotation(name = "state")
    private State state;
    public int streamType;

    @KvoFieldAnnotation(name = CrashHianalyticsData.TIME)
    private long time;
    private long totalTime;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State COMPLETE = null;
        public static final State DOWNLOADING = null;
        public static final State DOWNLOAD_FAILED = null;
        public static final State DOWNLOAD_SUCCESS = null;
        public static final State ERROR = null;
        public static final State NONE = null;
        public static final State PAUSE = null;
        public static final State RELEASED = null;
        public static final State RESUME = null;
        public static final State START = null;
        public static final State STOP = null;

        static {
            State r0 = new State("NONE", 0);
            NONE = r0;
            State r1 = new State("START", 1);
            START = r1;
            State r3 = new State("STOP", 2);
            STOP = r3;
            State r5 = new State("PAUSE", 3);
            PAUSE = r5;
            State r7 = new State("RESUME", 4);
            RESUME = r7;
            State r9 = new State("COMPLETE", 5);
            COMPLETE = r9;
            State r11 = new State("ERROR", 6);
            ERROR = r11;
            State r13 = new State("RELEASED", 7);
            RELEASED = r13;
            State r15 = new State("DOWNLOADING", 8);
            DOWNLOADING = r15;
            State r14 = new State("DOWNLOAD_FAILED", 9);
            DOWNLOAD_FAILED = r14;
            State r12 = new State("DOWNLOAD_SUCCESS", 10);
            DOWNLOAD_SUCCESS = r12;
            $VALUES = new State[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public AudioPlayInfo() {
        this.streamType = 3;
        this.state = State.NONE;
    }

    public AudioDownloadInfo getDownloadInfo() {
        return this.downloadInfo;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getLocalId() {
        return this.localId;
    }

    public String getRecordId() {
        return this.recordId;
    }

    public String getRecordUrl() {
        return this.recordUrl;
    }

    public State getState() {
        return this.state;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public long getTime() {
        return this.time;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public void setDownloadInfo(AudioDownloadInfo r1) {
        this.downloadInfo = r1;
    }

    public void setFilePath(String r1) {
        this.filePath = r1;
    }

    public void setLocalId(String r1) {
        this.localId = r1;
    }

    public void setRecordId(String r1) {
        this.recordId = r1;
    }

    public void setRecordUrl(String r1) {
        this.recordUrl = r1;
    }

    public void setState(State r2) {
        setValue("state", r2);
    }

    public void setStreamType(int r1) {
        this.streamType = r1;
    }

    public void setTime(long r1) {
        setValue(CrashHianalyticsData.TIME, Long.valueOf(r1));
    }

    public void setTotalTime(long r1) {
        this.totalTime = r1;
    }
}
