package kshark;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class Leak implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -2287572510360910916L;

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

    private Leak() {
    }

    public /* synthetic */ Leak(DefaultConstructorMarker r1) {
        this();
    }

    @NotNull
    public abstract List<LeakTrace> getLeakTraces();

    @NotNull
    public abstract String getShortDescription();

    @NotNull
    public abstract String getSignature();

    @Nullable
    public final Integer getTotalRetainedHeapByteSize() {
        if (((LeakTrace) kotlin.collections.r.h0(getLeakTraces())).getRetainedHeapByteSize() != null) goto L5;
        return null;
    L5:
        int r1 = 0;
        Iterator<T> r0 = getLeakTraces().iterator();
    L7:
        if (r0.hasNext() == false) goto L10;
        Integer r2 = ((LeakTrace) r0.next()).getRetainedHeapByteSize();
        Intrinsics.e(r2);
        r1 = r1 + r2.intValue();
        goto L7
    L10:
        return Integer.valueOf(r1);
    }

    @Nullable
    public final Integer getTotalRetainedObjectCount() {
        if (((LeakTrace) kotlin.collections.r.h0(getLeakTraces())).getRetainedObjectCount() != null) goto L5;
        return null;
    L5:
        int r1 = 0;
        Iterator<T> r0 = getLeakTraces().iterator();
    L7:
        if (r0.hasNext() == false) goto L10;
        Integer r2 = ((LeakTrace) r0.next()).getRetainedObjectCount();
        Intrinsics.e(r2);
        r1 = r1 + r2.intValue();
        goto L7
    L10:
        return Integer.valueOf(r1);
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        String r2 = "";
        if (getTotalRetainedHeapByteSize() == null) goto L5;
        String r1 = getTotalRetainedHeapByteSize() + " bytes retained by leaking objects\n";
    L6:
        r0.append(r1);
        if (getLeakTraces().size() <= 1) goto L9;
        r2 = "Displaying only 1 leak trace out of " + getLeakTraces().size() + " with the same signature\n";
    L9:
        r0.append(r2);
        r0.append("Signature: ");
        r0.append(getSignature());
        r0.append('\n');
        r0.append(kotlin.collections.r.h0(getLeakTraces()));
        return r0.toString();
    L5:
        r1 = "";
        goto L6
    }
}
