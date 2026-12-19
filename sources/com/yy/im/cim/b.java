package com.yy.im.cim;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kmm.com.hummer.im.State;
import kmm.com.hummer.im._internals.mq.w;
import kmm.com.hummer.im.model.chat.RevokeType;
import kmm.com.hummer.im.model.chat.replyInfo.MessageReference;
import kmm.com.hummer.im.service.MQService;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;
        public static final /* synthetic */ int[] c = null;
        public static final /* synthetic */ int[] d = null;
        public static final /* synthetic */ int[] e = null;

        static {
            int[] r0 = new int[CIMProxy.ChannelState.values().length];
            r0[CIMProxy.ChannelState.Disconnected.ordinal()] = 1;     // Catch: NoSuchFieldError -> L30
        L70:
            r0[CIMProxy.ChannelState.Connecting.ordinal()] = 2;     // Catch: NoSuchFieldError -> L31
        L80:
            r0[CIMProxy.ChannelState.Connected.ordinal()] = 3;     // Catch: NoSuchFieldError -> L32
        L8:
            a = r0;
            int[] r1 = new int[State.values().length];
            r1[State.Unavailable.ordinal()] = 1;     // Catch: NoSuchFieldError -> L33
        L72:
            r1[State.Opening.ordinal()] = 2;     // Catch: NoSuchFieldError -> L34
        L82:
            r1[State.Opened.ordinal()] = 3;     // Catch: NoSuchFieldError -> L35
        L48:
            r1[State.Closing.ordinal()] = 4;     // Catch: NoSuchFieldError -> L36
        L56:
            r1[State.Closed.ordinal()] = 5;     // Catch: NoSuchFieldError -> L37
        L15:
            b = r1;
            int[] r2 = new int[CIMProxy.MessageReference.Type.values().length];
            r2[CIMProxy.MessageReference.Type.Root.ordinal()] = 1;     // Catch: NoSuchFieldError -> L38
        L50:
            r2[CIMProxy.MessageReference.Type.Children.ordinal()] = 2;     // Catch: NoSuchFieldError -> L39
        L58:
            r2[CIMProxy.MessageReference.Type.Default.ordinal()] = 3;     // Catch: NoSuchFieldError -> L40
        L19:
            c = r2;
            int[] r3 = new int[RevokeType.values().length];
            r3[RevokeType.UserRevoke.ordinal()] = 1;     // Catch: NoSuchFieldError -> L41
        L52:
            r3[RevokeType.ReportRevoke.ordinal()] = 2;     // Catch: NoSuchFieldError -> L42
        L60:
            r3[RevokeType.Unrecognized.ordinal()] = 3;     // Catch: NoSuchFieldError -> L43
        L23:
            d = r3;
            int[] r4 = new int[CIMProxy.FetchStrategy.values().length];
            r4[CIMProxy.FetchStrategy.Continuously.ordinal()] = 1;     // Catch: NoSuchFieldError -> L44
        L62:
            r4[CIMProxy.FetchStrategy.SkipFetched.ordinal()] = 2;     // Catch: NoSuchFieldError -> L45
        L68:
            r4[CIMProxy.FetchStrategy.ReloadHistories.ordinal()] = 3;     // Catch: NoSuchFieldError -> L46
        L78:
            r4[CIMProxy.FetchStrategy.IgnoreBefore.ordinal()] = 4;     // Catch: NoSuchFieldError -> L47
        L28:
            e = r4;
        }
    }

    /* JADX INFO: renamed from: com.yy.im.cim.b$b, reason: collision with other inner class name */
    public static final class C2558b implements kmm.com.hummer.im.model.chat.b.a {
        final /* synthetic */ CIMProxy.d a;

        C2558b(CIMProxy.d r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.model.chat.b.a
        @NotNull
        public kmm.com.hummer.im.model.chat.b a(@Nullable byte[] r2) {
            return this.a.a(r2);
        }

        @Override // kmm.com.hummer.im.model.chat.b.a
        @NotNull
        public byte[] b(@Nullable kmm.com.hummer.im.model.chat.b r2) {
            return this.a.b((CIMProxy.h) r2);
        }

        @Override // kmm.com.hummer.im.model.chat.b.a
        public int type() {
            return this.a.type();
        }
    }

    public static final class c implements kmm.com.hummer.im.a {
        final /* synthetic */ CIMProxy.e a;

        c(CIMProxy.e r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.a
        public void a(@NotNull kmm.com.hummer.im.f r3) {
            Intrinsics.checkNotNullParameter(r3, "err");
            this.a.a(b.a.c(r3));
        }

        @Override // kmm.com.hummer.im.a
        public void onSuccess() {
            this.a.onSuccess();
        }
    }

    public static final class d implements kmm.com.hummer.im.service.a {

        @NotNull
        private final Map<kmm.com.hummer.im.service.a.b, CIMProxy.r> a;

        @NotNull
        private final Map<kmm.com.hummer.im.service.a.d, CIMProxy.e0> b;
        final /* synthetic */ com.yy.im.cim.service.b c;

        d(com.yy.im.cim.service.b r1) {
            this.c = r1;
            this.a = new LinkedHashMap();
            this.b = new LinkedHashMap();
        }

        @Override // kmm.com.hummer.im.service.a
        public void c(@NotNull kmm.com.hummer.im.service.a.e r2) {
            Intrinsics.checkNotNullParameter(r2, "handler");
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        @Nullable
        public kotlin.reflect.c<? extends Object>[] d() {
            return null;
        }

        @Override // kmm.com.hummer.im.service.a
        public void e(@NotNull Set<String> r3, @Nullable kmm.com.hummer.im.a r4) {
            Intrinsics.checkNotNullParameter(r3, "groups");
            com.yy.im.cim.service.b r0 = this.c;
            if (r4 == null) goto L5;
            CIMProxy.e r5 = b.a.a(r4);
        L6:
            r0.h(r3, r5);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        public void f() {
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        @NotNull
        public kotlin.reflect.c<? extends Object>[] g() {
            return new kotlin.reflect.c[]{z.b(kmm.com.hummer.im._internals.services.user.a.class)};
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        public void h() {
        }

        @Override // kmm.com.hummer.im.service.a
        public void i(@NotNull kmm.com.hummer.im.service.a.b r3) {
            Intrinsics.checkNotNullParameter(r3, "handler");
            Map<kmm.com.hummer.im.service.a.b, CIMProxy.r> r0 = this.a;
            monitor-enter(r0);
            CIMProxy.r r4 = this.a.remove(r3);     // Catch: Throwable -> L9
            Unit r1 = Unit.a;     // Catch: Throwable -> L9
            monitor-exit(r0);
            if (r4 == null) goto L14;
            this.c.p(r4);
            return;
        L14:
            return;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // kmm.com.hummer.im.service.a
        public void j(@NotNull kmm.com.hummer.im.service.a.d r3) {
            Intrinsics.checkNotNullParameter(r3, "listener");
            Map<kmm.com.hummer.im.service.a.d, CIMProxy.e0> r0 = this.b;
            monitor-enter(r0);
            CIMProxy.e0 r4 = this.b.remove(r3);     // Catch: Throwable -> L9
            Unit r1 = Unit.a;     // Catch: Throwable -> L9
            monitor-exit(r0);
            if (r4 == null) goto L14;
            this.c.i(r4);
            return;
        L14:
            return;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // kmm.com.hummer.im.service.a
        public void l(@NotNull kmm.com.hummer.im.service.a.e r2) {
            Intrinsics.checkNotNullParameter(r2, "handler");
        }

        @Override // kmm.com.hummer.im.service.a
        public void n(@NotNull kmm.com.hummer.im.service.a.b r4) {
            Intrinsics.checkNotNullParameter(r4, "handler");
            CIMProxy.r r0 = b.a.f(r4);
            Map<kmm.com.hummer.im.service.a.b, CIMProxy.r> r1 = this.a;
            monitor-enter(r1);
            this.a.put(r4, r0);     // Catch: Throwable -> L8
            Unit r5 = Unit.a;     // Catch: Throwable -> L8
            monitor-exit(r1);
            this.c.c(r0);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // kmm.com.hummer.im.service.a
        public void q(@NotNull kmm.com.hummer.im.service.a.d r4) {
            Intrinsics.checkNotNullParameter(r4, "listener");
            CIMProxy.e0 r0 = b.a.k(r4);
            Map<kmm.com.hummer.im.service.a.d, CIMProxy.e0> r1 = this.b;
            monitor-enter(r1);
            this.b.put(r4, r0);     // Catch: Throwable -> L8
            Unit r5 = Unit.a;     // Catch: Throwable -> L8
            monitor-exit(r1);
            this.c.r(r0);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // kmm.com.hummer.im.service.a
        public void r(@NotNull kmm.com.hummer.im.service.a.c r3) {
            Intrinsics.checkNotNullParameter(r3, "rpc");
            if ((r3 instanceof kmm.com.hummer.im._internals.c) == false) goto L5;
            com.yy.im.cim.service.b r0 = this.c;
            CIMProxy.t r1 = new CIMProxy.j((kmm.com.hummer.im._internals.c) r3);
        L6:
            r0.q(r1);
            return;
        L5:
            r0 = this.c;
            r1 = new CIMProxy.t(r3);
            goto L6
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        public void s(@NotNull kmm.com.hummer.im.model.completion.f r2) {
            Intrinsics.checkNotNullParameter(r2, "completion");
            kmm.com.hummer.im.model.completion.a.d(r2);
        }

        @Override // kmm.com.hummer.im.service.a
        public void t(@NotNull Set<String> r3, @Nullable kmm.com.hummer.im.a r4) {
            Intrinsics.checkNotNullParameter(r3, "groups");
            com.yy.im.cim.service.b r0 = this.c;
            if (r4 == null) goto L5;
            CIMProxy.e r5 = b.a.a(r4);
        L6:
            r0.a(r3, r5);
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // kmm.com.hummer.im.service.a
        public void u(@Nullable String r1, @Nullable kmm.com.hummer.im.model.completion.f r2) {
        }

        @Override // kmm.com.hummer.im._internals.shared.h
        @Nullable
        public kotlin.reflect.c<? extends Object>[] v() {
            return null;
        }

        @Override // kmm.com.hummer.im.service.a
        public void w(@NotNull kmm.com.hummer.im.service.a.InterfaceC2784a r2) {
            Intrinsics.checkNotNullParameter(r2, "handler");
        }
    }

    public static final class e implements CIMProxy.e0 {
        final /* synthetic */ kmm.com.hummer.im.service.a.d a;

        e(kmm.com.hummer.im.service.a.d r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.CIMProxy.e0
        public void a() {
            this.a.a();
        }

        @Override // com.yy.im.cim.CIMProxy.e0
        public void b() {
            this.a.b();
        }

        @Override // com.yy.im.cim.CIMProxy.e0
        public void onChannelDisconnected() {
            this.a.onChannelDisconnected();
        }
    }

    public static final class f implements CIMProxy.e {
        final /* synthetic */ kmm.com.hummer.im.a a;

        f(kmm.com.hummer.im.a r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void a(@NotNull CIMProxy.i r2) {
            Intrinsics.checkNotNullParameter(r2, "error");
            if (r2.a() != null) goto L5;
            return;
        L5:
            this.a.a(r2.a());
        }

        @Override // com.yy.im.cim.CIMProxy.e
        public void onSuccess() {
            this.a.onSuccess();
        }
    }

    public static final class g implements CIMProxy.r {
        final /* synthetic */ kmm.com.hummer.im.service.a.b a;

        g(kmm.com.hummer.im.service.a.b r1) {
            this.a = r1;
        }

        @Override // com.yy.im.cim.CIMProxy.r
        public void a(@Nullable String r3, @Nullable String r4, @Nullable byte[] r5) {
            kmm.com.hummer.im.service.a.b r0 = this.a;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            if (r5 != null) goto L9;
            r5 = new byte[0];
        L9:
            r0.a(r3, r4, r5);
        }
    }

    public static final class h implements kmm.com.hummer.im.g {
        final /* synthetic */ CIMProxy.f0 a;

        h(CIMProxy.f0 r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.g
        public void a(@Nullable State r3, @Nullable State r4) {
            CIMProxy.f0 r0 = this.a;
            if (r3 == null) goto L6;
            CIMProxy.State r5 = b.a.j(r3);
            if (r5 == null) goto L6;
        L7:
            if (r4 == null) goto L10;
            CIMProxy.State r6 = b.a.j(r4);
            if (r6 == null) goto L10;
        L11:
            r0.a(r5, r6);
            return;
        L10:
            r6 = CIMProxy.State.Unavailable;
        L6:
            r5 = CIMProxy.State.Unavailable;
            goto L7
        }
    }

    public static final class i extends CIMProxy.k {
        i() {
        }

        @Override // com.yy.im.cim.CIMProxy.k
        public long a() {
            return -1;
        }
    }

    @SourceDebugExtension
    public static final class j implements kmm.com.hummer.im.service.d.a {
        final /* synthetic */ CIMProxy.z a;

        j(CIMProxy.z r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.service.d.a
        public void a(@Nullable List<? extends kmm.com.hummer.im.model.id.d> r5) {
            CIMProxy.z r0 = this.a;
            if (r5 == null) goto L8;
            ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
            Iterator<T> r6 = r5.iterator();
        L6:
            if (r6.hasNext() == false) goto L9;
            kmm.com.hummer.im.model.id.d r2 = (kmm.com.hummer.im.model.id.d) r6.next();
            r1.add(b.a.d(r2));
        L9:
            r0.a(r1);
            return;
        L8:
            r1 = null;
            goto L9
        }
    }

    public static final class k implements kmm.com.hummer.im.service.b.InterfaceC2786b {
        final /* synthetic */ CIMProxy.o a;

        k(CIMProxy.o r1) {
            this.a = r1;
        }

        @Override // kmm.com.hummer.im.service.b.InterfaceC2786b
        public void a(@NotNull kmm.com.hummer.im.model.chat.c r3) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.c(new CIMProxy.n(r3));
        }

        @Override // kmm.com.hummer.im.service.b.InterfaceC2786b
        public void b(@NotNull kmm.com.hummer.im.model.chat.c r3) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.d(new CIMProxy.n(r3));
        }

        @Override // kmm.com.hummer.im.service.b.InterfaceC2786b
        public void c(@NotNull kmm.com.hummer.im.model.chat.c r3) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.b(new CIMProxy.n(r3));
        }

        @Override // kmm.com.hummer.im.service.b.InterfaceC2786b
        public void d(@NotNull kmm.com.hummer.im.model.chat.c r3) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.a(new CIMProxy.n(r3));
        }

        @Override // kmm.com.hummer.im.service.b.InterfaceC2786b
        public void e(@NotNull kmm.com.hummer.im.model.chat.c r3) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.f(new CIMProxy.n(r3));
        }

        @Override // kmm.com.hummer.im.service.b.InterfaceC2786b
        public void f(@NotNull kmm.com.hummer.im.model.chat.c r3) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            this.a.e(new CIMProxy.n(r3));
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    @NotNull
    public final CIMProxy.e a(@NotNull kmm.com.hummer.im.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new f(r2);
    }

    @NotNull
    public final CIMProxy.h b(@NotNull kmm.com.hummer.im.model.chat.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        if ((r2 instanceof kmm.com.hummer.im.model.chat.contents.a) == false) goto L6;
        return new CIMProxy.q((kmm.com.hummer.im.model.chat.contents.a) r2);
    L6:
        if ((r2 instanceof kmm.com.hummer.im.model.chat.a) == false) goto L9;
        return new CIMProxy.a(((kmm.com.hummer.im.model.chat.a) r2).c());
    L9:
        return (CIMProxy.h) r2;
    }

    @NotNull
    public final CIMProxy.i c(@NotNull kmm.com.hummer.im.f r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        return new CIMProxy.i(r8.a, r8.b, null, 4, null);
    }

    @NotNull
    public final CIMProxy.k d(@NotNull kmm.com.hummer.im.model.id.d r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if ((r5 instanceof kmm.com.hummer.im.model.id.e) == false) goto L6;
        return new CIMProxy.g0(((kmm.com.hummer.im.model.id.e) r5).b());
    L6:
        if ((r5 instanceof kmm.com.hummer.im.model.id.a) == false) goto L9;
        return new CIMProxy.b(((kmm.com.hummer.im.model.id.a) r5).c(), r5.a(), ((kmm.com.hummer.im.model.id.a) r5).b());
    L9:
        return new i();
    }

    @NotNull
    public final CIMProxy.n e(@NotNull kmm.com.hummer.im.model.chat.c r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new CIMProxy.n(r2);
    }

    @NotNull
    public final CIMProxy.r f(@NotNull kmm.com.hummer.im.service.a.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new g(r2);
    }

    @NotNull
    public final CIMProxy.s g(@NotNull kmm.com.hummer.im.model.chat.d r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new CIMProxy.s(r2);
    }

    @NotNull
    public final CIMProxy.u h(@NotNull kmm.com.hummer.im.model.chat.replyInfo.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new CIMProxy.u(r2);
    }

    @NotNull
    public final CIMProxy.RevokeType i(@NotNull RevokeType r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r3 = a.d[r2.ordinal()];
        if (r3 == 1) goto L13;
        if (r3 == 2) goto L15;
        if (r3 != 3) goto L10;
        return CIMProxy.RevokeType.Unrecognized;
    L10:
        throw new NoWhenBranchMatchedException();
    L15:
        return CIMProxy.RevokeType.ReportRevoke;
    L13:
        return CIMProxy.RevokeType.UserRevoke;
    }

    @NotNull
    public final CIMProxy.State j(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r3 = a.b[r2.ordinal()];
        if (r3 == 1) goto L19;
        if (r3 == 2) goto L23;
        if (r3 == 3) goto L22;
        if (r3 == 4) goto L21;
        if (r3 != 5) goto L14;
        return CIMProxy.State.Closed;
    L14:
        throw new NoWhenBranchMatchedException();
    L21:
        return CIMProxy.State.Closing;
    L22:
        return CIMProxy.State.Opened;
    L23:
        return CIMProxy.State.Opening;
    L19:
        return CIMProxy.State.Unavailable;
    }

    @NotNull
    public final CIMProxy.e0 k(@NotNull kmm.com.hummer.im.service.a.d r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new e(r2);
    }

    @NotNull
    public final CIMProxy.g0 l(@NotNull kmm.com.hummer.im.model.id.e r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        return new CIMProxy.g0(r4.b());
    }

    @NotNull
    public final kmm.com.hummer.im.a m(@NotNull CIMProxy.e r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new c(r2);
    }

    @NotNull
    public final kmm.com.hummer.im.g n(@NotNull CIMProxy.f0 r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new h(r2);
    }

    @Nullable
    public final w.b o(@NotNull CIMProxy.d0.a r14) {
        Intrinsics.checkNotNullParameter(r14, "<this>");
        MQService.FetchStrategy r1 = null;
        if ((r14 instanceof CIMProxy.d0.b) == false) goto L7;
        w.b r0 = new w.c(((CIMProxy.d0.b) r14).a(), null, 2, null);
    L12:
        return r0;
    L7:
        if ((r14 instanceof CIMProxy.d0.c) == false) goto L13;
        CIMProxy.d0.c r15 = (CIMProxy.d0.c) r14;
        long r3 = r15.b();
        String r5 = r15.d();
        String r6 = r15.a();
        CIMProxy.FetchStrategy r16 = r15.c();
        if (r16 == null) goto L11;
        r1 = w(r16);
    L11:
        r0 = new w.d(r3, r5, r6, r1, 0, 0, 48, null);
        goto L12
    L13:
        return null;
    }

    @Nullable
    public final w p(@NotNull CIMProxy.d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        w.b r3 = o(r2.a());
        if (r3 != null) goto L7;
        return null;
    L7:
        return new w(r3);
    }

    @NotNull
    public final kmm.com.hummer.im.model.chat.b.a q(@NotNull CIMProxy.d r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new C2558b(r2);
    }

    @NotNull
    public final kmm.com.hummer.im.model.chat.d r(@NotNull CIMProxy.s r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        String r1 = r6.d();
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r3 = r6.a();
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        byte[] r4 = r6.c();
        if (r4 != null) goto L11;
        r4 = new byte[0];
    L11:
        String r7 = r6.b();
        if (r7 == null) goto L16;
        r2 = r7;
    L16:
        return new kmm.com.hummer.im.model.chat.d(r1, r3, r4, r2);
    }

    @NotNull
    public final MessageReference.Type s(@NotNull CIMProxy.MessageReference.Type r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r3 = a.c[r2.ordinal()];
        if (r3 == 1) goto L13;
        if (r3 == 2) goto L15;
        if (r3 != 3) goto L10;
        return MessageReference.Type.Default;
    L10:
        throw new NoWhenBranchMatchedException();
    L15:
        return MessageReference.Type.Children;
    L13:
        return MessageReference.Type.Root;
    }

    @NotNull
    public final kmm.com.hummer.im.model.id.d t(@NotNull CIMProxy.k r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if ((r3 instanceof CIMProxy.g0) == false) goto L6;
        return ((CIMProxy.g0) r3).b();
    L6:
        if ((r3 instanceof CIMProxy.b) == false) goto L9;
        return ((CIMProxy.b) r3).b();
    L9:
        return new kmm.com.hummer.im.model.id.d(-1);
    }

    @NotNull
    public final kmm.com.hummer.im.service.a u(@NotNull com.yy.im.cim.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new d(r2);
    }

    @NotNull
    public final kmm.com.hummer.im.service.b.InterfaceC2786b v(@NotNull CIMProxy.o r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new k(r2);
    }

    @NotNull
    public final MQService.FetchStrategy w(@NotNull CIMProxy.FetchStrategy r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r3 = a.e[r2.ordinal()];
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L19;
        if (r3 == 3) goto L18;
        if (r3 != 4) goto L12;
        return MQService.FetchStrategy.IgnoreBefore;
    L12:
        throw new NoWhenBranchMatchedException();
    L18:
        return MQService.FetchStrategy.ReloadHistories;
    L19:
        return MQService.FetchStrategy.SkipFetched;
    L16:
        return MQService.FetchStrategy.Continuously;
    }

    @NotNull
    public final kmm.com.hummer.im.service.d.a x(@NotNull CIMProxy.z r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new j(r2);
    }
}
