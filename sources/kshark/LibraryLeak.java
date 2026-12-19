package kshark;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LibraryLeak extends Leak {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 3943636164568681903L;

    @NotNull
    private final String description;

    @Nullable
    private final LeakTrace leakTrace;

    @NotNull
    private final List<LeakTrace> leakTraces;

    @NotNull
    private final ReferencePattern pattern;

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

    public LibraryLeak(@NotNull List<LeakTrace> r2, @NotNull ReferencePattern r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "leakTraces");
        Intrinsics.checkNotNullParameter(r3, "pattern");
        Intrinsics.checkNotNullParameter(r4, "description");
        super(null);
        this.leakTraces = r2;
        this.pattern = r3;
        this.description = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LibraryLeak copy$default(LibraryLeak r0, List r1, ReferencePattern r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.getLeakTraces();
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.pattern;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.description;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @NotNull
    public final List<LeakTrace> component1() {
        return getLeakTraces();
    }

    @NotNull
    public final ReferencePattern component2() {
        return this.pattern;
    }

    @NotNull
    public final String component3() {
        return this.description;
    }

    @NotNull
    public final LibraryLeak copy(@NotNull List<LeakTrace> r2, @NotNull ReferencePattern r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "leakTraces");
        Intrinsics.checkNotNullParameter(r3, "pattern");
        Intrinsics.checkNotNullParameter(r4, "description");
        return new LibraryLeak(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LibraryLeak) == true) goto L8;
        return false;
    L8:
        LibraryLeak r6 = (LibraryLeak) r5;
        if (Intrinsics.c(getLeakTraces(), r6.getLeakTraces()) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.pattern, r6.pattern) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.description, r6.description) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @Override // kshark.Leak
    @NotNull
    public List<LeakTrace> getLeakTraces() {
        return this.leakTraces;
    }

    @NotNull
    public final ReferencePattern getPattern() {
        return this.pattern;
    }

    @Override // kshark.Leak
    @NotNull
    public String getShortDescription() {
        return this.pattern.toString();
    }

    @Override // kshark.Leak
    @NotNull
    public String getSignature() {
        return kshark.internal.n.b(this.pattern.toString());
    }

    public int hashCode() {
        return (((getLeakTraces().hashCode() * 31) + this.pattern.hashCode()) * 31) + this.description.hashCode();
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
        return "Leak pattern: " + this.pattern + "\nDescription: " + this.description + '\n' + super.toString() + '\n';
    }
}
