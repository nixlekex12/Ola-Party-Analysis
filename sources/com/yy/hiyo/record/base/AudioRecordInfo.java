package com.yy.hiyo.record.base;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes9.dex */
public class AudioRecordInfo extends e {

    @KvoFieldAnnotation(name = "business")
    private String business;

    @KvoFieldAnnotation(name = "decibel")
    private int decibel;

    @KvoFieldAnnotation(name = "error")
    public a error;

    @KvoFieldAnnotation(name = "filePath")
    private String filePath;

    @KvoFieldAnnotation(name = "isProgress")
    public boolean isProgress;

    @KvoFieldAnnotation(name = "isUpload")
    public boolean isUpload;

    @KvoFieldAnnotation(name = "localId")
    private String localId;

    @KvoFieldAnnotation(name = "option")
    private c option;

    @KvoFieldAnnotation(name = "recordUrl")
    private String recordUrl;

    @KvoFieldAnnotation(name = "state")
    private State state;

    @KvoFieldAnnotation(name = "subBusiness")
    private String subBusiness;

    @KvoFieldAnnotation(name = CrashHianalyticsData.TIME)
    private long time;

    @KvoFieldAnnotation(name = "totalTime")
    private long totalTime;

    @KvoFieldAnnotation(name = "uploadInfo")
    private AudioUploadInfo uploadInfo;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State CANCEL = null;
        public static final State COMPLETE = null;
        public static final State ERROR = null;
        public static final State NONE = null;
        public static final State RELEASED = null;
        public static final State START = null;
        public static final State STOP = null;
        public static final State UPLOADING = null;
        public static final State UPLOAD_FAILED = null;
        public static final State UPLOAD_SUCCESS = null;

        static {
            State r0 = new State("NONE", 0);
            NONE = r0;
            State r1 = new State("START", 1);
            START = r1;
            State r3 = new State("STOP", 2);
            STOP = r3;
            State r5 = new State("CANCEL", 3);
            CANCEL = r5;
            State r7 = new State("ERROR", 4);
            ERROR = r7;
            State r9 = new State("RELEASED", 5);
            RELEASED = r9;
            State r11 = new State("COMPLETE", 6);
            COMPLETE = r11;
            State r13 = new State("UPLOADING", 7);
            UPLOADING = r13;
            State r15 = new State("UPLOAD_FAILED", 8);
            UPLOAD_FAILED = r15;
            State r14 = new State("UPLOAD_SUCCESS", 9);
            UPLOAD_SUCCESS = r14;
            $VALUES = new State[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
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

    public AudioRecordInfo() {
        this.option = c.i;
        this.state = State.NONE;
    }

    public String getBusiness() {
        return this.business;
    }

    public int getDecibel() {
        return this.decibel;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getLocalId() {
        return this.localId;
    }

    public c getOption() {
        return this.option;
    }

    public String getRecordUrl() {
        return this.recordUrl;
    }

    public State getState() {
        return this.state;
    }

    public String getSubBusiness() {
        return this.subBusiness;
    }

    public long getTime() {
        return this.time;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public void setBusiness(String r2) {
        setValue("business", r2);
    }

    public void setDecibel(int r2) {
        setValue("decibel", Integer.valueOf(r2));
    }

    public void setFilePath(String r2) {
        setValue("filePath", r2);
    }

    public void setLocalId(String r2) {
        setValue("localId", r2);
    }

    public void setOption(c r2) {
        setValue("option", r2);
    }

    public void setRecordUrl(String r2) {
        setValue("recordUrl", r2);
    }

    public void setState(State r2) {
        setValue("state", r2);
    }

    public void setSubBusiness(String r2) {
        setValue("subBusiness", r2);
    }

    public void setTime(long r1) {
        setValue(CrashHianalyticsData.TIME, Long.valueOf(r1));
    }

    public void setTotalTime(long r1) {
        setValue("totalTime", Long.valueOf(r1));
    }

    public void setUploadInfo(AudioUploadInfo r2) {
        setValue("uploadInfo", r2);
    }
}
