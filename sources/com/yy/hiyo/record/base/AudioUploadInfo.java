package com.yy.hiyo.record.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes9.dex */
public class AudioUploadInfo extends e {

    @KvoFieldAnnotation(name = "currentSize")
    private long currentSize;
    public a error;
    private String filePath;
    private String localId;

    @KvoFieldAnnotation(name = "state")
    private State state;
    private long totalSize;
    private String url;
    private String urlPath;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State CANCEL = null;
        public static final State COMPLETE = null;
        public static final State FAILED = null;
        public static final State NONE = null;
        public static final State START = null;
        public static final State UPLOADING = null;

        static {
            State r0 = new State("NONE", 0);
            NONE = r0;
            State r1 = new State("START", 1);
            START = r1;
            State r3 = new State("UPLOADING", 2);
            UPLOADING = r3;
            State r5 = new State("COMPLETE", 3);
            COMPLETE = r5;
            State r7 = new State("CANCEL", 4);
            CANCEL = r7;
            State r9 = new State("FAILED", 5);
            FAILED = r9;
            $VALUES = new State[]{r0, r1, r3, r5, r7, r9};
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

    public AudioUploadInfo() {
        this.state = State.NONE;
    }

    public long getCurrentSize() {
        return this.currentSize;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public String getLocalId() {
        return this.localId;
    }

    public State getState() {
        return this.state;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlPath() {
        return this.urlPath;
    }

    public void setCurrentSize(long r1) {
        setValue("currentSize", Long.valueOf(r1));
    }

    public void setFilePath(String r1) {
        this.filePath = r1;
    }

    public void setLocalId(String r1) {
        this.localId = r1;
    }

    public void setState(State r2) {
        setValue("state", r2);
    }

    public void setTotalSize(long r1) {
        this.totalSize = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }

    public void setUrlPath(String r1) {
        this.urlPath = r1;
    }
}
