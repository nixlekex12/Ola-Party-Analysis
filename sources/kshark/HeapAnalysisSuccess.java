package kshark;

import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HeapAnalysisSuccess extends HeapAnalysis {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 130453013437459642L;
    private final long analysisDurationMillis;

    @NotNull
    private final List<ApplicationLeak> applicationLeaks;
    private final long createdAtTimeMillis;
    private final long dumpDurationMillis;

    @NotNull
    private final File heapDumpFile;

    @NotNull
    private final List<LibraryLeak> libraryLeaks;

    @NotNull
    private final Map<String, String> metadata;

    @NotNull
    private final List<LeakTraceObject> unreachableObjects;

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

    public HeapAnalysisSuccess(@NotNull File r2, long r3, long r5, long r7, @NotNull Map<String, String> r9, @NotNull List<ApplicationLeak> r10, @NotNull List<LibraryLeak> r11, @NotNull List<LeakTraceObject> r12) {
        Intrinsics.checkNotNullParameter(r2, "heapDumpFile");
        Intrinsics.checkNotNullParameter(r9, "metadata");
        Intrinsics.checkNotNullParameter(r10, "applicationLeaks");
        Intrinsics.checkNotNullParameter(r11, "libraryLeaks");
        Intrinsics.checkNotNullParameter(r12, "unreachableObjects");
        super(null);
        this.heapDumpFile = r2;
        this.createdAtTimeMillis = r3;
        this.dumpDurationMillis = r5;
        this.analysisDurationMillis = r7;
        this.metadata = r9;
        this.applicationLeaks = r10;
        this.libraryLeaks = r11;
        this.unreachableObjects = r12;
    }

    public /* synthetic */ HeapAnalysisSuccess(File r15, long r16, long r18, long r20, Map r22, List r23, List r24, List r25, int r26, DefaultConstructorMarker r27) {
        if ((r26 & 4) == 0) goto L5;
        long r6 = -1;
    L6:
        this(r15, r16, r6, r20, r22, r23, r24, r25);
        return;
    L5:
        r6 = r18;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HeapAnalysisSuccess copy$default(HeapAnalysisSuccess r12, File r13, long r14, long r16, long r18, Map r20, List r21, List r22, List r23, int r24, Object r25) {
        if ((r24 & 1) == 0) goto L5;
        File r2 = r12.getHeapDumpFile();
    L7:
        if ((r24 & 2) == 0) goto L9;
        long r3 = r12.getCreatedAtTimeMillis();
    L11:
        if ((r24 & 4) == 0) goto L13;
        long r5 = r12.getDumpDurationMillis();
    L15:
        if ((r24 & 8) == 0) goto L17;
        long r7 = r12.getAnalysisDurationMillis();
    L19:
        if ((r24 & 16) == 0) goto L21;
        Map r9 = r12.metadata;
    L23:
        if ((r24 & 32) == 0) goto L25;
        List r10 = r12.applicationLeaks;
    L27:
        if ((r24 & 64) == 0) goto L29;
        List r11 = r12.libraryLeaks;
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        List r1 = r12.unreachableObjects;
    L35:
        return r12.copy(r2, r3, r5, r7, r9, r10, r11, r1);
    L33:
        r1 = r23;
        goto L35
    L29:
        r11 = r22;
        goto L31
    L25:
        r10 = r21;
        goto L27
    L21:
        r9 = r20;
        goto L23
    L17:
        r7 = r18;
        goto L19
    L13:
        r5 = r16;
        goto L15
    L9:
        r3 = r14;
        goto L11
    L5:
        r2 = r13;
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
    public final Map<String, String> component5() {
        return this.metadata;
    }

    @NotNull
    public final List<ApplicationLeak> component6() {
        return this.applicationLeaks;
    }

    @NotNull
    public final List<LibraryLeak> component7() {
        return this.libraryLeaks;
    }

    @NotNull
    public final List<LeakTraceObject> component8() {
        return this.unreachableObjects;
    }

    @NotNull
    public final HeapAnalysisSuccess copy(@NotNull File r14, long r15, long r17, long r19, @NotNull Map<String, String> r21, @NotNull List<ApplicationLeak> r22, @NotNull List<LibraryLeak> r23, @NotNull List<LeakTraceObject> r24) {
        Intrinsics.checkNotNullParameter(r14, "heapDumpFile");
        Intrinsics.checkNotNullParameter(r21, "metadata");
        Intrinsics.checkNotNullParameter(r22, "applicationLeaks");
        Intrinsics.checkNotNullParameter(r23, "libraryLeaks");
        Intrinsics.checkNotNullParameter(r24, "unreachableObjects");
        return new HeapAnalysisSuccess(r14, r15, r17, r19, r21, r22, r23, r24);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HeapAnalysisSuccess) == true) goto L8;
        return false;
    L8:
        HeapAnalysisSuccess r9 = (HeapAnalysisSuccess) r8;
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
        if (Intrinsics.c(this.metadata, r9.metadata) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.applicationLeaks, r9.applicationLeaks) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.libraryLeaks, r9.libraryLeaks) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.unreachableObjects, r9.unreachableObjects) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final Sequence<Leak> getAllLeaks() {
        return kotlin.sequences.k.z(kotlin.collections.r.W(this.applicationLeaks), kotlin.collections.r.W(this.libraryLeaks));
    }

    @Override // kshark.HeapAnalysis
    public long getAnalysisDurationMillis() {
        return this.analysisDurationMillis;
    }

    @NotNull
    public final List<ApplicationLeak> getApplicationLeaks() {
        return this.applicationLeaks;
    }

    @Override // kshark.HeapAnalysis
    public long getCreatedAtTimeMillis() {
        return this.createdAtTimeMillis;
    }

    @Override // kshark.HeapAnalysis
    public long getDumpDurationMillis() {
        return this.dumpDurationMillis;
    }

    @Override // kshark.HeapAnalysis
    @NotNull
    public File getHeapDumpFile() {
        return this.heapDumpFile;
    }

    @NotNull
    public final List<LibraryLeak> getLibraryLeaks() {
        return this.libraryLeaks;
    }

    @NotNull
    public final Map<String, String> getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final List<LeakTraceObject> getUnreachableObjects() {
        return this.unreachableObjects;
    }

    public int hashCode() {
        return (((((((((((((getHeapDumpFile().hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(getCreatedAtTimeMillis())) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(getDumpDurationMillis())) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(getAnalysisDurationMillis())) * 31) + this.metadata.hashCode()) * 31) + this.applicationLeaks.hashCode()) * 31) + this.libraryLeaks.hashCode()) * 31) + this.unreachableObjects.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("====================================\nHEAP ANALYSIS RESULT\n====================================\n");
        r0.append(this.applicationLeaks.size());
        r0.append(" APPLICATION LEAKS\n\nReferences underlined with \"~~~\" are likely causes.\nLearn more at https://squ.re/leaks.\n");
        String r2 = "";
        if ((!this.applicationLeaks.isEmpty()) == false) goto L5;
        String r1 = '\n' + kotlin.collections.r.r0(this.applicationLeaks, "\n\n", null, null, 0, null, null, 62, null) + '\n';
    L6:
        r0.append(r1);
        r0.append("====================================\n");
        r0.append(this.libraryLeaks.size());
        r0.append(" LIBRARY LEAKS\n\nA Library Leak is a leak caused by a known bug in 3rd party code that you do not have control over.\nSee https://square.github.io/leakcanary/fundamentals-how-leakcanary-works/#4-categorizing-leaks\n");
        if ((!this.libraryLeaks.isEmpty()) == false) goto L9;
        String r4 = '\n' + kotlin.collections.r.r0(this.libraryLeaks, "\n\n", null, null, 0, null, null, 62, null) + '\n';
    L10:
        r0.append(r4);
        r0.append("====================================\n");
        r0.append(this.unreachableObjects.size());
        r0.append(" UNREACHABLE OBJECTS\n\nAn unreachable object is still in memory but LeakCanary could not find a strong reference path\nfrom GC roots.\n");
        if ((!this.unreachableObjects.isEmpty()) == false) goto L13;
        String r3 = '\n' + kotlin.collections.r.r0(this.unreachableObjects, "\n\n", null, null, 0, null, null, 62, null) + '\n';
    L14:
        r0.append(r3);
        r0.append("====================================\nMETADATA\n\nPlease include this in bug reports and Stack Overflow questions.\n");
        if ((!this.metadata.isEmpty()) == false) goto L21;
        StringBuilder r5 = new StringBuilder();
        r5.append('\n');
        Map<String, String> r6 = this.metadata;
        ArrayList r7 = new ArrayList(r6.size());
        Iterator<Map.Entry<String, String>> r8 = r6.entrySet().iterator();
    L18:
        if (r8.hasNext() == false) goto L20;
        Map.Entry<String, String> r9 = r8.next();
        r7.add(r9.getKey() + ": " + r9.getValue());
        goto L18
    L20:
        r5.append(kotlin.collections.r.r0(r7, "\n", null, null, 0, null, null, 62, null));
        r2 = r5.toString();
    L21:
        r0.append(r2);
        r0.append("\nAnalysis duration: ");
        r0.append(getAnalysisDurationMillis());
        r0.append(" ms\nHeap dump file path: ");
        r0.append(getHeapDumpFile().getAbsolutePath());
        r0.append("\nHeap dump timestamp: ");
        r0.append(getCreatedAtTimeMillis());
        r0.append("\nHeap dump duration: ");
        if (getDumpDurationMillis() == (-1)) goto L24;
        String r10 = getDumpDurationMillis() + " ms";
    L25:
        r0.append(r10);
        r0.append("\n====================================");
        return r0.toString();
    L24:
        r10 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L25
    L13:
        r3 = "";
        goto L14
    L9:
        r4 = "";
        goto L10
    L5:
        r1 = "";
        goto L6
    }
}
