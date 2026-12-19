package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.v0;
import kmm.com.hummer.im._internals.proto.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class p extends kmm.com.hummer.im._internals.c<v0, w0> {

    @NotNull
    public static final a k = null;
    private final int d;

    @Nullable
    private final String e;
    private final boolean f;
    private final long g;
    private final int h;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> i;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b j;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public p(int r2, @Nullable String r3, boolean r4, long r5, int r7, @Nullable kmm.com.hummer.im._internals.log.trace.a.b r8, @NotNull kmm.com.hummer.im.model.completion.g<kmm.com.hummer.im._internals.services.mq.d> r9) {
        Intrinsics.checkNotNullParameter(r9, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = r7;
        this.i = r9;
        if (r8 != null) goto L5;
        r8 = new kmm.com.hummer.im._internals.log.trace.a.b();
    L5:
        this.j = r8;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<v0> d(long r2, long r4, long r6) throws Throwable {
        v0.b r3 = v0.Companion.a().e(r2).b(r4).g(r6).f(this.d);
        String r5 = this.e;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        v0 r7 = r3.i(r5).h(!this.f).c(this.g).d(this.h).a();
        return new kmm.com.hummer.im._internals.c.b(r7, r7.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<w0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        w0 r5 = w0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.d(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(v0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(w0 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "PullMsg";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.j.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(w0 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(w0 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull v0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).b("isFirstDrain", Boolean.valueOf(this.f)).b("fromSeqId", Long.valueOf(this.g)).b("count", Integer.valueOf(this.h)).toString();
    }

    @NotNull
    public String n(@Nullable w0 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.d()).b("size", Integer.valueOf(r4.e().size())).b("hasMore", Boolean.valueOf(r4.b())).b("maxSeqId", Long.valueOf(r4.c())).toString();
    }

    public void o(@Nullable w0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.i, r2);
    }

    public void p(@NotNull w0 r7) throws Throwable {
        Intrinsics.checkNotNullParameter(r7, "res");
        Long r0 = Long.valueOf(r7.c());
        if (r0.longValue() != 0) goto L5;
        r0 = null;
    L5:
        kmm.com.hummer.im.model.completion.a.e(this.i, new kmm.com.hummer.im._internals.services.mq.d(r7.e(), r7.b(), r0));
    }
}
