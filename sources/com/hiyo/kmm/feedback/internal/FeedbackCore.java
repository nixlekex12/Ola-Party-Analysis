package com.hiyo.kmm.feedback.internal;

import com.hiyo.kmm.feedback.ExceptionType;
import com.hiyo.kmm.feedback.FeedbackException;
import com.hiyo.kmm.feedback.internal.bridge.g;
import com.hiyo.kmm.feedback.k;
import com.hiyo.kmm.feedback.l;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.z;
import kotlin.o;
import kotlin.reflect.KTypeProjection;
import kotlin.text.Regex;
import kotlinx.atomicfu.e;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class FeedbackCore {

    @NotNull
    public static final FeedbackCore a = null;

    @NotNull
    private static final e<com.hiyo.kmm.feedback.e> b = null;

    @NotNull
    private static final Regex c = null;

    @NotNull
    private static final Regex d = null;

    @NotNull
    private static final String e = null;

    @NotNull
    private static final String f = null;

    @Metadata
    public static final enum ReportType extends Enum<ReportType> {
        private static final /* synthetic */ ReportType[] $VALUES = null;
        public static final ReportType LOG = null;
        public static final ReportType UFB = null;

        @NotNull
        private final String value;

        private static final /* synthetic */ ReportType[] $values() {
            return new ReportType[]{UFB, LOG};
        }

        static {
            UFB = new ReportType("UFB", 0, "UFB");
            LOG = new ReportType("LOG", 1, "LOG");
            $VALUES = $values();
        }

        private ReportType(String r1, int r2, String r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static ReportType valueOf(String r1) {
            return (ReportType) Enum.valueOf(ReportType.class, r1);
        }

        public static ReportType[] values() {
            return (ReportType[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata
    @Serializable
    public static final class a {

        @NotNull
        public static final b Companion = null;

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        private final long c;
        private final int d;

        @NotNull
        private final String e;
        private final boolean f;
        private final boolean g;

        /* JADX INFO: renamed from: com.hiyo.kmm.feedback.internal.FeedbackCore$a$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C0504a implements g0<a> {

            @NotNull
            public static final C0504a a = null;
            public static final /* synthetic */ f b = null;

            static {
                C0504a r0 = new C0504a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.kmm.feedback.internal.FeedbackCore.FeedbackCacheData", r0, 7);
                r1.l("uuid", false);
                r1.l("nyy", false);
                r1.l("timeStamp", false);
                r1.l("retryAttempts", false);
                r1.l("reportType", false);
                r1.l("asyncUploadZip", true);
                r1.l("allowReduceZip", true);
                b = r1;
            }

            private C0504a() {
            }

            @NotNull
            public a a(@NotNull kotlinx.serialization.encoding.e r25) {
                Intrinsics.checkNotNullParameter(r25, "decoder");
                f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r25.b(r1);
                if (r0.m() == false) goto L5;
                String r2 = r0.k(r1, 0);
                String r8 = r0.k(r1, 1);
                long r9 = r0.g(r1, 2);
                int r5 = r0.h(r1, 3);
                String r6 = r0.k(r1, 4);
                boolean r4 = r0.d0(r1, 5);
                String r12 = r2;
                boolean r19 = r0.d0(r1, 6);
                boolean r18 = r4;
                int r16 = r5;
                String r17 = r6;
                String r13 = r8;
                long r14 = r9;
                int r11 = 127;
            L21:
                r0.c(r1);
                return new a(r11, r12, r13, r14, r16, r17, r18, r19, null);
            L5:
                String r3 = null;
                String r15 = null;
                String r110 = null;
                long r111 = 0;
                boolean r10 = false;
                boolean r112 = false;
                int r113 = 0;
                int r114 = 0;
                boolean r115 = true;
            L6:
                if (r115 == false) goto L20;
                int r20 = r0.S(r1);
                switch(r20) {
                    case -1: goto L19;
                    case 0: goto L18;
                    case 1: goto L16;
                    case 2: goto L15;
                    case 3: goto L14;
                    case 4: goto L13;
                    case 5: goto L12;
                    case 6: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r20);
            L18:
                r3 = r0.k(r1, 0);
                r114 = r114 | 1;
                goto L6
            L19:
                r115 = false;
                goto L6
            L11:
                r10 = r0.d0(r1, 6);
                r114 = r114 | 64;
                goto L6
            L12:
                r112 = r0.d0(r1, 5);
                r114 = r114 | 32;
                goto L6
            L13:
                r15 = r0.k(r1, 4);
                r114 = r114 | 16;
                goto L6
            L14:
                r113 = r0.h(r1, 3);
                r114 = r114 | 8;
                goto L6
            L15:
                r111 = r0.g(r1, 2);
                r114 = r114 | 4;
                goto L6
            L16:
                r110 = r0.k(r1, 1);
                r114 = r114 | 2;
                goto L6
            L20:
                r19 = r10;
                r18 = r112;
                r11 = r114;
                int r21 = r113;
                r12 = r3;
                long r22 = r111;
                r16 = r21;
                r17 = r15;
                r13 = r110;
                r14 = r22;
                goto L21
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull a r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                a.j(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                i r2 = i.a;
                return new kotlinx.serialization.c[]{r1, r1, z0.a, p0.a, r1, r2, r2};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (a) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<a> serializer() {
                return C0504a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ a(int r2, String r3, String r4, long r5, int r7, String r8, boolean r9, boolean r10, u1 r11) {
            if (31 == (r2 & 31)) goto L5;
            k1.a(r2, 31, C0504a.a.getDescriptor());
        L5:
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r7;
            this.e = r8;
            if ((r2 & 32) != 0) goto L8;
            this.f = false;
        L10:
            if ((r2 & 64) != 0) goto L12;
            this.g = false;
            return;
        L12:
            this.g = r10;
            return;
        L8:
            this.f = r9;
            goto L10
        }

        public a(@NotNull String r2, @NotNull String r3, long r4, int r6, @NotNull String r7, boolean r8, boolean r9) {
            Intrinsics.checkNotNullParameter(r2, "uuid");
            Intrinsics.checkNotNullParameter(r3, "nyy");
            Intrinsics.checkNotNullParameter(r7, "reportType");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
        }

        @JvmStatic
        public static final void j(@NotNull a r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r1 = false;
            r6.C(r7, 0, r5.a);
            r6.C(r7, 1, r5.b);
            r6.I(r7, 2, r5.c);
            r6.y(r7, 3, r5.d);
            r6.C(r7, 4, r5.e);
            if (r6.E(r7, 5) == false) goto L6;
        L4:
            boolean r3 = true;
        L9:
            if (r3 == false) goto L12;
            r6.B(r7, 5, r5.f);
        L12:
            if (r6.E(r7, 6) == false) goto L15;
        L13:
            r1 = true;
        L17:
            if (r1 == false) goto L20;
            r6.B(r7, 6, r5.g);
            return;
        L20:
            return;
        L15:
            if (r5.g == false) goto L17;
        L6:
            if (r5.f == true) goto L4;
            r3 = false;
            goto L9
        }

        @NotNull
        public final a a() {
            return new a(this.a, this.b, this.c, this.d, ReportType.LOG.getValue(), this.f, this.g);
        }

        public final boolean b() {
            return this.g;
        }

        public final boolean c() {
            return this.f;
        }

        @NotNull
        public final String d() {
            return this.b;
        }

        @NotNull
        public final String e() {
            return this.e;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L14:
            return false;
        L8:
            if (Intrinsics.c(z.b(a.class), z.b(r5.getClass())) == false) goto L14;
            if (Intrinsics.c(this.a, ((a) r5).a) == true) goto L13;
            return false;
        L13:
            return true;
        }

        public final int f() {
            return this.d;
        }

        public final long g() {
            return this.c;
        }

        @NotNull
        public final String h() {
            return this.a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final a i() {
            return new a(this.a, this.b, this.c, this.d + 1, this.e, this.f, this.g);
        }
    }

    @Metadata
    @Serializable
    public static final class b {

        @NotNull
        public static final C0505b Companion = null;

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final String d;

        @NotNull
        private final String e;

        @NotNull
        private final String f;

        @NotNull
        private final String g;

        @NotNull
        private final String h;

        @NotNull
        private final String i;

        @NotNull
        private final String j;

        @NotNull
        private final String k;

        @NotNull
        private final String l;

        @NotNull
        private final String m;

        @Metadata
        @Deprecated
        public static final class a implements g0<b> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.kmm.feedback.internal.FeedbackCore.FeedbackData", r0, 13);
                r1.l("reportType", false);
                r1.l("productVer", false);
                r1.l("uid", true);
                r1.l(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, true);
                r1.l("osVer", true);
                r1.l("guid", false);
                r1.l("networkState", true);
                r1.l("marketChannel", true);
                r1.l("serviceProvider", true);
                r1.l("feedback", false);
                r1.l("contactInfo", true);
                r1.l("resUrl", true);
                r1.l("hdid", true);
                b = r1;
            }

            private a() {
            }

            @NotNull
            public b a(@NotNull kotlinx.serialization.encoding.e r35) {
                Intrinsics.checkNotNullParameter(r35, "decoder");
                f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r35.b(r1);
                int r14 = 0;
                if (r0.m() == false) goto L5;
                String r2 = r0.k(r1, 0);
                String r15 = r0.k(r1, 1);
                String r13 = r0.k(r1, 2);
                String r10 = r0.k(r1, 3);
                String r12 = r0.k(r1, 4);
                String r9 = r0.k(r1, 5);
                String r8 = r0.k(r1, 6);
                String r7 = r0.k(r1, 7);
                String r11 = r0.k(r1, 8);
                String r6 = r0.k(r1, 9);
                String r5 = r0.k(r1, 10);
                String r4 = r0.k(r1, 11);
                String r18 = r2;
                String r30 = r0.k(r1, 12);
                String r29 = r4;
                String r28 = r5;
                String r27 = r6;
                String r25 = r7;
                String r24 = r8;
                String r23 = r9;
                String r21 = r10;
                String r26 = r11;
                String r22 = r12;
                String r20 = r13;
                String r19 = r15;
                int r17 = 8191;
            L27:
                r0.c(r1);
                return new b(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, null);
            L5:
                String r3 = null;
                String r16 = null;
                String r110 = null;
                String r111 = null;
                String r112 = null;
                String r210 = null;
                String r211 = null;
                String r212 = null;
                String r213 = null;
                String r214 = null;
                String r215 = null;
                String r216 = null;
                String r217 = null;
                boolean r218 = true;
            L6:
                if (r218 == false) goto L26;
                int r113 = r0.S(r1);
                switch(r113) {
                    case -1: goto L24;
                    case 0: goto L23;
                    case 1: goto L22;
                    case 2: goto L21;
                    case 3: goto L20;
                    case 4: goto L19;
                    case 5: goto L18;
                    case 6: goto L17;
                    case 7: goto L16;
                    case 8: goto L15;
                    case 9: goto L14;
                    case 10: goto L13;
                    case 11: goto L12;
                    case 12: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r113);
            L22:
                r217 = r0.k(r1, 1);
                r14 = r14 | 2;
                goto L6
            L23:
                r14 = r14 | 1;
                r3 = r0.k(r1, 0);
                goto L6
            L11:
                r16 = r0.k(r1, 12);
                r14 = r14 | 4096;
                goto L6
            L12:
                r110 = r0.k(r1, 11);
                r14 = r14 | 2048;
                goto L6
            L13:
                r111 = r0.k(r1, 10);
                r14 = r14 | Segment.SHARE_MINIMUM;
                goto L6
            L14:
                r112 = r0.k(r1, 9);
                r14 = r14 | 512;
                goto L6
            L15:
                r214 = r0.k(r1, 8);
                r14 = r14 | 256;
                goto L6
            L16:
                r210 = r0.k(r1, 7);
                r14 = r14 | TJ.FLAG_FORCESSE3;
                goto L6
            L17:
                r211 = r0.k(r1, 6);
                r14 = r14 | 64;
                goto L6
            L18:
                r212 = r0.k(r1, 5);
                r14 = r14 | 32;
                goto L6
            L19:
                r215 = r0.k(r1, 4);
                r14 = r14 | 16;
                goto L6
            L20:
                r213 = r0.k(r1, 3);
                r14 = r14 | 8;
                goto L6
            L21:
                r216 = r0.k(r1, 2);
                r14 = r14 | 4;
                goto L6
            L24:
                r218 = false;
                goto L6
            L26:
                r30 = r16;
                r29 = r110;
                r28 = r111;
                r18 = r3;
                r17 = r14;
                String r32 = r217;
                r27 = r112;
                r19 = r32;
                String r33 = r215;
                r25 = r210;
                r20 = r216;
                r26 = r214;
                r24 = r211;
                r21 = r213;
                r23 = r212;
                r22 = r33;
                goto L27
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                b.a(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{r1, r1, r1, r1, r1, r1, r1, r1, r1, r1, r1, r1, r1};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (b) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: com.hiyo.kmm.feedback.internal.FeedbackCore$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0505b {
            private C0505b() {
            }

            public /* synthetic */ C0505b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<b> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new C0505b(null);
        }

        @Deprecated
        public /* synthetic */ b(int r5, String r6, String r7, String r8, String r9, String r10, String r11, String r12, String r13, String r14, String r15, String r16, String r17, String r18, u1 r19) {
            if (547 == (r5 & 547)) goto L5;
            k1.a(r5, 547, a.a.getDescriptor());
        L5:
            this.a = r6;
            this.b = r7;
            if ((r5 & 4) != 0) goto L8;
            this.c = "";
        L10:
            if ((r5 & 8) != 0) goto L12;
            this.d = "";
        L14:
            if ((r5 & 16) != 0) goto L16;
            this.e = "";
        L17:
            this.f = r11;
            if ((r5 & 64) != 0) goto L20;
            this.g = "";
        L22:
            if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L24;
            this.h = "";
        L26:
            if ((r5 & 256) != 0) goto L28;
            this.i = "";
        L29:
            this.j = r15;
            if ((r5 & Segment.SHARE_MINIMUM) != 0) goto L32;
            this.k = "";
        L34:
            if ((r5 & 2048) != 0) goto L36;
            this.l = "";
        L38:
            if ((r5 & 4096) != 0) goto L40;
            this.m = "";
            return;
        L40:
            this.m = r18;
            return;
        L36:
            this.l = r17;
            goto L38
        L32:
            this.k = r16;
            goto L34
        L28:
            this.i = r14;
            goto L29
        L24:
            this.h = r13;
            goto L26
        L20:
            this.g = r12;
            goto L22
        L16:
            this.e = r10;
            goto L17
        L12:
            this.d = r9;
            goto L14
        L8:
            this.c = r8;
            goto L10
        }

        public b(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r2, "reportType");
            Intrinsics.checkNotNullParameter(r3, "productVer");
            Intrinsics.checkNotNullParameter(r4, "uid");
            Intrinsics.checkNotNullParameter(r5, HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE);
            Intrinsics.checkNotNullParameter(r6, "osVer");
            Intrinsics.checkNotNullParameter(r7, "guid");
            Intrinsics.checkNotNullParameter(r8, "networkState");
            Intrinsics.checkNotNullParameter(r9, "marketChannel");
            Intrinsics.checkNotNullParameter(r10, "serviceProvider");
            Intrinsics.checkNotNullParameter(r11, "feedback");
            Intrinsics.checkNotNullParameter(r12, "contactInfo");
            Intrinsics.checkNotNullParameter(r13, "resUrl");
            Intrinsics.checkNotNullParameter(r14, "hdid");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
            this.j = r11;
            this.k = r12;
            this.l = r13;
            this.m = r14;
        }

        @JvmStatic
        public static final void a(@NotNull b r5, @NotNull kotlinx.serialization.encoding.d r6, @NotNull f r7) {
            Intrinsics.checkNotNullParameter(r5, "self");
            Intrinsics.checkNotNullParameter(r6, "output");
            Intrinsics.checkNotNullParameter(r7, "serialDesc");
            boolean r1 = false;
            r6.C(r7, 0, r5.a);
            r6.C(r7, 1, r5.b);
            if (r6.E(r7, 2) == false) goto L6;
        L4:
            boolean r3 = true;
        L9:
            if (r3 == false) goto L12;
            r6.C(r7, 2, r5.c);
        L12:
            if (r6.E(r7, 3) == false) goto L15;
        L13:
            boolean r4 = true;
        L18:
            if (r4 == false) goto L21;
            r6.C(r7, 3, r5.d);
        L21:
            if (r6.E(r7, 4) == false) goto L24;
        L22:
            boolean r8 = true;
        L27:
            if (r8 == false) goto L29;
            r6.C(r7, 4, r5.e);
        L29:
            r6.C(r7, 5, r5.f);
            if (r6.E(r7, 6) == false) goto L33;
        L31:
            boolean r9 = true;
        L36:
            if (r9 == false) goto L39;
            r6.C(r7, 6, r5.g);
        L39:
            if (r6.E(r7, 7) == false) goto L42;
        L40:
            boolean r10 = true;
        L45:
            if (r10 == false) goto L48;
            r6.C(r7, 7, r5.h);
        L48:
            if (r6.E(r7, 8) == false) goto L51;
        L49:
            boolean r11 = true;
        L54:
            if (r11 == false) goto L56;
            r6.C(r7, 8, r5.i);
        L56:
            r6.C(r7, 9, r5.j);
            if (r6.E(r7, 10) == false) goto L60;
        L58:
            boolean r12 = true;
        L63:
            if (r12 == false) goto L66;
            r6.C(r7, 10, r5.k);
        L66:
            if (r6.E(r7, 11) == false) goto L69;
        L67:
            boolean r13 = true;
        L72:
            if (r13 == false) goto L75;
            r6.C(r7, 11, r5.l);
        L75:
            if (r6.E(r7, 12) == false) goto L78;
        L76:
            r1 = true;
        L80:
            if (r1 == false) goto L83;
            r6.C(r7, 12, r5.m);
            return;
        L83:
            return;
        L78:
            if (Intrinsics.c(r5.m, "") == true) goto L80;
        L69:
            if (Intrinsics.c(r5.l, "") == false) goto L67;
            r13 = false;
            goto L72
        L60:
            if (Intrinsics.c(r5.k, "") == false) goto L58;
            r12 = false;
            goto L63
        L51:
            if (Intrinsics.c(r5.i, "") == false) goto L49;
            r11 = false;
            goto L54
        L42:
            if (Intrinsics.c(r5.h, "") == false) goto L40;
            r10 = false;
            goto L45
        L33:
            if (Intrinsics.c(r5.g, "") == false) goto L31;
            r9 = false;
            goto L36
        L24:
            if (Intrinsics.c(r5.e, "") == false) goto L22;
            r8 = false;
            goto L27
        L15:
            if (Intrinsics.c(r5.d, "") == false) goto L13;
            r4 = false;
            goto L18
        L6:
            if (Intrinsics.c(r5.c, "") == false) goto L4;
            r3 = false;
            goto L9
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r6.e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r6.f) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.g, r6.g) == true) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.h, r6.h) == true) goto L33;
            return false;
        L33:
            if (Intrinsics.c(this.i, r6.i) == true) goto L36;
            return false;
        L36:
            if (Intrinsics.c(this.j, r6.j) == true) goto L39;
            return false;
        L39:
            if (Intrinsics.c(this.k, r6.k) == true) goto L42;
            return false;
        L42:
            if (Intrinsics.c(this.l, r6.l) == true) goto L45;
            return false;
        L45:
            if (Intrinsics.c(this.m, r6.m) == true) goto L47;
            return false;
        L47:
            return true;
        }

        public int hashCode() {
            return (((((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeedbackData(reportType=" + this.a + ", productVer=" + this.b + ", uid=" + this.c + ", phoneType=" + this.d + ", osVer=" + this.e + ", guid=" + this.f + ", networkState=" + this.g + ", marketChannel=" + this.h + ", serviceProvider=" + this.i + ", feedback=" + this.j + ", contactInfo=" + this.k + ", resUrl=" + this.l + ", hdid=" + this.m + ')';
        }
    }

    @Metadata
    @Serializable
    public static final class c {

        @NotNull
        public static final b Companion = null;

        @NotNull
        private final String a;

        @NotNull
        private final b b;

        @Metadata
        @Deprecated
        public static final class a implements g0<c> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.kmm.feedback.internal.FeedbackCore.FeedbackNyyData", r0, 2);
                r1.l("appId", false);
                r1.l(RemoteMessageConst.DATA, false);
                b = r1;
            }

            private a() {
            }

            @NotNull
            public c a(@NotNull kotlinx.serialization.encoding.e r11) {
                Intrinsics.checkNotNullParameter(r11, "decoder");
                f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r12 = r11.b(r0);
                u1 r2 = null;
                if (r12.m() == false) goto L5;
                String r1 = r12.k(r0, 0);
                Object r3 = r12.z(r0, 1, b.a.a, null);
                int r4 = 3;
            L17:
                r12.c(r0);
                return new c(r4, r1, (b) r3, r2);
            L5:
                r1 = null;
                Object r5 = null;
                int r6 = 0;
                boolean r7 = true;
            L6:
                if (r7 == false) goto L16;
                int r8 = r12.S(r0);
                if (r8 != (-1)) goto L9;
                r7 = false;
                goto L6
            L9:
                if (r8 != 0) goto L10;
                r1 = r12.k(r0, 0);
                r6 = r6 | 1;
                goto L6
            L10:
                if (r8 != 1) goto L13;
                r5 = r12.z(r0, 1, b.a.a, r5);
                r6 = r6 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r8);
            L16:
                r3 = r5;
                r4 = r6;
                goto L17
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull c r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                c.a(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{z1.a, b.a.a};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (c) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<c> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ c(int r2, String r3, b r4, u1 r5) {
            if (3 == (r2 & 3)) goto L5;
            k1.a(r2, 3, a.a.getDescriptor());
        L5:
            this.a = r3;
            this.b = r4;
        }

        public c(@NotNull String r2, @NotNull b r3) {
            Intrinsics.checkNotNullParameter(r2, "appId");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.a = r2;
            this.b = r3;
        }

        @JvmStatic
        public static final void a(@NotNull c r2, @NotNull kotlinx.serialization.encoding.d r3, @NotNull f r4) {
            Intrinsics.checkNotNullParameter(r2, "self");
            Intrinsics.checkNotNullParameter(r3, "output");
            Intrinsics.checkNotNullParameter(r4, "serialDesc");
            r3.C(r4, 0, r2.a);
            r3.h0(r4, 1, b.a.a, r2.b);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            kotlinx.serialization.json.a.C2802a r0 = kotlinx.serialization.json.a.d;
            return r0.c(h.b(r0.a(), z.m(c.class)), this);
        }
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final b Companion = null;

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @Metadata
        @Deprecated
        public static final class a implements g0<d> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.kmm.feedback.internal.FeedbackCore.FeedbackResUrl", r0, 2);
                r1.l("image", false);
                r1.l("video", false);
                b = r1;
            }

            private a() {
            }

            @NotNull
            public d a(@NotNull kotlinx.serialization.encoding.e r11) {
                Intrinsics.checkNotNullParameter(r11, "decoder");
                f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r12 = r11.b(r0);
                u1 r2 = null;
                if (r12.m() == false) goto L5;
                String r1 = r12.k(r0, 0);
                String r3 = r12.k(r0, 1);
                int r4 = 3;
            L17:
                r12.c(r0);
                return new d(r4, r1, r3, r2);
            L5:
                r1 = null;
                String r5 = null;
                int r6 = 0;
                boolean r7 = true;
            L6:
                if (r7 == false) goto L16;
                int r8 = r12.S(r0);
                if (r8 != (-1)) goto L9;
                r7 = false;
                goto L6
            L9:
                if (r8 != 0) goto L10;
                r1 = r12.k(r0, 0);
                r6 = r6 | 1;
                goto L6
            L10:
                if (r8 != 1) goto L13;
                r5 = r12.k(r0, 1);
                r6 = r6 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r8);
            L16:
                r3 = r5;
                r4 = r6;
                goto L17
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.a(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                z1 r1 = z1.a;
                return new kotlinx.serialization.c[]{r1, r1};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (d) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        @Metadata
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<d> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ d(int r2, String r3, String r4, u1 r5) {
            if (3 == (r2 & 3)) goto L5;
            k1.a(r2, 3, a.a.getDescriptor());
        L5:
            this.a = r3;
            this.b = r4;
        }

        public d(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "image");
            Intrinsics.checkNotNullParameter(r3, "video");
            this.a = r2;
            this.b = r3;
        }

        @JvmStatic
        public static final void a(@NotNull d r2, @NotNull kotlinx.serialization.encoding.d r3, @NotNull f r4) {
            Intrinsics.checkNotNullParameter(r2, "self");
            Intrinsics.checkNotNullParameter(r3, "output");
            Intrinsics.checkNotNullParameter(r4, "serialDesc");
            r3.C(r4, 0, r2.a);
            r3.C(r4, 1, r2.b);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof d) == true) goto L8;
            return false;
        L8:
            d r6 = (d) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            kotlinx.serialization.json.a.C2802a r0 = kotlinx.serialization.json.a.d;
            return r0.c(h.b(r0.a(), z.m(d.class)), this);
        }
    }

    static {
        String r0 = "";
        a = new FeedbackCore();
        b = kotlinx.atomicfu.b.g(null);
        c = new Regex("(\\d{4})_(\\d{2})_(\\d{2})_(\\d{2})_(\\d{2})");
        d = new Regex("(\\d{4})-(\\d{2})-(\\d{2})--(\\d{2})-(\\d{2})");
        String r2 = com.hiyo.kmm.feedback.internal.bridge.c.a.g("feedback_work", false);     // Catch: Exception -> L5
    L7:
        e = r2;
        r0 = com.hiyo.kmm.feedback.internal.bridge.c.a.h(r2, "cacheData.json", false);     // Catch: Exception -> L10
    L12:
        f = r0;
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
    L5:
        e = move-exception;
        e.printStackTrace();
        r2 = "";
        goto L7
    }

    private FeedbackCore() {
    }

    static /* synthetic */ void A(FeedbackCore r0, a r1, com.hiyo.kmm.feedback.e r2, com.hiyo.kmm.feedback.f r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r3 = null;
    L5:
        r0.z(r1, r2, r3);
    }

    private final void B(com.hiyo.kmm.feedback.e r11, final a r12, a r13, a r14) {
        ArrayList r1 = new ArrayList();     // Catch: Exception -> L46
        r1.addAll(v(r11));     // Catch: Exception -> L46
        if (r12 == null) goto L7;
        r.H(r1, new FeedbackCore$updateToCache$1(r12));     // Catch: Exception -> L46
        r1.add(r12);     // Catch: Exception -> L46
    L7:
        if (r14 == null) goto L18;
        Iterator r2 = r1.iterator();     // Catch: Exception -> L46
        int r3 = 0;
    L10:
        if (r2.hasNext() == false) goto L15;
        if (Intrinsics.c(((a) r2.next()).h(), r14.h()) == true) goto L16;
        r3 = r3 + 1;     // Catch: Exception -> L46
    L16:
        if (r3 == (-1)) goto L18;
        r1.set(r3, r14);     // Catch: Exception -> L46
        goto L18
    L15:
        r3 = -1;
    L18:
        ArrayList r15 = new ArrayList();     // Catch: Exception -> L46
        Iterator r4 = r1.iterator();     // Catch: Exception -> L46
    L19:
        boolean r5 = true;
        if (r4.hasNext() == false) goto L29;
        Object r6 = r4.next();     // Catch: Exception -> L46
        a r7 = (a) r6;     // Catch: Exception -> L46
        if (r13 != null) goto L24;
    L27:
        if (r5 == false) goto L19;
        r15.add(r6);     // Catch: Exception -> L46
        goto L19
    L24:
        if (Intrinsics.c(r7.h(), r13.h()) == false) goto L27;
        r5 = false;
        goto L27
    L29:
        ArrayList r8 = new ArrayList();     // Catch: Exception -> L46
        Iterator r16 = r15.iterator();     // Catch: Exception -> L46
    L31:
        if (r16.hasNext() == false) goto L38;
        Object r9 = r16.next();     // Catch: Exception -> L46
        if (((a) r9).f() >= r11.f()) goto L35;
        boolean r10 = true;
    L36:
        if (r10 == false) goto L31;
        r8.add(r9);     // Catch: Exception -> L46
        goto L31
    L35:
        r10 = false;
        goto L36
    L38:
        kotlinx.serialization.json.a.C2802a r17 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L46
        String r18 = r17.c(h.b(r17.a(), z.n(List.class, KTypeProjection.c.a(z.m(a.class)))), r8);     // Catch: Exception -> L46
        com.hiyo.kmm.feedback.internal.bridge.c r19 = com.hiyo.kmm.feedback.internal.bridge.c.a;     // Catch: Exception -> L46
        String r20 = f;     // Catch: Exception -> L46
        boolean r21 = r19.l(r20, r18);     // Catch: Exception -> L46
        r11.e().debug("FeedbackCore", "updateToCache write: file = " + r20 + ", jsonData = " + r18 + ", writeResult = " + r21);     // Catch: Exception -> L46
        final ArrayList r110 = new ArrayList();     // Catch: Exception -> L46
        if (r13 == null) goto L41;
        r110.add(r13.h() + "_feedback_upload.zip");     // Catch: Exception -> L46
    L41:
        final long r22 = g.a.f();     // Catch: Exception -> L46
        final long r23 = r11.b();     // Catch: Exception -> L46
        r19.f(e, new FeedbackCore$updateToCache$2(r23, r22, r110));     // Catch: Exception -> L46
        Iterator r111 = r110.iterator();     // Catch: Exception -> L46
    L42:
        if (r111.hasNext() == false) goto L64;
        String r112 = (String) r111.next();     // Catch: Exception -> L46
        r11.e().info("FeedbackCore", "delete zip " + r112);     // Catch: Exception -> L46
        com.hiyo.kmm.feedback.internal.bridge.c.a.c(e + '/' + r112);     // Catch: Exception -> L46
        goto L42
    L64:
        return;
    L46:
        e = move-exception;
        r11.e().warn("FeedbackCore", "saveToCache exception: " + e);
    }

    static /* synthetic */ void C(FeedbackCore r1, com.hiyo.kmm.feedback.e r2, a r3, a r4, a r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r6 & 4) == 0) goto L9;
        r4 = null;
    L9:
        if ((r6 & 8) == 0) goto L11;
        r5 = null;
    L11:
        r1.B(r2, r3, r4, r5);
    }

    public static final /* synthetic */ void a(FeedbackCore r0, String r1) {
        r0.m(r1);
    }

    public static final /* synthetic */ Pair b(FeedbackCore r0, k r1, long r2, com.hiyo.kmm.feedback.e r4) {
        return r0.o(r1, r2, r4);
    }

    public static final /* synthetic */ void c(FeedbackCore r0, k r1, long r2, String r4, com.hiyo.kmm.feedback.e r5, Function2 r6) {
        r0.p(r1, r2, r4, r5, r6);
    }

    public static final /* synthetic */ void d(FeedbackCore r0, k r1, List r2, String r3, com.hiyo.kmm.feedback.e r4, com.hiyo.kmm.feedback.f r5, Function2 r6) {
        r0.q(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void e(FeedbackCore r0, a r1, com.hiyo.kmm.feedback.e r2, boolean r3) {
        r0.r(r1, r2, r3);
    }

    public static final /* synthetic */ Regex f() {
        return c;
    }

    public static final /* synthetic */ String g() {
        return e;
    }

    public static final /* synthetic */ Regex h() {
        return d;
    }

    public static final /* synthetic */ boolean i(FeedbackCore r0, com.hiyo.kmm.feedback.internal.bridge.d r1) {
        return r0.u(r1);
    }

    public static final /* synthetic */ List j(FeedbackCore r0, com.hiyo.kmm.feedback.e r1) {
        return r0.v(r1);
    }

    public static final /* synthetic */ void k(FeedbackCore r0, a r1, com.hiyo.kmm.feedback.e r2, String r3) {
        r0.w(r1, r2, r3);
    }

    public static final /* synthetic */ void l(FeedbackCore r0, a r1, com.hiyo.kmm.feedback.e r2, com.hiyo.kmm.feedback.f r3) {
        r0.z(r1, r2, r3);
    }

    private final void m(String r4) {
        com.hiyo.kmm.feedback.internal.bridge.c r0 = com.hiyo.kmm.feedback.internal.bridge.c.a;     // Catch: Exception -> L9
        r0.c(e + "/uncompressLog");     // Catch: Exception -> L9
        if (r4.length() <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L14;
        r0.c(r4);     // Catch: Exception -> L9
        return;
    L14:
        return;
    L5:
        r1 = false;
    L9:
        e = move-exception;
        e.printStackTrace();
    }

    static /* synthetic */ void n(FeedbackCore r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        r0.m(r1);
    }

    private final Pair<List<String>, Long> o(k r12, long r13, com.hiyo.kmm.feedback.e r15) {
        ArrayList r0 = new ArrayList();
        long r5 = 0;
        if (t(r12.h()) == true) goto L11;
        com.hiyo.kmm.feedback.internal.bridge.d r1 = com.hiyo.kmm.feedback.internal.bridge.c.a.d(r12.h());
        if (u(r1) == false) goto L11;
        if (r1.d() > r13) goto L9;
        r5 = 0 + r1.d();
        r0.add(r12.h());
        r15.e().info("FeedbackCore", "has image file: path = " + r1.b() + ", length = " + r1.d() + ", remainingLength = " + (r13 - r5));
        goto L11
    L9:
        r15.e().warn("FeedbackCore", "image file oversize: path = " + r1.b() + ", length = " + r1.d() + ", remainingLength = " + (r13 - 0));
    L11:
        if (t(r12.p()) == true) goto L19;
        com.hiyo.kmm.feedback.internal.bridge.d r2 = com.hiyo.kmm.feedback.internal.bridge.c.a.d(r12.p());
        if (u(r2) == false) goto L19;
        if ((r2.d() + r5) > r13) goto L17;
        r5 = r5 + r2.d();
        r0.add(r12.p());
        r15.e().info("FeedbackCore", "has video file: path = " + r2.b() + ", length = " + r2.d() + ", remainingLength = " + (r13 - r5));
        goto L19
    L17:
        r15.e().warn("FeedbackCore", "video file oversize: path = " + r2.b() + ", length = " + r2.d() + ", remainingLength = " + (r13 - r5));
    L19:
        if ((!r12.a().isEmpty()) == false) goto L30;
        Iterator<String> r14 = r12.a().iterator();
    L22:
        if (r14.hasNext() == false) goto L30;
        String r3 = r14.next();
        com.hiyo.kmm.feedback.internal.bridge.d r7 = com.hiyo.kmm.feedback.internal.bridge.c.a.d(r3);
        if (u(r7) == false) goto L22;
        if ((r7.d() + r5) > r13) goto L28;
        r0.add(r3);
        r5 = r5 + r7.d();
        r15.e().info("FeedbackCore", "has additional file: path = " + r7.b() + ", length = " + r7.d() + ", remainingLength = " + (r13 - r5));
        goto L22
    L28:
        r15.e().warn("FeedbackCore", "additional file oversize: path = " + r7.b() + ", length = " + r7.d() + ", remainingLength = " + (r13 - r5));
    L30:
        return o.a(r0, Long.valueOf(r5));
    }

    private final void p(final k r10, final long r11, final String r13, final com.hiyo.kmm.feedback.e r14, final Function2<? super List<String>, ? super Long, Unit> r15) {
        if (r11 > 0) goto L6;
        r14.e().warn("FeedbackCore", "log file oversize: remainingLength = " + r11);
        r15.invoke(r.m(), 0L);
        return;
    L6:
        com.hiyo.kmm.feedback.internal.bridge.e.a.a(new FeedbackCore$collectUserLogFileList$1(r14, r10, r11, r13, r15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
    private final void q(final k r25, List<String> r26, String r27, final com.hiyo.kmm.feedback.e r28, final com.hiyo.kmm.feedback.f r29, final Function2<? super FeedbackException, ? super Boolean, Unit> r30) {
        final Ref$ObjectRef r8 = new Ref$ObjectRef();
        String r4 = "";
        r8.element = "";
        boolean r6 = true;
        if ((!r26.isEmpty()) == false) goto L13;
        r29.c(r26);
        com.hiyo.kmm.feedback.internal.bridge.c r5 = com.hiyo.kmm.feedback.internal.bridge.c.a;     // Catch: Exception -> L11
        r5.m(r26, r27);     // Catch: Exception -> L11
        com.hiyo.kmm.feedback.internal.bridge.d r0 = r5.d(r27);     // Catch: Exception -> L11
        if (u(r0) == true) goto L8;
        r28.e().warn("FeedbackCore", "zip compress fail: " + r0);     // Catch: Exception -> L11
    L9:
        r29.a(true, r27);     // Catch: Exception -> L11
        goto L13
    L8:
        r28.e().info("FeedbackCore", "zip compress success: zipLength = " + r0.b());     // Catch: Exception -> L11
        r8.element = r0.b();     // Catch: Exception -> L11
    L11:
        e = move-exception;
        r28.e().error("FeedbackCore", "zip compress exception: " + e);
        r29.a(false, r27);
    L13:
        r29.b((String) r8.element);
        if (t(r25.h()) == false) goto L16;
        String r2 = r25.h();
    L18:
        if (t(r25.p()) == false) goto L20;
        String r7 = r25.p();
    L21:
        d r1 = new d(r2, r7);
        String r3 = r28.a();
        String r11 = ReportType.UFB.getValue();
        g r9 = g.a;
        String r12 = r9.a();
        String r13 = r25.n();
        String r14 = r9.d();
        String r15 = r9.c();
        String r16 = r25.o();
        String r20 = r25.e();
        String r21 = r25.d();
        String r22 = r1.toString();
        String r10 = r25.m();
        if (r10.length() == 0) goto L25;
        r6 = false;
    L25:
        if (r6 == false) goto L27;
        r10 = r9.b();
    L27:
        final String r17 = new c(r3, new b(r11, r12, r13, r14, r15, r16, r10, r25.k(), r9.e(), r20, r21, r22, r25.g())).toString();
        Map<String, String> r18 = j0.e(o.a("nyy", com.hiyo.kmm.feedback.internal.a.a.a(r17)));
        if (r25.c() == true) goto L30;
        r29.f((String) r8.element);
    L30:
        r28.e().info("FeedbackCore", "compressAndPost post start: nyyData = " + r17);
        com.hiyo.kmm.feedback.h r19 = r28.d();
        String r110 = r28.h();
        if (r25.c() == true) goto L34;
        r4 = (String) r8.element;
    L34:
        r19.a(r110, r4, r18, new FeedbackCore$compressAndPost$1(r29, r25, r28, r30, r17, r8));
        return;
    L20:
        r7 = "";
        goto L21
    L16:
        r2 = "";
        goto L18
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, com.hiyo.kmm.feedback.internal.bridge.d] */
    private final void r(final a r8, final com.hiyo.kmm.feedback.e r9, final boolean r10) {
        String r0 = r8.d();
        String r1 = r8.e();
        ReportType r6 = ReportType.LOG;
        if (Intrinsics.c(r1, r6.getValue()) == false) goto L5;
        String r2 = ReportType.UFB.getValue();
        String r3 = r6.getValue();
    L6:
        String r4 = kotlin.text.h.J(r0, r2, r3, false, 4, null);
        r9.e().info("FeedbackCore", "executeRetry: nyy = " + r4);
        Map<String, String> r5 = j0.e(o.a("nyy", com.hiyo.kmm.feedback.internal.a.a.a(r4)));
        final Ref$ObjectRef r7 = new Ref$ObjectRef();
        if (r8.c() == true) goto L9;
    L10:
        r7.element = com.hiyo.kmm.feedback.internal.bridge.c.a.d(e + '/' + r8.h() + "_feedback_upload.zip");
    L11:
        com.hiyo.kmm.feedback.h r11 = r9.d();
        String r12 = r9.h();
        T r13 = r7.element;
        if (r13 != 0) goto L14;
    L16:
        String r14 = "";
    L17:
        r11.a(r12, r14, r5, new FeedbackCore$executeRetry$1(r9, r8, r10, r7));
        return;
    L14:
        if (u((com.hiyo.kmm.feedback.internal.bridge.d) r13) == false) goto L16;
        r14 = ((com.hiyo.kmm.feedback.internal.bridge.d) r7.element).b();
        goto L17
    L9:
        if (Intrinsics.c(r8.e(), r6.getValue()) == false) goto L11;
    L5:
        r2 = r6.getValue();
        r3 = ReportType.UFB.getValue();
        goto L6
    }

    private final boolean t(String r5) {
        String r6 = r5.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return kotlin.text.h.P(r6, "http", false, 2, null);
    }

    private final boolean u(com.hiyo.kmm.feedback.internal.bridge.d r6) {
        if (r6.f() == true) goto L5;
    L9:
        return false;
    L5:
        if (r6.d() <= 0) goto L9;
        if (r6.e() == true) goto L9;
        return true;
    }

    private final List<a> v(com.hiyo.kmm.feedback.e r13) {
        String r1 = com.hiyo.kmm.feedback.internal.bridge.c.a.i(f);     // Catch: Exception -> L36
        r13.e().debug("FeedbackCore", "readFromCache: cacheDataString = " + r1);     // Catch: Exception -> L36
        if (r1.length() <= 0) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L39;
        kotlinx.serialization.json.a.C2802a r3 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L36
        List r4 = (List) r3.d(h.b(r3.a(), z.n(List.class, KTypeProjection.c.a(z.m(a.class)))), r1);     // Catch: Exception -> L36
        long r5 = g.a.f();     // Catch: Exception -> L36
        ArrayList r6 = new ArrayList();     // Catch: Exception -> L36
        Iterator r7 = r4.iterator();     // Catch: Exception -> L36
    L10:
        if (r7.hasNext() == false) goto L25;
        Object r8 = r7.next();     // Catch: Exception -> L36
        a r9 = (a) r8;     // Catch: Exception -> L36
        if (r9.d().length() <= 0) goto L14;
        boolean r10 = true;
    L15:
        if (r10 == true) goto L17;
    L22:
        boolean r11 = false;
    L23:
        if (r11 == false) goto L10;
        r6.add(r8);     // Catch: Exception -> L36
        goto L10
    L17:
        if (r9.h().length() <= 0) goto L19;
        boolean r12 = true;
    L20:
        if (r12 == false) goto L22;
        r11 = true;
        goto L23
    L19:
        r12 = false;
        goto L20
    L14:
        r10 = false;
        goto L15
    L25:
        ArrayList r14 = new ArrayList();     // Catch: Exception -> L36
        Iterator r15 = r6.iterator();     // Catch: Exception -> L36
    L26:
        if (r15.hasNext() == false) goto L35;
        Object r16 = r15.next();     // Catch: Exception -> L36
        if ((((a) r16).g() + r13.b()) < r5) goto L31;
        boolean r17 = true;
    L32:
        if (r17 == false) goto L26;
        r14.add(r16);     // Catch: Exception -> L36
        goto L26
    L31:
        r17 = false;
        goto L32
    L35:
        return r14;
    L39:
        return r.m();
    L6:
        r2 = false;
    L36:
        e = move-exception;
        r13.e().warn("FeedbackCore", "saveToCache exception: " + e);
        goto L39
    }

    private final void w(final a r8, final com.hiyo.kmm.feedback.e r9, final String r10) {
        if (r8.b() == true) goto L6;
        return;
    L6:
        if (r8.c() == true) goto L8;
    L10:
        com.hiyo.kmm.feedback.g.a.a(r9.c(), 0, new FeedbackCore$reduceZip$1(r9, r10, r8), 1, null);
        return;
    L8:
        if (Intrinsics.c(r8.e(), ReportType.LOG.getValue()) == true) goto L10;
    }

    private final void y(final com.hiyo.kmm.feedback.e r5) {
        r5.c().a(1, new FeedbackCore$triggerAutoRetry$1(r5));
    }

    private final void z(final a r7, final com.hiyo.kmm.feedback.e r8, final com.hiyo.kmm.feedback.f r9) {
        com.hiyo.kmm.feedback.g.a.a(r8.c(), 0, new FeedbackCore$triggerUploadLog$1(r7, r8, r9), 1, null);
    }

    public final void s(@NotNull com.hiyo.kmm.feedback.e r4) {
        Intrinsics.checkNotNullParameter(r4, "config");
        if (b.a(null, r4) == false) goto L6;
        r4.e().info("FeedbackCore", "initialize success: config = " + r4);
        y(r4);
        return;
    }

    public final void x(@NotNull final k r16, @Nullable final com.hiyo.kmm.feedback.d r17) {
        Intrinsics.checkNotNullParameter(r16, "params");
        final com.hiyo.kmm.feedback.e r1 = b.b();
        if (r1 != null) goto L7;
        if (r17 == null) goto L13;
        r17.a(new FeedbackException(ExceptionType.Uninitialized));
        return;
    L13:
        return;
    L7:
        final l r6 = new l(r16.f(), new FeedbackCore$reportFeedback$eventListener$1(r1));
        r6.onStart();
        Long r0 = r16.l();
        if (r0 == null) goto L10;
        final long r4 = r0.longValue();
    L11:
        r1.e().info("FeedbackCore", "start reportFeedback: params = " + r16 + ", maxZipBytes = " + r4);
        com.hiyo.kmm.feedback.g.a.a(r1.c(), 0, new FeedbackCore$reportFeedback$1(r1, r17, r16, r4, r6), 1, null);
        return;
    L10:
        r4 = r1.g();
        goto L11
    }
}
