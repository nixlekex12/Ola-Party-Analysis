package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.j1;
import kmm.com.hummer.im._internals.proto.k1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class s extends kmm.com.hummer.im._internals.c<j1, k1> {

    @NotNull
    public static final a j = null;
    private final int d;

    @Nullable
    private final String e;
    private final long f;
    private final boolean g;

    @Nullable
    private final kmm.com.hummer.im.model.completion.f h;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b i;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public s(int r1, @Nullable String r2, long r3, boolean r5, @Nullable kmm.com.hummer.im.model.completion.f r6) {
        this.d = r1;
        this.e = r2;
        this.f = r3;
        this.g = r5;
        this.h = r6;
        this.i = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<j1> d(long r2, long r4, long r6) throws Throwable {
        j1.b r3 = j1.Companion.a().d(r2).b(r4).f(r6).g(this.f);
        String r5 = this.e;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        j1 r7 = r3.h(r5).e(this.d).c(this.g).a();
        return new kmm.com.hummer.im._internals.c.b(r7, r7.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<k1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        k1 r5 = k1.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(j1 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(k1 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "SetMaxAcquiredSeqID";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.i.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(k1 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(k1 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull j1 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).b("seqId", Long.valueOf(this.f)).b("isForce", Boolean.valueOf(this.g)).toString();
    }

    @NotNull
    public String n(@Nullable k1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).toString();
    }

    public void o(@Nullable k1 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.h, r2);
    }

    public void p(@NotNull k1 r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.h);
    }
}
