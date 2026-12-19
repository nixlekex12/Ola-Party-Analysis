package kmm.com.hummer.im._internals;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kmm.com.hummer.im._internals.bridge.j;
import kmm.com.hummer.im._internals.bridge.k;
import kmm.com.hummer.im._internals.mq.w;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.shared.f;
import kmm.com.hummer.im._internals.shared.h;
import kmm.com.hummer.im.model.completion.g;
import kmm.com.hummer.im.service.ChannelStateService;
import kmm.com.hummer.im.service.MQService;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class SPCoreModuleLoader implements f {

    @NotNull
    public static final a Companion = null;

    @Metadata
    public static final class a {

        /* JADX INFO: renamed from: kmm.com.hummer.im._internals.SPCoreModuleLoader$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C2746a implements kmm.com.hummer.im._internals.chatsvc.a.e {
            C2746a() {
            }

            @Override // kmm.com.hummer.im._internals.chatsvc.a.e
            @Nullable
            public kmm.com.hummer.im.service.a.c a(@NotNull kmm.com.hummer.im.model.chat.c r2, @NotNull g<kmm.com.hummer.im.service.b.c> r3) {
                Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
                Intrinsics.checkNotNullParameter(r3, "completion");
                if ((r2.i() instanceof kmm.com.hummer.im.model.id.e) == false) goto L9;
                if ((r2.e() instanceof kmm.com.hummer.im.model.id.e) == false) goto L9;
                return new kmm.com.hummer.im._internals.chatsvc.f(r2, r3);
            L9:
                if ((r2.e() instanceof kmm.com.hummer.im.model.id.a) == true) goto L13;
                return null;
            L13:
                return new kmm.com.hummer.im._internals.chatsvc.e(r2, r3);
            }
        }

        @Metadata
        public static final class b implements kmm.com.hummer.im._internals.chatsvc.a.c {
            b() {
            }

            @Override // kmm.com.hummer.im._internals.chatsvc.a.c
            @Nullable
            public kmm.com.hummer.im.model.chat.c a(@NotNull String r2, @NotNull String r3, @NotNull byte[] r4) {
                Intrinsics.checkNotNullParameter(r2, "serviceName");
                Intrinsics.checkNotNullParameter(r3, "functionName");
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
                return null;
            }

            @Override // kmm.com.hummer.im._internals.chatsvc.a.c
            @Nullable
            public kmm.com.hummer.im.model.chat.c b(@NotNull ImProto.c r11, @NotNull w r12) {
                Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.MSG);
                Intrinsics.checkNotNullParameter(r12, "fromSource");
                kmm.com.hummer.im._internals.chatsvc.c r1 = kmm.com.hummer.im._internals.chatsvc.c.a;
                byte[] r2 = r11.c();
                long r3 = r11.j();
                ImProto r13 = ImProto.a;
                return r1.f(r2, r3, r13.a(r11.a()), r11.f(), r13.c(r11.g()), r11.e(), r13.b(r11.b()));
            }

            @NotNull
            public String toString() {
                return "Core";
            }
        }

        @Metadata
        public static final class c implements kmm.com.hummer.im.model.id.c.a {
            c() {
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(a r0) {
            r0.e();
        }

        public static final /* synthetic */ void b(a r0) {
            r0.f();
        }

        public static final /* synthetic */ void c(a r0) {
            r0.g();
        }

        public static final /* synthetic */ void d(a r0) {
            r0.i();
        }

        private final void e() {
        }

        private final void f() {
            kmm.com.hummer.im._internals.chatsvc.a.C2750a r0 = kmm.com.hummer.im._internals.chatsvc.a.j;
            r0.h(new C2746a());
            r0.g(new b());
        }

        private final void g() {
            h();
        }

        private final void h() {
            kmm.com.hummer.im.model.id.c.a.a(new c());
        }

        private final void i() {
            kmm.com.hummer.im._internals.shared.c r0 = kmm.com.hummer.im._internals.shared.c.a;
            kmm.com.hummer.im.d r4 = kmm.com.hummer.im.d.a;
            r0.a(40, "Welcome to Hummer", new String[][]{new String[]{"version", r4.y()}, new String[]{"appId", String.valueOf(r4.s())}});
        }
    }

    @Metadata
    public static final class b implements h {
        public b() {
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        @Nullable
        public kotlin.reflect.c<? extends Object>[] d() {
            return null;
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        public void f() {
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        @NotNull
        public kotlin.reflect.c<? extends Object>[] g() {
            return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im.service.a.class)};
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        public void h() {
            a r0 = SPCoreModuleLoader.Companion;
            a.a(r0);
            a.c(r0);
            a.b(r0);
            MQService r1 = (MQService) k.a.b(z.b(MQService.class));
            if (r1 == null) goto L5;
            r1.k(new w(new w.c(null, kmm.com.hummer.im.d.a.B(), 300000)));
        L5:
            if (r1 == null) goto L8;
            r1.k(new w(new w.d(1, null)));
            return;
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        public void s(@NotNull kmm.com.hummer.im.model.completion.f r2) {
            Intrinsics.checkNotNullParameter(r2, "completion");
            kmm.com.hummer.im.model.completion.a.d(r2);
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        @Nullable
        public kotlin.reflect.c<? extends Object>[] v() {
            return null;
        }
    }

    static {
        Companion = new a(null);
    }

    public SPCoreModuleLoader() {
    }

    @Override // kmm.com.hummer.im._internals.shared.f
    @NotNull
    public Map<kotlin.reflect.c<? extends Object>, h> getServices() {
        return j0.k(new Pair[]{o.a(z.b(j.class), j.a), o.a(z.b(kmm.com.hummer.im._internals.services.user.a.class), new kmm.com.hummer.im._internals.user.b()), o.a(z.b(MQService.class), new kmm.com.hummer.im._internals.mq.d()), o.a(z.b(kmm.com.hummer.im.service.b.class), new kmm.com.hummer.im._internals.chatsvc.a()), o.a(z.b(b.class), new b()), o.a(z.b(kmm.com.hummer.im.service.e.class), new kmm.com.hummer.im._internals.services.upload.a()), o.a(z.b(kmm.com.hummer.im.service.d.class), new kmm.com.hummer.im._internals.roaming.d()), o.a(z.b(kmm.com.hummer.im.service.c.class), new kmm.com.hummer.im._internals.replyInfo.b()), o.a(z.b(ChannelStateService.class), new kmm.com.hummer.im._internals.channel.a())});
    }

    @Override // kmm.com.hummer.im._internals.shared.f
    public void initModule() {
        a.d(Companion);
    }
}
