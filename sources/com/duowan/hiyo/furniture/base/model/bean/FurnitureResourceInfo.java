package com.duowan.hiyo.furniture.base.model.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class FurnitureResourceInfo extends e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String fileMd5;

    @NotNull
    private String filePath;
    private boolean isFileValid;

    @KvoFieldAnnotation(name = "kvo_state")
    @NotNull
    private State state;

    @KvoFieldAnnotation(name = "kvo_total")
    private long totalBytes;

    @NotNull
    private final String url;

    @NotNull
    private final j urlMd5$delegate;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State DOWNLOADING = null;
        public static final State FAIL = null;
        public static final State NONE = null;
        public static final State PENDING = null;
        public static final State SUCCESS = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{NONE, PENDING, DOWNLOADING, FAIL, SUCCESS};
        }

        static {
            NONE = new State("NONE", 0);
            PENDING = new State("PENDING", 1);
            DOWNLOADING = new State("DOWNLOADING", 2);
            FAIL = new State("FAIL", 3);
            SUCCESS = new State("SUCCESS", 4);
            $VALUES = $values();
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

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public FurnitureResourceInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.url = r2;
        this.state = State.NONE;
        this.fileMd5 = "";
        this.filePath = "";
        this.urlMd5$delegate = k.b(new FurnitureResourceInfo$urlMd5$2(this));
    }

    @NotNull
    public final String getFileMd5() {
        return this.fileMd5;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final String getUrlMd5() {
        return (String) this.urlMd5$delegate.getValue();
    }

    public final boolean isFileValid() {
        return this.isFileValid;
    }

    public final void setFileMd5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.fileMd5 = r2;
    }

    public final void setFilePath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.filePath = r2;
    }

    public final void setFileValid(boolean r1) {
        this.isFileValid = r1;
    }

    public final void setState(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.state = r2;
    }

    public final void setTotalBytes(long r1) {
        this.totalBytes = r1;
    }

    @NotNull
    public String toString() {
        return "(url='" + this.url + "', isFileValid=" + this.isFileValid + ", state=" + this.state + ", totalBytes=" + this.totalBytes + ", filePath='" + this.filePath + "')";
    }
}
