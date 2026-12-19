package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kmm.com.hummer.im._internals.proto.ImProto;
import kmm.com.hummer.im._internals.proto.j0;
import kmm.com.hummer.im._internals.proto.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class o extends kmm.com.hummer.im._internals.c<j0, k0> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final v d;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b e;

    @NotNull
    private final Set<kmm.com.hummer.im._internals.services.mq.b> f;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im._internals.services.mq.c>> g;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public o(@NotNull v r2, @NotNull Set<kmm.com.hummer.im._internals.services.mq.b> r3, @NotNull kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im._internals.services.mq.c>> r4) {
        Intrinsics.checkNotNullParameter(r2, "requestKey");
        Intrinsics.checkNotNullParameter(r3, "requests");
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = new kmm.com.hummer.im._internals.log.trace.a.b();
        this.f = r3;
        this.g = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<j0> d(long r3, long r5, long r7) throws Throwable {
        j0.b r4 = j0.Companion.a().d(r3).b(r5).g(r7).e(this.d.a());
        String r6 = this.d.b();
        if (r6 != null) goto L5;
        r6 = "";
    L5:
        j0.b r8 = r4.c(r6);
        Set<kmm.com.hummer.im._internals.services.mq.b> r9 = this.f;
        ArrayList r10 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator<T> r11 = r9.iterator();
    L7:
        if (r11.hasNext() == false) goto L12;
        kmm.com.hummer.im._internals.services.mq.b r12 = (kmm.com.hummer.im._internals.services.mq.b) r11.next();
        j0.d.b r13 = j0.d.Companion.a().c(r12.a()).g(kmm.com.hummer.im.d.a.x());
        String r0 = r12.d();
        if (r0 != null) goto L11;
        r0 = "";
    L11:
        r10.add(r13.f(r0).b(r12.c()).d(r12.b()).e(!r12.e()).a());
        goto L7
    L12:
        j0 r14 = r8.f(r10).a();
        return new kmm.com.hummer.im._internals.c.b(r14, r14.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<k0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        k0 r5 = k0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(k0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "BatchPullGroupSysMsg";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.e.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(k0 r1, kmm.com.hummer.im.f r2) {
        n(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(k0 r1) {
        o(r1);
    }

    @NotNull
    public String m(@Nullable k0 r7) {
        if (r7 != null) goto L5;
        return "null";
    L5:
        List<k0.d> r0 = r7.d();
        StringBuilder r1 = new StringBuilder();
        Iterator<k0.d> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L10;
        k0.d r3 = r2.next();
        r1.append("{code:" + r3.a() + ", groupId:" + r3.b() + ", topic:" + r3.f() + ", size:" + r3.e().size() + ", maxSeqId:" + r3.d() + ", hasMore:" + r3.c() + "}, \n");
        goto L7
    L10:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r7.a())).b("desc", r7.b()).b("results", r1.toString()).toString();
    }

    public void n(@Nullable k0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.g, r2);
    }

    public void o(@NotNull k0 r19) throws Throwable {
        Intrinsics.checkNotNullParameter(r19, "res");
        ArrayList r1 = new ArrayList();
        Iterator<k0.d> r3 = r19.d().iterator();
    L4:
        if (r3.hasNext() == false) goto L15;
        k0.d r4 = r3.next();
        if (r4.a() != 0) goto L4;
        int r7 = r19.c();
        String r6 = this.d.b();
        if (r6 != null) goto L10;
        r6 = "";
    L10:
        String r8 = r6;
        long r9 = r4.b();
        String r11 = r4.f();
        List<ImProto.c> r12 = r4.e();
        boolean r13 = r4.c();
        if (r4.d() <= 0) goto L13;
        Long r5 = Long.valueOf(r4.d());
    L14:
        r1.add(new kmm.com.hummer.im._internals.services.mq.c(r7, r8, r9, r11, r12, r13, r5));
        goto L4
    L13:
        r5 = null;
        goto L14
    L15:
        kmm.com.hummer.im.model.completion.a.e(this.g, r1);
    }
}
