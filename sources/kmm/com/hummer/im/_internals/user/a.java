package kmm.com.hummer.im._internals.user;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Set;
import kmm.com.hummer.im._internals.c;
import kmm.com.hummer.im._internals.proto.l1;
import kmm.com.hummer.im._internals.proto.m1;
import kmm.com.hummer.im._internals.shared.k;
import kmm.com.hummer.im.model.completion.f;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a extends c<l1, m1> {

    @NotNull
    public static final C2780a f = null;

    @NotNull
    private final Set<String> d;

    @Nullable
    private final f e;

    /* JADX INFO: renamed from: kmm.com.hummer.im._internals.user.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2780a {
        private C2780a() {
        }

        public /* synthetic */ C2780a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new C2780a(null);
    }

    public a(@NotNull Set<String> r2, @Nullable f r3) {
        Intrinsics.checkNotNullParameter(r2, "tags");
        this.d = r2;
        this.e = r3;
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public c.b<l1> d(long r2, long r4, long r6) {
        l1 r3 = l1.Companion.a().c(r2).b(r4).d(r6).e(r.U0(this.d)).a();
        return new c.b(r3, r3.a());
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public c.C2748c<m1> e(@NotNull byte[] r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        m1 r5 = m1.Companion.a().b(r4).a();
        return new c.C2748c(r5.a(), r5.b(), r5);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String f(l1 r1) {
        return m(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ String g(m1 r1) {
        return n(r1);
    }

    @Override // kmm.com.hummer.im._internals.c
    @NotNull
    public String h() {
        return "SetUserTags";
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void k(m1 r1, kmm.com.hummer.im.f r2) {
        o(r1, r2);
    }

    @Override // kmm.com.hummer.im._internals.c
    public /* bridge */ /* synthetic */ void l(m1 r1) {
        p(r1);
    }

    @NotNull
    public String m(@NotNull l1 r3) {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.Direction.REQUEST);
        return new k().b("tags", this.d).toString();
    }

    @NotNull
    public String n(@Nullable m1 r4) {
        if (r4 != null) goto L6;
        return "null";
    L6:
        return new k().a().b("code", Integer.valueOf(r4.a())).b("desc", r4.b()).toString();
    }

    public void o(@Nullable m1 r1, @NotNull kmm.com.hummer.im.f r2) {
        Intrinsics.checkNotNullParameter(r2, "error");
        kmm.com.hummer.im.model.completion.a.a(this.e, r2);
    }

    public void p(@NotNull m1 r2) {
        Intrinsics.checkNotNullParameter(r2, "res");
        kmm.com.hummer.im.model.completion.a.d(this.e);
    }
}
