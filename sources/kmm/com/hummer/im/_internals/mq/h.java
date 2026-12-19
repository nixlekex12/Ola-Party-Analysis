package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kmm.com.hummer.im._internals.proto.h0;
import kmm.com.hummer.im._internals.proto.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class h extends kmm.com.hummer.im._internals.c<h0, i0> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final v d;

    @NotNull
    private final Set<kmm.com.hummer.im.model.a> e;

    @NotNull
    private final kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.b>> f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public h(@NotNull v r2, @NotNull Set<kmm.com.hummer.im.model.a> r3, @NotNull kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.b>> r4) {
        Intrinsics.checkNotNullParameter(r2, "requestKey");
        Intrinsics.checkNotNullParameter(r3, "sharedGroupInfos");
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<h0> d(long r3, long r5, long r7) throws Throwable {
        if (this.e.isEmpty() == false) goto L5;
        kmm.com.hummer.im._internals.bridge.h.e("RPCFetchBatchSharedMaxSeqId", kmm.com.hummer.im._internals.log.trace.a.f.a("buildHummerRequest").e("sharedGroupInfos size is 0"));
    L5:
        h0.b r4 = h0.Companion.a().d(r3).b(r5).g(r7);
        Set<kmm.com.hummer.im.model.a> r6 = this.e;
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<T> r9 = r6.iterator();
    L6:
        String r10 = "";
        if (r9.hasNext() == false) goto L13;
        kmm.com.hummer.im.model.a r11 = (kmm.com.hummer.im.model.a) r9.next();
        h0.d.b r12 = h0.d.Companion.a().b(r11.a());
        String r13 = r11.b();
        if (r13 == null) goto L12;
        r10 = r13;
    L12:
        r8.add(r12.c(r10).a());
        goto L6
    L13:
        h0.b r14 = r4.f(r8);
        String r15 = this.d.b();
        if (r15 == null) goto L17;
        r10 = r15;
    L17:
        h0 r16 = r14.c(r10).e(this.d.a()).a();
        return new kmm.com.hummer.im._internals.c.b(r16, r16.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<i0> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        i0 r5 = i0.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "BatchGetGrpSysMaxSeqId";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(i0 r1, kmm.com.hummer.im.f r2) {
        m(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(i0 r1) {
        n(r1);
    }

    public void m(@Nullable i0 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.f, r2);
    }

    public void n(@NotNull i0 r13) throws Throwable {
        Intrinsics.checkNotNullParameter(r13, "res");
        List<i0.d> r0 = r13.d();
        ArrayList r1 = new ArrayList();
        Iterator<i0.d> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L12;
        i0.d r3 = r2.next();
        if (r3.a() != 0) goto L7;
        int r5 = r13.c();
        String r4 = this.d.b();
        if (r4 != null) goto L11;
        r4 = "";
    L11:
        r1.add(new kmm.com.hummer.im.model.b(r5, r4, r3.b(), r3.d(), r3.c()));
        goto L4
    L7:
        kmm.com.hummer.im._internals.bridge.h.b("RPCFetchBatchSharedMaxSeqId", kmm.com.hummer.im._internals.log.trace.a.f.a("handleHummerSuccess").e("batch get error : " + r3));
        goto L4
    L12:
        kmm.com.hummer.im.model.completion.a.e(this.f, r1);
    }
}
