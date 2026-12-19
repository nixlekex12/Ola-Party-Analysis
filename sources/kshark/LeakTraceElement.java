package kshark;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class LeakTraceElement implements Serializable {

    @NotNull
    public static final a Companion = null;
    private static final long serialVersionUID = -6795139831875582552L;

    @Nullable
    private final String className;

    @Nullable
    private final Holder holder;

    @Nullable
    private final Set<String> labels;

    @Nullable
    private final LeakNodeStatus leakStatus;

    @Nullable
    private final String leakStatusReason;

    @Nullable
    private final LeakReference reference;

    @Metadata
    public static final enum Holder extends Enum<Holder> {
        private static final /* synthetic */ Holder[] $VALUES = null;
        public static final Holder ARRAY = null;
        public static final Holder CLASS = null;
        public static final Holder OBJECT = null;
        public static final Holder THREAD = null;

        private static final /* synthetic */ Holder[] $values() {
            return new Holder[]{OBJECT, CLASS, THREAD, ARRAY};
        }

        static {
            OBJECT = new Holder("OBJECT", 0);
            CLASS = new Holder("CLASS", 1);
            THREAD = new Holder("THREAD", 2);
            ARRAY = new Holder("ARRAY", 3);
            $VALUES = $values();
        }

        private Holder(String r1, int r2) {
            super(r1, r2);
        }

        public static Holder valueOf(String r1) {
            return (Holder) Enum.valueOf(Holder.class, r1);
        }

        public static Holder[] values() {
            return (Holder[]) $VALUES.clone();
        }
    }

    @Metadata
    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type ARRAY_ENTRY = null;
        public static final Type INSTANCE_FIELD = null;
        public static final Type LOCAL = null;
        public static final Type STATIC_FIELD = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{INSTANCE_FIELD, STATIC_FIELD, LOCAL, ARRAY_ENTRY};
        }

        static {
            INSTANCE_FIELD = new Type("INSTANCE_FIELD", 0);
            STATIC_FIELD = new Type("STATIC_FIELD", 1);
            LOCAL = new Type("LOCAL", 2);
            ARRAY_ENTRY = new Type("ARRAY_ENTRY", 3);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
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
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[Holder.values().length];
            r0[Holder.OBJECT.ordinal()] = 1;
            r0[Holder.CLASS.ordinal()] = 2;
            r0[Holder.THREAD.ordinal()] = 3;
            r0[Holder.ARRAY.ordinal()] = 4;
            a = r0;
            int[] r1 = new int[LeakNodeStatus.values().length];
            r1[LeakNodeStatus.NOT_LEAKING.ordinal()] = 1;
            r1[LeakNodeStatus.LEAKING.ordinal()] = 2;
            r1[LeakNodeStatus.UNKNOWN.ordinal()] = 3;
            b = r1;
        }
    }

    static {
        Companion = new a(null);
    }

    public LeakTraceElement() {
    }

    @NotNull
    public final LeakTrace.GcRootType gcRootTypeFromV20() {
        Set<String> r0 = this.labels;
        Intrinsics.e(r0);
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L41;
        String r2 = (String) r1.next();
        if (kotlin.text.h.P(r2, "GC Root: ", false, 2, null) == false) goto L4;
        String r3 = r2.substring(9);
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).substring(startIndex)");
        switch(r3.hashCode()) {
            case -2079721942: goto L35;
            case -1999641497: goto L32;
            case -1923413225: goto L29;
            case -1533473118: goto L26;
            case -119811687: goto L23;
            case 866528757: goto L20;
            case 896553377: goto L17;
            case 911186223: goto L14;
            case 1262795697: goto L11;
            default: goto L39;
        };
    L11:
        if (r3.equals("Monitor (anything that called the wait() or notify() methods, or that is synchronized.)") == false) goto L39;
        return LeakTrace.GcRootType.MONITOR_USED;
    L14:
        if (r3.equals("Java local variable") == false) goto L39;
        return LeakTrace.GcRootType.JAVA_FRAME;
    L17:
        if (r3.equals("Root JNI monitor") == false) goto L39;
        return LeakTrace.GcRootType.JNI_MONITOR;
    L20:
        if (r3.equals("Thread object") == false) goto L39;
        return LeakTrace.GcRootType.THREAD_OBJECT;
    L23:
        if (r3.equals("Input or output parameters in native code") == false) goto L39;
        return LeakTrace.GcRootType.NATIVE_STACK;
    L26:
        if (r3.equals("Global variable in native code") == false) goto L39;
        return LeakTrace.GcRootType.JNI_GLOBAL;
    L29:
        if (r3.equals("Thread block") == false) goto L39;
        return LeakTrace.GcRootType.THREAD_BLOCK;
    L32:
        if (r3.equals("System class") == false) goto L39;
        return LeakTrace.GcRootType.STICKY_CLASS;
    L35:
        if (r3.equals("Local variable in native code") == false) goto L39;
        return LeakTrace.GcRootType.JNI_LOCAL;
    L39:
        throw new IllegalStateException("Unexpected gc root label " + r3);
    L41:
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @NotNull
    public final LeakTraceObject originObjectFromV20() {
        Holder r0 = this.holder;
        Intrinsics.e(r0);
        int r1 = b.a[r0.ordinal()];
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L11;
        if (r1 == 3) goto L12;
        if (r1 != 4) goto L10;
        LeakTraceObject.ObjectType r2 = LeakTraceObject.ObjectType.ARRAY;
    L13:
        LeakTraceObject.ObjectType r7 = r2;
        String r8 = this.className;
        Intrinsics.e(r8);
        Set<String> r3 = this.labels;
        Intrinsics.e(r3);
        ArrayList r4 = new ArrayList();
        Iterator<T> r5 = r3.iterator();
    L15:
        if (r5.hasNext() == false) goto L19;
        Object r6 = r5.next();
        if ((!kotlin.text.h.P((String) r6, "GC Root: ", false, 2, null)) == false) goto L15;
        r4.add(r6);
        goto L15
    L19:
        Set r9 = kotlin.collections.r.Z0(r4);
        LeakNodeStatus r10 = this.leakStatus;
        Intrinsics.e(r10);
        int r11 = b.b[r10.ordinal()];
        if (r11 == 1) goto L27;
        if (r11 == 2) goto L26;
        if (r11 != 3) goto L25;
        LeakTraceObject.LeakingStatus r12 = LeakTraceObject.LeakingStatus.UNKNOWN;
    L28:
        String r13 = this.leakStatusReason;
        Intrinsics.e(r13);
        return new LeakTraceObject(0, r7, r8, r9, r12, r13, null, null);
    L25:
        throw new NoWhenBranchMatchedException();
    L26:
        r12 = LeakTraceObject.LeakingStatus.LEAKING;
        goto L28
    L27:
        r12 = LeakTraceObject.LeakingStatus.NOT_LEAKING;
        goto L28
    L10:
        throw new NoWhenBranchMatchedException();
    L11:
        r2 = LeakTraceObject.ObjectType.CLASS;
    L12:
        r2 = LeakTraceObject.ObjectType.INSTANCE;
        goto L13
    }

    @NotNull
    public final LeakTraceReference referencePathElementFromV20() {
        LeakReference r0 = this.reference;
        Intrinsics.e(r0);
        return r0.fromV20(originObjectFromV20());
    }
}
