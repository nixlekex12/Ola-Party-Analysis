package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kmm.com.hummer.im._internals.proto.a1;
import kmm.com.hummer.im._internals.proto.z0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class i extends kmm.com.hummer.im._internals.c<z0, a1> {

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

    public i(@NotNull v r2, @NotNull Set<kmm.com.hummer.im.model.a> r3, @NotNull kmm.com.hummer.im.model.completion.g<List<kmm.com.hummer.im.model.b>> r4) {
        Intrinsics.checkNotNullParameter(r2, "requestKey");
        Intrinsics.checkNotNullParameter(r3, "sharedGroupInfos");
        Intrinsics.checkNotNullParameter(r4, "completion");
        this.d = r2;
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<z0> d(long r3, long r5, long r7) throws Throwable {
        if (this.e.isEmpty() == false) goto L5;
        kmm.com.hummer.im._internals.bridge.h.e("RPCFetchBatchSharedSeqId", kmm.com.hummer.im._internals.log.trace.a.f.a("buildHummerRequest").e("sharedGroupInfos size is 0"));
    L5:
        z0.b r4 = z0.Companion.a().d(r3).b(r5).f(r7);
        Set<kmm.com.hummer.im.model.a> r6 = this.e;
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<T> r9 = r6.iterator();
    L6:
        String r10 = "";
        if (r9.hasNext() == false) goto L13;
        kmm.com.hummer.im.model.a r11 = (kmm.com.hummer.im.model.a) r9.next();
        z0.d.b r12 = z0.d.Companion.a().c(this.d.a()).b(r11.a());
        String r13 = r11.b();
        if (r13 == null) goto L12;
        r10 = r13;
    L12:
        r8.add(r12.d(r10).a());
        goto L6
    L13:
        z0.b r14 = r4.e(r8);
        String r15 = this.d.b();
        if (r15 == null) goto L17;
        r10 = r15;
    L17:
        z0 r16 = r14.c(r10).a();
        return new kmm.com.hummer.im._internals.c.b(r16, r16.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<a1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        a1 r5 = a1.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(z0 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(a1 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "BatchGetMaxAcquiredGroupSeqID";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(a1 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(a1 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull z0 r3) {
        Intrinsics.checkNotNullParameter(r3, "request");
        return new kmm.com.hummer.im._internals.shared.k().b("requestKey", this.d).b("sharedGroupInfos", this.e).toString();
    }

    @NotNull
    public String n(@Nullable a1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).b("resultSize", Integer.valueOf(r4.c().size())).toString();
    }

    public void o(@Nullable a1 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.b(this.f, r2);
    }

    public void p(@NotNull a1 r14) throws Throwable {
        Intrinsics.checkNotNullParameter(r14, "res");
        List<a1.d> r15 = r14.c();
        ArrayList r0 = new ArrayList();
        Iterator<a1.d> r16 = r15.iterator();
    L4:
        if (r16.hasNext() == false) goto L21;
        a1.d r1 = r16.next();
        if (r1.a() == 2004) goto L7;
        if (r1.a() == 0) goto L16;
        kmm.com.hummer.im._internals.bridge.h.b("RPCFetchBatchSharedSeqId", kmm.com.hummer.im._internals.log.trace.a.f.a("handleHummerSuccess").e("batch get error : " + r1));
        goto L4
    L16:
        int r5 = r1.c();
        String r3 = this.d.b();
        if (r3 != null) goto L19;
        String r6 = "";
    L20:
        kmm.com.hummer.im.model.b r2 = new kmm.com.hummer.im.model.b(r5, r6, r1.b(), r1.e(), r1.d());
    L12:
        r0.add(r2);
        goto L4
    L19:
        r6 = r3;
        goto L20
    L7:
        int r7 = r1.c();
        String r4 = this.d.b();
        if (r4 != null) goto L10;
        String r8 = "";
    L11:
        r2 = new kmm.com.hummer.im.model.b(r7, r8, r1.b(), r1.e(), 0);
        goto L12
    L10:
        r8 = r4;
        goto L11
    L21:
        kmm.com.hummer.im.model.completion.a.e(this.f, r0);
    }
}
