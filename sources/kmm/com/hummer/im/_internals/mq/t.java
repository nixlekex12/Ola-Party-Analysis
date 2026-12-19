package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.h1;
import kmm.com.hummer.im._internals.proto.i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class t extends kmm.com.hummer.im._internals.c<h1, i1> {

    @NotNull
    public static final a k = null;
    private final int d;

    @Nullable
    private final String e;

    @Nullable
    private final String f;
    private final long g;
    private final long h;

    @Nullable
    private final kmm.com.hummer.im.model.completion.f i;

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

    public t(int r1, @Nullable String r2, @Nullable String r3, long r4, long r6, @Nullable kmm.com.hummer.im.model.completion.f r8) {
        this.d = r1;
        this.e = r2;
        this.f = r3;
        this.g = r4;
        this.h = r6;
        this.i = r8;
        this.j = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<h1> d(long r2, long r4, long r6) throws Throwable {
        h1.b r3 = h1.Companion.a().e(r2).b(r4).c(this.g).g(r6).f(this.d).h(this.h);
        String r5 = this.e;
        String r7 = "";
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        h1.b r8 = r3.i(r5);
        String r9 = this.f;
        if (r9 == null) goto L9;
        r7 = r9;
    L9:
        h1 r10 = r8.d(r7).a();
        return new kmm.com.hummer.im._internals.c.b(r10, r10.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<i1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        i1 r5 = i1.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(h1 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(i1 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "SetMaxAcquiredGroupSeqID";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.j.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(i1 r1, kmm.com.hummer.im.f r2) {
        t(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(i1 r1) {
        u(r1);
    }

    @NotNull
    public String m(@NotNull h1 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).b("region", this.f).b("groupId", Long.valueOf(this.g)).b("seqId", Long.valueOf(this.h)).toString();
    }

    @NotNull
    public String n(@Nullable i1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).toString();
    }

    public final long o() {
        return this.g;
    }

    public final int p() {
        return this.d;
    }

    @Nullable
    public final String q() {
        return this.f;
    }

    public final long r() {
        return this.h;
    }

    @Nullable
    public final String s() {
        return this.e;
    }

    public void t(@Nullable i1 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.i, r2);
    }

    public void u(@NotNull i1 r2) throws Throwable {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.i);
    }
}
