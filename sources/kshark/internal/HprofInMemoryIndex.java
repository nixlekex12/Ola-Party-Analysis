package kshark.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.sequences.Sequence;
import kshark.HprofRecordTag;
import kshark.HprofVersion;
import kshark.PrimitiveType;
import kshark.a0;
import kshark.internal.hppc.LongLongScatterMap;
import kshark.internal.hppc.LongObjectScatterMap;
import kshark.t;
import kshark.u;
import kshark.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HprofInMemoryIndex {

    @NotNull
    public static final b p = null;
    private final int a;

    @NotNull
    private final LongObjectScatterMap<String> b;

    @NotNull
    private final LongLongScatterMap c;

    @NotNull
    private final SortedBytesMap d;

    @NotNull
    private final SortedBytesMap e;

    @NotNull
    private final SortedBytesMap f;

    @NotNull
    private final SortedBytesMap g;

    @NotNull
    private final List<kshark.e> h;
    private final int i;
    private final int j;
    private final int k;
    private final int l;
    private final boolean m;

    @NotNull
    private final d n;
    private final int o;

    @Metadata
    private static final class a implements t {
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;
        private final int h;
        private final int i;

        @NotNull
        private final LongObjectScatterMap<String> j;

        @NotNull
        private final LongLongScatterMap k;

        @NotNull
        private final byte[] l;
        private int m;

        @NotNull
        private final o n;

        @NotNull
        private final o o;

        @NotNull
        private final o p;

        @NotNull
        private final o q;

        @NotNull
        private final List<kshark.e> r;

        /* JADX INFO: renamed from: kshark.internal.HprofInMemoryIndex$a$a, reason: collision with other inner class name */
        @Metadata
        public /* synthetic */ class C2808a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[HprofRecordTag.values().length];
                r0[HprofRecordTag.STRING_IN_UTF8.ordinal()] = 1;
                r0[HprofRecordTag.LOAD_CLASS.ordinal()] = 2;
                r0[HprofRecordTag.ROOT_UNKNOWN.ordinal()] = 3;
                r0[HprofRecordTag.ROOT_JNI_GLOBAL.ordinal()] = 4;
                r0[HprofRecordTag.ROOT_JNI_LOCAL.ordinal()] = 5;
                r0[HprofRecordTag.ROOT_JAVA_FRAME.ordinal()] = 6;
                r0[HprofRecordTag.ROOT_NATIVE_STACK.ordinal()] = 7;
                r0[HprofRecordTag.ROOT_STICKY_CLASS.ordinal()] = 8;
                r0[HprofRecordTag.ROOT_THREAD_BLOCK.ordinal()] = 9;
                r0[HprofRecordTag.ROOT_MONITOR_USED.ordinal()] = 10;
                r0[HprofRecordTag.ROOT_THREAD_OBJECT.ordinal()] = 11;
                r0[HprofRecordTag.ROOT_INTERNED_STRING.ordinal()] = 12;
                r0[HprofRecordTag.ROOT_FINALIZING.ordinal()] = 13;
                r0[HprofRecordTag.ROOT_DEBUGGER.ordinal()] = 14;
                r0[HprofRecordTag.ROOT_REFERENCE_CLEANUP.ordinal()] = 15;
                r0[HprofRecordTag.ROOT_VM_INTERNAL.ordinal()] = 16;
                r0[HprofRecordTag.ROOT_JNI_MONITOR.ordinal()] = 17;
                r0[HprofRecordTag.ROOT_UNREACHABLE.ordinal()] = 18;
                r0[HprofRecordTag.CLASS_DUMP.ordinal()] = 19;
                r0[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 20;
                r0[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 21;
                r0[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 22;
                a = r0;
            }
        }

        public a(boolean r17, long r18, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27, int r28) {
            this.b = r24;
            this.c = r25;
            this.d = r26;
            this.e = r27;
            this.f = r28;
            if (r17 == false) goto L5;
            int r15 = 8;
        L6:
            this.g = r15;
            b r7 = HprofInMemoryIndex.p;
            int r14 = b.a(r7, r18);
            this.h = r14;
            int r8 = b.a(r7, r28);
            this.i = r8;
            this.j = new LongObjectScatterMap();
            this.k = new LongLongScatterMap(r20);
            this.l = new byte[r28];
            this.n = new o((((r14 + r15) + 4) + r24) + r8, r17, r20, 0.0d, 8, null);
            this.o = new o((r14 + r15) + r25, r17, r21, 0.0d, 8, null);
            this.p = new o((r14 + r15) + r26, r17, r22, 0.0d, 8, null);
            this.q = new o((r14 + 1) + r27, r17, r23, 0.0d, 8, null);
            this.r = new ArrayList();
            return;
        L5:
            r15 = 4;
            goto L6
        }

        private final void c(kshark.n r5, int r6) {
            int r0 = 1;
            if (1 > r6) goto L7;
        L4:
            byte[] r1 = this.l;
            int r2 = this.m;
            this.m = r2 + 1;
            r1[r2] = r5.d();
            if (r0 == r6) goto L9;
            r0 = r0 + 1;
            goto L4
        L9:
            return;
        }

        private final short d() {
            byte[] r0 = this.l;
            int r1 = this.m;
            return (short) ((r0[r1 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r0[r1 - 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
        }

        @Override // kshark.t
        public void a(@NotNull HprofRecordTag r18, long r19, @NotNull kshark.n r21) {
            Intrinsics.checkNotNullParameter(r18, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r21, "reader");
            switch(C2808a.a[r18.ordinal()]) {
                case 1: goto L77;
                case 2: goto L76;
                case 3: goto L73;
                case 4: goto L70;
                case 5: goto L67;
                case 6: goto L64;
                case 7: goto L61;
                case 8: goto L58;
                case 9: goto L55;
                case 10: goto L52;
                case 11: goto L49;
                case 12: goto L46;
                case 13: goto L43;
                case 14: goto L40;
                case 15: goto L37;
                case 16: goto L34;
                case 17: goto L31;
                case 18: goto L28;
                case 19: goto L9;
                case 20: goto L7;
                case 21: goto L6;
                case 22: goto L5;
                default: goto L103;
            };
        L5:
            long r2 = r21.a();
            long r4 = r21.o();
            r21.U(PrimitiveType.INT.getByteSize());
            int r6 = r21.r();
            PrimitiveType r7 = (PrimitiveType) j0.i(PrimitiveType.Companion.b(), Integer.valueOf(r21.N()));
            r21.U(r6 * r7.getByteSize());
            long r8 = r21.a() - r2;
            o.a r1 = this.q.i(r4);
            r1.e(r2, this.h);
            r1.a((byte) r7.ordinal());
            int r3 = this.e;
        L8:
            r1.e(r8, r3);
            return;
        L6:
            long r5 = r21.a();
            long r9 = r21.o();
            r21.U(PrimitiveType.INT.getByteSize());
            int r10 = r21.r();
            long r11 = r21.o();
            r21.U(this.g * r10);
            long r12 = r21.a() - r5;
            o.a r13 = this.p.i(r9);
            r13.e(r5, this.h);
            r13.b(r11);
            r13.e(r12, this.d);
            return;
        L7:
            long r14 = r21.a();
            long r15 = r21.o();
            r21.U(PrimitiveType.INT.getByteSize());
            long r16 = r21.o();
            r21.U(r21.r());
            r8 = r21.a() - r14;
            r1 = this.o.i(r15);
            r1.e(r14, this.h);
            r1.b(r16);
            r3 = this.c;
            goto L8
        L9:
            long r17 = r21.a();
            long r20 = r21.o();
            r21.U(PrimitiveType.INT.getByteSize());
            long r22 = r21.o();
            r21.U(this.g * 5);
            int r23 = r21.r();
            r21.W();
            int r24 = this.m;
            long r110 = r21.a();
            int r111 = 2;
            c(r21, 2);
            int r112 = d() & 65535;
            int r113 = 0;
        L11:
            if (r113 >= r112) goto L17;
            c(r21, this.g);
            c(r21, 1);
            int r114 = r112;
            int r115 = this.l[this.m - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (r115 != 2) goto L15;
            int r116 = this.g;
        L16:
            c(r21, r116);
            r113 = r113 + 1;
            r112 = r114;
            r111 = 2;
            goto L11
        L15:
            r116 = ((Number) j0.i(PrimitiveType.Companion.a(), Integer.valueOf(r115))).intValue();
            goto L16
        L17:
            c(r21, r111);
            int r117 = d() & 65535;
            int r118 = 0;
        L18:
            if (r118 >= r117) goto L20;
            c(r21, this.g);
            c(r21, 1);
            r118 = r118 + 1;
            goto L18
        L20:
            int r119 = (int) (r21.a() - r110);
            long r120 = r21.a() - r17;
            o.a r25 = this.n.i(r20);
            r25.e(r17, this.h);
            r25.b(r22);
            r25.c(r23);
            r25.e(r120, this.b);
            r25.e(r24, this.i);
            int r26 = r24 + r119;
            if (r26 != this.m) goto L23;
            boolean r121 = true;
        L24:
            if (r121 == false) goto L27;
            return;
        L27:
            throw new IllegalArgumentException(("Expected " + this.m + " to have moved by " + r119 + " and be equal to " + r26).toString());
        L23:
            r121 = false;
            goto L24
        L28:
            kshark.e r27 = r21.M();
            if (r27.a() == 0) goto L85;
        L30:
            this.r.add(r27);
            return;
        L85:
            return;
        L31:
            r27 = r21.x();
            if (r27.a() != 0) goto L30;
            return;
        L34:
            r27 = r21.S();
            if (r27.a() != 0) goto L30;
            return;
        L37:
            r27 = r21.E();
            if (r27.a() != 0) goto L30;
            return;
        L40:
            r27 = r21.i();
            if (r27.a() != 0) goto L30;
            return;
        L43:
            r27 = r21.l();
            if (r27.a() != 0) goto L30;
            return;
        L46:
            r27 = r21.t();
            if (r27.a() != 0) goto L30;
            return;
        L49:
            r27 = r21.K();
            if (r27.a() != 0) goto L30;
            return;
        L52:
            r27 = r21.A();
            if (r27.a() != 0) goto L30;
            return;
        L55:
            r27 = r21.J();
            if (r27.a() != 0) goto L30;
            return;
        L58:
            r27 = r21.H();
            if (r27.a() != 0) goto L30;
            return;
        L61:
            r27 = r21.B();
            if (r27.a() != 0) goto L30;
            return;
        L64:
            r27 = r21.u();
            if (r27.a() != 0) goto L30;
            return;
        L67:
            r27 = r21.w();
            if (r27.a() != 0) goto L30;
            return;
        L70:
            r27 = r21.v();
            if (r27.a() != 0) goto L30;
            return;
        L73:
            r27 = r21.L();
            if (r27.a() != 0) goto L30;
            return;
        L76:
            PrimitiveType r28 = PrimitiveType.INT;
            r21.U(r28.getByteSize());
            long r29 = r21.o();
            r21.U(r28.getByteSize());
            this.k.q(r29, r21.o());
            return;
        L77:
            this.j.m(r21.o(), r21.Q(r19 - ((long) this.g)));
            return;
        }

        @NotNull
        public final HprofInMemoryIndex b(@Nullable u r25, @NotNull kshark.k r26) {
            Intrinsics.checkNotNullParameter(r26, "hprofHeader");
            if (this.m != this.l.length) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L14;
            SortedBytesMap r11 = this.o.k();
            SortedBytesMap r12 = this.p.k();
            SortedBytesMap r13 = this.q.k();
            SortedBytesMap r10 = this.n.k();
            int r7 = this.h;
            LongObjectScatterMap<String> r8 = this.j;
            LongLongScatterMap r9 = this.k;
            List<kshark.e> r14 = this.r;
            int r3 = this.b;
            int r15 = this.c;
            int r6 = this.d;
            int r4 = this.e;
            if (r26.d() == HprofVersion.ANDROID) goto L10;
            boolean r20 = true;
        L12:
            return new HprofInMemoryIndex(r7, r8, r9, r10, r11, r12, r13, r14, r25, r3, r15, r6, r4, r20, new d(this.g, this.l), this.i, null);
        L10:
            r20 = false;
            goto L12
        L14:
            throw new IllegalArgumentException(("Read " + this.m + " into fields bytes instead of expected " + this.l.length).toString());
        L5:
            r1 = false;
            goto L6
        }
    }

    @Metadata
    public static final class b {

        @Metadata
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[HprofRecordTag.values().length];
                r0[HprofRecordTag.CLASS_DUMP.ordinal()] = 1;
                r0[HprofRecordTag.INSTANCE_DUMP.ordinal()] = 2;
                r0[HprofRecordTag.OBJECT_ARRAY_DUMP.ordinal()] = 3;
                r0[HprofRecordTag.PRIMITIVE_ARRAY_DUMP.ordinal()] = 4;
                a = r0;
            }
        }

        /* JADX INFO: renamed from: kshark.internal.HprofInMemoryIndex$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C2809b implements t {
            final /* synthetic */ Ref$IntRef b;
            final /* synthetic */ Ref$LongRef c;
            final /* synthetic */ Ref$IntRef d;
            final /* synthetic */ Ref$IntRef e;
            final /* synthetic */ Ref$LongRef f;
            final /* synthetic */ Ref$IntRef g;
            final /* synthetic */ Ref$LongRef h;
            final /* synthetic */ Ref$IntRef i;
            final /* synthetic */ Ref$LongRef j;

            public C2809b(Ref$IntRef r1, Ref$LongRef r2, Ref$IntRef r3, Ref$IntRef r4, Ref$LongRef r5, Ref$IntRef r6, Ref$LongRef r7, Ref$IntRef r8, Ref$LongRef r9) {
                this.b = r1;
                this.c = r2;
                this.d = r3;
                this.e = r4;
                this.f = r5;
                this.g = r6;
                this.h = r7;
                this.i = r8;
                this.j = r9;
            }

            @Override // kshark.t
            public void a(@NotNull HprofRecordTag r7, long r8, @NotNull kshark.n r10) {
                Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r10, "reader");
                long r9 = r10.a();
                int r11 = a.a[r7.ordinal()];
                if (r11 != 1) goto L5;
                this.b.element++;
                r10.Y();
                long r0 = r10.a();
                r10.a0();
                r10.X();
                Ref$LongRef r12 = this.c;
                r12.element = Math.max(r12.element, r10.a() - r9);
                this.d.element += (int) (r10.a() - r0);
                return;
            L5:
                if (r11 != 2) goto L7;
                this.e.element++;
                r10.c0();
                Ref$LongRef r13 = this.f;
            L14:
                r13.element = Math.max(r13.element, r10.a() - r9);
                return;
            L7:
                if (r11 != 3) goto L9;
                this.g.element++;
                r10.d0();
                r13 = this.h;
                goto L14
            L9:
                if (r11 != 4) goto L18;
                this.i.element++;
                r10.e0();
                r13 = this.j;
                goto L14
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ int a(b r0, long r1) {
            return r0.b(r1);
        }

        private final int b(long r5) {
            int r0 = 0;
        L4:
            if (r5 == 0) goto L6;
            r5 = r5 >> 8;
            r0 = r0 + 1;
            goto L4
        L6:
            return r0;
        }

        @NotNull
        public final HprofInMemoryIndex c(@NotNull a0 r41, @NotNull kshark.k r42, @Nullable u r43, @NotNull Set<? extends HprofRecordTag> r44) {
            Intrinsics.checkNotNullParameter(r41, "reader");
            Intrinsics.checkNotNullParameter(r42, "hprofHeader");
            Intrinsics.checkNotNullParameter(r44, "indexedGcRootTags");
            Ref$LongRef r4 = new Ref$LongRef();
            Ref$LongRef r15 = new Ref$LongRef();
            Ref$LongRef r14 = new Ref$LongRef();
            Ref$LongRef r13 = new Ref$LongRef();
            Ref$IntRef r12 = new Ref$IntRef();
            Ref$IntRef r11 = new Ref$IntRef();
            Ref$IntRef r10 = new Ref$IntRef();
            Ref$IntRef r9 = new Ref$IntRef();
            Ref$IntRef r8 = new Ref$IntRef();
            HprofRecordTag r7 = HprofRecordTag.CLASS_DUMP;
            HprofRecordTag r6 = HprofRecordTag.INSTANCE_DUMP;
            HprofRecordTag r5 = HprofRecordTag.OBJECT_ARRAY_DUMP;
            HprofRecordTag r2 = HprofRecordTag.PRIMITIVE_ARRAY_DUMP;
            Set<? extends HprofRecordTag> r3 = EnumSet.of(r7, r6, r5, r2);
            Intrinsics.checkNotNullExpressionValue(r3, "of(CLASS_DUMP, INSTANCE_…MP, PRIMITIVE_ARRAY_DUMP)");
            t.a r16 = t.a;
            long r29 = r41.a(r3, new C2809b(r12, r4, r8, r11, r15, r10, r14, r9, r13));
            int r35 = b(r4.element);
            int r36 = b(r15.element);
            int r37 = b(r14.element);
            int r38 = b(r13.element);
            if (r42.b() != 8) goto L5;
            boolean r28 = true;
        L6:
            a r17 = new a(r28, r29, r26.element, r11.element, r10.element, r9.element, r35, r36, r37, r38, r8.element);
            EnumSet r18 = EnumSet.of(HprofRecordTag.STRING_IN_UTF8, new HprofRecordTag[]{HprofRecordTag.LOAD_CLASS, r7, r6, r5, r2});
            Intrinsics.checkNotNullExpressionValue(r18, "of(\n        STRING_IN_UT…MITIVE_ARRAY_DUMP\n      )");
            r41.a(s0.j(r18, r.n0(HprofRecordTag.Companion.a(), r44)), r17);
            z.a r1 = z.a.a();
            if (r1 == null) goto L11;
            r1.a("classCount:" + r12.element + " instanceCount:" + r11.element + " objectArrayCount:" + r10.element + " primitiveArrayCount:" + r9.element);
        L11:
            return r17.b(r43, r42);
        L5:
            r28 = false;
            goto L6
        }
    }

    static {
        p = new b(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private HprofInMemoryIndex(int r3, LongObjectScatterMap<String> r4, LongLongScatterMap r5, SortedBytesMap r6, SortedBytesMap r7, SortedBytesMap r8, SortedBytesMap r9, List<? extends kshark.e> r10, u r11, int r12, int r13, int r14, int r15, boolean r16, d r17, int r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r12;
        this.j = r13;
        this.k = r14;
        this.l = r15;
        this.m = r16;
        this.n = r17;
        this.o = r18;
    }

    public /* synthetic */ HprofInMemoryIndex(int r1, LongObjectScatterMap r2, LongLongScatterMap r3, SortedBytesMap r4, SortedBytesMap r5, SortedBytesMap r6, SortedBytesMap r7, List r8, u r9, int r10, int r11, int r12, int r13, boolean r14, d r15, int r16, DefaultConstructorMarker r17) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    }

    public static final /* synthetic */ int a(HprofInMemoryIndex r0) {
        return r0.j;
    }

    public static final /* synthetic */ int b(HprofInMemoryIndex r0) {
        return r0.k;
    }

    public static final /* synthetic */ int c(HprofInMemoryIndex r0) {
        return r0.l;
    }

    public static final /* synthetic */ int d(HprofInMemoryIndex r0) {
        return r0.a;
    }

    public static final /* synthetic */ h.a e(HprofInMemoryIndex r0, kshark.internal.b r1) {
        return r0.t(r1);
    }

    private final String n(long r4) {
        String r0 = this.b.h(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalArgumentException("Hprof string " + r4 + " not in cache");
    }

    private final h.a t(kshark.internal.b r11) {
        return new h.a(r11.e(this.a), r11.b(), r11.c(), r11.e(this.i), (int) r11.e(this.o));
    }

    @Nullable
    public final Long f(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "className");
        if (this.m == false) goto L5;
        r8 = kotlin.text.h.I(r8, '.', '/', false, 4, null);
    L5:
        Iterator<kshark.internal.hppc.d<String>> r0 = this.b.g().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        kshark.internal.hppc.d<String> r1 = r0.next();
        if (Intrinsics.c(r1.b(), r8) == false) goto L7;
    L12:
        kshark.internal.hppc.d<String> r2 = r1;
        if (r2 == null) goto L15;
        Long r9 = Long.valueOf(r2.a());
    L16:
        if (r9 == null) goto L39;
        long r3 = r9.longValue();
        Iterator<kshark.internal.hppc.c> r10 = this.c.g().iterator();
    L19:
        if (r10.hasNext() == false) goto L26;
        kshark.internal.hppc.c r4 = r10.next();
        if (r4.b() != r3) goto L23;
        boolean r5 = true;
    L24:
        if (r5 == false) goto L19;
    L27:
        kshark.internal.hppc.c r6 = r4;
        if (r6 != null) goto L30;
        return null;
    L30:
        return Long.valueOf(r6.a());
    L23:
        r5 = false;
        goto L24
    L26:
        r4 = null;
        goto L27
    L39:
        return null;
    L15:
        r9 = null;
        goto L16
    L11:
        r1 = null;
        goto L12
    }

    @NotNull
    public final String g(long r7) {
        String r0 = n(this.c.i(r7));
        if (this.m == true) goto L5;
        return r0;
    L5:
        return kotlin.text.h.I(r0, '/', '.', false, 4, null);
    }

    @NotNull
    public final String h(long r1, long r3) {
        return n(r3);
    }

    @NotNull
    public final List<kshark.e> i() {
        return this.h;
    }

    public final int j() {
        return this.d.j();
    }

    @NotNull
    public final d k() {
        return this.n;
    }

    public final int l() {
        return this.e.j();
    }

    public final int m() {
        return this.f.j();
    }

    @NotNull
    public final Sequence<kshark.internal.hppc.d<h.b>> o() {
        return kotlin.sequences.k.x(this.e.g(), new HprofInMemoryIndex$indexedInstanceSequence$1(this));
    }

    @NotNull
    public final Sequence<kshark.internal.hppc.d<h.c>> p() {
        return kotlin.sequences.k.x(this.f.g(), new HprofInMemoryIndex$indexedObjectArraySequence$1(this));
    }

    @Nullable
    public final kshark.internal.hppc.b<h> q(long r9) {
        int r0 = this.d.k(r9);
        if (r0 >= 0) goto L5;
        int r1 = this.e.k(r9);
        if (r1 < 0) goto L10;
        kshark.internal.b r10 = this.e.i(r1);
        return kshark.internal.hppc.f.a(this.d.j() + r1, new h.b(r10.e(this.a), r10.b(), r10.e(this.j)));
    L10:
        int r2 = this.f.k(r9);
        if (r2 < 0) goto L14;
        kshark.internal.b r11 = this.f.i(r2);
        return kshark.internal.hppc.f.a((this.d.j() + this.e.j()) + r2, new h.c(r11.e(this.a), r11.b(), r11.e(this.k)));
    L14:
        int r12 = this.g.k(r9);
        if (r12 < 0) goto L18;
        kshark.internal.b r13 = this.g.i(r12);
        return kshark.internal.hppc.f.a(((this.d.j() + this.e.j()) + r12) + this.g.j(), new h.d(r13.e(this.a), PrimitiveType.values()[r13.a()], r13.e(this.l)));
    L18:
        return null;
    L5:
        return kshark.internal.hppc.f.a(r0, t(this.d.i(r0)));
    }

    @NotNull
    public final Sequence<kshark.internal.hppc.d<h.d>> r() {
        return kotlin.sequences.k.x(this.g.g(), new HprofInMemoryIndex$indexedPrimitiveArraySequence$1(this));
    }

    public final boolean s(long r3) {
        if (this.d.h(r3) == null) goto L6;
        return true;
    L6:
        if (this.e.h(r3) == null) goto L9;
        return true;
    L9:
        if (this.f.h(r3) == null) goto L12;
        return true;
    L12:
        if (this.g.h(r3) == null) goto L14;
        return true;
    L14:
        return false;
    }
}
