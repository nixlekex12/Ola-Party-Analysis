package com.yy.hiyo.channel.component.profile.profilecard.helper;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[OpenProfileFrom.values().length];
            r0[OpenProfileFrom.FROM_SEAT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[OpenProfileFrom.FROM_ONLINE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[OpenProfileFrom.FROM_PUBLICSCREEN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    @JvmStatic
    @NotNull
    public static final com.yy.hiyo.channel.component.profile.profilecard.helper.a a(@NotNull j r4) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        String r0 = r4.R2().yf().getId();
        int r1 = r4.t3().d4();
        String r5 = r4.e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        Intrinsics.checkNotNullExpressionValue(r0, "gid");
        return new com.yy.hiyo.channel.component.profile.profilecard.helper.a(r5, r0, r1);
    }

    private final String b(OpenProfileFrom r2) {
        int r3 = a.a[r2.ordinal()];
        if (r3 != 1) goto L5;
        return "1";
    L5:
        if (r3 != 2) goto L7;
        return "2";
    L7:
        if (r3 == 3) goto L9;
        return "4";
    L9:
        return "3";
    }

    private final String c(int r2) {
        if (r2 != 1) goto L5;
        return "1";
    L5:
        if (r2 != 5) goto L7;
        return "5";
    L7:
        if (r2 != 10) goto L9;
        return "10";
    L9:
        if (r2 == 15) goto L11;
        return "";
    L11:
        return "15";
    }

    private final com.yy.yylite.commonbase.hiido.a d(String r3, com.yy.hiyo.channel.component.profile.profilecard.helper.a r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r3);
        if (r4 == null) goto L5;
        r5.p("room_id", r4.a());
        r5.p("gid", r4.b());
        r5.p("user_role", a.c(r4.c()));
    L5:
        Intrinsics.checkNotNullExpressionValue(r5, "event");
        return r5;
    }

    public final void e(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        c.a(d("mini_pic_click", a(r2)));
    }

    public final void f(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        c.a(d("mini_pic_charm_enter_click", a(r2)));
    }

    public final void g(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        c.a(d("mini_pic_con_enter_click", a(r2)));
    }

    public final void h(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        c.a(d("mini_pic_gift_send_click", a(r2)));
    }

    public final void i() {
        c.a(d("mini_profile_add_cv_click", null));
    }

    public final void j() {
        c.a(d("mini_profile_add_cv_show", null));
    }

    public final void k(@NotNull j r2, @NotNull OpenProfileFrom r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        com.yy.yylite.commonbase.hiido.a r5 = d("mini_pic_show", a(r2)).p("mini_profile_show_source", b(r3)).p("mini_profile__uid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "obtainEvent(FUN_PROFILE_…PROFILE_CARD_UID, \"$uid\")");
        c.a(r5);
    }

    public final void l(@NotNull j r2, @NotNull OpenProfileFrom r3, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r6, "radioMode");
        com.yy.yylite.commonbase.hiido.a r5 = d("mini_pic_show", a(r2)).p("mini_profile_show_source", b(r3)).p("mini_profile__uid", String.valueOf(r4)).p("radio_model", r6);
        Intrinsics.checkNotNullExpressionValue(r5, "obtainEvent(FUN_PROFILE_…\"radio_model\", radioMode)");
        c.a(r5);
    }

    public final void m(@NotNull j r2, @NotNull OpenProfileFrom r3, long r4, boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r7, "dressId");
        com.yy.yylite.commonbase.hiido.a r5 = d("mini_pic_show", a(r2)).p("mini_profile_show_source", b(r3)).p("mini_profile__uid", String.valueOf(r4));
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r5.p("if_soloshow", r8).p("soloshow_id", r7);
        Intrinsics.checkNotNullExpressionValue(r9, "obtainEvent(FUN_PROFILE_…t(\"soloshow_id\", dressId)");
        c.a(r9);
        return;
    L5:
        r8 = "0";
        goto L6
    }
}
