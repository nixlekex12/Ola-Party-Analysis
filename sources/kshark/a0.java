package kshark;

import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a0 {

    @NotNull
    public static final a c = null;

    @NotNull
    private final b0 a;

    @NotNull
    private final k b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final a0 a(@NotNull b0 r3, @NotNull k r4) {
            Intrinsics.checkNotNullParameter(r3, "hprofSourceProvider");
            Intrinsics.checkNotNullParameter(r4, "hprofHeader");
            return new a0(r3, r4, null);
        }
    }

    static {
        c = new a(null);
    }

    private a0(b0 r1, k r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ a0(b0 r1, k r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public final long a(@NotNull Set<? extends HprofRecordTag> r26, @NotNull t r27) {
        Intrinsics.checkNotNullParameter(r26, "recordTags");
        Intrinsics.checkNotNullParameter(r27, "listener");
        BufferedSource r6 = this.a.b();
        n r7 = new n(this.b, r6);     // Catch: Throwable -> L179
        r7.U(this.b.c());     // Catch: Throwable -> L179
        int r8 = PrimitiveType.INT.getByteSize();     // Catch: Throwable -> L179
        int r9 = r7.T(2);     // Catch: Throwable -> L179
    L4:
        if (r6.exhausted() == true) goto L173;
        int r10 = r7.N();     // Catch: Throwable -> L171
        r7.U(r8);     // Catch: Throwable -> L171
        long r11 = r7.O();     // Catch: Throwable -> L171
        HprofRecordTag r13 = HprofRecordTag.STRING_IN_UTF8;     // Catch: Throwable -> L171
        if (r10 == r13.getTag()) goto L9;
        r13 = HprofRecordTag.LOAD_CLASS;     // Catch: Throwable -> L171
        if (r10 == r13.getTag()) goto L15;
        r13 = HprofRecordTag.STACK_FRAME;     // Catch: Throwable -> L171
        if (r10 == r13.getTag()) goto L20;
        r13 = HprofRecordTag.STACK_TRACE;     // Catch: Throwable -> L171
        if (r10 == r13.getTag()) goto L25;
        if (r10 != HprofRecordTag.HEAP_DUMP.getTag()) goto L31;
    L29:
        boolean r14 = true;
    L34:
        if (r14 == true) goto L35;
        BufferedSource r22 = r6;
        HprofRecordTag r1 = HprofRecordTag.HEAP_DUMP_END;     // Catch: Throwable -> L169
        if (r10 == r1.getTag()) goto L165;
        r7.V(r11);     // Catch: Throwable -> L169
    L168:
        r6 = r22;
        goto L4
    L165:
        if (r26.contains(r1) == false) goto L168;
        r27.a(r1, r11, r7);     // Catch: Throwable -> L169
        goto L168
    L35:
        long r16 = r7.a();     // Catch: Throwable -> L171
        long r20 = 0;
        int r12 = 0;
    L37:
        if ((r7.a() - r16) >= r11) goto L4;
        long r15 = r7.a();     // Catch: Throwable -> L171
        int r17 = r7.N();     // Catch: Throwable -> L171
        HprofRecordTag r2 = HprofRecordTag.ROOT_UNKNOWN;     // Catch: Throwable -> L171
        BufferedSource r23 = r6;
        long r24 = r11;
        if (r17 == r2.getTag()) goto L43;
        r2 = HprofRecordTag.ROOT_JNI_GLOBAL;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L49;
        r2 = HprofRecordTag.ROOT_JNI_LOCAL;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L55;
        r2 = HprofRecordTag.ROOT_JAVA_FRAME;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L61;
        r2 = HprofRecordTag.ROOT_NATIVE_STACK;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L66;
        r2 = HprofRecordTag.ROOT_STICKY_CLASS;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L72;
        r2 = HprofRecordTag.ROOT_THREAD_BLOCK;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L77;
        r2 = HprofRecordTag.ROOT_MONITOR_USED;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L82;
        r2 = HprofRecordTag.ROOT_THREAD_OBJECT;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L87;
        r2 = HprofRecordTag.ROOT_INTERNED_STRING;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L92;
        r2 = HprofRecordTag.ROOT_FINALIZING;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L97;
        r2 = HprofRecordTag.ROOT_DEBUGGER;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L102;
        r2 = HprofRecordTag.ROOT_REFERENCE_CLEANUP;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L107;
        r2 = HprofRecordTag.ROOT_VM_INTERNAL;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L112;
        r2 = HprofRecordTag.ROOT_JNI_MONITOR;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L117;
        r2 = HprofRecordTag.ROOT_UNREACHABLE;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L122;
        r2 = HprofRecordTag.CLASS_DUMP;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L127;
        r2 = HprofRecordTag.INSTANCE_DUMP;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L133;
        r2 = HprofRecordTag.OBJECT_ARRAY_DUMP;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L139;
        r2 = HprofRecordTag.PRIMITIVE_ARRAY_DUMP;     // Catch: Throwable -> L169
        if (r17 == r2.getTag()) goto L145;
        HprofRecordTag r3 = HprofRecordTag.PRIMITIVE_ARRAY_NODATA;     // Catch: Throwable -> L169
        if (r17 == r3.getTag()) goto L160;
        r2 = HprofRecordTag.HEAP_DUMP_INFO;     // Catch: Throwable -> L169
        if (r17 != r2.getTag()) goto L157;
        if (r26.contains(r2) == true) goto L44;
        r7.b0();     // Catch: Throwable -> L169
    L156:
        r12 = r17;
        r20 = r15;
        r6 = r23;
        r11 = r24;
    L44:
        r27.a(r2, -1, r7);     // Catch: Throwable -> L169
        goto L156
    L157:
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L169
        r4.append("Unknown tag ");     // Catch: Throwable -> L169
        String r5 = String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(r17)}, 1));     // Catch: Throwable -> L169
        Intrinsics.checkNotNullExpressionValue(r5, "format(this, *args)");     // Catch: Throwable -> L169
        r4.append(r5);     // Catch: Throwable -> L169
        r4.append(" at ");     // Catch: Throwable -> L169
        r4.append(r15);     // Catch: Throwable -> L169
        r4.append(" after ");     // Catch: Throwable -> L169
        String r18 = String.format("0x%02x", Arrays.copyOf(new Object[]{Integer.valueOf(r12)}, 1));     // Catch: Throwable -> L169
        Intrinsics.checkNotNullExpressionValue(r18, "format(this, *args)");     // Catch: Throwable -> L169
        r4.append(r18);     // Catch: Throwable -> L169
        r4.append(" at ");     // Catch: Throwable -> L169
        r4.append(r20);     // Catch: Throwable -> L169
        throw new IllegalStateException(r4.toString());     // Catch: Throwable -> L169
    L160:
        throw new UnsupportedOperationException(r3 + " cannot be parsed");     // Catch: Throwable -> L169
    L145:
        if (r26.contains(r2) == true) goto L44;
        r7.e0();     // Catch: Throwable -> L169
        goto L156
    L139:
        if (r26.contains(r2) == true) goto L44;
        r7.d0();     // Catch: Throwable -> L169
        goto L156
    L133:
        if (r26.contains(r2) == true) goto L44;
        r7.c0();     // Catch: Throwable -> L169
        goto L156
    L127:
        if (r26.contains(r2) == true) goto L44;
        r7.Z();     // Catch: Throwable -> L169
        goto L156
    L122:
        if (r26.contains(r2) == true) goto L44;
    L45:
        r7.U(r9);     // Catch: Throwable -> L169
        goto L156
    L117:
        if (r26.contains(r2) == true) goto L44;
    L57:
        r7.U((r9 + r8) + r8);     // Catch: Throwable -> L169
        goto L156
    L112:
        if (r26.contains(r2) == false) goto L45;
    L107:
        if (r26.contains(r2) == false) goto L45;
    L102:
        if (r26.contains(r2) == false) goto L45;
    L97:
        if (r26.contains(r2) == false) goto L45;
    L92:
        if (r26.contains(r2) == false) goto L45;
    L87:
        if (r26.contains(r2) == false) goto L57;
    L82:
        if (r26.contains(r2) == false) goto L45;
    L77:
        if (r26.contains(r2) == true) goto L44;
    L68:
        r7.U(r9 + r8);     // Catch: Throwable -> L169
        goto L156
    L72:
        if (r26.contains(r2) == false) goto L45;
    L66:
        if (r26.contains(r2) == false) goto L68;
    L61:
        if (r26.contains(r2) == false) goto L57;
    L55:
        if (r26.contains(r2) == false) goto L57;
    L49:
        if (r26.contains(r2) == true) goto L44;
        r7.U(r9 + r9);     // Catch: Throwable -> L169
        goto L156
    L43:
        if (r26.contains(r2) == false) goto L45;
    L169:
        th = move-exception;
        Throwable r19 = th;
        BufferedSource r21 = r23;
    L186:
        throw r19;     // Catch: Throwable -> L183
    L183:
        th = move-exception;
        kotlin.io.b.a(r21, r19);
        throw th;
    L31:
        if (r10 == HprofRecordTag.HEAP_DUMP_SEGMENT.getTag()) goto L29;
        r14 = false;
        goto L34
    L25:
        if (r26.contains(r13) == true) goto L10;
    L11:
        r7.V(r11);     // Catch: Throwable -> L171
    L10:
        r27.a(r13, r11, r7);     // Catch: Throwable -> L171
        goto L4
    L20:
        if (r26.contains(r13) == false) goto L11;
    L15:
        if (r26.contains(r13) == false) goto L11;
    L9:
        if (r26.contains(r13) == false) goto L11;
    L171:
        th = move-exception;
        r19 = th;
        r21 = r6;
        goto L186
    L173:
        BufferedSource r25 = r6;
        long r0 = r7.a();     // Catch: Throwable -> L177
        kotlin.io.b.a(r25, null);
        return r0;
    L177:
        th = th;
        r21 = r25;
    L181:
        r19 = th;
    L179:
        th = th;
        r21 = r6;
        goto L181
    }
}
