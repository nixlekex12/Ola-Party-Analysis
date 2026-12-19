package kshark;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ApplicationLeak extends Leak {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 524928276700576863L;

    @Nullable
    private final LeakTrace leakTrace;

    @NotNull
    private final List<LeakTrace> leakTraces;

    @Nullable
    private final Integer retainedHeapByteSize;

    @Metadata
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

    public ApplicationLeak(@NotNull List<LeakTrace> r2) {
        Intrinsics.checkNotNullParameter(r2, "leakTraces");
        super(null);
        this.leakTraces = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApplicationLeak copy$default(ApplicationLeak r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.getLeakTraces();
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final List<LeakTrace> component1() {
        return getLeakTraces();
    }

    @NotNull
    public final ApplicationLeak copy(@NotNull List<LeakTrace> r2) {
        Intrinsics.checkNotNullParameter(r2, "leakTraces");
        return new ApplicationLeak(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ApplicationLeak) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(getLeakTraces(), ((ApplicationLeak) r4).getLeakTraces()) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // kshark.Leak
    @NotNull
    public List<LeakTrace> getLeakTraces() {
        return this.leakTraces;
    }

    @Override // kshark.Leak
    @NotNull
    public String getShortDescription() {
        LeakTrace r0 = (LeakTrace) kotlin.collections.r.h0(getLeakTraces());
        LeakTraceReference r1 = (LeakTraceReference) kotlin.sequences.k.s(r0.getSuspectReferenceSubpath());
        if (r1 == null) goto L7;
        String r2 = r1.getOriginObject().getClassSimpleName() + '.' + r1.getReferenceGenericName();
        if (r2 == null) goto L7;
        return r2;
    L7:
        return r0.getLeakingObject().getClassName();
    }

    @Override // kshark.Leak
    @NotNull
    public String getSignature() {
        return ((LeakTrace) kotlin.collections.r.h0(getLeakTraces())).getSignature();
    }

    public int hashCode() {
        return getLeakTraces().hashCode();
    }

    @NotNull
    public final LeakTrace leakTraceFromV20$shark() {
        LeakTrace r0 = this.leakTrace;
        Intrinsics.e(r0);
        return r0.fromV20$shark(this.retainedHeapByteSize);
    }

    @Override // kshark.Leak
    @NotNull
    public String toString() {
        return super.toString();
    }
}
