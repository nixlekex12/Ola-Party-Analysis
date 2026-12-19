package kshark;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract enum ObjectInspectors extends Enum<ObjectInspectors> implements r {
    private static final /* synthetic */ ObjectInspectors[] $VALUES = null;
    public static final ObjectInspectors ANONYMOUS_CLASS = null;

    @NotNull
    private static final Regex ANONYMOUS_CLASS_NAME_PATTERN_REGEX = null;
    public static final ObjectInspectors CLASS = null;
    public static final ObjectInspectors CLASSLOADER = null;

    @NotNull
    public static final a Companion = null;
    public static final ObjectInspectors KEYED_WEAK_REFERENCE = null;
    public static final ObjectInspectors THREAD = null;

    @NotNull
    private static final List<d.a> jdkLeakingObjectFilters = null;

    @Nullable
    private final Function1<HeapObject, Boolean> leakingObjectFilter;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: kshark.ObjectInspectors$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2806a implements d.a {
            final /* synthetic */ Function1<HeapObject, Boolean> a;

            /* JADX WARN: Multi-variable type inference failed */
            C2806a(Function1<? super HeapObject, Boolean> r1) {
                this.a = r1;
            }

            @Override // kshark.d.a
            public boolean a(@NotNull HeapObject r2) {
                Intrinsics.checkNotNullParameter(r2, "heapObject");
                return this.a.invoke(r2).booleanValue();
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<d.a> a(@NotNull Set<? extends ObjectInspectors> r4) {
            Intrinsics.checkNotNullParameter(r4, "inspectors");
            ArrayList r0 = new ArrayList();
            Iterator<T> r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            Function1<HeapObject, Boolean> r1 = ((ObjectInspectors) r5.next()).getLeakingObjectFilter$shark();
            if (r1 == null) goto L4;
            r0.add(r1);
            goto L4
        L8:
            ArrayList r6 = new ArrayList(kotlin.collections.r.w(r0, 10));
            Iterator r2 = r0.iterator();
        L10:
            if (r2.hasNext() == false) goto L12;
            r6.add(new C2806a((Function1) r2.next()));
            goto L10
        L12:
            return r6;
        }

        @NotNull
        public final List<d.a> b() {
            return ObjectInspectors.access$getJdkLeakingObjectFilters$cp();
        }
    }

    private static final /* synthetic */ ObjectInspectors[] $values() {
        return new ObjectInspectors[]{KEYED_WEAK_REFERENCE, CLASSLOADER, CLASS, ANONYMOUS_CLASS, THREAD};
    }

    static {
        final String r1 = "KEYED_WEAK_REFERENCE";
        final int r2 = 0;
        KEYED_WEAK_REFERENCE = new KEYED_WEAK_REFERENCE(r1, r2);
        final String r3 = "CLASSLOADER";
        final int r4 = 1;
        CLASSLOADER = new CLASSLOADER(r3, r4);
        final String r5 = "CLASS";
        final int r6 = 2;
        CLASS = new CLASS(r5, r6);
        final String r7 = "ANONYMOUS_CLASS";
        final int r8 = 3;
        ANONYMOUS_CLASS = new ANONYMOUS_CLASS(r7, r8);
        final String r9 = "THREAD";
        final int r10 = 4;
        THREAD = new THREAD(r9, r10);
        $VALUES = $values();
        a r0 = new a(null);
        Companion = r0;
        ANONYMOUS_CLASS_NAME_PATTERN_REGEX = new Regex("^.+\\$\\d+$");
        EnumSet r11 = EnumSet.allOf(ObjectInspectors.class);
        Intrinsics.checkNotNullExpressionValue(r11, "allOf(ObjectInspectors::class.java)");
        jdkLeakingObjectFilters = r0.a(r11);
    }

    private ObjectInspectors(String r1, int r2) {
        super(r1, r2);
    }

    public /* synthetic */ ObjectInspectors(String r1, int r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public static final /* synthetic */ Regex access$getANONYMOUS_CLASS_NAME_PATTERN_REGEX$cp() {
        return ANONYMOUS_CLASS_NAME_PATTERN_REGEX;
    }

    public static final /* synthetic */ List access$getJdkLeakingObjectFilters$cp() {
        return jdkLeakingObjectFilters;
    }

    public static ObjectInspectors valueOf(String r1) {
        return (ObjectInspectors) Enum.valueOf(ObjectInspectors.class, r1);
    }

    public static ObjectInspectors[] values() {
        return (ObjectInspectors[]) $VALUES.clone();
    }

    @Nullable
    public Function1<HeapObject, Boolean> getLeakingObjectFilter$shark() {
        return this.leakingObjectFilter;
    }

    @Override // kshark.r
    public abstract /* synthetic */ void inspect(@NotNull s r1);
}
