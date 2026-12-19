package com.yy.hiyo.channel.module.secretcall;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    public static final d a = null;
    private static long b;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(long r6, @NotNull String r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r8, "inviteType");
        if (b != 0) goto L5;
        b = System.currentTimeMillis();
    L5:
        String r0 = String.valueOf(System.currentTimeMillis() - b);
        long r1 = com.yy.appbase.account.b.n();
        if (r1 >= r6) goto L8;
        StringBuilder r4 = new StringBuilder();
        r4.append(r1);
        r4.append('&');
        r4.append(r6);
    L9:
        String r2 = r4.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("secretcall_conversation_id", r2).p("other_id", String.valueOf(r6)).p("page", com.yy.base.g.u).p("secretcall_match_status", r8).p("room_id", r9).p("time_interval", r0).p("function_id", "secretcall_invitation_agree"));
        return;
    L8:
        r4 = new StringBuilder();
        r4.append(r6);
        r4.append('&');
        r4.append(r1);
        goto L9
    }

    public final void b() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "secretcall_back_click"));
    }

    public final void c(long r5, int r7) {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 >= r5) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append('&');
        r3.append(r5);
    L6:
        String r1 = r3.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("conversation_id", r1).p("other_id", String.valueOf(r5)).p("quality_code", String.valueOf(r7)).p("function_id", "secretcall_unstable_me"));
        return;
    L5:
        r3 = new StringBuilder();
        r3.append(r5);
        r3.append('&');
        r3.append(r0);
        goto L6
    }

    public final void d(long r5, int r7) {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 >= r5) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append('&');
        r3.append(r5);
    L6:
        String r1 = r3.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("conversation_id", r1).p("other_id", String.valueOf(r5)).p("quality_code", String.valueOf(r7)).p("function_id", "secretcall_unstable_other"));
        return;
    L5:
        r3 = new StringBuilder();
        r3.append(r5);
        r3.append('&');
        r3.append(r0);
        goto L6
    }

    public final void e() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "secretcall_unstable_toast_me"));
    }

    public final void f() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "secretcall_unstable_toast_other"));
    }

    public final void g() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "secretcall_small_icon_click"));
    }

    public final void h(long r5, @NotNull String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r7, "inviteType");
        long r0 = com.yy.appbase.account.b.n();
        if (r0 >= r5) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append('&');
        r3.append(r5);
    L6:
        String r1 = r3.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("secretcall_conversation_id", r1).p("other_id", String.valueOf(r5)).p("page", com.yy.base.g.u).p("secretcall_match_status", r7).p("room_id", r8).p("function_id", "secretcall_invitation_failed"));
        return;
    L5:
        r3 = new StringBuilder();
        r3.append(r5);
        r3.append('&');
        r3.append(r0);
        goto L6
    }

    public final void i(long r5, @NotNull String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r7, "inviteType");
        long r0 = com.yy.appbase.account.b.n();
        if (r0 >= r5) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append('&');
        r3.append(r5);
    L6:
        String r1 = r3.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("secretcall_conversation_id", r1).p("other_id", String.valueOf(r5)).p("page", com.yy.base.g.u).p("secretcall_match_status", r7).p("room_id", r8).p("function_id", "secretcall_invitation_success"));
        return;
    L5:
        r3 = new StringBuilder();
        r3.append(r5);
        r3.append('&');
        r3.append(r0);
        goto L6
    }

    public final void j(long r6, @NotNull String r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r8, "inviteType");
        if (b != 0) goto L5;
        b = System.currentTimeMillis();
    L5:
        String r0 = String.valueOf(System.currentTimeMillis() - b);
        long r1 = com.yy.appbase.account.b.n();
        if (r1 >= r6) goto L8;
        StringBuilder r4 = new StringBuilder();
        r4.append(r1);
        r4.append('&');
        r4.append(r6);
    L9:
        String r2 = r4.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("secretcall_conversation_id", r2).p("other_id", String.valueOf(r6)).p("page", com.yy.base.g.u).p("secretcall_match_status", r8).p("room_id", r9).p("time_interval", r0).p("function_id", "secretcall_invitation_reject"));
        return;
    L8:
        r4 = new StringBuilder();
        r4.append(r6);
        r4.append('&');
        r4.append(r1);
        goto L9
    }

    public final void k(long r5, @NotNull String r7, @Nullable String r8) {
        Intrinsics.checkNotNullParameter(r7, "inviteType");
        b = System.currentTimeMillis();
        long r0 = com.yy.appbase.account.b.n();
        if (r0 >= r5) goto L5;
        StringBuilder r3 = new StringBuilder();
        r3.append(r0);
        r3.append('&');
        r3.append(r5);
    L6:
        String r1 = r3.toString();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("secretcall_conversation_id", r1).p("other_id", String.valueOf(r5)).p("page", com.yy.base.g.u).p("room_id", r8).p("secretcall_match_status", r7).p("function_id", "secretcall_invitation_show"));
        return;
    L5:
        r3 = new StringBuilder();
        r3.append(r5);
        r3.append('&');
        r3.append(r0);
        goto L6
    }
}
