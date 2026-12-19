package kshark;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HeapAnalysisFailure extends HeapAnalysis {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 8483254400637792414L;
    private final long analysisDurationMillis;
    private final long createdAtTimeMillis;
    private final long dumpDurationMillis;

    @NotNull
    private final HeapAnalysisException exception;

    @NotNull
    private final File heapDumpFile;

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

    public HeapAnalysisFailure(@NotNull File r2, long r3, long r5, long r7, @NotNull HeapAnalysisException r9) {
        Intrinsics.checkNotNullParameter(r2, "heapDumpFile");
        Intrinsics.checkNotNullParameter(r9, "exception");
        super(null);
        this.heapDumpFile = r2;
        this.createdAtTimeMillis = r3;
        this.dumpDurationMillis = r5;
        this.analysisDurationMillis = r7;
        this.exception = r9;
    }

    public /* synthetic */ HeapAnalysisFailure(File r12, long r13, long r15, long r17, HeapAnalysisException r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 4) == 0) goto L5;
        long r6 = -1;
    L6:
        this(r12, r13, r6, r17, r19);
        return;
    L5:
        r6 = r15;
        goto L6
    }

    public static /* synthetic */ HeapAnalysisFailure copy$default(HeapAnalysisFailure r9, File r10, long r11, long r13, long r15, HeapAnalysisException r17, int r18, Object r19) {
        if ((r18 & 1) == 0) goto L5;
        File r0 = r9.getHeapDumpFile();
    L7:
        if ((r18 & 2) == 0) goto L9;
        long r1 = r9.getCreatedAtTimeMillis();
    L11:
        if ((r18 & 4) == 0) goto L13;
        long r3 = r9.getDumpDurationMillis();
    L15:
        if ((r18 & 8) == 0) goto L17;
        long r5 = r9.getAnalysisDurationMillis();
    L19:
        if ((r18 & 16) == 0) goto L21;
        HeapAnalysisException r8 = r9.exception;
    L23:
        return r9.copy(r0, r1, r3, r5, r8);
    L21:
        r8 = r17;
        goto L23
    L17:
        r5 = r15;
        goto L19
    L13:
        r3 = r13;
        goto L15
    L9:
        r1 = r11;
        goto L11
    L5:
        r0 = r10;
        goto L7
    }

    @NotNull
    public final File component1() {
        return getHeapDumpFile();
    }

    public final long component2() {
        return getCreatedAtTimeMillis();
    }

    public final long component3() {
        return getDumpDurationMillis();
    }

    public final long component4() {
        return getAnalysisDurationMillis();
    }

    @NotNull
    public final HeapAnalysisException component5() {
        return this.exception;
    }

    @NotNull
    public final HeapAnalysisFailure copy(@NotNull File r11, long r12, long r14, long r16, @NotNull HeapAnalysisException r18) {
        Intrinsics.checkNotNullParameter(r11, "heapDumpFile");
        Intrinsics.checkNotNullParameter(r18, "exception");
        return new HeapAnalysisFailure(r11, r12, r14, r16, r18);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HeapAnalysisFailure) == true) goto L8;
        return false;
    L8:
        HeapAnalysisFailure r9 = (HeapAnalysisFailure) r8;
        if (Intrinsics.c(getHeapDumpFile(), r9.getHeapDumpFile()) == true) goto L12;
        return false;
    L12:
        if (getCreatedAtTimeMillis() == r9.getCreatedAtTimeMillis()) goto L15;
        return false;
    L15:
        if (getDumpDurationMillis() == r9.getDumpDurationMillis()) goto L18;
        return false;
    L18:
        if (getAnalysisDurationMillis() == r9.getAnalysisDurationMillis()) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.exception, r9.exception) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @Override // kshark.HeapAnalysis
    public long getAnalysisDurationMillis() {
        return this.analysisDurationMillis;
    }

    @Override // kshark.HeapAnalysis
    public long getCreatedAtTimeMillis() {
        return this.createdAtTimeMillis;
    }

    @Override // kshark.HeapAnalysis
    public long getDumpDurationMillis() {
        return this.dumpDurationMillis;
    }

    @NotNull
    public final HeapAnalysisException getException() {
        return this.exception;
    }

    @Override // kshark.HeapAnalysis
    @NotNull
    public File getHeapDumpFile() {
        return this.heapDumpFile;
    }

    public int hashCode() {
        return (((((((getHeapDumpFile().hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(getCreatedAtTimeMillis())) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(getDumpDurationMillis())) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(getAnalysisDurationMillis())) * 31) + this.exception.hashCode();
    }

    @NotNull
    public String toString() {
        return "====================================\nHEAP ANALYSIS FAILED\n\nYou can report this failure at https://github.com/square/leakcanary/issues\nPlease provide the stacktrace, metadata and the heap dump file.\n====================================\nSTACKTRACE\n\n" + this.exception + "====================================\nMETADATA\n\nBuild.VERSION.SDK_INT: " + g.b() + "\nBuild.MANUFACTURER: " + g.a() + "\nLeakCanary version: " + g.c() + "\nAnalysis duration: " + getAnalysisDurationMillis() + " ms\nHeap dump file path: " + getHeapDumpFile().getAbsolutePath() + "\nHeap dump timestamp: " + getCreatedAtTimeMillis() + "\n====================================";
    }
}
