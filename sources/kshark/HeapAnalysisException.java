package kshark;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HeapAnalysisException extends RuntimeException {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -2522323377375290608L;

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

    public HeapAnalysisException(@NotNull Throwable r2) {
        Intrinsics.checkNotNullParameter(r2, "cause");
        super(r2);
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        StringWriter r0 = new StringWriter();
        Throwable r1 = getCause();
        Intrinsics.e(r1);
        r1.printStackTrace(new PrintWriter(r0));
        String r2 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "stringWriter.toString()");
        return r2;
    }
}
