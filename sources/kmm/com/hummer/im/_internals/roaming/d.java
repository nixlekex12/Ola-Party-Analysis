package kmm.com.hummer.im._internals.roaming;

import co.touchlab.stately.collections.IsoMutableSet;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kmm.com.hummer.im._internals.bridge.k;
import kmm.com.hummer.im._internals.mq.w;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.ReplyProto;
import kmm.com.hummer.im._internals.proto.a0;
import kmm.com.hummer.im._internals.proto.y;
import kmm.com.hummer.im.service.MQService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class d implements kmm.com.hummer.im.service.d, kmm.com.hummer.im._internals.shared.h, MQService.b {

    @NotNull
    public static final a b = null;

    @NotNull
    private final IsoMutableSet<kmm.com.hummer.im.service.d.a> a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.service.d.a a;
        final /* synthetic */ d b;

        b(kmm.com.hummer.im.service.d.a r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            kmm.com.hummer.im._internals.bridge.h.d("RMSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("addListener").c("listener", this.a).c("size", Integer.valueOf(d.x(this.b).size())));
            d.x(this.b).add(this.a);
        }
    }

    @Metadata
    public static final class c implements kmm.com.hummer.im.model.completion.c {
        final /* synthetic */ kmm.com.hummer.im.model.completion.f a;

        c(kmm.com.hummer.im.model.completion.f r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.c
        public void onSuccess() {
            kmm.com.hummer.im.model.completion.a.d(this.a);
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.roaming.d$d, reason: collision with other inner class name */
    @Metadata
    public static final class C2777d implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.model.completion.f a;

        C2777d(kmm.com.hummer.im.model.completion.f r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.model.completion.a.a(this.a, r2);
        }
    }

    @Metadata
    public static final class e implements kmm.com.hummer.im.model.completion.d<kmm.com.hummer.im._internals.proto.e> {
        final /* synthetic */ kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.chat.roaming.c>> a;
        final /* synthetic */ d b;

        e(kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.chat.roaming.c>> r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull kmm.com.hummer.im._internals.proto.e r3) {
            Intrinsics.checkNotNullParameter(r3, "result");
            kmm.com.hummer.im.model.completion.a.e(this.a, this.b.C(r3.a()));
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(kmm.com.hummer.im._internals.proto.e r1) {
            a(r1);
        }
    }

    @Metadata
    public static final class f implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.chat.roaming.c>> a;

        f(kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.chat.roaming.c>> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.model.completion.a.b(this.a, r2);
        }
    }

    @Metadata
    public static final class g implements kmm.com.hummer.im.model.completion.d<a0> {
        final /* synthetic */ d a;
        final /* synthetic */ kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.model.chat.roaming.e> b;

        g(d r1, kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.model.chat.roaming.e> r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull a0 r5) {
            Intrinsics.checkNotNullParameter(r5, "result");
            ArrayList r0 = new ArrayList();
            Iterator<y> r1 = r5.d().iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            y r2 = r1.next();
            kmm.com.hummer.im.model.chat.c r3 = d.y(this.a, r2);
            if (r3 == null) goto L4;
            r0.add(r3);
            goto L4
        L8:
            kmm.com.hummer.im.model.chat.roaming.e r4 = new kmm.com.hummer.im.model.chat.roaming.e();
            r4.d(r5.b());
            r4.f(r5.e());
            r4.e(r0);
            kmm.com.hummer.im.model.completion.a.e(this.b, r4);
        }

        @Override // kmm.com.hummer.im.model.completion.d
        public /* bridge */ /* synthetic */ void onSuccess(a0 r1) {
            a(r1);
        }
    }

    @Metadata
    public static final class h implements kmm.com.hummer.im.model.completion.b {
        final /* synthetic */ kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.model.chat.roaming.e> a;

        h(kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im.model.chat.roaming.e> r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.completion.b
        public void a(@NotNull kmm.com.hummer.im.f r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            kmm.com.hummer.im.model.completion.a.b(this.a, r2);
        }
    }

    @Metadata
    public static final class i implements kmm.com.hummer.im._internals.bridge.i {
        final /* synthetic */ kmm.com.hummer.im.service.d.a a;
        final /* synthetic */ d b;

        i(kmm.com.hummer.im.service.d.a r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // kmm.com.hummer.im._internals.bridge.i
        public void run() {
            kmm.com.hummer.im._internals.bridge.h.d("RMSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("removeListener").c("listener", this.a).c("size", Integer.valueOf(d.x(this.b).size())));
            d.x(this.b).remove(this.a);
        }
    }

    static {
        b = new a(null);
    }

    public d() {
        this.a = new IsoMutableSet(null, null, 3, null);
    }

    private final void A(ImProto.c r6) throws Exception {
        kmm.com.hummer.im._internals.proto.f r7 = kmm.com.hummer.im._internals.proto.f.Companion.a().b(r6.c()).a();
        kmm.com.hummer.im._internals.bridge.h.d("RMSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("handleChatAttrChangedNotify").c("appId", Long.valueOf(r7.a())).c("logId", Long.valueOf(r7.c())).c("size", Integer.valueOf(r7.b().size())));
        ArrayList r0 = new ArrayList();
        Iterator<ImProto.b> r8 = r7.b().iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        ImProto.b r1 = r8.next();
        kmm.com.hummer.im.model.id.d r2 = kmm.com.hummer.im._internals.chatsvc.b.a(r1.b(), r1.a());
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        Iterator r9 = r.U0(this.a).iterator();
    L10:
        if (r9.hasNext() == false) goto L12;
        ((kmm.com.hummer.im.service.d.a) r9.next()).a(r0);
        goto L10
    }

    private final kmm.com.hummer.im.model.chat.c B(y r13) {
        kmm.com.hummer.im._internals.chatsvc.c r0 = kmm.com.hummer.im._internals.chatsvc.c.a;
        byte[] r1 = r13.c();
        long r2 = r13.j();
        ImProto r4 = ImProto.a;
        return r0.g(r1, r2, r4.a(r13.a()), r13.f(), r13.e(), r13.g(), ReplyProto.a.a(r13.h()), r4.c(r13.i()), r13.d(), r4.b(r13.b()));
    }

    public static final /* synthetic */ IsoMutableSet x(d r0) {
        return r0.a;
    }

    public static final /* synthetic */ kmm.com.hummer.im.model.chat.c y(d r0, y r1) {
        return r0.B(r1);
    }

    private final void z(List<kmm.com.hummer.im.model.chat.roaming.b> r6, kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.chat.roaming.c>> r7) {
        kmm.com.hummer.im.service.a r0 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r0 == null) goto L6;
        r0.r(new kmm.com.hummer.im._internals.roaming.b(kmm.com.hummer.im.d.a.u(), r6, new kmm.com.hummer.im.model.completion.g().f(new e(r7, this)).e(new f(r7))));
        return;
    }

    @NotNull
    public final List<kmm.com.hummer.im.model.chat.roaming.c> C(@NotNull List<kmm.com.hummer.im._internals.proto.a> r15) {
        Intrinsics.checkNotNullParameter(r15, "<this>");
        ArrayList r0 = new ArrayList(r.w(r15, 10));
        Iterator<T> r16 = r15.iterator();
    L4:
        if (r16.hasNext() == false) goto L17;
        kmm.com.hummer.im._internals.proto.a r1 = (kmm.com.hummer.im._internals.proto.a) r16.next();
        kmm.com.hummer.im.model.chat.roaming.c r2 = new kmm.com.hummer.im.model.chat.roaming.c();
        ImProto.b r3 = r1.a();
        kmm.com.hummer.im.model.chat.c r4 = null;
        if (r3 == null) goto L8;
        String r5 = r3.b();
    L9:
        ImProto.b r6 = r1.a();
        if (r6 == null) goto L12;
        long r7 = r6.a();
    L13:
        kmm.com.hummer.im.model.chat.roaming.c r8 = r2.e(kmm.com.hummer.im._internals.chatsvc.b.a(r5, r7));
        if (r1.b() == null) goto L16;
        kmm.com.hummer.im._internals.chatsvc.c r9 = kmm.com.hummer.im._internals.chatsvc.c.a;
        byte[] r10 = r1.b().c();
        long r11 = r1.b().g();
        ImProto r12 = ImProto.a;
        r4 = r9.f(r10, r11, r12.a(r1.b().a()), r1.b().e(), r12.c(r1.b().f()), r1.b().d(), r12.b(r1.b().b()));
    L16:
        r0.add(r8.d(r4).f(r1.c()));
        goto L4
    L12:
        r7 = 0;
        goto L13
    L8:
        r5 = null;
        goto L9
    L17:
        return r0;
    }

    @Override // kmm.com.hummer.im.service.d
    public void a(@NotNull List<kmm.com.hummer.im.model.chat.roaming.b> r3, @Nullable kmm.com.hummer.im.b<List<kmm.com.hummer.im.model.chat.roaming.c>> r4) {
        Intrinsics.checkNotNullParameter(r3, "roamingChats");
        kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.chat.roaming.c>> r0 = new kmm.com.hummer.im.model.completion.g(r4);
        if (kmm.com.hummer.im.d.a.D() == true) goto L6;
        kmm.com.hummer.im.model.completion.a.b(r0, new kmm.com.hummer.im.f(1011, "Hummer not open, or using anonymous mode"));
        return;
    L6:
        z(r3, r0);
    }

    @Override // kmm.com.hummer.im.service.d
    public void b(@Nullable kmm.com.hummer.im.model.id.d r5, @Nullable kmm.com.hummer.im.model.chat.roaming.d r6, boolean r7, @Nullable kmm.com.hummer.im.b<kmm.com.hummer.im.model.chat.roaming.e> r8) {
        kmm.com.hummer.im.model.completion.g r0 = new kmm.com.hummer.im.model.completion.g(r8);
        if (kmm.com.hummer.im.d.a.D() == true) goto L5;
        kmm.com.hummer.im.f r9 = new kmm.com.hummer.im.f(1011, "Hummer not open, or using anonymous mode");
    L7:
        if (r5 != null) goto L9;
        r9 = new kmm.com.hummer.im.f(1002, "<target> should not be null");
    L9:
        if (r6 != null) goto L11;
        r9 = new kmm.com.hummer.im.f(1002, "<params> should not be null");
    L11:
        if (r9 == null) goto L14;
        kmm.com.hummer.im._internals.bridge.h.b("RMSVC", kmm.com.hummer.im._internals.log.trace.a.f.a("fetchMessages").e(r9.toString()));
        kmm.com.hummer.im.model.completion.a.b(r0, r9);
        return;
    L14:
        kmm.com.hummer.im.service.a r10 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r10 == null) goto L18;
        Intrinsics.e(r5);
        Intrinsics.e(r6);
        r10.r(new kmm.com.hummer.im._internals.roaming.c(r5, r6, r7, new kmm.com.hummer.im.model.completion.g().f(new g(this, r0)).e(new h(r0))));
        return;
    L18:
        return;
    L5:
        r9 = null;
        goto L7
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
        MQService r0 = (MQService) k.a.b(z.b(MQService.class));
        if (r0 == null) goto L5;
        r0.m(this);
        Unit r1 = Unit.a;
    L6:
        if (r1 != null) goto L9;
        kmm.com.hummer.im._internals.bridge.h.e("RMSVC", "registerMsgParser fail");
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // kmm.com.hummer.im.service.MQService.b
    public void k(@NotNull ImProto.c r1, @NotNull w r2, boolean r3, long r4) throws Exception {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r2, "fromSource");
        if (ImProto.a.d(ImProto.Action.kNotifyChatAttrChanged) != r1.a()) goto L6;
        A(r1);
        return;
    }

    @Override // kmm.com.hummer.im.service.d
    public void m(@NotNull kmm.com.hummer.im.model.chat.c r5, @Nullable kmm.com.hummer.im.a r6) {
        Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
        kmm.com.hummer.im.model.completion.f r0 = new kmm.com.hummer.im.model.completion.f(r6);
        if (kmm.com.hummer.im.d.a.D() == true) goto L6;
        kmm.com.hummer.im.model.completion.a.a(r0, new kmm.com.hummer.im.f(1011, "Hummer not open, or using anonymous mode"));
        return;
    L6:
        kmm.com.hummer.im.service.a r7 = (kmm.com.hummer.im.service.a) k.a.b(z.b(kmm.com.hummer.im.service.a.class));
        if (r7 == null) goto L10;
        r7.r(new kmm.com.hummer.im._internals.roaming.a(r5, new kmm.com.hummer.im.model.completion.f().m(new c(r0)).l(new C2777d(r0))));
        return;
    }

    @Override // kmm.com.hummer.im.service.d
    public void o(@NotNull kmm.com.hummer.im.service.d.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new i(r3, this));
    }

    @Override // kmm.com.hummer.im.service.d
    public void p(@NotNull kmm.com.hummer.im.service.d.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        kmm.com.hummer.im._internals.bridge.f.a.f().c(new b(r3, this));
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
