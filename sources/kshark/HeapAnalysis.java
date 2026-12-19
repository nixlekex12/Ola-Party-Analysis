package kshark;

import java.io.File;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class HeapAnalysis implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -8657286725869987172L;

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

    private HeapAnalysis() {
    }

    public /* synthetic */ HeapAnalysis(DefaultConstructorMarker r1) {
        this();
    }

    public abstract long getAnalysisDurationMillis();

    public abstract long getCreatedAtTimeMillis();

    public abstract long getDumpDurationMillis();

    @NotNull
    public abstract File getHeapDumpFile();
}
