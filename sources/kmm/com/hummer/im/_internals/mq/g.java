package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kmm.com.hummer.im._internals.proto.n0;
import kmm.com.hummer.im._internals.proto.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class g extends kmm.com.hummer.im._internals.c<n0, o0> {

    @NotNull
    public static final a j = null;

    @Nullable
    private final String d;
    private final long e;
    private final long f;
    private final int g;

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

    public g(@Nullable String r1, long r2, long r4, int r6, @Nullable kmm.com.hummer.im.model.completion.f r7) {
        this.d = r1;
        this.e = r2;
        this.f = r4;
        this.g = r6;
        this.h = r7;
        this.i = new kmm.com.hummer.im._internals.log.trace.a.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<n0> d(long r2, long r4, long r6) throws Throwable {
        n0.b r3 = n0.Companion.a().d(r2).b(r4).f(r6);
        String r5 = this.d;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        n0 r7 = r3.h(r5).g(this.e).c(this.f).e(this.g).a();
        return new kmm.com.hummer.im._internals.c.b(r7, r7.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<o0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        o0 r5 = o0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(n0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "CheckMsgIntegrity";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.i.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(o0 r1, kmm.com.hummer.im.f r2) {
        n(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(o0 r1) {
        o(r1);
    }

    @NotNull
    public String m(@NotNull n0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("topic", this.d).b("startSeq", Long.valueOf(this.e)).b("endSeq", Long.valueOf(this.f)).b("queueId", Integer.valueOf(this.g)).toString();
    }

    public void n(@Nullable o0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.h, r2);
    }

    public void o(@NotNull o0 r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.h);
    }
}
