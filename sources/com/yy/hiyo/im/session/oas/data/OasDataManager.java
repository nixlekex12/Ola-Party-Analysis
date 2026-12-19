package com.yy.hiyo.im.session.oas.data;

import com.yy.appbase.data.oas.OfficialAccountsDb;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import java.util.ArrayList;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class OasDataManager {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public OasDataManager() {
        this.a = k.b(OasDataManager$oasDbBox$2.INSTANCE);
        if (g.o == false) goto L5;
        return;
    L5:
        if (g.f == true) goto L8;
        return;
    L8:
        throw new IllegalStateException("还没初始化完成，不能使用官方号数据");
    }

    public static /* synthetic */ void a(OfficialAccountsDb r0, OfficialAccountsDb r1, OasDataManager r2) {
        f(r0, r1, r2);
    }

    public static /* synthetic */ void b(OasDataManager r0, OfficialAccountsDb r1, ArrayList r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void c(com.yy.appbase.callback.b r0, ArrayList r1) {
        h(r0, r1);
    }

    private static final void e(final OasDataManager r1, final OfficialAccountsDb r2, ArrayList r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$db");
        if (r.f(r3) == false) goto L7;
        com.yy.appbase.data.j<OfficialAccountsDb> r4 = r1.i();
        if (r4 == null) goto L9;
        r4.u(r2);
        return;
    L9:
        return;
    L7:
        Object r5 = r3.get(0);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.appbase.data.oas.OfficialAccountsDb");
        final OfficialAccountsDb r6 = (OfficialAccountsDb) r5;
        u.q(new c(r6, r2, r1));
    }

    private static final void f(OfficialAccountsDb r1, OfficialAccountsDb r2, OasDataManager r3) {
        Intrinsics.checkNotNullParameter(r1, "$oldDb");
        Intrinsics.checkNotNullParameter(r2, "$db");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r1.i(r2);
        com.yy.appbase.data.j<OfficialAccountsDb> r4 = r3.i();
        if (r4 == null) goto L6;
        r4.U(r1, true);
        return;
    }

    private static final void h(com.yy.appbase.callback.b r2, ArrayList r3) {
        Intrinsics.checkNotNullParameter(r2, "$callback");
        if (r.f(r3) == false) goto L5;
        r2.W8(-1, "empty", new Object[0]);
        return;
    L5:
        Intrinsics.e(r3);
        Object r4 = r3.get(0);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.data.oas.OfficialAccountsDb");
        r2.O1((OfficialAccountsDb) r4, new Object[0]);
    }

    private final com.yy.appbase.data.j<OfficialAccountsDb> i() {
        return (com.yy.appbase.data.j) this.a.getValue();
    }

    public final void d(@NotNull final OfficialAccountsDb r4) {
        Intrinsics.checkNotNullParameter(r4, "db");
        com.yy.appbase.data.j<OfficialAccountsDb> r0 = i();
        if (r0 == null) goto L6;
        r0.H(r4.g(), new b(this, r4));
        return;
    }

    public final void g(@NotNull String r3, @NotNull final com.yy.appbase.callback.b<OfficialAccountsDb> r4) {
        Intrinsics.checkNotNullParameter(r3, "said");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.appbase.data.j<OfficialAccountsDb> r0 = i();
        if (r0 == null) goto L6;
        r0.H(r3, new com.yy.hiyo.im.session.oas.data.a(r4));
        return;
    }

    public final void j(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "said");
        com.yy.appbase.data.j<OfficialAccountsDb> r0 = i();
        if (r0 == null) goto L6;
        r0.x(kotlin.collections.r.r(new String[]{r4}));
        return;
    }
}
