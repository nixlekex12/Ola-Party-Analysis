package com.duowan.hiyo.dress.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class DressResourceInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private String fileMd5;

    @NotNull
    private String filePath;
    private boolean isFileValid;

    @NotNull
    private Model model;

    @KvoFieldAnnotation(name = "kvo_state")
    @NotNull
    private State state;

    @KvoFieldAnnotation(name = "kvo_total")
    private long totalBytes;

    @NotNull
    private final String url;

    @NotNull
    private final kotlin.j urlMd5$delegate;

    public static final enum Model extends Enum<Model> {
        private static final /* synthetic */ Model[] $VALUES = null;
        public static final Model AT_ONCE = null;
        public static final Model NONE = null;
        public static final Model PRE = null;
        public static final Model SILENCE = null;
        private final int priority;

        private static final /* synthetic */ Model[] $values() {
            return new Model[]{NONE, AT_ONCE, PRE, SILENCE};
        }

        static {
            NONE = new Model("NONE", 0, Integer.MAX_VALUE);
            AT_ONCE = new Model("AT_ONCE", 1, 1);
            PRE = new Model("PRE", 2, 2);
            SILENCE = new Model("SILENCE", 3, 3);
            $VALUES = $values();
        }

        private Model(String r1, int r2, int r3) {
            super(r1, r2);
            this.priority = r3;
        }

        public static Model valueOf(String r1) {
            return (Model) Enum.valueOf(Model.class, r1);
        }

        public static Model[] values() {
            return (Model[]) $VALUES.clone();
        }

        public final int getPriority() {
            return this.priority;
        }
    }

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

    public DressResourceInfo(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.url = r2;
        this.state = State.NONE;
        this.model = Model.NONE;
        this.fileMd5 = "";
        this.filePath = "";
        this.urlMd5$delegate = k.b(new DressResourceInfo$urlMd5$2(this));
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
    public final Model getModel() {
        return this.model;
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

    public final void setModel(@NotNull Model r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.model = r2;
    }

    public final void setState(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_state", r2);
    }

    public final void setTotalBytes(long r1) {
        this.totalBytes = r1;
    }

    @NotNull
    public String toString() {
        return '(' + hashCode() + ", url='" + this.url + "', isFileValid=" + this.isFileValid + ", state=" + this.state + ", totalBytes=" + this.totalBytes + ", filePath='" + this.filePath + "')";
    }
}
