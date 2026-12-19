package com.hiyo.grace.components.websocket;

import com.hago.kmmbase.KsJsonUtils;
import com.hago.kmmbase.LocalStorage;
import com.hago.kmmbase.g;
import com.hiyo.grace.a0;
import com.hiyo.grace.dispatcher.backup.HostBackupService;
import com.hiyo.grace.dispatcher.host.f;
import com.hiyo.grace.n0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.encoding.e;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.p0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b implements f, n0.b {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Object a;

    @NotNull
    private final a0 b;

    @NotNull
    private final com.hiyo.grace.components.websocket.a c;

    @Nullable
    private final HostBackupService d;

    @NotNull
    private final ArrayList<C0488b> e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.hiyo.grace.components.websocket.b$b, reason: collision with other inner class name */
    @Metadata
    @Serializable
    private static final class C0488b {

        @NotNull
        public static final C0489b Companion = null;
        private boolean a;
        private int b;

        @Nullable
        private com.hiyo.grace.dispatcher.bean.a c;
        private boolean d;
        private int e;
        private int f;
        private int g;
        private int h;
        private long i;

        /* JADX INFO: renamed from: com.hiyo.grace.components.websocket.b$b$a */
        @Metadata
        @Deprecated
        public static final class a implements g0<C0488b> {

            @NotNull
            public static final a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                a r0 = new a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("com.hiyo.grace.components.websocket.WebSocketDispatcherSource.DispatchBundle", r0, 9);
                r1.l("main", false);
                r1.l("qualityBasic", false);
                r1.l("config", false);
                r1.l("broken", true);
                r1.l("success", true);
                r1.l("close", true);
                r1.l("failure", true);
                r1.l("flow", true);
                r1.l("lastOpenTime", true);
                b = r1;
            }

            private a() {
            }

            @NotNull
            public C0488b a(@NotNull e r24) {
                Intrinsics.checkNotNullParameter(r24, "decoder");
                kotlinx.serialization.descriptors.f r1 = getDescriptor();
                kotlinx.serialization.encoding.c r0 = r24.b(r1);
                int r3 = 7;
                int r11 = 0;
                if (r0.m() == false) goto L5;
                boolean r2 = r0.d0(r1, 0);
                int r10 = r0.h(r1, 1);
                Object r9 = r0.l(r1, 2, com.hiyo.grace.dispatcher.bean.a.C0493a.a, null);
                boolean r6 = r0.d0(r1, 3);
                int r8 = r0.h(r1, 4);
                int r5 = r0.h(r1, 5);
                int r4 = r0.h(r1, 6);
                int r19 = r0.h(r1, 7);
                int r18 = r4;
                int r17 = r5;
                boolean r15 = r6;
                int r16 = r8;
                int r13 = r10;
                long r20 = r0.g(r1, 8);
                r11 = 511;
                boolean r12 = r2;
            L24:
                r0.c(r1);
                return new C0488b(r11, r12, r13, (com.hiyo.grace.dispatcher.bean.a) r9, r15, r16, r17, r18, r19, r20, null);
            L5:
                Object r14 = null;
                long r110 = 0;
                boolean r7 = false;
                int r111 = 0;
                int r112 = 0;
                int r113 = 0;
                r15 = false;
                r16 = 0;
                int r114 = 0;
                boolean r21 = true;
            L6:
                if (r21 == false) goto L23;
                int r22 = r0.S(r1);
                switch(r22) {
                    case -1: goto L22;
                    case 0: goto L19;
                    case 1: goto L18;
                    case 2: goto L17;
                    case 3: goto L16;
                    case 4: goto L15;
                    case 5: goto L14;
                    case 6: goto L13;
                    case 7: goto L12;
                    case 8: goto L11;
                    default: goto L10;
                };
            L10:
                throw new UnknownFieldException(r22);
            L22:
                r21 = false;
                goto L6
            L11:
                r110 = r0.g(r1, 8);
                r11 = r11 | 256;
                goto L6
            L12:
                r111 = r0.h(r1, r3);
                r11 = r11 | TJ.FLAG_FORCESSE3;
                goto L6
            L13:
                r112 = r0.h(r1, 6);
                r11 = r11 | 64;
                goto L6
            L14:
                r113 = r0.h(r1, 5);
                r11 = r11 | 32;
                goto L6
            L15:
                r16 = r0.h(r1, 4);
                r11 = r11 | 16;
                goto L6
            L16:
                r15 = r0.d0(r1, 3);
                r11 = r11 | 8;
                goto L6
            L17:
                r14 = r0.l(r1, 2, com.hiyo.grace.dispatcher.bean.a.C0493a.a, r14);
                r11 = r11 | 4;
            L20:
                r3 = 7;
                goto L6
            L18:
                r114 = r0.h(r1, 1);
                r11 = r11 | 2;
                goto L20
            L19:
                r11 = r11 | 1;
                r7 = r0.d0(r1, 0);
                goto L20
            L23:
                r9 = r14;
                r20 = r110;
                r19 = r111;
                r18 = r112;
                r13 = r114;
                r12 = r7;
                r17 = r113;
                goto L24
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull C0488b r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                d r4 = r2.b(r0);
                C0488b.r(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                i r1 = i.a;
                p0 r2 = p0.a;
                return new kotlinx.serialization.c[]{r1, r2, kotlinx.serialization.builtins.a.t(com.hiyo.grace.dispatcher.bean.a.C0493a.a), r1, r2, r2, r2, r2, z0.a};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
                return b;
            }

            @Override // kotlinx.serialization.g
            public /* bridge */ /* synthetic */ void serialize(kotlinx.serialization.encoding.f r1, Object r2) {
                b(r1, (C0488b) r2);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] typeParametersSerializers() {
                return g0.a.a(this);
            }
        }

        /* JADX INFO: renamed from: com.hiyo.grace.components.websocket.b$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0489b {
            private C0489b() {
            }

            public /* synthetic */ C0489b(DefaultConstructorMarker r1) {
                this();
            }

            @NotNull
            public final kotlinx.serialization.c<C0488b> serializer() {
                return a.a;
            }
        }

        static {
            Companion = new C0489b(null);
        }

        @Deprecated
        public /* synthetic */ C0488b(int r2, @SerialName boolean r3, @SerialName int r4, @SerialName com.hiyo.grace.dispatcher.bean.a r5, @SerialName boolean r6, @SerialName int r7, @SerialName int r8, @SerialName int r9, @SerialName int r10, @SerialName long r11, u1 r13) {
            if (7 == (r2 & 7)) goto L5;
            k1.a(r2, 7, a.a.getDescriptor());
        L5:
            this.a = r3;
            this.b = r4;
            this.c = r5;
            if ((r2 & 8) != 0) goto L8;
            this.d = false;
        L10:
            if ((r2 & 16) != 0) goto L12;
            this.e = 0;
        L14:
            if ((r2 & 32) != 0) goto L16;
            this.f = 0;
        L18:
            if ((r2 & 64) != 0) goto L20;
            this.g = 0;
        L22:
            if ((r2 & TJ.FLAG_FORCESSE3) != 0) goto L24;
            this.h = 100;
        L26:
            if ((r2 & 256) != 0) goto L28;
            this.i = 0;
            return;
        L28:
            this.i = r11;
            return;
        L24:
            this.h = r10;
            goto L26
        L20:
            this.g = r9;
            goto L22
        L16:
            this.f = r8;
            goto L18
        L12:
            this.e = r7;
            goto L14
        L8:
            this.d = r6;
            goto L10
        }

        public C0488b(boolean r1, int r2, @Nullable com.hiyo.grace.dispatcher.bean.a r3, boolean r4, int r5, int r6, int r7, int r8, long r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        public /* synthetic */ C0488b(boolean r15, int r16, com.hiyo.grace.dispatcher.bean.a r17, boolean r18, int r19, int r20, int r21, int r22, long r23, int r25, DefaultConstructorMarker r26) {
            if ((r25 & 8) == 0) goto L5;
            boolean r7 = false;
        L7:
            if ((r25 & 16) == 0) goto L9;
            int r8 = 0;
        L11:
            if ((r25 & 32) == 0) goto L13;
            int r9 = 0;
        L15:
            if ((r25 & 64) == 0) goto L17;
            int r10 = 0;
        L19:
            if ((r25 & TJ.FLAG_FORCESSE3) == 0) goto L21;
            int r11 = 100;
        L23:
            if ((r25 & 256) == 0) goto L25;
            long r12 = 0;
        L26:
            this(r15, r16, r17, r7, r8, r9, r10, r11, r12);
            return;
        L25:
            r12 = r23;
            goto L26
        L21:
            r11 = r22;
            goto L23
        L17:
            r10 = r21;
            goto L19
        L13:
            r9 = r20;
            goto L15
        L9:
            r8 = r19;
            goto L11
        L5:
            r7 = r18;
            goto L7
        }

        @JvmStatic
        public static final void r(@NotNull C0488b r8, @NotNull d r9, @NotNull kotlinx.serialization.descriptors.f r10) {
            Intrinsics.checkNotNullParameter(r8, "self");
            Intrinsics.checkNotNullParameter(r9, "output");
            Intrinsics.checkNotNullParameter(r10, "serialDesc");
            boolean r1 = false;
            r9.B(r10, 0, r8.a);
            r9.y(r10, 1, r8.b);
            r9.N(r10, 2, com.hiyo.grace.dispatcher.bean.a.C0493a.a, r8.c);
            if (r9.E(r10, 3) == false) goto L6;
        L4:
            boolean r3 = true;
        L9:
            if (r3 == false) goto L12;
            r9.B(r10, 3, r8.d);
        L12:
            if (r9.E(r10, 4) == false) goto L15;
        L13:
            boolean r4 = true;
        L18:
            if (r4 == false) goto L21;
            r9.y(r10, 4, r8.e);
        L21:
            if (r9.E(r10, 5) == false) goto L24;
        L22:
            boolean r5 = true;
        L27:
            if (r5 == false) goto L30;
            r9.y(r10, 5, r8.f);
        L30:
            if (r9.E(r10, 6) == false) goto L33;
        L31:
            boolean r6 = true;
        L36:
            if (r6 == false) goto L39;
            r9.y(r10, 6, r8.g);
        L39:
            if (r9.E(r10, 7) == false) goto L42;
        L40:
            boolean r7 = true;
        L45:
            if (r7 == false) goto L48;
            r9.y(r10, 7, r8.h);
        L48:
            if (r9.E(r10, 8) == false) goto L51;
        L49:
            r1 = true;
        L53:
            if (r1 == false) goto L56;
            r9.I(r10, 8, r8.i);
            return;
        L56:
            return;
        L51:
            if (r8.i == 0) goto L53;
        L42:
            if (r8.h != 100) goto L40;
            r7 = false;
            goto L45
        L33:
            if (r8.g != 0) goto L31;
            r6 = false;
            goto L36
        L24:
            if (r8.f != 0) goto L22;
            r5 = false;
            goto L27
        L15:
            if (r8.e != 0) goto L13;
            r4 = false;
            goto L18
        L6:
            if (r8.d == true) goto L4;
            r3 = false;
            goto L9
        }

        public final int a() {
            return this.f;
        }

        public final int b() {
            return this.g;
        }

        @NotNull
        public final String c() {
            com.hiyo.grace.dispatcher.bean.a r0 = this.c;
            if (r0 == null) goto L6;
            String r1 = r0.b();
            if (r1 == null) goto L6;
            return r1;
        L6:
            return "";
        }

        public final long d() {
            return this.i;
        }

        public final boolean e() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof C0488b) == true) goto L8;
            return false;
        L8:
            C0488b r9 = (C0488b) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L24;
            return false;
        L24:
            if (this.f == r9.f) goto L27;
            return false;
        L27:
            if (this.g == r9.g) goto L30;
            return false;
        L30:
            if (this.h == r9.h) goto L33;
            return false;
        L33:
            if (this.i == r9.i) goto L35;
            return false;
        L35:
            return true;
        }

        public final double f() {
            if (this.d == false) goto L6;
            return 0.0d;
        L6:
            if (h() == true) goto L8;
            return 0.0d;
        L8:
            int r0 = this.f + this.g;
            int r3 = this.e;
            int r4 = this.b;
            double r5 = 1.0d;
            if (r4 <= 0) goto L16;
            int r6 = r4 + r3;
            if (r6 > 0) goto L14;
            r5 = 0.0d;
            goto L16
        L14:
            r5 = 1.0d - (((double) r0) / ((double) r6));
        L16:
            if (l.l(new IntRange(0, 99), Random.Default) < this.h) goto L18;
            return 0.0d;
        L18:
            return r5;
        }

        public final int g() {
            return this.e;
        }

        public final boolean h() {
            com.hiyo.grace.dispatcher.bean.a r0 = this.c;
            if (r0 != null) goto L5;
        L7:
            return false;
        L5:
            if (r0.a() != true) goto L7;
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v18 */
        /* JADX WARN: Type inference failed for: r0v19 */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v8 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = ((r2 * 31) + this.b) * 31;
            com.hiyo.grace.dispatcher.bean.a r4 = this.c;
            if (r4 != null) goto L8;
            int r5 = 0;
        L9:
            int r6 = (r3 + r5) * 31;
            boolean r7 = this.d;
            if (r7 == true) goto L14;
            r1 = r7;
        L14:
            return ((((((((((r6 + r1) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.i);
        L8:
            r5 = r4.hashCode();
            goto L9
        }

        public final void i(boolean r1) {
            this.d = r1;
        }

        public final void j(int r1) {
            this.f = r1;
        }

        public final void k(int r1) {
            this.g = r1;
        }

        public final void l(int r1) {
            this.h = r1;
        }

        public final void m(long r1) {
            this.i = r1;
        }

        public final void n(boolean r1) {
            this.a = r1;
        }

        public final void o(int r1) {
            this.b = r1;
        }

        public final void p(int r1) {
            this.e = r1;
        }

        public final void q(@Nullable com.hiyo.grace.dispatcher.bean.a r1) {
            this.c = r1;
        }

        @NotNull
        public String toString() {
            return "DispatchBundle(main=" + this.a + ", qualityBasic=" + this.b + ", broken=" + this.d + ", success=" + this.e + ", close=" + this.f + ", failure=" + this.g + ", flow=" + this.h + ", lastOpenTime=" + this.i + ", config=" + this.c + ')';
        }
    }

    @Metadata
    public static final class c<T> implements Comparator {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(Integer.valueOf(((com.hiyo.grace.dispatcher.bean.a) r2).d()), Integer.valueOf(((com.hiyo.grace.dispatcher.bean.a) r1).d()));
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull Object r21, @NotNull a0 r22, @NotNull com.hiyo.grace.components.websocket.a r23, @Nullable HostBackupService r24, @NotNull List<com.hiyo.grace.dispatcher.bean.a> r25, int r26) {
        Intrinsics.checkNotNullParameter(r21, "dispatcherId");
        Intrinsics.checkNotNullParameter(r22, "graceContext");
        Intrinsics.checkNotNullParameter(r23, "websocketContext");
        Intrinsics.checkNotNullParameter(r25, "hostItemList");
        this.a = r21;
        this.b = r22;
        this.c = r23;
        this.d = r24;
        this.e = new ArrayList();
        Iterator r1 = r.J0(r25, new c()).iterator();
        boolean r3 = false;
    L4:
        if (r1.hasNext() == false) goto L16;
        com.hiyo.grace.dispatcher.bean.a r4 = (com.hiyo.grace.dispatcher.bean.a) r1.next();
        C0488b r6 = k(r4.b());
        if (r6 != null) goto L8;
        r6 = new C0488b(false, this.c.a(r4.b()), r4, false, 0, 0, 0, 0, 0, 504, null);
    L10:
        if (r3 == false) goto L12;
    L14:
        r6.n(false);
    L15:
        this.e.add(r6);
        m(r6);
        goto L4
    L12:
        if (r4.d() <= r26) goto L14;
        r6.n(true);
        r3 = true;
        goto L15
    L8:
        r6.o(this.c.a(r4.b()));
        r6.q(r4);
        goto L10
    L16:
        HostBackupService r2 = this.d;
        if (r2 == null) goto L19;
        r2.O(this);
    L19:
        g r5 = this.b.logger();
        if (r5 == null) goto L26;
        r5.i("WebSocketDispatcherSource", "init host dispatcher item random: " + r26 + " for " + this.a);
        return;
    }

    private final com.hiyo.grace.dispatcher.a h(String r17, boolean r18) {
        Iterator<C0488b> r1 = this.e.iterator();
        double r6 = 0.0d;
        C0488b r5 = null;
    L4:
        if (r1.hasNext() == false) goto L23;
        C0488b r8 = r1.next();
        if (r18 == true) goto L10;
        if (r8.e() == true) goto L4;
    L10:
        if (r5 == null) goto L11;
        double r12 = r8.f();
        g r14 = this.b.logger();
        if (r14 == null) goto L21;
        r14.i("WebSocketDispatcherSource", "get quality: " + r12 + " last: " + r6 + ", bundle: " + r8);
    L21:
        if (r12 <= r6) goto L4;
        r5 = r8;
        r6 = r12;
        goto L4
    L11:
        r6 = r8.f();
        g r13 = this.b.logger();
        if (r13 == null) goto L15;
        r13.i("WebSocketDispatcherSource", "get quality: " + r6 + ", bundle: " + r8);
    L15:
        if (r6 <= 0.0d) goto L4;
        r5 = r8;
        goto L4
    L23:
        if (r5 != null) goto L25;
        return null;
    L25:
        return new com.hiyo.grace.dispatcher.a(com.hiyo.grace.bridge.d.i(r17, r5.c()), r5.h());
    }

    private final C0488b k(String r7) {
        LocalStorage r2 = com.hiyo.grace.bridge.d.e();     // Catch: Exception -> L19
        if (r2 == null) goto L6;
        String r3 = (String) r2.a("key_websocket_source_" + com.hiyo.grace.bridge.d.b(r7), "");     // Catch: Exception -> L19
    L7:
        g r4 = this.b.logger();     // Catch: Exception -> L19
        if (r4 == null) goto L10;
        r4.d("WebSocketDispatcherSource", "get dispatch " + r7 + " from cache: " + r3);     // Catch: Exception -> L19
    L10:
        if (r3 != null) goto L12;
    L15:
        boolean r8 = true;
    L16:
        if (r8 == true) goto L23;
        kotlinx.serialization.json.a r9 = KsJsonUtils.a.a();     // Catch: Exception -> L19
        return (C0488b) r9.d(h.b(r9.a(), z.g(C0488b.class)), r3);
    L23:
        return null;
    L12:
        if (r3.length() == 0) goto L15;
        r8 = false;
        goto L16
    L6:
        r3 = null;
    L19:
        e = move-exception;
        g r5 = this.b.logger();
        if (r5 == null) goto L23;
        r5.e("WebSocketDispatcherSource", "getDiskCache fail", e);
        goto L23
    }

    private final void m(C0488b r6) {
        kotlinx.serialization.json.a.C2802a r1 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L10
        String r2 = r1.c(h.b(r1.a(), z.m(C0488b.class)), r6);     // Catch: Exception -> L10
        g r3 = this.b.logger();     // Catch: Exception -> L10
        if (r3 == null) goto L6;
        r3.d("WebSocketDispatcherSource", "save dispatch " + r6.c() + " to cache: " + r2);     // Catch: Exception -> L10
    L6:
        LocalStorage r4 = com.hiyo.grace.bridge.d.e();     // Catch: Exception -> L10
        if (r4 == null) goto L17;
        r4.c("key_websocket_source_" + com.hiyo.grace.bridge.d.b(r6.c()), r2);     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        g r5 = this.b.logger();
        if (r5 == null) goto L18;
        r5.e("WebSocketDispatcherSource", "save dispatch map fail", e);
        return;
    }

    @Override // com.hiyo.grace.dispatcher.c
    public void a() {
    }

    @Override // com.hiyo.grace.dispatcher.backup.c
    public void b(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "host");
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((C0488b) r1).c(), r5) == false) goto L4;
    L9:
        C0488b r2 = (C0488b) r1;
        if (r2 == null) goto L14;
        r2.i(true);
    L14:
        if (this.b.isDebuggable() == false) goto L22;
        g r3 = this.b.logger();
        if (r3 == null) goto L23;
        r3.d("WebSocketDispatcherSource", "on failure host: " + r5 + ", bundle: " + r2);
        return;
    L23:
        return;
    L22:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.hiyo.grace.n0.b
    public void c(@NotNull a0 r16, @NotNull String r17, @NotNull String r18, @NotNull String r19, boolean r20, @Nullable Throwable r21, long r22) {
        Intrinsics.checkNotNullParameter(r16, "context");
        Intrinsics.checkNotNullParameter(r17, "lib");
        Intrinsics.checkNotNullParameter(r18, "host");
        Intrinsics.checkNotNullParameter(r19, RemoteMessageConst.Notification.URL);
        Iterator<T> r2 = this.e.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (Intrinsics.c(((C0488b) r3).c(), r18) == false) goto L4;
    L9:
        C0488b r12 = (C0488b) r3;
        long r4 = com.hago.kmmbase.c.a.a();
        if (r12 == null) goto L12;
        long r5 = r12.d();
    L13:
        long r13 = r4 - r5;
        boolean r6 = true;
        if (this.c.b(r18, r20, r22, r13) == false) goto L17;
        if (r12 == null) goto L18;
        r12.k(r12.b() + 1);
        m(r12);
    L18:
        g r7 = r16.logger();
        if (r7 == null) goto L25;
        r7.e("WebSocketDispatcherSource", "onFailure previousOpened: " + r20 + ", lib: " + r17 + ", host: " + r18 + ", url: " + r19 + ", countQuality: " + r6 + ", duration: " + r13 + ", httpCode: " + r22 + ", bundle: " + r12, r21);
        return;
    L25:
        return;
    L17:
        r6 = false;
        goto L18
    L12:
        r5 = 0;
        goto L13
    L8:
        r3 = null;
        goto L9
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    public boolean d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "host");
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((C0488b) r1).c(), r4) == false) goto L4;
    L9:
        if (r1 == null) goto L11;
        return true;
    L11:
        return false;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    @NotNull
    public com.hiyo.grace.dispatcher.a e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "originUrl");
        com.hiyo.grace.dispatcher.a r0 = h(r3, true);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new com.hiyo.grace.dispatcher.a(r3, false);
    }

    @Override // com.hiyo.grace.dispatcher.backup.c
    public void f(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "host");
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((C0488b) r1).c(), r5) == false) goto L4;
    L9:
        C0488b r2 = (C0488b) r1;
        if (r2 == null) goto L16;
        if (r6 > 0) goto L14;
        boolean r3 = true;
    L15:
        r2.i(r3);
        goto L16
    L14:
        r3 = false;
    L16:
        if (r2 == null) goto L20;
        r2.l(r6);
    L20:
        if (this.b.isDebuggable() == false) goto L28;
        g r4 = this.b.logger();
        if (r4 == null) goto L29;
        r4.d("WebSocketDispatcherSource", "on recovery host: " + r5 + ", flow: " + r6 + ", bundle: " + r2);
        return;
    L29:
        return;
    L28:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.hiyo.grace.dispatcher.host.d
    @NotNull
    public com.hiyo.grace.dispatcher.a g(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "originUrl");
        com.hiyo.grace.dispatcher.a r1 = h(r3, false);
        if (r1 == null) goto L5;
        return r1;
    L5:
        return new com.hiyo.grace.dispatcher.a(r3, false);
    }

    @Override // com.hiyo.grace.n0.b
    public void i(@NotNull a0 r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "lib");
        Intrinsics.checkNotNullParameter(r7, "host");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        Iterator<T> r0 = this.e.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((C0488b) r1).c(), r7) == false) goto L4;
    L9:
        C0488b r2 = (C0488b) r1;
        if (r2 == null) goto L12;
        r2.m(com.hago.kmmbase.c.a.a());
        r2.p(r2.g() + 1);
        m(r2);
    L12:
        g r9 = r5.logger();
        if (r9 == null) goto L19;
        r9.i("WebSocketDispatcherSource", "onOpen lib: " + r6 + ", host: " + r7 + ", url: " + r8 + ", bundle: " + r2);
        return;
    L19:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // com.hiyo.grace.n0.b
    public void l(@NotNull a0 r17, @NotNull String r18, @NotNull String r19, @NotNull String r20, boolean r21, long r22, @Nullable String r24) {
        Intrinsics.checkNotNullParameter(r17, "context");
        Intrinsics.checkNotNullParameter(r18, "lib");
        Intrinsics.checkNotNullParameter(r19, "host");
        Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.Notification.URL);
        Iterator<T> r2 = this.e.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (Intrinsics.c(((C0488b) r3).c(), r19) == false) goto L4;
    L9:
        C0488b r13 = (C0488b) r3;
        long r4 = com.hago.kmmbase.c.a.a();
        if (r13 == null) goto L12;
        long r5 = r13.d();
    L13:
        long r14 = r4 - r5;
        boolean r6 = true;
        if (this.c.b(r19, r21, r22, r14) == false) goto L17;
        if (r13 == null) goto L18;
        r13.j(r13.a() + 1);
        m(r13);
    L18:
        g r7 = r17.logger();
        if (r7 == null) goto L25;
        r7.e("WebSocketDispatcherSource", "onClose previousOpened: " + r21 + ", code: " + r22 + ", lib: " + r18 + ", host: " + r19 + ", url: " + r20 + ", countQuality: " + r6 + ", duration: " + r14 + ", bundle:" + r13, null);
        return;
    L25:
        return;
    L17:
        r6 = false;
        goto L18
    L12:
        r5 = 0;
        goto L13
    L8:
        r3 = null;
        goto L9
    }
}
