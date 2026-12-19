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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract enum AndroidObjectInspectors extends Enum<AndroidObjectInspectors> implements r {
    private static final /* synthetic */ AndroidObjectInspectors[] $VALUES = null;
    public static final AndroidObjectInspectors ACTIVITY = null;
    public static final AndroidObjectInspectors ANDROIDX_FRAGMENT = null;
    public static final AndroidObjectInspectors APPLICATION = null;
    public static final AndroidObjectInspectors APPLICATION_PACKAGE_MANAGER = null;
    public static final AndroidObjectInspectors CONTEXT_FIELD = null;
    public static final AndroidObjectInspectors CONTEXT_IMPL = null;
    public static final AndroidObjectInspectors CONTEXT_WRAPPER = null;
    public static final AndroidObjectInspectors COORDINATOR = null;

    @NotNull
    public static final a Companion = null;
    public static final AndroidObjectInspectors DIALOG = null;
    public static final AndroidObjectInspectors EDITOR = null;
    public static final AndroidObjectInspectors FRAGMENT = null;
    public static final AndroidObjectInspectors INPUT_METHOD_MANAGER = null;
    public static final AndroidObjectInspectors MAIN_THREAD = null;
    public static final AndroidObjectInspectors MESSAGE = null;
    public static final AndroidObjectInspectors MESSAGE_QUEUE = null;
    public static final AndroidObjectInspectors MORTAR_PRESENTER = null;
    public static final AndroidObjectInspectors MORTAR_SCOPE = null;
    public static final AndroidObjectInspectors SUPPORT_FRAGMENT = null;
    public static final AndroidObjectInspectors TOAST = null;
    public static final AndroidObjectInspectors VIEW = null;
    public static final AndroidObjectInspectors VIEW_ROOT_IMPL = null;
    public static final AndroidObjectInspectors WINDOW = null;

    @NotNull
    private static final List<d.a> appLeakingObjectFilters = null;

    @NotNull
    private final String ANDROID_SUPPORT_FRAGMENT_CLASS_NAME;

    @Nullable
    private final Function1<HeapObject, Boolean> leakingObjectFilter;

    @Metadata
    static final class SUPPORT_FRAGMENT extends AndroidObjectInspectors {

        @NotNull
        private final Function1<HeapObject, Boolean> leakingObjectFilter;

        SUPPORT_FRAGMENT(String r2, int r3) {
            super(r2, r3, null);
            this.leakingObjectFilter = new AndroidObjectInspectors$SUPPORT_FRAGMENT$leakingObjectFilter$1(this);
        }

        @Override // kshark.AndroidObjectInspectors
        @NotNull
        public Function1<HeapObject, Boolean> getLeakingObjectFilter$shark() {
            return this.leakingObjectFilter;
        }

        @Override // kshark.AndroidObjectInspectors, kshark.r
        public void inspect(@NotNull s r3) {
            Intrinsics.checkNotNullParameter(r3, "reporter");
            r3.e(getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark(), new AndroidObjectInspectors$SUPPORT_FRAGMENT$inspect$1(this));
        }
    }

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: kshark.AndroidObjectInspectors$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2805a implements d.a {
            final /* synthetic */ Function1<HeapObject, Boolean> a;

            /* JADX WARN: Multi-variable type inference failed */
            C2805a(Function1<? super HeapObject, Boolean> r1) {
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
        public final List<d.a> a(@NotNull Set<? extends AndroidObjectInspectors> r4) {
            Intrinsics.checkNotNullParameter(r4, "inspectors");
            ArrayList r0 = new ArrayList();
            Iterator<T> r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L8;
            Function1<HeapObject, Boolean> r1 = ((AndroidObjectInspectors) r5.next()).getLeakingObjectFilter$shark();
            if (r1 == null) goto L4;
            r0.add(r1);
            goto L4
        L8:
            ArrayList r6 = new ArrayList(kotlin.collections.r.w(r0, 10));
            Iterator r2 = r0.iterator();
        L10:
            if (r2.hasNext() == false) goto L12;
            r6.add(new C2805a((Function1) r2.next()));
            goto L10
        L12:
            return r6;
        }
    }

    private static final /* synthetic */ AndroidObjectInspectors[] $values() {
        return new AndroidObjectInspectors[]{VIEW, EDITOR, ACTIVITY, CONTEXT_FIELD, CONTEXT_WRAPPER, APPLICATION_PACKAGE_MANAGER, CONTEXT_IMPL, DIALOG, APPLICATION, INPUT_METHOD_MANAGER, FRAGMENT, SUPPORT_FRAGMENT, ANDROIDX_FRAGMENT, MESSAGE_QUEUE, MORTAR_PRESENTER, MORTAR_SCOPE, COORDINATOR, MAIN_THREAD, VIEW_ROOT_IMPL, WINDOW, MESSAGE, TOAST};
    }

    static {
        final String r1 = "VIEW";
        final int r2 = 0;
        VIEW = new VIEW(r1, r2);
        final String r3 = "EDITOR";
        final int r4 = 1;
        EDITOR = new EDITOR(r3, r4);
        final String r5 = "ACTIVITY";
        final int r6 = 2;
        ACTIVITY = new ACTIVITY(r5, r6);
        final String r7 = "CONTEXT_FIELD";
        final int r8 = 3;
        CONTEXT_FIELD = new CONTEXT_FIELD(r7, r8);
        final String r9 = "CONTEXT_WRAPPER";
        final int r10 = 4;
        CONTEXT_WRAPPER = new CONTEXT_WRAPPER(r9, r10);
        final String r11 = "APPLICATION_PACKAGE_MANAGER";
        final int r12 = 5;
        APPLICATION_PACKAGE_MANAGER = new APPLICATION_PACKAGE_MANAGER(r11, r12);
        final String r13 = "CONTEXT_IMPL";
        final int r14 = 6;
        CONTEXT_IMPL = new CONTEXT_IMPL(r13, r14);
        final String r15 = "DIALOG";
        final int r16 = 7;
        DIALOG = new DIALOG(r15, r16);
        final String r17 = "APPLICATION";
        final int r18 = 8;
        APPLICATION = new APPLICATION(r17, r18);
        final String r19 = "INPUT_METHOD_MANAGER";
        final int r20 = 9;
        INPUT_METHOD_MANAGER = new INPUT_METHOD_MANAGER(r19, r20);
        final String r21 = "FRAGMENT";
        final int r22 = 10;
        FRAGMENT = new FRAGMENT(r21, r22);
        SUPPORT_FRAGMENT = new SUPPORT_FRAGMENT("SUPPORT_FRAGMENT", 11);
        final String r23 = "ANDROIDX_FRAGMENT";
        final int r24 = 12;
        ANDROIDX_FRAGMENT = new ANDROIDX_FRAGMENT(r23, r24);
        final String r25 = "MESSAGE_QUEUE";
        final int r26 = 13;
        MESSAGE_QUEUE = new MESSAGE_QUEUE(r25, r26);
        final String r27 = "MORTAR_PRESENTER";
        final int r28 = 14;
        MORTAR_PRESENTER = new MORTAR_PRESENTER(r27, r28);
        final String r29 = "MORTAR_SCOPE";
        final int r30 = 15;
        MORTAR_SCOPE = new MORTAR_SCOPE(r29, r30);
        final String r31 = "COORDINATOR";
        final int r32 = 16;
        COORDINATOR = new COORDINATOR(r31, r32);
        final String r33 = "MAIN_THREAD";
        final int r34 = 17;
        MAIN_THREAD = new MAIN_THREAD(r33, r34);
        final String r35 = "VIEW_ROOT_IMPL";
        final int r36 = 18;
        VIEW_ROOT_IMPL = new VIEW_ROOT_IMPL(r35, r36);
        final String r37 = "WINDOW";
        final int r38 = 19;
        WINDOW = new WINDOW(r37, r38);
        final String r39 = "MESSAGE";
        final int r40 = 20;
        MESSAGE = new MESSAGE(r39, r40);
        final String r41 = "TOAST";
        final int r42 = 21;
        TOAST = new TOAST(r41, r42);
        $VALUES = $values();
        a r0 = new a(null);
        Companion = r0;
        List<d.a> r43 = ObjectInspectors.Companion.b();
        EnumSet r44 = EnumSet.allOf(AndroidObjectInspectors.class);
        Intrinsics.checkNotNullExpressionValue(r44, "allOf(AndroidObjectInspectors::class.java)");
        appLeakingObjectFilters = kotlin.collections.r.A0(r43, r0.a(r44));
    }

    private AndroidObjectInspectors(String r1, int r2) {
        super(r1, r2);
        String r3 = "android.support.v4.app.Fragment";
        Intrinsics.checkNotNullExpressionValue(r3, "StringBuilder(\"android.\"…gment\")\n      .toString()");
        this.ANDROID_SUPPORT_FRAGMENT_CLASS_NAME = r3;
    }

    public /* synthetic */ AndroidObjectInspectors(String r1, int r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public static final /* synthetic */ List access$getAppLeakingObjectFilters$cp() {
        return appLeakingObjectFilters;
    }

    public static /* synthetic */ void getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark$annotations() {
    }

    public static AndroidObjectInspectors valueOf(String r1) {
        return (AndroidObjectInspectors) Enum.valueOf(AndroidObjectInspectors.class, r1);
    }

    public static AndroidObjectInspectors[] values() {
        return (AndroidObjectInspectors[]) $VALUES.clone();
    }

    @NotNull
    public final String getANDROID_SUPPORT_FRAGMENT_CLASS_NAME$shark() {
        return this.ANDROID_SUPPORT_FRAGMENT_CLASS_NAME;
    }

    @Nullable
    public Function1<HeapObject, Boolean> getLeakingObjectFilter$shark() {
        return this.leakingObjectFilter;
    }

    @Override // kshark.r
    public abstract /* synthetic */ void inspect(@NotNull s r1);
}
