package kshark;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LeakTrace implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -6315725584154386429L;

    @Nullable
    private final List<LeakTraceElement> elements;

    @NotNull
    private final GcRootType gcRootType;

    @NotNull
    private final LeakTraceObject leakingObject;

    @NotNull
    private final List<LeakTraceReference> referencePath;

    @Metadata
    public static final enum GcRootType extends Enum<GcRootType> {
        private static final /* synthetic */ GcRootType[] $VALUES = null;

        @NotNull
        public static final a Companion = null;
        public static final GcRootType JAVA_FRAME = null;
        public static final GcRootType JNI_GLOBAL = null;
        public static final GcRootType JNI_LOCAL = null;
        public static final GcRootType JNI_MONITOR = null;
        public static final GcRootType MONITOR_USED = null;
        public static final GcRootType NATIVE_STACK = null;
        public static final GcRootType STICKY_CLASS = null;
        public static final GcRootType THREAD_BLOCK = null;
        public static final GcRootType THREAD_OBJECT = null;

        @NotNull
        private final String description;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final GcRootType a(@NotNull e r4) {
                Intrinsics.checkNotNullParameter(r4, "gcRoot");
                if ((r4 instanceof e.C2807e) == false) goto L6;
                return GcRootType.JNI_GLOBAL;
            L6:
                if ((r4 instanceof e.f) == false) goto L9;
                return GcRootType.JNI_LOCAL;
            L9:
                if ((r4 instanceof e.d) == false) goto L12;
                return GcRootType.JAVA_FRAME;
            L12:
                if ((r4 instanceof e.i) == false) goto L15;
                return GcRootType.NATIVE_STACK;
            L15:
                if ((r4 instanceof e.k) == false) goto L18;
                return GcRootType.STICKY_CLASS;
            L18:
                if ((r4 instanceof e.l) == false) goto L21;
                return GcRootType.THREAD_BLOCK;
            L21:
                if ((r4 instanceof e.h) == false) goto L24;
                return GcRootType.MONITOR_USED;
            L24:
                if ((r4 instanceof e.m) == false) goto L27;
                return GcRootType.THREAD_OBJECT;
            L27:
                if ((r4 instanceof e.g) == false) goto L31;
                return GcRootType.JNI_MONITOR;
            L31:
                throw new IllegalStateException("Unexpected gc root " + r4);
            }
        }

        private static final /* synthetic */ GcRootType[] $values() {
            return new GcRootType[]{JNI_GLOBAL, JNI_LOCAL, JAVA_FRAME, NATIVE_STACK, STICKY_CLASS, THREAD_BLOCK, MONITOR_USED, THREAD_OBJECT, JNI_MONITOR};
        }

        static {
            JNI_GLOBAL = new GcRootType("JNI_GLOBAL", 0, "Global variable in native code");
            JNI_LOCAL = new GcRootType("JNI_LOCAL", 1, "Local variable in native code");
            JAVA_FRAME = new GcRootType("JAVA_FRAME", 2, "Java local variable");
            NATIVE_STACK = new GcRootType("NATIVE_STACK", 3, "Input or output parameters in native code");
            STICKY_CLASS = new GcRootType("STICKY_CLASS", 4, "System class");
            THREAD_BLOCK = new GcRootType("THREAD_BLOCK", 5, "Thread block");
            MONITOR_USED = new GcRootType("MONITOR_USED", 6, "Monitor (anything that called the wait() or notify() methods, or that is synchronized.)");
            THREAD_OBJECT = new GcRootType("THREAD_OBJECT", 7, "Thread object");
            JNI_MONITOR = new GcRootType("JNI_MONITOR", 8, "Root JNI monitor");
            $VALUES = $values();
            Companion = new a(null);
        }

        private GcRootType(String r1, int r2, String r3) {
            super(r1, r2);
            this.description = r3;
        }

        public static GcRootType valueOf(String r1) {
            return (GcRootType) Enum.valueOf(GcRootType.class, r1);
        }

        public static GcRootType[] values() {
            return (GcRootType[]) $VALUES.clone();
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ String a(a r0, LeakTrace r1, LeakTraceReference r2, int r3, boolean r4) {
            return r0.b(r1, r2, r3, r4);
        }

        private final String b(LeakTrace r9, LeakTraceReference r10, int r11, boolean r12) {
            if (r10.getReferenceType() != LeakTraceReference.ReferenceType.STATIC_FIELD) goto L5;
            String r0 = " static";
        L6:
            String r13 = "    ↓" + r0 + ' ' + r10.getOwningClassSimpleName() + '.' + r10.getReferenceDisplayName();
            if (r12 == false) goto L12;
            if (r9.referencePathElementIsSuspect(r11) == false) goto L12;
            int r14 = kotlin.text.h.m0(r13, '.', 0, false, 6, null) + 1;
            int r15 = r13.length() - r14;
            return "\n│" + r13 + "\n│" + kotlin.text.h.F(" ", r14) + kotlin.text.h.F("~", r15);
        L12:
            return "\n│" + r13;
        L5:
            r0 = "";
            goto L6
        }
    }

    @Metadata
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[LeakTraceObject.LeakingStatus.values().length];
            r0[LeakTraceObject.LeakingStatus.UNKNOWN.ordinal()] = 1;
            r0[LeakTraceObject.LeakingStatus.NOT_LEAKING.ordinal()] = 2;
            a = r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public LeakTrace(@NotNull GcRootType r2, @NotNull List<LeakTraceReference> r3, @NotNull LeakTraceObject r4) {
        Intrinsics.checkNotNullParameter(r2, "gcRootType");
        Intrinsics.checkNotNullParameter(r3, "referencePath");
        Intrinsics.checkNotNullParameter(r4, "leakingObject");
        this.gcRootType = r2;
        this.referencePath = r3;
        this.leakingObject = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LeakTrace copy$default(LeakTrace r0, GcRootType r1, List r2, LeakTraceObject r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.gcRootType;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.referencePath;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.leakingObject;
    L12:
        return r0.copy(r1, r2, r3);
    }

    private final String leakTraceAsString(boolean r10) {
        String r0 = kotlin.text.h.f("\n        ┬───\n        │ GC Root: " + this.gcRootType.getDescription() + "\n        │\n      ");
        Iterator<T> r1 = this.referencePath.iterator();
        int r2 = 0;
    L4:
        if (r1.hasNext() == false) goto L16;
        Object r3 = r1.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        LeakTraceReference r4 = (LeakTraceReference) r3;
        LeakTraceObject r6 = r4.getOriginObject();
        StringBuilder r7 = new StringBuilder();
        r7.append(r0 + '\n');
        if (r2 == 0) goto L11;
    L13:
        String r8 = r6.getTypeName();
    L14:
        r7.append(r6.toString$shark("├─ ", "│    ", r10, r8));
        r0 = r7.toString() + a.a(Companion, this, r4, r2, r10);
        r2 = r5;
        goto L4
    L11:
        if (this.gcRootType != GcRootType.JAVA_FRAME) goto L13;
        r8 = "thread";
        goto L14
    L16:
        return (r0 + '\n') + LeakTraceObject.toString$shark$default(this.leakingObject, "╰→ ", "\u200b     ", r10, null, 8, null);
    }

    @NotNull
    public final GcRootType component1() {
        return this.gcRootType;
    }

    @NotNull
    public final List<LeakTraceReference> component2() {
        return this.referencePath;
    }

    @NotNull
    public final LeakTraceObject component3() {
        return this.leakingObject;
    }

    @NotNull
    public final LeakTrace copy(@NotNull GcRootType r2, @NotNull List<LeakTraceReference> r3, @NotNull LeakTraceObject r4) {
        Intrinsics.checkNotNullParameter(r2, "gcRootType");
        Intrinsics.checkNotNullParameter(r3, "referencePath");
        Intrinsics.checkNotNullParameter(r4, "leakingObject");
        return new LeakTrace(r2, r3, r4);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LeakTrace) == true) goto L8;
        return false;
    L8:
        LeakTrace r6 = (LeakTrace) r5;
        if (this.gcRootType == r6.gcRootType) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.referencePath, r6.referencePath) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.leakingObject, r6.leakingObject) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @NotNull
    public final LeakTrace fromV20$shark(@Nullable Integer r4) {
        List<LeakTraceElement> r5 = this.elements;
        Intrinsics.e(r5);
        GcRootType r6 = ((LeakTraceElement) kotlin.collections.r.h0(r5)).gcRootTypeFromV20();
        if (this.elements.isEmpty() == false) goto L5;
        List r0 = kotlin.collections.r.m();
    L11:
        return new LeakTrace(r6, r0, ((LeakTraceElement) kotlin.collections.r.t0(this.elements)).originObjectFromV20());
    L5:
        List<LeakTraceElement> r1 = this.elements;
        List<LeakTraceElement> r2 = r1.subList(0, kotlin.collections.r.o(r1) - 1);
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r2, 10));
        Iterator<T> r7 = r2.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        r3.add(((LeakTraceElement) r7.next()).referencePathElementFromV20());
        goto L7
    L9:
        r0 = r3;
        goto L11
    }

    @NotNull
    public final GcRootType getGcRootType() {
        return this.gcRootType;
    }

    @NotNull
    public final LeakTraceObject getLeakingObject() {
        return this.leakingObject;
    }

    @NotNull
    public final List<LeakTraceReference> getReferencePath() {
        return this.referencePath;
    }

    @Nullable
    public final Integer getRetainedHeapByteSize() {
        List r0 = kotlin.collections.r.e(this.leakingObject);
        List<LeakTraceReference> r1 = this.referencePath;
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(((LeakTraceReference) r3.next()).getOriginObject());
        goto L4
    L6:
        List r4 = kotlin.collections.r.A0(r0, r2);
        ArrayList r5 = new ArrayList();
        Iterator r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L15;
        Object r7 = r6.next();
        if (((LeakTraceObject) r7).getLeakingStatus() != LeakTraceObject.LeakingStatus.LEAKING) goto L12;
        boolean r8 = true;
    L13:
        if (r8 == false) goto L8;
        r5.add(r7);
        goto L8
    L12:
        r8 = false;
        goto L13
    L15:
        ArrayList r9 = new ArrayList();
        Iterator r10 = r5.iterator();
    L17:
        if (r10.hasNext() == false) goto L22;
        Integer r11 = ((LeakTraceObject) r10.next()).getRetainedHeapByteSize();
        if (r11 == null) goto L17;
        r9.add(r11);
        goto L17
    L22:
        return (Integer) kotlin.collections.r.w0(r9);
    }

    @Nullable
    public final Integer getRetainedObjectCount() {
        List r0 = kotlin.collections.r.e(this.leakingObject);
        List<LeakTraceReference> r1 = this.referencePath;
        ArrayList r2 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2.add(((LeakTraceReference) r3.next()).getOriginObject());
        goto L4
    L6:
        List r4 = kotlin.collections.r.A0(r0, r2);
        ArrayList r5 = new ArrayList();
        Iterator r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L15;
        Object r7 = r6.next();
        if (((LeakTraceObject) r7).getLeakingStatus() != LeakTraceObject.LeakingStatus.LEAKING) goto L12;
        boolean r8 = true;
    L13:
        if (r8 == false) goto L8;
        r5.add(r7);
        goto L8
    L12:
        r8 = false;
        goto L13
    L15:
        ArrayList r9 = new ArrayList();
        Iterator r10 = r5.iterator();
    L17:
        if (r10.hasNext() == false) goto L22;
        Integer r11 = ((LeakTraceObject) r10.next()).getRetainedObjectCount();
        if (r11 == null) goto L17;
        r9.add(r11);
        goto L17
    L22:
        return (Integer) kotlin.collections.r.w0(r9);
    }

    @NotNull
    public final String getSignature() {
        return kshark.internal.n.b(kotlin.sequences.k.v(getSuspectReferenceSubpath(), "", null, null, 0, null, LeakTrace$signature$1.INSTANCE, 30, null));
    }

    @NotNull
    public final Sequence<LeakTraceReference> getSuspectReferenceSubpath() {
        return kotlin.sequences.k.p(kotlin.collections.r.W(this.referencePath), new LeakTrace$suspectReferenceSubpath$1(this));
    }

    public int hashCode() {
        return (((this.gcRootType.hashCode() * 31) + this.referencePath.hashCode()) * 31) + this.leakingObject.hashCode();
    }

    public final boolean referencePathElementIsSuspect(int r5) {
        LeakTraceObject.LeakingStatus r0 = this.referencePath.get(r5).getOriginObject().getLeakingStatus();
        int r1 = b.a[r0.ordinal()];
        if (r1 != 1) goto L5;
    L11:
        return true;
    L5:
        if (r1 == 2) goto L8;
        return false;
    L8:
        if (r5 == kotlin.collections.r.o(this.referencePath)) goto L11;
        if (this.referencePath.get(r5 + 1).getOriginObject().getLeakingStatus() != LeakTraceObject.LeakingStatus.NOT_LEAKING) goto L11;
        return false;
    }

    @NotNull
    public final String toSimplePathString() {
        return leakTraceAsString(false);
    }

    @NotNull
    public String toString() {
        return leakTraceAsString(true);
    }
}
