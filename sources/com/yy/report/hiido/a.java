package com.yy.report.hiido;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.wallet.base.l;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.report.hiido.a$a, reason: collision with other inner class name */
    public static final class C2684a implements com.yy.hiyo.wallet.base.revenue.a {
        C2684a() {
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r4) {
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60133151").p("function_id", "limit_show_close_click").p("vip_level", String.valueOf(r4)).p("user_region", SystemUtils.e()).p("user_uid", String.valueOf(com.yy.appbase.account.b.n()));
            Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n               …Util.getUid().toString())");
            e.b(r5);
        }
    }

    public static final class b implements com.yy.hiyo.wallet.base.revenue.a {
        b() {
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r4) {
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60133151").p("function_id", "limit_show_close_click").p("vip_level", String.valueOf(r4)).p("user_region", SystemUtils.e()).p("user_uid", String.valueOf(com.yy.appbase.account.b.n()));
            Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n               …Util.getUid().toString())");
            e.b(r5);
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.a {
        c() {
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r4) {
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60133151").p("function_id", "limit_show").p("vip_level", String.valueOf(r4)).p("user_region", SystemUtils.e()).p("user_uid", String.valueOf(com.yy.appbase.account.b.n()));
            Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n               …Util.getUid().toString())");
            e.b(r5);
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "actUid");
        Intrinsics.checkNotNullParameter(r8, "role");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "admin_onmic_agree").p("gid", r6).p("room_id", r5).p("act_uid", r7).p("user_role", r8));
    }

    public final void b(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "actUid");
        Intrinsics.checkNotNullParameter(r8, "role");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "admin_onmic_show").p("gid", r6).p("room_id", r5).p("act_uid", r7).p("user_role", r8));
    }

    public final void c(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "actUid");
        Intrinsics.checkNotNullParameter(r8, "role");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "admin_onmic_ignore15").p("gid", r6).p("room_id", r5).p("act_uid", r7).p("user_role", r8));
    }

    public final void d(@NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "actUid");
        Intrinsics.checkNotNullParameter(r8, "role");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "admin_onmic_ignore").p("gid", r6).p("room_id", r5).p("act_uid", r7).p("user_role", r8));
    }

    public final void e(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("popup_reason", r3).p("function_id", "punish_end_ok"));
    }

    public final void f(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "reason");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("popup_reason", r3).p("function_id", "punish_end_show"));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "apply_onmic_cancel"));
    }

    public final void h(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "apply_onmic_show").p("gid", r6).p("room_id", r5));
    }

    public final void i() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "apply_onmic_wait"));
    }

    public final void j(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "apply_onmic_apply").p("gid", r6).p("room_id", r5));
    }

    public final void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "unbanned_click"));
    }

    public final void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "quickappeal_show"));
    }

    public final void m() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "unbanned_failed"));
    }

    public final void n() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "unbanned_failed_howto"));
    }

    public final void o() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "unbanned_success"));
    }

    public final void p() {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L6;
        r0.Rj(com.yy.appbase.account.b.n(), new C2684a());
        return;
    }

    public final void q() {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L6;
        r0.Rj(com.yy.appbase.account.b.n(), new b());
        return;
    }

    public final void r() {
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L6;
        r0.Rj(com.yy.appbase.account.b.n(), new c());
        return;
    }
}
