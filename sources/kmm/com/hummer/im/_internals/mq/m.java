package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.d1;
import kmm.com.hummer.im._internals.proto.e1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class m extends kmm.com.hummer.im._internals.c<d1, e1> {

    @NotNull
    public static final a j = null;
    private final int d;

    @Nullable
    private final String e;

    @Nullable
    private final String f;
    private final long g;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<Long> h;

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

    public m(int r2, @Nullable String r3, @Nullable String r4, long r5, @NotNull kmm.com.hummer.im.model.completion.g<Long> r7) {
        Intrinsics.checkNotNullParameter(r7, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = r7;
        this.i = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<d1> d(long r1, long r3, long r5) throws Throwable {
        d1.b r2 = d1.Companion.a().b(r3).c(this.g);
        String r4 = this.f;
        String r6 = "";
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        d1.b r7 = r2.d(r4);
        String r8 = this.e;
        if (r8 == null) goto L9;
        r6 = r8;
    L9:
        d1 r9 = r7.f(r6).e(this.d).a();
        return new kmm.com.hummer.im._internals.c.b(r9, r9.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<e1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        e1 r5 = e1.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(d1 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(e1 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "GetMaxAcquiredGroupSeqID";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.i.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public int j(int r2) {
        if (r2 != 2004) goto L6;
        return 0;
    L6:
        return r2;
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(e1 r1, kmm.com.hummer.im.f r2) {
        t(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(e1 r1) {
        u(r1);
    }

    @NotNull
    public String m(@NotNull d1 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("queueId", Integer.valueOf(this.d)).b("topic", this.e).b("region", this.f).b("groupId", Long.valueOf(this.g)).toString();
    }

    @NotNull
    public String n(@Nullable e1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("srvCode", Integer.valueOf(r4.a())).b("srvDesc", r4.b()).b("seqId", Long.valueOf(r4.c())).toString();
    }

    @NotNull
    public final kmm.com.hummer.im.model.completion.g<Long> o() {
        return this.h;
    }

    public final long p() {
        return this.g;
    }

    public final int q() {
        return this.d;
    }

    @Nullable
    public final String r() {
        return this.f;
    }

    @Nullable
    public final String s() {
        return this.e;
    }

    public void t(@Nullable e1 r3, @NotNull kmm.com.hummer.im.f r4) {
        Intrinsics.checkNotNullParameter(r4, "error");
        if (r4.a != 2004) goto L5;
        kmm.com.hummer.im.model.completion.a.e(this.h, 0L);
        return;
    L5:
        kmm.com.hummer.im.model.completion.a.b(this.h, r4);
    }

    public void u(@NotNull e1 r4) throws Throwable {
        Intrinsics.checkNotNullParameter(r4, "res");
        kmm.com.hummer.im.model.completion.a.e(this.h, Long.valueOf(r4.c()));
    }
}
