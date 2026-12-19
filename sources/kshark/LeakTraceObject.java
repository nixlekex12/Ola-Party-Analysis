package kshark;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LeakTraceObject implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -3616216391305196341L;

    @NotNull
    private final String className;

    @NotNull
    private final Set<String> labels;

    @NotNull
    private final LeakingStatus leakingStatus;

    @NotNull
    private String leakingStatusReason;
    private final long objectId;

    @Nullable
    private final Integer retainedHeapByteSize;

    @Nullable
    private final Integer retainedObjectCount;

    @NotNull
    private final ObjectType type;

    @Metadata
    public static final enum LeakingStatus extends Enum<LeakingStatus> {
        private static final /* synthetic */ LeakingStatus[] $VALUES = null;
        public static final LeakingStatus LEAKING = null;
        public static final LeakingStatus NOT_LEAKING = null;
        public static final LeakingStatus UNKNOWN = null;

        private static final /* synthetic */ LeakingStatus[] $values() {
            return new LeakingStatus[]{NOT_LEAKING, LEAKING, UNKNOWN};
        }

        static {
            NOT_LEAKING = new LeakingStatus("NOT_LEAKING", 0);
            LEAKING = new LeakingStatus("LEAKING", 1);
            UNKNOWN = new LeakingStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 2);
            $VALUES = $values();
        }

        private LeakingStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static LeakingStatus valueOf(String r1) {
            return (LeakingStatus) Enum.valueOf(LeakingStatus.class, r1);
        }

        public static LeakingStatus[] values() {
            return (LeakingStatus[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final enum ObjectType extends Enum<ObjectType> {
        private static final /* synthetic */ ObjectType[] $VALUES = null;
        public static final ObjectType ARRAY = null;
        public static final ObjectType CLASS = null;
        public static final ObjectType INSTANCE = null;

        private static final /* synthetic */ ObjectType[] $values() {
            return new ObjectType[]{CLASS, ARRAY, INSTANCE};
        }

        static {
            CLASS = new ObjectType("CLASS", 0);
            ARRAY = new ObjectType("ARRAY", 1);
            INSTANCE = new ObjectType("INSTANCE", 2);
            $VALUES = $values();
        }

        private ObjectType(String r1, int r2) {
            super(r1, r2);
        }

        public static ObjectType valueOf(String r1) {
            return (ObjectType) Enum.valueOf(ObjectType.class, r1);
        }

        public static ObjectType[] values() {
            return (ObjectType[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0, long r1) {
            return r0.b(r1);
        }

        private final String b(long r10) {
            if (r10 < 1000) goto L5;
            double r11 = r10;
            double r3 = 1000;
            int r0 = (int) (Math.log(r11) / Math.log(r3));
            char r1 = "kMGTPE".charAt(r0 - 1);
            d0 r2 = d0.a;
            String r12 = String.format("%.1f %sB", Arrays.copyOf(new Object[]{Double.valueOf(r11 / Math.pow(r3, r0)), Character.valueOf(r1)}, 2));
            Intrinsics.checkNotNullExpressionValue(r12, "format(format, *args)");
            return r12;
        L5:
            return r10 + " B";
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LeakingStatus.values().length];
            r0[LeakingStatus.UNKNOWN.ordinal()] = 1;
            r0[LeakingStatus.NOT_LEAKING.ordinal()] = 2;
            r0[LeakingStatus.LEAKING.ordinal()] = 3;
            a = r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public LeakTraceObject(long r2, @NotNull ObjectType r4, @NotNull String r5, @NotNull Set<String> r6, @NotNull LeakingStatus r7, @NotNull String r8, @Nullable Integer r9, @Nullable Integer r10) {
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "className");
        Intrinsics.checkNotNullParameter(r6, "labels");
        Intrinsics.checkNotNullParameter(r7, "leakingStatus");
        Intrinsics.checkNotNullParameter(r8, "leakingStatusReason");
        this.objectId = r2;
        this.type = r4;
        this.className = r5;
        this.labels = r6;
        this.leakingStatus = r7;
        this.leakingStatusReason = r8;
        this.retainedHeapByteSize = r9;
        this.retainedObjectCount = r10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeakTraceObject copy$default(LeakTraceObject r10, long r11, ObjectType r13, String r14, Set r15, LeakingStatus r16, String r17, Integer r18, Integer r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        long r2 = r10.objectId;
    L7:
        if ((r20 & 2) == 0) goto L9;
        ObjectType r4 = r10.type;
    L11:
        if ((r20 & 4) == 0) goto L13;
        String r5 = r10.className;
    L15:
        if ((r20 & 8) == 0) goto L17;
        Set r6 = r10.labels;
    L19:
        if ((r20 & 16) == 0) goto L21;
        LeakingStatus r7 = r10.leakingStatus;
    L23:
        if ((r20 & 32) == 0) goto L25;
        String r8 = r10.leakingStatusReason;
    L27:
        if ((r20 & 64) == 0) goto L29;
        Integer r9 = r10.retainedHeapByteSize;
    L31:
        if ((r20 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        Integer r1 = r10.retainedObjectCount;
    L35:
        return r10.copy(r2, r4, r5, r6, r7, r8, r9, r1);
    L33:
        r1 = r19;
        goto L35
    L29:
        r9 = r18;
        goto L31
    L25:
        r8 = r17;
        goto L27
    L21:
        r7 = r16;
        goto L23
    L17:
        r6 = r15;
        goto L19
    L13:
        r5 = r14;
        goto L15
    L9:
        r4 = r13;
        goto L11
    L5:
        r2 = r11;
        goto L7
    }

    public static /* synthetic */ String toString$shark$default(LeakTraceObject r0, String r1, String r2, boolean r3, String r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L6;
        r4 = r0.getTypeName();
    L6:
        return r0.toString$shark(r1, r2, r3, r4);
    }

    public final long component1() {
        return this.objectId;
    }

    @NotNull
    public final ObjectType component2() {
        return this.type;
    }

    @NotNull
    public final String component3() {
        return this.className;
    }

    @NotNull
    public final Set<String> component4() {
        return this.labels;
    }

    @NotNull
    public final LeakingStatus component5() {
        return this.leakingStatus;
    }

    @NotNull
    public final String component6() {
        return this.leakingStatusReason;
    }

    @Nullable
    public final Integer component7() {
        return this.retainedHeapByteSize;
    }

    @Nullable
    public final Integer component8() {
        return this.retainedObjectCount;
    }

    @NotNull
    public final LeakTraceObject copy(long r12, @NotNull ObjectType r14, @NotNull String r15, @NotNull Set<String> r16, @NotNull LeakingStatus r17, @NotNull String r18, @Nullable Integer r19, @Nullable Integer r20) {
        Intrinsics.checkNotNullParameter(r14, "type");
        Intrinsics.checkNotNullParameter(r15, "className");
        Intrinsics.checkNotNullParameter(r16, "labels");
        Intrinsics.checkNotNullParameter(r17, "leakingStatus");
        Intrinsics.checkNotNullParameter(r18, "leakingStatusReason");
        return new LeakTraceObject(r12, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof LeakTraceObject) == true) goto L8;
        return false;
    L8:
        LeakTraceObject r9 = (LeakTraceObject) r8;
        if (this.objectId == r9.objectId) goto L12;
        return false;
    L12:
        if (this.type == r9.type) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.className, r9.className) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.labels, r9.labels) == true) goto L21;
        return false;
    L21:
        if (this.leakingStatus == r9.leakingStatus) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.leakingStatusReason, r9.leakingStatusReason) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.retainedHeapByteSize, r9.retainedHeapByteSize) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.retainedObjectCount, r9.retainedObjectCount) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    public final String getClassSimpleName() {
        return kshark.internal.n.d(this.className, '.');
    }

    @NotNull
    public final Set<String> getLabels() {
        return this.labels;
    }

    @NotNull
    public final LeakingStatus getLeakingStatus() {
        return this.leakingStatus;
    }

    @NotNull
    public final String getLeakingStatusReason() {
        return this.leakingStatusReason;
    }

    public final long getObjectId() {
        return this.objectId;
    }

    @Nullable
    public final Integer getRetainedHeapByteSize() {
        return this.retainedHeapByteSize;
    }

    @Nullable
    public final Integer getRetainedObjectCount() {
        return this.retainedObjectCount;
    }

    @NotNull
    public final ObjectType getType() {
        return this.type;
    }

    @NotNull
    public final String getTypeName() {
        String r0 = this.type.name();
        Locale r1 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r1, "US");
        String r2 = r0.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(locale)");
        return r2;
    }

    public int hashCode() {
        int r0 = ((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.objectId) * 31) + this.type.hashCode()) * 31) + this.className.hashCode()) * 31) + this.labels.hashCode()) * 31) + this.leakingStatus.hashCode()) * 31) + this.leakingStatusReason.hashCode()) * 31;
        Integer r1 = this.retainedHeapByteSize;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Integer r5 = this.retainedObjectCount;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final void setLeakingStatusReason(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.leakingStatusReason = r2;
    }

    @NotNull
    public String toString() {
        return toString$shark$default(this, "", "\u200b  ", true, null, 8, null);
    }

    @NotNull
    public final String toString$shark(@NotNull String r4, @NotNull String r5, boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "firstLinePrefix");
        Intrinsics.checkNotNullParameter(r5, "additionalLinesPrefix");
        Intrinsics.checkNotNullParameter(r7, "typeName");
        int r0 = b.a[this.leakingStatus.ordinal()];
        if (r0 != 1) goto L5;
        String r1 = GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L14:
        String r8 = "" + r4 + this.className + ' ' + r7;
        if (r6 == false) goto L17;
        r8 = r8 + '\n' + r5 + "Leaking: " + r1;
    L17:
        Integer r9 = this.retainedHeapByteSize;
        if (r9 == null) goto L20;
        r8 = r8 + '\n' + r5 + "Retaining " + a.a(Companion, r9.intValue()) + " in " + this.retainedObjectCount + " objects";
    L20:
        Iterator<String> r10 = this.labels.iterator();
    L22:
        if (r10.hasNext() == false) goto L24;
        r8 = r8 + '\n' + r5 + r10.next();
        goto L22
    L24:
        return r8;
    L5:
        if (r0 != 2) goto L7;
        StringBuilder r2 = new StringBuilder();
        String r3 = "NO (";
    L12:
        r2.append(r3);
        r2.append(this.leakingStatusReason);
        r2.append(')');
        r1 = r2.toString();
        goto L14
    L7:
        if (r0 != 3) goto L10;
        r2 = new StringBuilder();
        r3 = "YES (";
        goto L12
    L10:
        throw new NoWhenBranchMatchedException();
    }
}
