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
public final class LeakTraceReference implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = 1;

    @NotNull
    private final LeakTraceObject originObject;

    @NotNull
    private final String owningClassName;

    @NotNull
    private final String referenceName;

    @NotNull
    private final ReferenceType referenceType;

    @Metadata
    public static final enum ReferenceType extends Enum<ReferenceType> {
        private static final /* synthetic */ ReferenceType[] $VALUES = null;
        public static final ReferenceType ARRAY_ENTRY = null;
        public static final ReferenceType INSTANCE_FIELD = null;
        public static final ReferenceType LOCAL = null;
        public static final ReferenceType STATIC_FIELD = null;

        private static final /* synthetic */ ReferenceType[] $values() {
            return new ReferenceType[]{INSTANCE_FIELD, STATIC_FIELD, LOCAL, ARRAY_ENTRY};
        }

        static {
            INSTANCE_FIELD = new ReferenceType("INSTANCE_FIELD", 0);
            STATIC_FIELD = new ReferenceType("STATIC_FIELD", 1);
            LOCAL = new ReferenceType("LOCAL", 2);
            ARRAY_ENTRY = new ReferenceType("ARRAY_ENTRY", 3);
            $VALUES = $values();
        }

        private ReferenceType(String r1, int r2) {
            super(r1, r2);
        }

        public static ReferenceType valueOf(String r1) {
            return (ReferenceType) Enum.valueOf(ReferenceType.class, r1);
        }

        public static ReferenceType[] values() {
            return (ReferenceType[]) $VALUES.clone();
        }
    }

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
            int[] r0 = new int[ReferenceType.values().length];
            r0[ReferenceType.ARRAY_ENTRY.ordinal()] = 1;
            r0[ReferenceType.STATIC_FIELD.ordinal()] = 2;
            r0[ReferenceType.INSTANCE_FIELD.ordinal()] = 3;
            r0[ReferenceType.LOCAL.ordinal()] = 4;
            a = r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public LeakTraceReference(@NotNull LeakTraceObject r2, @NotNull ReferenceType r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "originObject");
        Intrinsics.checkNotNullParameter(r3, "referenceType");
        Intrinsics.checkNotNullParameter(r4, "owningClassName");
        Intrinsics.checkNotNullParameter(r5, "referenceName");
        this.originObject = r2;
        this.referenceType = r3;
        this.owningClassName = r4;
        this.referenceName = r5;
    }

    public static /* synthetic */ LeakTraceReference copy$default(LeakTraceReference r0, LeakTraceObject r1, ReferenceType r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.originObject;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.referenceType;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.owningClassName;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.referenceName;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    @NotNull
    public final LeakTraceObject component1() {
        return this.originObject;
    }

    @NotNull
    public final ReferenceType component2() {
        return this.referenceType;
    }

    @NotNull
    public final String component3() {
        return this.owningClassName;
    }

    @NotNull
    public final String component4() {
        return this.referenceName;
    }

    @NotNull
    public final LeakTraceReference copy(@NotNull LeakTraceObject r2, @NotNull ReferenceType r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "originObject");
        Intrinsics.checkNotNullParameter(r3, "referenceType");
        Intrinsics.checkNotNullParameter(r4, "owningClassName");
        Intrinsics.checkNotNullParameter(r5, "referenceName");
        return new LeakTraceReference(r2, r3, r4, r5);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LeakTraceReference) == true) goto L8;
        return false;
    L8:
        LeakTraceReference r6 = (LeakTraceReference) r5;
        if (Intrinsics.c(this.originObject, r6.originObject) == true) goto L12;
        return false;
    L12:
        if (this.referenceType == r6.referenceType) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.owningClassName, r6.owningClassName) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.referenceName, r6.referenceName) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final LeakTraceObject getOriginObject() {
        return this.originObject;
    }

    @NotNull
    public final String getOwningClassName() {
        return this.owningClassName;
    }

    @NotNull
    public final String getOwningClassSimpleName() {
        return kshark.internal.n.d(this.owningClassName, '.');
    }

    @NotNull
    public final String getReferenceDisplayName() {
        int r0 = b.a[this.referenceType.ordinal()];
        if (r0 == 1) goto L15;
        if (r0 == 2) goto L17;
        if (r0 == 3) goto L17;
        if (r0 != 4) goto L12;
        return "<Java Local>";
    L12:
        throw new NoWhenBranchMatchedException();
    L17:
        return this.referenceName;
    L15:
        return '[' + this.referenceName + ']';
    }

    @NotNull
    public final String getReferenceGenericName() {
        ReferenceType r0 = this.referenceType;
        int r1 = b.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        return "[x]";
    L5:
        if (r1 == 2) goto L17;
        if (r1 == 3) goto L17;
        if (r1 != 4) goto L12;
        return "<Java Local>";
    L12:
        throw new NoWhenBranchMatchedException();
    L17:
        return this.referenceName;
    }

    @NotNull
    public final String getReferenceName() {
        return this.referenceName;
    }

    @NotNull
    public final ReferenceType getReferenceType() {
        return this.referenceType;
    }

    public int hashCode() {
        return (((((this.originObject.hashCode() * 31) + this.referenceType.hashCode()) * 31) + this.owningClassName.hashCode()) * 31) + this.referenceName.hashCode();
    }

    @NotNull
    public String toString() {
        return "LeakTraceReference(originObject=" + this.originObject + ", referenceType=" + this.referenceType + ", owningClassName=" + this.owningClassName + ", referenceName=" + this.referenceName + ')';
    }
}
