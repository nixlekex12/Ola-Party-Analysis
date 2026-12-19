package kmm.com.hummer.im._internals.chatsvc;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kmm.com.hummer.im._internals.mq.w;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im.model.chat.RevokeType;
import kmm.com.hummer.im.service.MQService;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.z;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.k1;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a implements kmm.com.hummer.im.service.b, MQService.b, kmm.com.hummer.im.service.a.b, kmm.com.hummer.im._internals.shared.h {

    @NotNull
    public static final C2750a j = null;

    @NotNull
    private static final List<e> k = null;

    @NotNull
    private static final List<c> l = null;

    @Nullable
    private String a;

    @NotNull
    private final Map<String, Set<kmm.com.hummer.im.service.b.InterfaceC2786b>> b;

    @NotNull
    private final Map<String, Set<kmm.com.hummer.im.service.b.d>> c;

    @Nullable
    private kmm.com.hummer.im.model.id.e d;
    private boolean e;

    @NotNull
    private final Set<String> f;

    @NotNull
    private final List<d> g;

    @NotNull
    private final Set<String> h;

    @NotNull
    private final List<String> i;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.chatsvc.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2750a {
        private C2750a() {
        }

        public /* synthetic */ C2750a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ kmm.com.hummer.im.model.chat.c a(C2750a r0, String r1, String r2, byte[] r3) {
            return r0.d(r1, r2, r3);
        }

        public static final /* synthetic */ kmm.com.hummer.im.model.chat.c b(C2750a r0, ImProto.c r1, w r2, boolean r3, long r4) {
            return r0.e(r1, r2, r3, r4);
        }

        public static final /* synthetic */ kmm.com.hummer.im.service.a.c c(C2750a r0, kmm.com.hummer.im.model.chat.c r1, kmm.com.hummer.im.model.completion.g r2) {
            return r0.f(r1, r2);
        }

        private final kmm.com.hummer.im.model.chat.c d(String r7, String r8, byte[] r9) {
            Iterator r0 = a.G().iterator();
        L4:
            if (r0.hasNext() == false) goto L11;
            c r1 = (c) r0.next();
            kmm.com.hummer.im.model.chat.c r2 = r1.a(r7, r8, r9);     // Catch: Exception -> L10
            if (r2 == null) goto L4;
            kmm.com.hummer.im._internals.bridge.h.a("Core", kmm.com.hummer.im._internals.log.trace.a.f.a("makeMessage1").c("parser", r1).c(CrashHianalyticsData.MESSAGE, r2));     // Catch: Exception -> L10
            return r2;
        L11:
            return null;
        }

        private final kmm.com.hummer.im.model.chat.c e(ImProto.c r7, w r8, boolean r9, long r10) {
            Iterator r0 = a.G().iterator();
        L4:
            if (r0.hasNext() == false) goto L14;
            c r1 = (c) r0.next();
            kmm.com.hummer.im.model.chat.c r2 = r1.b(r7, r8);     // Catch: Exception -> L13
            if (r2 == null) goto L4;
            r2.G(r7.h());     // Catch: Exception -> L13
            r2.v(r9);     // Catch: Exception -> L13
            if (r7.h() > r10) goto L11;
            r2.N();     // Catch: Exception -> L13
        L11:
            kmm.com.hummer.im._internals.bridge.h.a("Core", kmm.com.hummer.im._internals.log.trace.a.f.a("makeMessage2").c("parser", r1).c(CrashHianalyticsData.MESSAGE, r2).c("source", r8.toString()).c("acquiredSeqId", Long.valueOf(r10)));     // Catch: Exception -> L13
            r8.q(r7);     // Catch: Exception -> L13
            return r2;
        L14:
            return null;
        }

        private final kmm.com.hummer.im.service.a.c f(kmm.com.hummer.im.model.chat.c r3, kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.service.b.c> r4) {
            Iterator r0 = a.I().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            kmm.com.hummer.im.service.a.c r1 = ((e) r0.next()).a(r3, r4);
            if (r1 == null) goto L4;
            return r1;
        L8:
            return null;
        }

        public final void g(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "parser");
            a.G().add(r2);
        }

        public final void h(@NotNull e r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            a.I().add(r2);
        }
    }

    @Metadata
    public interface b {
        void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r1);
    }

    @Metadata
    public interface c {
        @Nullable
        kmm.com.hummer.im.model.chat.c a(@NotNull String r1, @NotNull String r2, @NotNull byte[] r3) throws Exception;

        @Nullable
        kmm.com.hummer.im.model.chat.c b(@NotNull ImProto.c r1, @NotNull w r2) throws Exception;
    }

    @Metadata
    @Serializable
    public static final class d {

        @NotNull
        public static final b Companion = null;
        private final long a;

        @NotNull
        private final String b;

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.chatsvc.a$d$a, reason: collision with other inner class name */
        @Metadata
        @Deprecated
        public static final class C2751a implements g0<d> {

            @NotNull
            public static final C2751a a = null;
            public static final /* synthetic */ kotlinx.serialization.descriptors.f b = null;

            static {
                C2751a r0 = new C2751a();
                a = r0;
                PluginGeneratedSerialDescriptor r1 = new PluginGeneratedSerialDescriptor("kmm.com.hummer.im._internals.chatsvc.ChatServiceImpl.ReceivedUuidModel", r0, 2);
                r1.l("timestamp", false);
                r1.l("uuid", false);
                b = r1;
            }

            private C2751a() {
            }

            @NotNull
            public d a(@NotNull kotlinx.serialization.encoding.e r15) {
                Intrinsics.checkNotNullParameter(r15, "decoder");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.c r16 = r15.b(r0);
                if (r16.m() == false) goto L5;
                long r1 = r16.g(r0, 0);
                long r10 = r1;
                String r12 = r16.k(r0, 1);
                int r9 = 3;
            L17:
                r16.c(r0);
                return new d(r9, r10, r12, null);
            L5:
                long r4 = 0;
                String r2 = null;
                int r6 = 0;
                boolean r7 = true;
            L6:
                if (r7 == false) goto L16;
                int r8 = r16.S(r0);
                if (r8 != (-1)) goto L9;
                r7 = false;
                goto L6
            L9:
                if (r8 != 0) goto L10;
                r4 = r16.g(r0, 0);
                r6 = r6 | 1;
                goto L6
            L10:
                if (r8 != 1) goto L13;
                r2 = r16.k(r0, 1);
                r6 = r6 | 2;
                goto L6
            L13:
                throw new UnknownFieldException(r8);
            L16:
                r12 = r2;
                r10 = r4;
                r9 = r6;
                goto L17
            }

            public void b(@NotNull kotlinx.serialization.encoding.f r2, @NotNull d r3) {
                Intrinsics.checkNotNullParameter(r2, "encoder");
                Intrinsics.checkNotNullParameter(r3, "value");
                kotlinx.serialization.descriptors.f r0 = getDescriptor();
                kotlinx.serialization.encoding.d r4 = r2.b(r0);
                d.c(r3, r4, r0);
                r4.c(r0);
            }

            @Override // kotlinx.serialization.internal.g0
            @NotNull
            public kotlinx.serialization.c<?>[] childSerializers() {
                return new kotlinx.serialization.c[]{z0.a, z1.a};
            }

            @Override // kotlinx.serialization.b
            public /* bridge */ /* synthetic */ Object deserialize(kotlinx.serialization.encoding.e r1) {
                return a(r1);
            }

            @Override // kotlinx.serialization.c, kotlinx.serialization.g, kotlinx.serialization.b
            @NotNull
            public kotlinx.serialization.descriptors.f getDescriptor() {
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
                return C2751a.a;
            }
        }

        static {
            Companion = new b(null);
        }

        @Deprecated
        public /* synthetic */ d(int r2, long r3, String r5, u1 r6) {
            if (3 == (r2 & 3)) goto L5;
            k1.a(r2, 3, C2751a.a.getDescriptor());
        L5:
            this.a = r3;
            this.b = r5;
        }

        public d(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "uuid");
            this.a = r2;
            this.b = r4;
        }

        @JvmStatic
        public static final void c(@NotNull d r3, @NotNull kotlinx.serialization.encoding.d r4, @NotNull kotlinx.serialization.descriptors.f r5) {
            Intrinsics.checkNotNullParameter(r3, "self");
            Intrinsics.checkNotNullParameter(r4, "output");
            Intrinsics.checkNotNullParameter(r5, "serialDesc");
            r4.I(r5, 0, r3.a);
            r4.C(r5, 1, r3.b);
        }

        public final long a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof d) == true) goto L8;
            return false;
        L8:
            d r9 = (d) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReceivedUuidModel(timestamp=" + this.a + ", uuid=" + this.b + ')';
        }
    }

    @Metadata
    public interface e {
        @Nullable
        kmm.com.hummer.im.service.a.c a(@NotNull kmm.com.hummer.im.model.chat.c r1, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.service.b.c> r2);
    }

    @Metadata
    public static final class f implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ a a;
        final /* synthetic */ Ref$ObjectRef<String> b;
        final /* synthetic */ kmm.com.hummer.im.service.b.InterfaceC2786b c;

        f(a r1, Ref$ObjectRef<String> r2, kmm.com.hummer.im.service.b.InterfaceC2786b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            Set r0 = (Set) a.D(this.a).get(this.b.element);
            if (r0 != null) goto L5;
            r0 = new HashSet();
            a.D(this.a).put(this.b.element, r0);
        L5:
            r0.add(this.c);
            kmm.com.hummer.im._internals.bridge.h.a("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("addMessageListener").c("listener", this.c).c("size", Integer.valueOf(r0.size())));
        }
    }

    @Metadata
    public static final class g implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ a a;
        final /* synthetic */ kmm.com.hummer.im.model.chat.c b;

        g(a r1, kmm.com.hummer.im.model.chat.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (a.B(this.a, this.b) == false) goto L7;
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("conflateLocalSent"));
            return;
        L7:
            if (a.x(this.a, this.b) == false) goto L13;
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchMessage").e("重复消息");
            String r2 = this.b.p();
            if (r2 != null) goto L11;
            r2 = "";
        L11:
            kmm.com.hummer.im._internals.bridge.h.e("CHATS", r0.c("uuid", r2));
            return;
        L13:
            long r1 = kmm.com.hummer.im._internals.bridge.m.a.a();
            kmm.com.hummer.im.model.chat.c r3 = this.b;
            r3.H(r3.o());
            this.b.L(r1);
            this.b.z(r1);
            a.M(this.a, this.b);
            a.K(this.a, this.b);
            a r4 = this.a;
            a.z(r4, a.U(r4, this.b));
        }
    }

    @Metadata
    public static final class h implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;
        final /* synthetic */ a b;
        final /* synthetic */ b c;

        h(kmm.com.hummer.im.model.chat.c r1, a r2, b r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            a.J(this.a, this.b, this.c);
        }
    }

    @Metadata
    public static final class i implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ a a;

        i(a r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            long r1 = kmm.com.hummer.im._internals.bridge.m.a.a();     // Catch: Exception -> L32
            kmm.com.hummer.im._internals.bridge.g r3 = kmm.com.hummer.im._internals.bridge.g.a;     // Catch: Exception -> L32
            StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L32
            r4.append("HMR_receivedUuids_");     // Catch: Exception -> L32
            r4.append(kmm.com.hummer.im.d.a.s());     // Catch: Exception -> L32
            r4.append('_');     // Catch: Exception -> L32
            kmm.com.hummer.im.model.id.e r5 = a.C(this.a);     // Catch: Exception -> L32
            if (r5 == null) goto L6;
            Long r6 = Long.valueOf(r5.b());     // Catch: Exception -> L32
        L7:
            r4.append(r6);     // Catch: Exception -> L32
            r4.append(".json");     // Catch: Exception -> L32
            int r7 = 0;
            String r8 = r3.a(r4.toString(), false);     // Catch: Exception -> L32
            String r9 = r3.b(r8);     // Catch: Exception -> L32
            if (r9.length() <= 0) goto L10;
            boolean r10 = true;
        L11:
            if (r10 == false) goto L29;
            kotlinx.serialization.json.a.C2802a r11 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L32
            Iterable r12 = (Iterable) r11.d(kotlinx.serialization.h.b(r11.a(), z.n(List.class, KTypeProjection.c.a(z.m(d.class)))), r9);     // Catch: Exception -> L32
            ArrayList r13 = new ArrayList();     // Catch: Exception -> L32
            Iterator r14 = r12.iterator();     // Catch: Exception -> L32
        L14:
            if (r14.hasNext() == false) goto L21;
            Object r15 = r14.next();     // Catch: Exception -> L32
            if ((((d) r15).a() + ((long) 432000000)) < kmm.com.hummer.im._internals.bridge.m.a.a()) goto L18;
            boolean r16 = true;
        L19:
            if (r16 == false) goto L14;
            r13.add(r15);     // Catch: Exception -> L32
            goto L14
        L18:
            r16 = false;
            goto L19
        L21:
            int r17 = r13.size();     // Catch: Exception -> L32
            Iterator r18 = r13.iterator();     // Catch: Exception -> L32
        L23:
            if (r18.hasNext() == false) goto L28;
            d r19 = (d) r18.next();     // Catch: Exception -> L32
            if (a.E(this.a).size() >= 1000) goto L28;
            r7 = r7 + 1;     // Catch: Exception -> L32
            a.z(this.a, r19);     // Catch: Exception -> L32
        L28:
            int r110 = r7;
            r7 = r17;
            int r20 = r110;
        L30:
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("loadCacheReceivedUuids").c("f", r8).c("t", Long.valueOf(kmm.com.hummer.im._internals.bridge.m.a.a() - r1)).c("total", Integer.valueOf(r7)).c("processed", Integer.valueOf(r20)));     // Catch: Exception -> L32
            a.R(this.a);     // Catch: Exception -> L32
            return;
        L29:
            r20 = 0;
            goto L30
        L10:
            r10 = false;
            goto L11
        L6:
            r6 = null;
        L32:
            e = move-exception;
            kmm.com.hummer.im._internals.bridge.h.b("CHATS", "loadCacheReceivedUuids exception: " + e);
        }
    }

    @Metadata
    public static final class j implements b {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;

        j(kmm.com.hummer.im.model.chat.c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.chatsvc.a.b
        public void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("nRecved");
            String r1 = this.a.p();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", r0.c(CrashHianalyticsData.MESSAGE, r1));
            r4.a(this.a);
        }
    }

    @Metadata
    public static final class k implements b {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;

        k(kmm.com.hummer.im.model.chat.c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.chatsvc.a.b
        public void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("nSended");
            String r1 = this.a.p();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", r0.c(CrashHianalyticsData.MESSAGE, r1));
            r4.b(this.a);
        }
    }

    @Metadata
    public static final class l implements b {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;

        l(kmm.com.hummer.im.model.chat.c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.chatsvc.a.b
        public void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("nRecving");
            String r1 = this.a.p();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", r0.c(CrashHianalyticsData.MESSAGE, r1));
            r4.e(this.a);
        }
    }

    @Metadata
    public static final class m implements b {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;

        m(kmm.com.hummer.im.model.chat.c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.chatsvc.a.b
        public void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("bSending");
            String r1 = this.a.p();
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", r0.c(CrashHianalyticsData.MESSAGE, r1));
            r4.f(this.a);
        }
    }

    @Metadata
    public static final class n implements b {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;

        n(kmm.com.hummer.im.model.chat.c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.chatsvc.a.b
        public void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            r2.c(this.a);
        }
    }

    @Metadata
    public static final class o implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ a a;
        final /* synthetic */ kmm.com.hummer.im.model.chat.c b;
        final /* synthetic */ kmm.com.hummer.im.model.chat.c.a c;

        o(a r1, kmm.com.hummer.im.model.chat.c r2, kmm.com.hummer.im.model.chat.c.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            a.P(this.a, this.b, this.c);
        }
    }

    @Metadata
    public static final class p implements b {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;

        p(kmm.com.hummer.im.model.chat.c r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.chatsvc.a.b
        public void a(@NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            r2.d(this.a);
        }
    }

    @Metadata
    public static final class q implements kmm.com.hummer.im.model.completion.c {
        final /* synthetic */ kmm.com.hummer.im.model.chat.c a;
        final /* synthetic */ a b;
        final /* synthetic */ kmm.com.hummer.im.model.completion.f c;

        q(kmm.com.hummer.im.model.chat.c r1, a r2, kmm.com.hummer.im.model.completion.f r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im.model.completion.c
        public void onSuccess() {
            this.a.I(new kmm.com.hummer.im.model.chat.states.f());
            this.a.C(RevokeType.UserRevoke);
            a.Q(this.b, this.a);
            a.A(this.b, this.a);
            kmm.com.hummer.im.model.completion.a.d(this.c);
        }
    }

    @Metadata
    public static final class r implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.model.completion.f a;

        r(kmm.com.hummer.im.model.completion.f r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.model.completion.a.a(this.a, r2);
        }
    }

    @Metadata
    public static final class s implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ String a;
        final /* synthetic */ a b;
        final /* synthetic */ long c;

        s(String r1, a r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (kmm.com.hummer.im._internals.d.a.a(this.a, a.H(this.b)) == true) goto L5;
            return;
        L5:
            a.T(this.b);
            kmm.com.hummer.im._internals.bridge.f.a.f().a(this.c, this);
        }
    }

    @Metadata
    public static final class t implements kmm.com.hummer.im._internals.bridge.i, kmm.com.hummer.im.model.chat.b.e {

        @NotNull
        private final kmm.com.hummer.im._internals.log.trace.a.b a;

        @NotNull
        private final kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.service.b.c> b;
        final /* synthetic */ kmm.com.hummer.im.model.chat.c c;
        final /* synthetic */ a d;

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.chatsvc.a$t$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2752a implements kmm.com.hummer.im.model.completion.d<kmm.com.hummer.im.service.b.c> {
            final /* synthetic */ t a;

            C2752a(t r1) {
                this.a = r1;
            }

            public void a(@NotNull kmm.com.hummer.im.service.b.c r3) {
                Intrinsics.checkNotNullParameter(r3, "result");
                kmm.com.hummer.im._internals.bridge.h.d("CHATS", this.a.e().c("send").e("onSendingSucceed"));
                t.b(this.a, new kmm.com.hummer.im.model.chat.states.a());
                t.a(this.a, r3, null);
            }

            @Override // kmm.com.hummer.im.model.completion.d
            public /* bridge */ /* synthetic */ void onSuccess(kmm.com.hummer.im.service.b.c r1) {
                a(r1);
            }
        }

        @Metadata
        public static final class b implements kmm.com.hummer.im.model.completion.b {
            final /* synthetic */ t a;
            final /* synthetic */ a b;
            final /* synthetic */ kmm.com.hummer.im.model.chat.c c;

            b(t r1, a r2, kmm.com.hummer.im.model.chat.c r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kmm.com.hummer.im.model.completion.b
            public void a(@NotNull kmm.com.hummer.im.f r4) {
                Intrinsics.checkNotNullParameter(r4, "error");
                kmm.com.hummer.im._internals.bridge.h.b("CHATS", this.a.e().c("send").e("onSendingFailed").c("error", r4));
                if (r4.a == 1005) goto L8;
                a r0 = this.b;
                String r1 = this.c.p();
                if (r1 != null) goto L7;
                r1 = "";
            L7:
                a.V(r0, r1);
            L8:
                t.b(this.a, new kmm.com.hummer.im.model.chat.states.c(r4));
                t.d(this.a, null, r4, 1, null);
            }
        }

        @Metadata
        public static final class c implements kmm.com.hummer.im._internals.bridge.i {
            final /* synthetic */ kmm.com.hummer.im.model.chat.c a;
            final /* synthetic */ kmm.com.hummer.im.model.chat.c.a b;
            final /* synthetic */ a c;

            c(kmm.com.hummer.im.model.chat.c r1, kmm.com.hummer.im.model.chat.c.a r2, a r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kmm.com.hummer.im._internals.bridge.i
            public void run() {
                this.a.I(this.b);
                a.O(this.c, this.a, this.b);
            }
        }

        t(kmm.com.hummer.im.b<kmm.com.hummer.im.service.b.c> r1, kmm.com.hummer.im.model.chat.c r2, a r3) {
            this.c = r2;
            this.d = r3;
            this.a = new kmm.com.hummer.im._internals.log.trace.a.b();
            this.b = new kmm.com.hummer.im.model.completion.g(r1);
        }

        public static final /* synthetic */ void a(t r0, kmm.com.hummer.im.service.b.c r1, kmm.com.hummer.im.f r2) {
            r0.c(r1, r2);
        }

        public static final /* synthetic */ void b(t r0, kmm.com.hummer.im.model.chat.c.a r1) {
            r0.g(r1);
        }

        private final void c(kmm.com.hummer.im.service.b.c r5, kmm.com.hummer.im.f r6) {
            a.L(this.d, this.c);
            if (r5 == null) goto L5;
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", this.a.c("send").e("finish"));
            kmm.com.hummer.im.model.completion.a.e(this.b, r5);
            return;
        L5:
            if (r6 != null) goto L7;
            r6 = new kmm.com.hummer.im.f(-1, "response is null");
        L7:
            kmm.com.hummer.im._internals.bridge.h.c("CHATS", r6, this.a.c("send").e("finish"));
            kmm.com.hummer.im.model.completion.a.b(this.b, r6);
        }

        static /* synthetic */ void d(t r0, kmm.com.hummer.im.service.b.c r1, kmm.com.hummer.im.f r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L5;
            r1 = null;
        L5:
            r0.c(r1, r2);
        }

        private final void f() {
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", this.a.c("send").e("performSending"));
            g(new kmm.com.hummer.im.model.chat.states.b());
            a r0 = this.d;
            String r1 = this.c.p();
            String r2 = "";
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            a.y(r0, r1);
            kmm.com.hummer.im.model.completion.g r3 = new kmm.com.hummer.im.model.completion.g().f(new C2752a(this)).e(new b(this, this.d, this.c));
            kmm.com.hummer.im.service.a.c r4 = C2750a.c(a.j, this.c, r3);
            if (r4 != null) goto L12;
            kmm.com.hummer.im.f r5 = new kmm.com.hummer.im.f(1002, "该消息未被支持，请检查插件是否注册");
            a r6 = this.d;
            String r7 = this.c.p();
            if (r7 == null) goto L11;
            r2 = r7;
        L11:
            a.V(r6, r2);
            g(new kmm.com.hummer.im.model.chat.states.c(r5));
            d(this, null, r5, 1, null);
            return;
        L12:
            kmm.com.hummer.im.service.a r8 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
            if (r8 == null) goto L17;
            r8.r(r4);
            return;
        }

        private final void g(kmm.com.hummer.im.model.chat.c.a r5) {
            kmm.com.hummer.im._internals.bridge.f.a.c().b(new c(this.c, r5, this.d));
        }

        private final void h() {
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("send").e("start").c(RemoteMessageConst.MessageBody.MSG, this.c));
            a.N(this.d, this.c);
            g(new kmm.com.hummer.im.model.chat.states.e(null, 1, null));
            if ((this.c.b() instanceof kmm.com.hummer.im.model.chat.b.d) == false) goto L9;
            kmm.com.hummer.im.model.chat.b r0 = this.c.b();
            if (r0 == null) goto L8;
            ((kmm.com.hummer.im.model.chat.b.d) r0).a(this);
            return;
        L8:
            throw new NullPointerException("null cannot be cast to non-null type kmm.com.hummer.im.model.chat.Content.Preparable");
        L9:
            f();
        }

        private final void i() {
            if (this.c.k() == null) goto L5;
            return;
        L5:
            long r0 = kmm.com.hummer.im._internals.bridge.m.a.a();
            this.c.E(kmm.com.hummer.im.d.a.u());
            this.c.L(r0);
            this.c.F(r0);
            this.c.M(kmm.com.hummer.im._internals.bridge.n.a.a());
            this.c.I(new kmm.com.hummer.im.model.chat.states.d());
        }

        @NotNull
        public final kmm.com.hummer.im._internals.log.trace.a.b e() {
            return this.a;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (kmm.com.hummer.im.d.a.D() == true) goto L6;
            kmm.com.hummer.im.f r0 = new kmm.com.hummer.im.f(1011, "User not login, or using anonymous mode");
        L24:
            if (r0 == null) goto L27;
            kmm.com.hummer.im._internals.bridge.h.d("CHATS", this.a.c("send").e("run").c("error", r0));
            kmm.com.hummer.im.model.completion.a.b(this.b, r0);
            return;
        L27:
            i();
            h();
            return;
        L6:
            if (this.c.e() != null) goto L9;
            r0 = new kmm.com.hummer.im.f(1002, "Bad message, no receiver found");
            goto L24
        L9:
            if (this.c.k() == null) goto L14;
            if ((this.c.k() instanceof kmm.com.hummer.im.model.chat.states.c) == true) goto L14;
            r0 = new kmm.com.hummer.im.f(1002, "Bad message, unexpected state: " + this.c.k());
        L14:
            if (this.c.k() == null) goto L21;
            if (this.c.i() != null) goto L18;
        L19:
            r0 = new kmm.com.hummer.im.f(1002, "Bad message: " + this.c);
            goto L24
        L18:
            if (this.c.p() == null) goto L19;
        L23:
            r0 = null;
            goto L24
        L21:
            if (this.c.b() != null) goto L23;
            r0 = new kmm.com.hummer.im.f(1002, "Bad message: Null content");
            goto L24
        }
    }

    @Metadata
    public static final class u implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ a a;

        u(a r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            if (a.F(this.a) == true) goto L5;
            return;
        L5:
            boolean r2 = false;
            a.S(this.a, false);
            List r1 = kotlin.collections.r.U0(a.E(this.a));     // Catch: Exception -> L17
            kmm.com.hummer.im._internals.bridge.g r3 = kmm.com.hummer.im._internals.bridge.g.a;     // Catch: Exception -> L17
            StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L17
            r4.append("HMR_receivedUuids_");     // Catch: Exception -> L17
            r4.append(kmm.com.hummer.im.d.a.s());     // Catch: Exception -> L17
            r4.append('_');     // Catch: Exception -> L17
            kmm.com.hummer.im.model.id.e r5 = a.C(this.a);     // Catch: Exception -> L17
            if (r5 == null) goto L9;
            Long r6 = Long.valueOf(r5.b());     // Catch: Exception -> L17
        L10:
            r4.append(r6);     // Catch: Exception -> L17
            r4.append(".json");     // Catch: Exception -> L17
            String r7 = r3.a(r4.toString(), false);     // Catch: Exception -> L17
            kotlinx.serialization.json.a.C2802a r8 = kotlinx.serialization.json.a.d;     // Catch: Exception -> L17
            String r9 = r8.c(kotlinx.serialization.h.b(r8.a(), z.n(List.class, KTypeProjection.c.a(z.m(d.class)))), r1);     // Catch: Exception -> L17
            if (r9.length() <= 0) goto L13;
            r2 = true;
        L13:
            if (r2 == false) goto L15;
            r3.c(r7, r9);     // Catch: Exception -> L17
        L15:
            kmm.com.hummer.im._internals.bridge.h.a("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("storeCacheReceivedUuids").c("f", r7).c("total", Integer.valueOf(r1.size())));     // Catch: Exception -> L17
            return;
        L9:
            r6 = null;
        L17:
            e = move-exception;
            kmm.com.hummer.im._internals.bridge.h.b("CHATS", "storeCacheReceivedUuids exception: " + e);
        }
    }

    static {
        j = new C2750a(null);
        k = new ArrayList();
        l = new ArrayList();
    }

    public a() {
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.f = new LinkedHashSet();
        this.g = new ArrayList();
        this.h = new LinkedHashSet();
        this.i = new ArrayList();
    }

    public static final /* synthetic */ void A(a r0, kmm.com.hummer.im.model.chat.c r1) {
        r0.a0(r1);
    }

    public static final /* synthetic */ boolean B(a r0, kmm.com.hummer.im.model.chat.c r1) {
        return r0.b0(r1);
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.id.e C(a r0) {
        return r0.d;
    }

    public static final /* synthetic */ Map D(a r0) {
        return r0.b;
    }

    public static final /* synthetic */ List E(a r0) {
        return r0.g;
    }

    public static final /* synthetic */ boolean F(a r0) {
        return r0.e;
    }

    public static final /* synthetic */ List G() {
        return l;
    }

    public static final /* synthetic */ String H(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ List I() {
        return k;
    }

    public static final /* synthetic */ void J(kmm.com.hummer.im.model.chat.c r0, a r1, b r2) {
        f0(r0, r1, r2);
    }

    public static final /* synthetic */ void K(a r0, kmm.com.hummer.im.model.chat.c r1) {
        r0.h0(r1);
    }

    public static final /* synthetic */ void L(a r0, kmm.com.hummer.im.model.chat.c r1) {
        r0.i0(r1);
    }

    public static final /* synthetic */ void M(a r0, kmm.com.hummer.im.model.chat.c r1) {
        r0.j0(r1);
    }

    public static final /* synthetic */ void N(a r0, kmm.com.hummer.im.model.chat.c r1) {
        r0.k0(r1);
    }

    public static final /* synthetic */ void O(a r0, kmm.com.hummer.im.model.chat.c r1, kmm.com.hummer.im.model.chat.c.a r2) {
        r0.m0(r1, r2);
    }

    public static final /* synthetic */ void P(a r0, kmm.com.hummer.im.model.chat.c r1, kmm.com.hummer.im.model.chat.c.a r2) {
        n0(r0, r1, r2);
    }

    public static final /* synthetic */ void Q(a r0, kmm.com.hummer.im.model.chat.c r1) {
        r0.o0(r1);
    }

    public static final /* synthetic */ void R(a r0) {
        r0.p0();
    }

    public static final /* synthetic */ void S(a r0, boolean r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void T(a r0) {
        r0.q0();
    }

    public static final /* synthetic */ d U(a r0, kmm.com.hummer.im.model.chat.c r1) {
        return r0.r0(r1);
    }

    public static final /* synthetic */ void V(a r0, String r1) {
        r0.s0(r1);
    }

    private final boolean W(kmm.com.hummer.im.model.chat.c r2) {
        return kotlin.collections.r.Y(this.h, r2.p());
    }

    private final boolean X(kmm.com.hummer.im.model.chat.c r2) {
        List<String> r0 = this.i;
        if (r2 == null) goto L5;
        String r3 = r2.p();
    L7:
        return kotlin.collections.r.Y(r0, r3);
    L5:
        r3 = null;
        goto L7
    }

    private final void Y(String r2) {
        this.f.add(r2);
    }

    private final void Z(d r4) {
        if (this.g.size() < 1000) goto L5;
        d r0 = this.g.remove(0);
        this.h.remove(r0.b());
    L5:
        String r1 = r4.b();
        this.g.add(0, r4);
        this.h.add(r1);
        this.e = true;
    }

    private final void a0(kmm.com.hummer.im.model.chat.c r3) {
        if (this.i.size() < 10) goto L5;
        this.i.remove(0);
    L5:
        List<String> r0 = this.i;
        String r4 = r3.p();
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r0.add(r4);
    }

    private final boolean b0(kmm.com.hummer.im.model.chat.c r3) {
        if (kotlin.collections.r.Y(this.f, r3.p()) == false) goto L5;
        Set<String> r0 = this.f;
        String r4 = r3.p();
        e0.a(r0).remove(r4);
        return true;
    L5:
        return false;
    }

    private final void c0(kmm.com.hummer.im.model.chat.c r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new g(this, r3));
    }

    private final void d0(kmm.com.hummer.im.model.chat.c r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3.k() instanceof kmm.com.hummer.im.model.chat.states.f) == false) goto L16;
        if (X(r3) == false) goto L13;
        kmm.com.hummer.im._internals.log.trace.a r0 = kmm.com.hummer.im._internals.log.trace.a.f.a("dispatchMessage").e("重复撤回");
        String r4 = r3.p();
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        kmm.com.hummer.im._internals.bridge.h.e("CHATS", r0.c("uuid", r4));
        return;
    L13:
        o0(r3);
        a0(r3);
        return;
    L16:
        if ((r3.k() instanceof kmm.com.hummer.im.model.chat.states.a) == false) goto L19;
        l0(r3);
        return;
    }

    private final void e0(kmm.com.hummer.im.model.chat.c r3, b r4) {
        kmm.com.hummer.im._internals.bridge.f.a.c().b(new h(r3, this, r4));
    }

    private static final void f0(kmm.com.hummer.im.model.chat.c r2, a r3, b r4) {
        kmm.com.hummer.im.model.id.d r5 = r2.n();
        if (r5 == null) goto L6;
        String r6 = Long.valueOf(r5.a()).toString();
        if (r6 == null) goto L6;
    L7:
        Set<kmm.com.hummer.im.service.b.InterfaceC2786b> r7 = r3.b.get(r6);
        if (r7 == null) goto L11;
        Set r8 = kotlin.collections.r.Y0(r7);
        if (r8 == null) goto L11;
    L12:
        Set<kmm.com.hummer.im.service.b.InterfaceC2786b> r9 = r3.b.get("default_message_listener_key");
        if (r9 == null) goto L15;
        r8.addAll(kotlin.collections.r.Y0(r9));
    L15:
        Iterator r10 = r8.iterator();
    L17:
        if (r10.hasNext() == false) goto L19;
        r4.a((kmm.com.hummer.im.service.b.InterfaceC2786b) r10.next());
        goto L17
    L19:
        return;
    L11:
        r8 = new LinkedHashSet();
    L6:
        r6 = "";
        goto L7
    }

    private final void g0() {
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new i(this));
    }

    private final void h0(kmm.com.hummer.im.model.chat.c r2) {
        e0(r2, new j(r2));
    }

    private final void i0(kmm.com.hummer.im.model.chat.c r2) {
        e0(r2, new k(r2));
    }

    private final void j0(kmm.com.hummer.im.model.chat.c r2) {
        e0(r2, new l(r2));
    }

    private final void k0(kmm.com.hummer.im.model.chat.c r2) {
        e0(r2, new m(r2));
    }

    private final void l0(kmm.com.hummer.im.model.chat.c r2) {
        e0(r2, new n(r2));
    }

    private final void m0(kmm.com.hummer.im.model.chat.c r3, kmm.com.hummer.im.model.chat.c.a r4) {
        kmm.com.hummer.im._internals.bridge.f.a.c().b(new o(this, r3, r4));
    }

    private static final void n0(a r2, kmm.com.hummer.im.model.chat.c r3, kmm.com.hummer.im.model.chat.c.a r4) {
        Map<String, Set<kmm.com.hummer.im.service.b.d>> r0 = r2.c;
        String r1 = r3.p();
        if (r1 != null) goto L5;
        return;
    L5:
        Set<kmm.com.hummer.im.service.b.d> r5 = r0.get(r1);
        if (r5 == null) goto L11;
        Iterator r6 = kotlin.collections.r.Y0(r5).iterator();
    L9:
        if (r6.hasNext() == false) goto L11;
        ((kmm.com.hummer.im.service.b.d) r6.next()).a(r3, r4);
    L11:
        Set<kmm.com.hummer.im.service.b.d> r7 = r2.c.get("default_state_listener_key");
        if (r7 == null) goto L17;
        Iterator r8 = kotlin.collections.r.Y0(r7).iterator();
    L15:
        if (r8.hasNext() == false) goto L20;
        ((kmm.com.hummer.im.service.b.d) r8.next()).a(r3, r4);
        goto L15
    L20:
        return;
    }

    private final void o0(kmm.com.hummer.im.model.chat.c r2) {
        e0(r2, new p(r2));
    }

    private final void p0() {
        s r1 = new s(this.a, this, 10000);
        kmm.com.hummer.im._internals.bridge.f.a.f().a(10000, r1);
    }

    private final void q0() {
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new u(this));
    }

    private final d r0(kmm.com.hummer.im.model.chat.c r4) {
        long r1 = r4.j();
        String r5 = r4.p();
        if (r5 != null) goto L6;
        r5 = "";
    L6:
        return new d(r1, r5);
    }

    private final void s0(String r2) {
        this.f.remove(r2);
    }

    public static final /* synthetic */ boolean x(a r0, kmm.com.hummer.im.model.chat.c r1) {
        return r0.W(r1);
    }

    public static final /* synthetic */ void y(a r0, String r1) {
        r0.Y(r1);
    }

    public static final /* synthetic */ void z(a r0, d r1) {
        r0.Z(r1);
    }

    @Override // kmm.com.hummer.im.service.a.b
    public void a(@NotNull String r2, @NotNull String r3, @NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r2, "serviceName");
        Intrinsics.checkNotNullParameter(r3, "functionName");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        c0(C2750a.a(j, r2, r3, r4));
    }

    @Override // kmm.com.hummer.im.service.b
    public void b(@NotNull kmm.com.hummer.im.model.chat.c r9, @Nullable kmm.com.hummer.im.a r10) {
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        kmm.com.hummer.im.model.completion.f r1 = new kmm.com.hummer.im.model.completion.f(r10);
        kmm.com.hummer.im.d r11 = kmm.com.hummer.im.d.a;
        if (r11.D() == true) goto L8;
        kmm.com.hummer.im.f r12 = new kmm.com.hummer.im.f(1011, "Hummer not open, or using anonymous mode");
    L5:
        kmm.com.hummer.im.model.completion.a.a(r1, r12);
        return;
    L8:
        if (kmm.com.hummer.im._internals.d.a.a(r11.u(), r9.i()) == true) goto L11;
        kmm.com.hummer.im._internals.bridge.h.b("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("revoke").c("sender", r9.i()).c("current user", r11.u()));
        r12 = new kmm.com.hummer.im.f(1002, "Can't not revoke message which is not send by current user.");
        goto L5
    L11:
        if ((r9.e() instanceof kmm.com.hummer.im.model.id.e) == true) goto L13;
        kmm.com.hummer.im._internals.bridge.h.b("CHATS", kmm.com.hummer.im._internals.log.trace.a.f.a("revoke").c("target", kmm.com.hummer.im._internals.chatsvc.b.b(r9.n())).c("current user", r11.u()).c("sender", r9.i()));
        r12 = new kmm.com.hummer.im.f(1002, "The hummer just support revoke p2p message.");
        goto L5
    L13:
        kmm.com.hummer.im._internals.log.trace.a r13 = kmm.com.hummer.im._internals.log.trace.a.f.a("revoke");
        String r2 = r9.p();
        if (r2 != null) goto L16;
        r2 = "";
    L16:
        kmm.com.hummer.im._internals.bridge.h.d("CHATS", r13.c(CrashHianalyticsData.MESSAGE, r2));
        kmm.com.hummer.im.service.a r14 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r14 == null) goto L20;
        r14.r(new kmm.com.hummer.im._internals.chatsvc.d(r9, ImProto.RevokeOption.kMarkMessage, new kmm.com.hummer.im.model.completion.f().m(new q(r9, this, r1)).l(new r(r1))));
        return;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] d() {
        return new kotlin.reflect.c[]{z.b(MQService.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void f() {
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L5;
        r0.i(this);
    L5:
        this.a = null;
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] g() {
        return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im.service.a.class)};
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void h() {
        MQService r0 = (MQService) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(MQService.class));
        if (r0 == null) goto L5;
        r0.m(this);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        kmm.com.hummer.im._internals.bridge.h.e("CHATS", "registerMsgParser fail");
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // kmm.com.hummer.im.service.MQService.b
    public void k(@NotNull ImProto.c r9, @NotNull w r10, boolean r11, long r12) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r10, "fromSource");
        int r0 = r9.a();
        ImProto r1 = ImProto.a;
        if (r0 != r1.d(ImProto.Action.kRevokeP2PChat)) goto L5;
    L9:
        d0(C2750a.b(j, r9, r10, r11, r12));
        return;
    L5:
        if (r9.a() == r1.d(ImProto.Action.kRevokeAppSessionChat)) goto L9;
        c0(C2750a.b(j, r9, r10, r11, r12));
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    @Override // kmm.com.hummer.im.service.b
    public void m(@Nullable kmm.com.hummer.im.model.id.d r4, @NotNull kmm.com.hummer.im.service.b.InterfaceC2786b r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = "default_message_listener_key";
        if (r4 == null) goto L5;
        r0.element = String.valueOf(r4.a());
    L5:
        kmm.com.hummer.im._internals.bridge.f.a.c().c(new f(this, r0, r5));
    }

    @Override // kmm.com.hummer.im.service.b
    public void o(@NotNull kmm.com.hummer.im.model.chat.c r3, @Nullable kmm.com.hummer.im.b<kmm.com.hummer.im.service.b.c> r4) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new t(r4, r3, this));
    }

    @Override // kmm.com.hummer.im.service.b
    public void p(@NotNull kmm.com.hummer.im.model.chat.c r1, @Nullable kmm.com.hummer.im.a r2) {
        kmm.com.hummer.im.service.b.a.a(this, r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    public void s(@NotNull kmm.com.hummer.im.model.completion.f r5) {
        Intrinsics.checkNotNullParameter(r5, "completion");
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) kmm.com.hummer.im._internals.bridge.k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L5;
        r0.n(this);
    L5:
        kmm.com.hummer.im._internals.d r1 = kmm.com.hummer.im._internals.d.a;
        kmm.com.hummer.im.model.id.e r2 = this.d;
        kmm.com.hummer.im.d r3 = kmm.com.hummer.im.d.a;
        if (r1.a(r2, r3.u()) == true) goto L8;
        this.g.clear();
        this.h.clear();
        this.f.clear();
        this.i.clear();
        this.a = null;
    L8:
        this.d = r3.u();
        if (this.a != null) goto L11;
        this.a = kmm.com.hummer.im._internals.bridge.n.a.a();
    L11:
        kmm.com.hummer.im.model.completion.a.d(r5);
        g0();
    }

    @Override // kmm.com.hummer.im._internals.shared.h
    @NotNull
    public kotlin.reflect.c<? extends Object>[] v() {
        return new kotlin.reflect.c[]{z.b(MQService.class)};
    }
}
