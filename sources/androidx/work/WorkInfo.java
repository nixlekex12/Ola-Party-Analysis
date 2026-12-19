package androidx.work;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class WorkInfo {

    @NonNull
    private UUID a;

    @NonNull
    private State b;

    @NonNull
    private d c;

    @NonNull
    private Set<String> d;

    @NonNull
    private d e;
    private int f;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State BLOCKED = null;
        public static final State CANCELLED = null;
        public static final State ENQUEUED = null;
        public static final State FAILED = null;
        public static final State RUNNING = null;
        public static final State SUCCEEDED = null;

        static {
            State r0 = new State("ENQUEUED", 0);
            ENQUEUED = r0;
            State r1 = new State("RUNNING", 1);
            RUNNING = r1;
            State r3 = new State("SUCCEEDED", 2);
            SUCCEEDED = r3;
            State r5 = new State("FAILED", 3);
            FAILED = r5;
            State r7 = new State("BLOCKED", 4);
            BLOCKED = r7;
            State r9 = new State("CANCELLED", 5);
            CANCELLED = r9;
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

        public boolean isFinished() {
            if (this != SUCCEEDED) goto L5;
        L10:
            return true;
        L5:
            if (this == FAILED) goto L10;
            if (this == CANCELLED) goto L10;
            return false;
        }
    }

    @RestrictTo
    public WorkInfo(@NonNull UUID r1, @NonNull State r2, @NonNull d r3, @NonNull List<String> r4, @NonNull d r5, int r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = new HashSet(r4);
        this.e = r5;
        this.f = r6;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L27:
        return false;
    L8:
        if (WorkInfo.class != r4.getClass()) goto L27;
        WorkInfo r5 = (WorkInfo) r4;
        if (this.f == r5.f) goto L14;
        return false;
    L14:
        if (this.a.equals(r5.a) == true) goto L17;
        return false;
    L17:
        if (this.b == r5.b) goto L20;
        return false;
    L20:
        if (this.c.equals(r5.c) == true) goto L23;
        return false;
    L23:
        if (this.d.equals(r5.d) == true) goto L26;
        return false;
    L26:
        return this.e.equals(r5.e);
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.a + "', mState=" + this.b + ", mOutputData=" + this.c + ", mTags=" + this.d + ", mProgress=" + this.e + '}';
    }
}
