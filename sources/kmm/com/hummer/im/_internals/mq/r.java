package kmm.com.hummer.im._internals.mq;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kmm.com.hummer.im._internals.proto.b1;
import kmm.com.hummer.im._internals.proto.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class r extends kmm.com.hummer.im._internals.c<b1, c1> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final v d;

    @NotNull
    private final Set<kmm.com.hummer.im.model.c> e;

    @Nullable
    private final kmm.com.hummer.im.model.completion.f f;

    @NotNull
    private final kmm.com.hummer.im._internals.log.trace.a.b g;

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

    public r(@NotNull v r2, @NotNull Set<kmm.com.hummer.im.model.c> r3, @Nullable kmm.com.hummer.im.model.completion.f r4) {
        Intrinsics.checkNotNullParameter(r2, "sharedRequestKey");
        Intrinsics.checkNotNullParameter(r3, "reqSet");
        this.d = r2;
        this.g = new kmm.com.hummer.im._internals.log.trace.a.b();
        this.e = r3;
        this.f = r4;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.b<b1> d(long r3, long r5, long r7) throws Throwable {
        b1.b r4 = b1.Companion.a().d(r3).b(r5).f(r7);
        Set<kmm.com.hummer.im.model.c> r6 = this.e;
        ArrayList r8 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<T> r9 = r6.iterator();
    L3:
        String r10 = "";
        if (r9.hasNext() == false) goto L10;
        kmm.com.hummer.im.model.c r11 = (kmm.com.hummer.im.model.c) r9.next();
        b1.d.b r12 = b1.d.Companion.a().c(this.d.a()).b(r11.a());
        String r0 = r11.c();
        if (r0 == null) goto L9;
        r10 = r0;
    L9:
        r8.add(r12.e(r10).d(r11.b()).a());
        goto L3
    L10:
        b1.b r13 = r4.e(r8);
        String r14 = this.d.b();
        if (r14 == null) goto L14;
        r10 = r14;
    L14:
        b1 r15 = r13.c(r10).a();
        return new kmm.com.hummer.im._internals.c.b(r15, r15.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public kmm.com.hummer.im._internals.c.C2748c<c1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        c1 r5 = c1.Companion.a().b(r4).a();
        return new kmm.com.hummer.im._internals.c.C2748c(r5.a(), r5.c(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(c1 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "BatchSetMaxAcquiredGroupSeqID";
    }

    @Override // kmm.com.hummer.im._internals.c
    public long i() {
        return this.g.b();
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(c1 r1, kmm.com.hummer.im.f r2) {
        n(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(c1 r1) {
        o(r1);
    }

    @NotNull
    public String m(@Nullable c1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new kmm.com.hummer.im._internals.shared.k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.c()).toString();
    }

    public void n(@Nullable c1 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.f, r2);
    }

    public void o(@NotNull c1 r4) throws Throwable {
        Intrinsics.checkNotNullParameter(r4, "res");
        List<c1.d> r5 = r4.b();
        if ((!r5.isEmpty()) == false) goto L5;
        kmm.com.hummer.im._internals.bridge.h.b("RPCReportBatchSharedSeqId", kmm.com.hummer.im._internals.log.trace.a.f.a("handleHummerSuccess").e("report failed: " + r5));
    L5:
        kmm.com.hummer.im.model.completion.a.d(this.f);
    }
}
