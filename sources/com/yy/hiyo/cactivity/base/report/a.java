package com.yy.hiyo.cactivity.base.report;

import android.text.TextUtils;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.cactivity.base.bean.b;
import com.yy.hiyo.cactivity.base.service.c;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static String b;
    private static long c;

    /* JADX INFO: renamed from: com.yy.hiyo.cactivity.base.report.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class RunnableC1182a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.yylite.commonbase.hiido.a b;

        public RunnableC1182a(String r1, com.yy.yylite.commonbase.hiido.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c r0 = ((d) ServiceManagerProxy.getService(d.class)).O9();
            String r1 = this.a;
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            ActInfo r2 = r0.a(r1);
            if (r2 == null) goto L8;
            this.b.q(b.c(r2));
        L8:
            i.O(this.b);
        }
    }

    static {
        a = new a();
        b = "3";
    }

    private a() {
    }

    public static /* synthetic */ String d(a r0, String r1, String r2, long r3, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = com.yy.appbase.account.b.n();
    L9:
        return r0.c(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void f(a r1, String r2, String r3, Map r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        r1.e(r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l(a r6, String r7, String r8, String r9, int r10, Map r11, int r12, Object r13) {
        if ((r12 & 8) == 0) goto L5;
        int r4 = -1;
    L7:
        if ((r12 & 16) == 0) goto L9;
        r11 = null;
    L9:
        r6.k(r7, r8, r9, r4, r11);
        return;
    L5:
        r4 = r10;
        goto L7
    }

    public final long a() {
        return c;
    }

    @NotNull
    public final String b(@Nullable String r2) {
        j r3 = ((l) ServiceManagerProxy.getService(l.class)).tm(r2);
        if (r3 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r3.R2();
        if (r4 == null) goto L9;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L9;
        String r6 = r5.getPluginId();
    L10:
        if (r6 != null) goto L13;
        return "";
    L13:
        return r6;
    L9:
        r6 = null;
        goto L10
    }

    @Nullable
    public final String c(@Nullable String r2, @Nullable String r3, long r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r3;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L16;
        l r5 = (l) ServiceManagerProxy.c().U(l.class);
        if (r5 == null) goto L13;
        j r6 = r5.tm(r2);
        if (r6 == null) goto L13;
        d1 r7 = r6.t3();
        if (r7 == null) goto L13;
        return String.valueOf(r7.H1(r4));
    L13:
        return null;
    L16:
        return r3;
    }

    public final void e(@NotNull String r9, @Nullable String r10, @Nullable Map<String, String> r11) {
        Intrinsics.checkNotNullParameter(r9, "funcId");
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", r9);
        if (CommonExtensionsKt.k(r10) == false) goto L5;
        r12.p("room_id", r10);
        a r1 = a;
        r12.p("gid", r1.b(r10));
        r12.p("user_role", d(r1, r10, null, 0, 6, null));
    L5:
        if (r11 != null) goto L7;
    L10:
        boolean r13 = true;
    L11:
        if (r13 == true) goto L13;
        r12.q(r11);
    L13:
        i.O(r12.p("announce_uid", String.valueOf(com.yy.appbase.account.b.n())));
        return;
    L7:
        if (r11.isEmpty() == true) goto L10;
        r13 = false;
        goto L11
    }

    public final void g(@NotNull String r4, @Nullable String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r4, "fid");
        l r0 = (l) ServiceManagerProxy.c().U(l.class);
        if (r0 == null) goto L9;
        j r1 = r0.tm(r5);
        if (r1 == null) goto L9;
        d1 r2 = r1.t3();
        if (r2 == null) goto L9;
        String r3 = String.valueOf(r2.H1(com.yy.appbase.account.b.n()));
    L10:
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", r4).p("act_id", r6).p("room_id", r5).p("announce_uid", String.valueOf(com.yy.appbase.account.b.n()));
        String r8 = CommonExtensionsKt.h(r3);
        if (r8 == null) goto L13;
        r7.p("user_role", r8);
    L13:
        i.O(r7);
        return;
    L9:
        r3 = null;
        goto L10
    }

    public final void h(@NotNull String r9, @Nullable String r10, @Nullable String r11, int r12, @NotNull Map<String, String> r13) {
        Intrinsics.checkNotNullParameter(r9, "fid");
        Intrinsics.checkNotNullParameter(r13, "extra");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o();
        r0.d("60129410");
        r0.p("function_id", r9);
        if (CommonExtensionsKt.h(r10) == null) goto L6;
        r0.p("room_id", r10);
    L6:
        if (CommonExtensionsKt.h(r11) == null) goto L8;
        r0.p("act_id", r11);
    L8:
        r0.p("announce_uid", String.valueOf(com.yy.appbase.account.b.n()));
        String r14 = d(a, r10, null, 0, 6, null);
        if (r14 == null) goto L12;
        r0.p("user_role", r14);
    L12:
        if (r12 == (-1)) goto L14;
        r0.p("act_source", String.valueOf(r12));
    L14:
        r0.q(r13);
        i.O(r0);
    }

    public final void i(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "loadTime");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", "activity_hall_list_show_time").p("announce_uid", String.valueOf(com.yy.appbase.account.b.n())).p("loading_time", r4));
    }

    public final void j() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "copy_but_click").p("share_location", b));
    }

    public final void k(@NotNull String r9, @Nullable String r10, @Nullable String r11, int r12, @Nullable Map<String, String> r13) {
        Intrinsics.checkNotNullParameter(r9, "funcId");
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", r9);
        if (CommonExtensionsKt.k(r10) == false) goto L5;
        r14.p("room_id", r10);
        a r1 = a;
        r14.p("gid", r1.b(r10));
        r14.p("user_role", d(r1, r10, null, 0, 6, null));
    L5:
        com.yy.yylite.commonbase.hiido.a r15 = r14.p("act_id", r11);
        if (r12 == (-1)) goto L8;
        r15.p("act_source", String.valueOf(r12));
    L8:
        com.yy.yylite.commonbase.hiido.a r16 = r15.p("announce_uid", String.valueOf(com.yy.appbase.account.b.n()));
        if (r13 == null) goto L12;
        r16.q(r13);
    L12:
        if (CommonExtensionsKt.k(r11) == false) goto L17;
        if (r13 == null) goto L17;
        if (r13.containsKey("if_award") == true) goto L17;
        com.yy.weight.extensions.a.C2724a r17 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new RunnableC1182a(r11, r16), 0, r17.a());
        return;
    L17:
        i.O(r16);
    }

    public final void m(@Nullable String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129410").p("function_id", "activity_hall_tag_show").p("announce_uid", String.valueOf(com.yy.appbase.account.b.n())).p("act_tag_id", r4));
    }

    public final void n(@Nullable String r4, @Nullable String r5) {
        String r0 = "3";
        if (r4 != null) goto L5;
        String r1 = "3";
    L6:
        b = r1;
        com.yy.hiyo.channel.cbase.channelhiido.a r2 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r4 == null) goto L10;
        r0 = r4;
    L10:
        r2.n5(r0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_share_click").p("share_location", r4).p("gid", r5));
        o(r5);
        return;
    L5:
        r1 = r4;
        goto L6
    }

    public final void o(@Nullable String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "host_list_show").p("share_location", b).p("gid", r4));
    }

    public final void p() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "invite_app_but_click").p("share_location", b));
    }

    public final void q(long r1) {
        c = r1;
    }
}
