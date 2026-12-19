package kshark;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LeakReference implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 2028550902155599651L;

    @Nullable
    private final String name;

    @Nullable
    private final LeakTraceElement.Type type;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LeakTraceElement.Type.values().length];
            r0[LeakTraceElement.Type.INSTANCE_FIELD.ordinal()] = 1;
            r0[LeakTraceElement.Type.STATIC_FIELD.ordinal()] = 2;
            r0[LeakTraceElement.Type.LOCAL.ordinal()] = 3;
            r0[LeakTraceElement.Type.ARRAY_ENTRY.ordinal()] = 4;
            a = r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public LeakReference() {
    }

    @NotNull
    public final LeakTraceReference fromV20(@NotNull LeakTraceObject r5) {
        Intrinsics.checkNotNullParameter(r5, "originObject");
        LeakTraceElement.Type r1 = this.type;
        Intrinsics.e(r1);
        int r2 = b.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        LeakTraceReference.ReferenceType r3 = LeakTraceReference.ReferenceType.INSTANCE_FIELD;
    L16:
        String r4 = r5.getClassName();
        String r6 = this.name;
        Intrinsics.e(r6);
        return new LeakTraceReference(r5, r3, r4, r6);
    L5:
        if (r2 != 2) goto L7;
        r3 = LeakTraceReference.ReferenceType.STATIC_FIELD;
        goto L16
    L7:
        if (r2 != 3) goto L9;
        r3 = LeakTraceReference.ReferenceType.LOCAL;
        goto L16
    L9:
        if (r2 != 4) goto L12;
        r3 = LeakTraceReference.ReferenceType.ARRAY_ENTRY;
        goto L16
    L12:
        throw new NoWhenBranchMatchedException();
    }
}
