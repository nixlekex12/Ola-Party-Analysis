package kshark;

import java.util.EnumSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum HprofRecordTag extends Enum<HprofRecordTag> {
    private static final /* synthetic */ HprofRecordTag[] $VALUES = null;
    public static final HprofRecordTag ALLOC_SITES = null;
    public static final HprofRecordTag CLASS_DUMP = null;
    public static final HprofRecordTag CONTROL_SETTINGS = null;
    public static final HprofRecordTag CPU_SAMPLES = null;

    @NotNull
    public static final a Companion = null;
    public static final HprofRecordTag END_THREAD = null;
    public static final HprofRecordTag HEAP_DUMP = null;
    public static final HprofRecordTag HEAP_DUMP_END = null;
    public static final HprofRecordTag HEAP_DUMP_INFO = null;
    public static final HprofRecordTag HEAP_DUMP_SEGMENT = null;
    public static final HprofRecordTag HEAP_SUMMARY = null;
    public static final HprofRecordTag INSTANCE_DUMP = null;
    public static final HprofRecordTag LOAD_CLASS = null;
    public static final HprofRecordTag OBJECT_ARRAY_DUMP = null;
    public static final HprofRecordTag PRIMITIVE_ARRAY_DUMP = null;
    public static final HprofRecordTag PRIMITIVE_ARRAY_NODATA = null;
    public static final HprofRecordTag ROOT_DEBUGGER = null;
    public static final HprofRecordTag ROOT_FINALIZING = null;
    public static final HprofRecordTag ROOT_INTERNED_STRING = null;
    public static final HprofRecordTag ROOT_JAVA_FRAME = null;
    public static final HprofRecordTag ROOT_JNI_GLOBAL = null;
    public static final HprofRecordTag ROOT_JNI_LOCAL = null;
    public static final HprofRecordTag ROOT_JNI_MONITOR = null;
    public static final HprofRecordTag ROOT_MONITOR_USED = null;
    public static final HprofRecordTag ROOT_NATIVE_STACK = null;
    public static final HprofRecordTag ROOT_REFERENCE_CLEANUP = null;
    public static final HprofRecordTag ROOT_STICKY_CLASS = null;
    public static final HprofRecordTag ROOT_THREAD_BLOCK = null;
    public static final HprofRecordTag ROOT_THREAD_OBJECT = null;
    public static final HprofRecordTag ROOT_UNKNOWN = null;
    public static final HprofRecordTag ROOT_UNREACHABLE = null;
    public static final HprofRecordTag ROOT_VM_INTERNAL = null;
    public static final HprofRecordTag STACK_FRAME = null;
    public static final HprofRecordTag STACK_TRACE = null;
    public static final HprofRecordTag START_THREAD = null;
    public static final HprofRecordTag STRING_IN_UTF8 = null;
    public static final HprofRecordTag UNLOAD_CLASS = null;

    @NotNull
    private static final EnumSet<HprofRecordTag> rootTags = null;
    private final int tag;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final EnumSet<HprofRecordTag> a() {
            return HprofRecordTag.access$getRootTags$cp();
        }
    }

    private static final /* synthetic */ HprofRecordTag[] $values() {
        return new HprofRecordTag[]{STRING_IN_UTF8, LOAD_CLASS, UNLOAD_CLASS, STACK_FRAME, STACK_TRACE, ALLOC_SITES, HEAP_SUMMARY, START_THREAD, END_THREAD, HEAP_DUMP, HEAP_DUMP_SEGMENT, HEAP_DUMP_END, CPU_SAMPLES, CONTROL_SETTINGS, ROOT_UNKNOWN, ROOT_JNI_GLOBAL, ROOT_JNI_LOCAL, ROOT_JAVA_FRAME, ROOT_NATIVE_STACK, ROOT_STICKY_CLASS, ROOT_THREAD_BLOCK, ROOT_MONITOR_USED, ROOT_THREAD_OBJECT, HEAP_DUMP_INFO, ROOT_INTERNED_STRING, ROOT_FINALIZING, ROOT_DEBUGGER, ROOT_REFERENCE_CLEANUP, ROOT_VM_INTERNAL, ROOT_JNI_MONITOR, ROOT_UNREACHABLE, PRIMITIVE_ARRAY_NODATA, CLASS_DUMP, INSTANCE_DUMP, OBJECT_ARRAY_DUMP, PRIMITIVE_ARRAY_DUMP};
    }

    static {
        STRING_IN_UTF8 = new HprofRecordTag("STRING_IN_UTF8", 0, 1);
        LOAD_CLASS = new HprofRecordTag("LOAD_CLASS", 1, 2);
        UNLOAD_CLASS = new HprofRecordTag("UNLOAD_CLASS", 2, 3);
        STACK_FRAME = new HprofRecordTag("STACK_FRAME", 3, 4);
        STACK_TRACE = new HprofRecordTag("STACK_TRACE", 4, 5);
        ALLOC_SITES = new HprofRecordTag("ALLOC_SITES", 5, 6);
        HEAP_SUMMARY = new HprofRecordTag("HEAP_SUMMARY", 6, 7);
        START_THREAD = new HprofRecordTag("START_THREAD", 7, 10);
        END_THREAD = new HprofRecordTag("END_THREAD", 8, 11);
        HEAP_DUMP = new HprofRecordTag("HEAP_DUMP", 9, 12);
        HEAP_DUMP_SEGMENT = new HprofRecordTag("HEAP_DUMP_SEGMENT", 10, 28);
        HEAP_DUMP_END = new HprofRecordTag("HEAP_DUMP_END", 11, 44);
        CPU_SAMPLES = new HprofRecordTag("CPU_SAMPLES", 12, 13);
        CONTROL_SETTINGS = new HprofRecordTag("CONTROL_SETTINGS", 13, 14);
        HprofRecordTag r0 = new HprofRecordTag("ROOT_UNKNOWN", 14, 255);
        ROOT_UNKNOWN = r0;
        HprofRecordTag r1 = new HprofRecordTag("ROOT_JNI_GLOBAL", 15, 1);
        ROOT_JNI_GLOBAL = r1;
        HprofRecordTag r10 = new HprofRecordTag("ROOT_JNI_LOCAL", 16, 2);
        ROOT_JNI_LOCAL = r10;
        HprofRecordTag r12 = new HprofRecordTag("ROOT_JAVA_FRAME", 17, 3);
        ROOT_JAVA_FRAME = r12;
        HprofRecordTag r4 = new HprofRecordTag("ROOT_NATIVE_STACK", 18, 4);
        ROOT_NATIVE_STACK = r4;
        HprofRecordTag r5 = new HprofRecordTag("ROOT_STICKY_CLASS", 19, 5);
        ROOT_STICKY_CLASS = r5;
        HprofRecordTag r6 = new HprofRecordTag("ROOT_THREAD_BLOCK", 20, 6);
        ROOT_THREAD_BLOCK = r6;
        HprofRecordTag r7 = new HprofRecordTag("ROOT_MONITOR_USED", 21, 7);
        ROOT_MONITOR_USED = r7;
        HprofRecordTag r8 = new HprofRecordTag("ROOT_THREAD_OBJECT", 22, 8);
        ROOT_THREAD_OBJECT = r8;
        HEAP_DUMP_INFO = new HprofRecordTag("HEAP_DUMP_INFO", 23, 254);
        HprofRecordTag r3 = new HprofRecordTag("ROOT_INTERNED_STRING", 24, 137);
        ROOT_INTERNED_STRING = r3;
        HprofRecordTag r9 = new HprofRecordTag("ROOT_FINALIZING", 25, 138);
        ROOT_FINALIZING = r9;
        HprofRecordTag r2 = new HprofRecordTag("ROOT_DEBUGGER", 26, 139);
        ROOT_DEBUGGER = r2;
        HprofRecordTag r11 = new HprofRecordTag("ROOT_REFERENCE_CLEANUP", 27, 140);
        ROOT_REFERENCE_CLEANUP = r11;
        HprofRecordTag r13 = new HprofRecordTag("ROOT_VM_INTERNAL", 28, 141);
        ROOT_VM_INTERNAL = r13;
        HprofRecordTag r14 = new HprofRecordTag("ROOT_JNI_MONITOR", 29, 142);
        ROOT_JNI_MONITOR = r14;
        HprofRecordTag r15 = new HprofRecordTag("ROOT_UNREACHABLE", 30, 144);
        ROOT_UNREACHABLE = r15;
        PRIMITIVE_ARRAY_NODATA = new HprofRecordTag("PRIMITIVE_ARRAY_NODATA", 31, 195);
        CLASS_DUMP = new HprofRecordTag("CLASS_DUMP", 32, 32);
        INSTANCE_DUMP = new HprofRecordTag("INSTANCE_DUMP", 33, 33);
        OBJECT_ARRAY_DUMP = new HprofRecordTag("OBJECT_ARRAY_DUMP", 34, 34);
        PRIMITIVE_ARRAY_DUMP = new HprofRecordTag("PRIMITIVE_ARRAY_DUMP", 35, 35);
        $VALUES = $values();
        Companion = new a(null);
        EnumSet<HprofRecordTag> r16 = EnumSet.of(r0, new HprofRecordTag[]{r1, r10, r12, r4, r5, r6, r7, r8, r3, r9, r2, r11, r13, r14, r15});
        Intrinsics.checkNotNullExpressionValue(r16, "of(\n      ROOT_UNKNOWN,\n…   ROOT_UNREACHABLE\n    )");
        rootTags = r16;
    }

    private HprofRecordTag(String r1, int r2, int r3) {
        super(r1, r2);
        this.tag = r3;
    }

    public static final /* synthetic */ EnumSet access$getRootTags$cp() {
        return rootTags;
    }

    public static HprofRecordTag valueOf(String r1) {
        return (HprofRecordTag) Enum.valueOf(HprofRecordTag.class, r1);
    }

    public static HprofRecordTag[] values() {
        return (HprofRecordTag[]) $VALUES.clone();
    }

    public final int getTag() {
        return this.tag;
    }
}
