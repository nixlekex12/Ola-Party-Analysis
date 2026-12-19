package com.yy.hiyo.channel.base.hiido;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    public final void a(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "type");
        i.O(a.a.i("20028823").p("function_id", "down_invite_no_click").p("room_id", r5).p("gid", r6).p("pop_type", r7));
    }

    public final void b(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "type");
        i.O(a.a.i("20028823").p("function_id", "down_invite_yes_click").p("room_id", r5).p("gid", r6).p("pop_type", r7));
    }

    public final void c(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "type");
        i.O(a.a.i("20028823").p("function_id", "down_invite_show").p("room_id", r5).p("gid", r6).p("pop_type", r7));
    }

    public final void d(long r5, int r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        i.O(a.a.i("20028823").p("function_id", "old__mic_gift_close").p("other_uid", String.valueOf(r5)).p("gift_id", String.valueOf(r7)).p("room_id", r8).p("gid", r9));
    }

    public final void e(long r5, int r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        i.O(a.a.i("20028823").p("function_id", "old__mic_gift_send").p("other_uid", String.valueOf(r5)).p("gift_id", String.valueOf(r7)).p("room_id", r8).p("gid", r9));
    }

    public final void f(long r5, int r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        i.O(a.a.i("20028823").p("function_id", "old__mic_gift_show").p("other_uid", String.valueOf(r5)).p("gift_id", String.valueOf(r7)).p("room_id", r8).p("gid", r9));
    }

    public final void g(int r5, long r6, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.a r7 = a.a.i("20028823").p("function_id", "new_label_show").p("show_source", r5 + "");
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
        String r1 = "1";
    L6:
        i.O(r7.p("subject_object_status", r1).p("other_uid", String.valueOf(r6)).p("room_id", r8).p("gid", r9));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void h(long r6, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.a r1 = a.a.i("20028823").p("function_id", "new_interact_speak_invite");
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
        String r2 = "1";
    L6:
        i.O(r1.p("subject_object_status", r2).p("other_uid", String.valueOf(r6)).p("room_id", r8).p("gid", r9));
        return;
    L5:
        r2 = "2";
        goto L6
    }

    public final void i(long r6, @NotNull String r8, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        Intrinsics.checkNotNullParameter(r10, "textType");
        com.yy.yylite.commonbase.hiido.a r1 = a.a.i("20028823").p("function_id", "new_interact_speak_send");
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
        String r2 = "1";
    L6:
        i.O(r1.p("subject_object_status", r2).p("text_type", r10).p("other_uid", String.valueOf(r6)).p("room_id", r8).p("gid", r9));
        return;
    L5:
        r2 = "2";
        goto L6
    }

    public final void j(long r6, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.a r1 = a.a.i("20028823").p("function_id", "new_interact_mic_invite");
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
        String r2 = "1";
    L6:
        i.O(r1.p("subject_object_status", r2).p("other_uid", String.valueOf(r6)).p("room_id", r8).p("gid", r9));
        return;
    L5:
        r2 = "2";
        goto L6
    }

    public final void k(boolean r8, long r9, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r11, "cid");
        Intrinsics.checkNotNullParameter(r12, "gid");
        com.yy.yylite.commonbase.hiido.a r1 = a.a.i("20028823").p("function_id", "new_interact_show");
        String r4 = "1";
        if (r9 != com.yy.appbase.account.b.n()) goto L5;
        String r2 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r3 = r1.p("subject_object_status", r2);
        if (r8 == true) goto L10;
        r4 = "2";
    L10:
        i.O(r3.p("if_gift", r4).p("other_uid", String.valueOf(r9)).p("room_id", r11).p("gid", r12));
        return;
    L5:
        r2 = "2";
        goto L6
    }

    public final void l(long r6, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.a r1 = a.a.i("20028823").p("function_id", "new_welcome_click");
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
        String r7 = "1";
    L6:
        i.O(r1.p("subject_object_status", r7).p("room_id", r8).p("gid", r9));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public final void m(long r6, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.a r1 = a.a.i("20028823").p("function_id", "new_welcome_show");
        if (r6 != com.yy.appbase.account.b.n()) goto L5;
        String r7 = "1";
    L6:
        i.O(r1.p("subject_object_status", r7).p("room_id", r8).p("gid", r9));
        return;
    L5:
        r7 = "2";
        goto L6
    }
}
