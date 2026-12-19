package com.yy.im.module.room.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.EnterParam;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.yylite.commonbase.hiido.a b;

        public a(String r1, com.yy.yylite.commonbase.hiido.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.hiyo.cactivity.base.service.c r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).O9();
            String r1 = this.a;
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            Map<String, String> r2 = com.yy.hiyo.cactivity.base.bean.b.c(r0.a(r1));
            this.b.q(r2);
            com.yy.yylite.commonbase.hiido.i.O(this.b);
        }
    }

    static {
        a = new f();
    }

    private f() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EMOJI_EVENT_ID)");
        return r0;
    }

    public static /* synthetic */ void d(f r0, String r1, String r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.c(r1, r2, r3);
    }

    private final void h(String r3) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", r3).p("scene_type", "1"));
    }

    @JvmOverloads
    public final void b(@NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "functionId");
        Intrinsics.checkNotNullParameter(r9, "jumpUrl");
        d(this, r8, r9, false, 4, null);
    }

    @JvmOverloads
    public final void c(@NotNull String r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "functionId");
        Intrinsics.checkNotNullParameter(r7, "jumpUrl");
        Uri r9 = Uri.parse(r7);
        String r0 = r9.getQueryParameter("aid");
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        if (r0.length() != 0) goto L8;
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = r9.getQueryParameter("actId");
    L11:
        String r10 = null;
        if (r0 == null) goto L16;
        List<String> r2 = new Regex("-").split(r0, 0);
        if (r2 == null) goto L16;
        String[] r3 = (String[]) r2.toArray(new String[0]);
    L17:
        if (r3 == null) goto L19;
        String r4 = (String) kotlin.collections.j.L(r3, 0);
    L20:
        com.yy.hiyo.channel.base.l r5 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r5 != null) goto L23;
    L27:
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o();
        r11.d("60129410").p("function_id", r6).p("act_id", r0).p("room_id", r4).p("announce_uid", String.valueOf(com.yy.appbase.account.b.n()));
        if (TextUtils.isEmpty(r10) == true) goto L30;
        r11.p("user_role", r10);
    L30:
        if (r8 == false) goto L32;
        String r12 = "2";
    L33:
        r11.p("if_award", r12);
        if (CommonExtensionsKt.k(r0) == false) goto L37;
        if (r8 == true) goto L37;
        u.T(new a(r0, r11), 0, com.yy.weight.extensions.a.C2724a.b.a());
        return;
    L37:
        com.yy.yylite.commonbase.hiido.i.O(r11);
        return;
    L32:
        r12 = "1";
        goto L33
    L23:
        if (CommonExtensionsKt.k(r4) == false) goto L27;
        if (EnterParam.isValidCid(r4) == false) goto L27;
        r10 = String.valueOf(r5.tm(r4).t3().H1(com.yy.appbase.account.b.n()));
        goto L27
    L19:
        r4 = null;
    L16:
        r3 = null;
        goto L17
    L8:
        r1 = false;
        goto L9
    }

    public final void e() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131027").p("function_id", "Back_btn_in_the_upper_left_corner"));
    }

    public final void f() {
        h("face_save_tab_click");
    }

    public final void g() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131027").p("function_id", "page_show"));
    }

    public final void i() {
        h("face_save_click");
    }

    public final void j() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131027").p("function_id", "inbox_click"));
    }

    public final void k() {
        h("face_manage_click");
    }

    public final void l() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131027").p("function_id", "send_btn_click"));
    }
}
