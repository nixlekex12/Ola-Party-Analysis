package com.yy.hiyo.game.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class GameDownloadInfo extends e {
    public int downloadErrCode;
    public String downloadErrInfo;
    public DownloadType downloadType;
    private Map<String, Object> ext;
    private DownloadFrom from;
    public String gameId;
    public boolean isPreDownload;
    public DownloadType lastFinishType;

    @KvoFieldAnnotation(name = "progress")
    private long progress;
    public final float randomInitProgress;

    @KvoFieldAnnotation(name = "state")
    private DownloadState state;

    @KvoFieldAnnotation(name = "totalBytes")
    private long totalBytes;

    public static final enum DownloadFrom extends Enum<DownloadFrom> {
        private static final /* synthetic */ DownloadFrom[] $VALUES = null;
        public static final DownloadFrom home = null;
        public static final DownloadFrom im = null;
        public static final DownloadFrom not = null;
        public static final DownloadFrom sameScreen = null;
        public static final DownloadFrom single = null;
        public static final DownloadFrom web = null;
        int from;

        static {
            DownloadFrom r0 = new DownloadFrom("not", 0, 0);
            not = r0;
            DownloadFrom r1 = new DownloadFrom("home", 1, 1);
            home = r1;
            DownloadFrom r3 = new DownloadFrom("im", 2, 4);
            im = r3;
            DownloadFrom r5 = new DownloadFrom("single", 3, 8);
            single = r5;
            DownloadFrom r8 = new DownloadFrom("sameScreen", 4, 16);
            sameScreen = r8;
            DownloadFrom r10 = new DownloadFrom("web", 5, 32);
            web = r10;
            $VALUES = new DownloadFrom[]{r0, r1, r3, r5, r8, r10};
        }

        private DownloadFrom(String r1, int r2, int r3) {
            super(r1, r2);
            this.from = r3;
        }

        public static DownloadFrom valueOf(String r1) {
            return (DownloadFrom) Enum.valueOf(DownloadFrom.class, r1);
        }

        public static DownloadFrom[] values() {
            return (DownloadFrom[]) $VALUES.clone();
        }
    }

    public static final enum DownloadState extends Enum<DownloadState> {
        private static final /* synthetic */ DownloadState[] $VALUES = null;
        public static final DownloadState download_complete = null;
        public static final DownloadState download_fail = null;
        public static final DownloadState download_finish = null;
        public static final DownloadState download_not = null;
        public static final DownloadState download_pause = null;
        public static final DownloadState download_start = null;
        public static final DownloadState download_wait = null;
        public static final DownloadState downloading = null;
        public static final DownloadState wait_in_line = null;
        private int value;

        static {
            DownloadState r0 = new DownloadState("download_not", 0, 0);
            download_not = r0;
            DownloadState r1 = new DownloadState("download_start", 1, 1);
            download_start = r1;
            DownloadState r3 = new DownloadState("downloading", 2, 2);
            downloading = r3;
            DownloadState r5 = new DownloadState("download_pause", 3, 3);
            download_pause = r5;
            DownloadState r7 = new DownloadState("download_wait", 4, 4);
            download_wait = r7;
            DownloadState r9 = new DownloadState("download_complete", 5, 5);
            download_complete = r9;
            DownloadState r11 = new DownloadState("download_finish", 6, 6);
            download_finish = r11;
            DownloadState r13 = new DownloadState("download_fail", 7, 7);
            download_fail = r13;
            DownloadState r15 = new DownloadState("wait_in_line", 8, 8);
            wait_in_line = r15;
            $VALUES = new DownloadState[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        }

        private DownloadState(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static DownloadState valueOf(String r1) {
            return (DownloadState) Enum.valueOf(DownloadState.class, r1);
        }

        public static DownloadState[] values() {
            return (DownloadState[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public static final enum DownloadType extends Enum<DownloadType> {
        private static final /* synthetic */ DownloadType[] $VALUES = null;
        public static final DownloadType by_hand = null;
        public static final DownloadType no_pause = null;
        public static final DownloadType none = null;
        public static final DownloadType silent = null;
        private final int value;

        static {
            DownloadType r0 = new DownloadType("none", 0, 0);
            none = r0;
            DownloadType r1 = new DownloadType("silent", 1, 1);
            silent = r1;
            DownloadType r3 = new DownloadType("by_hand", 2, 10);
            by_hand = r3;
            DownloadType r5 = new DownloadType("no_pause", 3, 20);
            no_pause = r5;
            $VALUES = new DownloadType[]{r0, r1, r3, r5};
        }

        private DownloadType(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static DownloadType valueOf(String r1) {
            return (DownloadType) Enum.valueOf(DownloadType.class, r1);
        }

        public static DownloadType[] values() {
            return (DownloadType[]) $VALUES.clone();
        }

        public int getValue() {
            return this.value;
        }
    }

    public interface ExtKey {
    }

    public GameDownloadInfo() {
        this.state = DownloadState.download_not;
        DownloadType r0 = DownloadType.none;
        this.downloadType = r0;
        this.lastFinishType = r0;
        this.from = DownloadFrom.not;
        this.downloadErrInfo = "";
        this.randomInitProgress = randInitProgress();
    }

    public static float downloadInterpolation(float r4) {
        if (r4 <= 0.995f) goto L7;
        return 1.0f;
    L7:
        return (float) Math.tanh(((double) r4) * 2.5d);
    }

    private float randInitProgress() {
        return (float) (((Math.random() * 7.0d) + 5.0d) / 100.0d);
    }

    public void addExt(String r2, Object r3) {
        if (r2 == null) goto L10;
        if (r3 != null) goto L6;
        return;
    L6:
        if (this.ext != null) goto L8;
        this.ext = new HashMap();
    L8:
        this.ext.put(r2, r3);
        return;
    }

    public <T> T getExt(String r2, T r3) {
        if (r3 == null) goto L10;
        if (r2 == null) goto L10;
        Map<String, Object> r0 = this.ext;
        if (r0 == null) goto L10;
        T r4 = (T) r0.get(r2);
        if (r3.getClass().isInstance(r4) == false) goto L10;
        return r4;
    L10:
        return r3;
    }

    public DownloadFrom getFrom() {
        return this.from;
    }

    public long getProgress() {
        return this.progress;
    }

    public DownloadState getState() {
        return this.state;
    }

    public long getTotalBytes() {
        return this.totalBytes;
    }

    public boolean isDownloading() {
        if (this.downloadType != DownloadType.silent) goto L5;
    L11:
        return false;
    L5:
        if (getState() != DownloadState.download_start) goto L7;
    L10:
        return true;
    L7:
        if (getState() == DownloadState.downloading) goto L10;
        if (getState() != DownloadState.download_complete) goto L11;
        goto L10
    }

    public boolean isPause() {
        if (this.downloadType != DownloadType.silent) goto L5;
    L7:
        return false;
    L5:
        if (getState() != DownloadState.download_pause) goto L7;
        return true;
    }

    public void pause() {
        if (this.downloadType != DownloadType.silent) goto L5;
        return;
    L5:
        if (getState() != DownloadState.downloading) goto L7;
    L8:
        setState(DownloadState.download_pause);
        return;
    L7:
        if (getState() == DownloadState.download_start) goto L8;
    }

    public void removeExt(String r2) {
        if (r2 == null) goto L8;
        Map<String, Object> r0 = this.ext;
        if (r0 == null) goto L9;
        r0.remove(r2);
        return;
    L9:
        return;
    }

    public void setFrom(DownloadFrom r3) {
        if (r3 != null) goto L5;
        this.from = DownloadFrom.not;
        return;
    L5:
        DownloadFrom r0 = this.from;
        int r1 = r0.from;
        r0.from = r3.from | r1;
    }

    public void setProgress(long r1) {
        setValue("progress", Long.valueOf(r1));
    }

    public void setState(DownloadState r3) {
        DownloadState r0 = DownloadState.download_finish;
        if (r3 != r0) goto L5;
    L6:
        if (r3 != r0) goto L12;
        DownloadType r1 = this.downloadType;
        this.lastFinishType = r1;
        if (r1 == DownloadType.silent) goto L12;
        if (this.from != DownloadFrom.home) goto L12;
        addExt("needSplashLight", Boolean.TRUE);
    L12:
        this.progress = 0;
        this.totalBytes = 0;
        this.downloadType = DownloadType.none;
        this.from = DownloadFrom.not;
    L13:
        setValue("state", r3);
        return;
    L5:
        if (r3 != DownloadState.download_fail) goto L13;
        goto L6
    }

    public void setTotalBytes(long r1) {
        setValue("totalBytes", Long.valueOf(r1));
    }
}
