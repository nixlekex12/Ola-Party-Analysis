package com.yy.hiyo.aab;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class DFMInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_dfm_curSize")
    private long curSize;

    @NotNull
    private final DFM dfm;
    private int sessionId;

    @KvoFieldAnnotation(name = "kvo_dfm_state")
    @NotNull
    private State state;
    private long totalSize;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State Cancel = null;
        public static final State Complete = null;
        public static final State Fail = null;
        public static final State LOAD_MODULE_FAIL = null;
        public static final State None = null;
        public static final State Pending = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{None, Pending, Cancel, Complete, Fail, LOAD_MODULE_FAIL};
        }

        static {
            None = new State("None", 0);
            Pending = new State("Pending", 1);
            Cancel = new State("Cancel", 2);
            Complete = new State("Complete", 3);
            Fail = new State("Fail", 4);
            LOAD_MODULE_FAIL = new State("LOAD_MODULE_FAIL", 5);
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

    public DFMInfo(@NotNull DFM r2, @NotNull State r3) {
        Intrinsics.checkNotNullParameter(r2, "dfm");
        Intrinsics.checkNotNullParameter(r3, "initState");
        this.dfm = r2;
        this.sessionId = -1;
        this.state = r3;
    }

    public /* synthetic */ DFMInfo(DFM r1, State r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = State.None;
    L5:
        this(r1, r2);
    }

    public final long getCurSize() {
        return this.curSize;
    }

    @NotNull
    public final DFM getDfm() {
        return this.dfm;
    }

    public final int getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    public final long getTotalSize() {
        return this.totalSize;
    }

    public final boolean isComplete() {
        if (this.state != State.Complete) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isInstallRequired() {
        if (this.sessionId == (-1)) goto L12;
        State r0 = this.state;
        if (r0 == State.None) goto L12;
        if (r0 == State.Fail) goto L12;
        if (r0 == State.Cancel) goto L12;
        return false;
    L12:
        return true;
    }

    public void reset() {
        this.sessionId = -1;
        setState(State.None);
        this.totalSize = 0;
        setCurSize(0);
    }

    public final void setCurSize(long r1) {
        setValue("kvo_dfm_curSize", Long.valueOf(r1));
    }

    public final void setSessionId(int r1) {
        this.sessionId = r1;
    }

    public final void setState(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_dfm_state", r2);
    }

    public final void setTotalSize(long r1) {
        this.totalSize = r1;
    }

    @NotNull
    public String toString() {
        return "(dfm=" + this.dfm + ", state=" + this.state + ')';
    }
}
