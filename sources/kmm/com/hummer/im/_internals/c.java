package kmm.com.hummer.im._internals;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kmm.com.hummer.im._internals.bridge.h;
import kmm.com.hummer.im._internals.bridge.l;
import kmm.com.hummer.im._internals.bridge.m;
import kmm.com.hummer.im._internals.shared.k;
import kmm.com.hummer.im.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class c<Request, Response> implements kmm.com.hummer.im.service.a.c {

    @NotNull
    public static final a c = null;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b a;
    private long b;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b<Request> {
        private final Request a;

        @NotNull
        private final byte[] b;

        public b(Request r2, @NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final byte[] a() {
            return this.b;
        }

        public final Request b() {
            return this.a;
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
            if (Intrinsics.c(this.b, r6.b) == true) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            Request r0 = this.a;
            if (r0 != null) goto L5;
            int r1 = 0;
        L7:
            return (r1 * 31) + Arrays.hashCode(this.b);
        L5:
            r1 = r0.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "HummerRequest(request=" + this.a + ", data=" + Arrays.toString(this.b) + ')';
        }
    }

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C2748c<Response> {
        private final int a;

        @NotNull
        private final String b;
        private final Response c;

        public C2748c(int r2, @NotNull String r3, Response r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public final int a() {
            return this.a;
        }

        public final Response b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof C2748c) == true) goto L8;
            return false;
        L8:
            C2748c r6 = (C2748c) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            int r0 = ((this.a * 31) + this.b.hashCode()) * 31;
            Response r1 = this.c;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "HummerResponse(code=" + this.a + ", msg=" + this.b + ", data=" + this.c + ')';
        }
    }

    static {
        c = new a(null);
    }

    public c() {
        this.a = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kmm.com.hummer.im.service.a.c
    @NotNull
    public byte[] a() {
        this.b = m.a.a();
        long r3 = i();
        kmm.com.hummer.im.d r0 = kmm.com.hummer.im.d.a;
        Long r1 = r0.s();
        if (r1 == null) goto L5;
        long r2 = r1.longValue();
    L6:
        b r4 = d(r3, r2, 0);
        StringBuilder r5 = new StringBuilder();
        r5.append(this.a.c(h()).c("appId", r0.s()).e("-> {" + f(r4.b())));
        r5.append('}');
        h.d("IMRPC", r5.toString());
        return r4.a();
    L5:
        r2 = 0;
        goto L6
    }

    @Override // kmm.com.hummer.im.service.a.c
    public void b(@NotNull f r6) {
        Intrinsics.checkNotNullParameter(r6, "err");
        h.c("IMRPC", r6, this.a.c(h()).e("<- Failed {" + new k().b("logId", Long.valueOf(i())) + '}'));
        k(null, r6);
        l.a("ProxyService/" + h(), 0, r6.a);
    }

    @Override // kmm.com.hummer.im.service.a.c
    public void c(@NotNull byte[] r12) {
        Intrinsics.checkNotNullParameter(r12, "responseBytes");
        C2748c<Response> r13 = e(r12);
        int r0 = r13.a();
        String r1 = r13.c();
        long r2 = m.a.a() - this.b;
        if (r0 != 0) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append(this.a.c(h()).e("<- Succeed {" + g(r13.b())));
        r3.append('}');
        h.d("IMRPC", r3.toString());
        l(r13.b());
    L6:
        l.a(h(), r2, j(r0));
        return;
    L5:
        r2 = 0;
        f r6 = new f(r0, r1);
        h.c("IMRPC", r6, this.a.c(h()).e("<- Failed {" + new k().b("logId", Long.valueOf(i())).b("response", g(r13.b())) + '}'));
        k(r13.b(), r6);
        goto L6
    }

    @NotNull
    public abstract b<Request> d(long r1, long r3, long r5) throws Throwable;

    @NotNull
    public abstract C2748c<Response> e(@NotNull byte[] r1) throws Throwable;

    @NotNull
    public String f(Request r1) {
        return String.valueOf(r1);
    }

    @NotNull
    public String g(@Nullable Response r1) {
        if (r1 == null) goto L5;
        String r2 = r1.toString();
        if (r2 == null) goto L5;
        return r2;
    L5:
        return "null";
    }

    @NotNull
    public abstract String h();

    public long i() {
        return this.a.b();
    }

    public int j(int r1) {
        return r1;
    }

    public abstract void k(@Nullable Response r1, @NotNull f r2);

    public abstract void l(Response r1) throws Throwable;
}
