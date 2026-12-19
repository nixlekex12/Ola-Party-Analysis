package com.yy.hiyo.newhome.homgdialog.applistreadremind;

import android.app.Dialog;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.p;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.login.s0;
import com.yy.hiyo.wallet.base.w;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements f {

    @NotNull
    public static final a b = null;
    private static boolean c;
    public Dialog a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a(h r0) {
            c(r0);
        }

        private static final void c(h r1) {
            Intrinsics.checkNotNullParameter(r1, "$dialogLinkManager");
            new e().j(r1);
        }

        public final void b(@NotNull final h r5) {
            Intrinsics.checkNotNullParameter(r5, "dialogLinkManager");
            if (e.d() == false) goto L5;
            return;
        L5:
            e.e(true);
            boolean r0 = d1.g("key_is_auth_app_list_read_remind", false);
            m.l("cpt", "showAppListReadRemindDialog " + r0, new Object[0]);
            if (r0 == false) goto L8;
            return;
        L8:
            u.X(new d(r5), 1000);
        }
    }

    static {
        b = new a(null);
    }

    public e() {
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(e r0, h r1, p r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void c(Dialog r0, View r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ boolean d() {
        return c;
    }

    public static final /* synthetic */ void e(boolean r0) {
        c = r0;
    }

    private static final void f(Dialog r2, View r3) {
        d1.w("key_app_list_read_remind_authorization_result", 1);
        d1.u("key_is_auth_app_list_read_remind", true);
        v.r().a(s0.x);
        v.r().a(w.d);
        String r1 = "1";
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "info_reading_reminder_win_click").p("click_result", "1");
        if (com.yy.appbase.account.b.s() == true) goto L6;
        r1 = "0";
    L6:
        i.O(r4.p("user_type", r1));
        r2.dismiss();
        z.i().l(y.a(a0.n0));
    }

    private static final void g(Dialog r2, View r3) {
        d1.w("key_app_list_read_remind_authorization_result", 3);
        d1.x("key_is_show_app_list_read_remind_last_show_time", System.currentTimeMillis());
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "info_reading_reminder_win_click").p("click_result", "2");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r0 = "1";
    L6:
        i.O(r4.p("user_type", r0));
        r2.dismiss();
        z.i().l(y.a(a0.n0));
        return;
    L5:
        r0 = "0";
        goto L6
    }

    private final void h() {
        d1.u("key_app_list_read_remind_dialog_is_not_meet", true);
        z.i().l(y.a(a0.n0));
    }

    private static final void k(e r8, h r9, p r10) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append("app list dialog show - getConfig ");
        r0.append(SystemUtils.e());
        r0.append(' ');
        Integer r3 = null;
        if (r10 == null) goto L5;
        String r4 = SystemUtils.e();
        Intrinsics.checkNotNullExpressionValue(r4, "getHagoCountry()");
        Boolean r5 = Boolean.valueOf(r10.c(r4));
    L6:
        r0.append(r5);
        r0.append(' ');
        if (r10 == null) goto L9;
        Boolean r6 = Boolean.valueOf(r10.b());
    L10:
        r0.append(r6);
        r0.append(' ');
        if (r10 == null) goto L13;
        r3 = Integer.valueOf(r10.a());
    L13:
        r0.append(r3);
        r0.append(' ');
        r0.append(d1.n("key_is_show_app_list_read_remind_last_show_time", -1));
        r0.append("isNewUser = ");
        r0.append(com.yy.appbase.account.b.s());
        boolean r7 = false;
        m.l("cpt", r0.toString(), new Object[0]);
        int r1 = 1;
        if (r10 != null) goto L16;
    L18:
        boolean r11 = false;
    L19:
        if (r11 == false) goto L22;
        r8.h();
        return;
    L22:
        if (r10 == null) goto L26;
        String r12 = SystemUtils.e();
        Intrinsics.checkNotNullExpressionValue(r12, "getHagoCountry()");
        if (r10.c(r12) == true) goto L26;
        r7 = true;
    L26:
        if (r7 == false) goto L29;
        r8.h();
        return;
    L29:
        long r2 = d1.n("key_is_show_app_list_read_remind_last_show_time", -1);
        if (r2 == (-1)) goto L38;
        long r13 = System.currentTimeMillis() - r2;
        if (r10 == null) goto L35;
        r1 = r10.a();
    L35:
        if (r13 >= ((((r1 * 24) * 60) * 60) * 1000)) goto L38;
        r8.h();
        return;
    L38:
        if (r9 == null) goto L40;
        r9.a();
    L40:
        if (r9 == null) goto L43;
        r9.x(r8);
        return;
    L43:
        return;
    L16:
        if (r10.b() == true) goto L18;
        r11 = true;
        goto L19
    L9:
        r6 = null;
        goto L10
    L5:
        r5 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.e1;
    }

    public final void i(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        Intrinsics.e(r3);
        i(r3);
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        r3.setContentView(R.layout.app_list_read_remind_dialog);
        r3.findViewById(R.id.tvBtnAgree).setOnClickListener(new b(r3));
        r3.findViewById(R.id.tvBtnDisagree).setOnClickListener(new c(r3));
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "info_reading_reminder_win_show");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r0 = "1";
    L6:
        i.O(r4.p("user_type", r0));
        return;
    L5:
        r0 = "0";
        goto L6
    }

    public final void j(@Nullable final h r4) {
        m.l("cpt", "app list dialog show", new Object[0]);
        UnifyConfig.INSTANCE.registerListener(BssCode.APP_LIST_READ_REMIND_CONFIG, new com.yy.hiyo.newhome.homgdialog.applistreadremind.a(this, r4));
    }
}
