package com.duowan.hiyo.soloshow.report;

import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.e;
import com.duowan.hiyo.soloshow.base.g;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloShowReport {

    @NotNull
    public static final SoloShowReport a = null;

    @NotNull
    private static final j b = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SoloShowEntrance.values().length];
            r0[SoloShowEntrance.ProfilePage.ordinal()] = 1;     // Catch: NoSuchFieldError -> L15
        L27:
            r0[SoloShowEntrance.ProfileCard_3D.ordinal()] = 2;     // Catch: NoSuchFieldError -> L16
        L43:
            r0[SoloShowEntrance.MatchGame.ordinal()] = 3;     // Catch: NoSuchFieldError -> L17
        L31:
            r0[SoloShowEntrance.GameResult.ordinal()] = 4;     // Catch: NoSuchFieldError -> L18
        L35:
            r0[SoloShowEntrance.VoiceRoom.ordinal()] = 5;     // Catch: NoSuchFieldError -> L19
        L25:
            r0[SoloShowEntrance.Party3D.ordinal()] = 6;     // Catch: NoSuchFieldError -> L20
        L37:
            r0[SoloShowEntrance.Im.ordinal()] = 7;     // Catch: NoSuchFieldError -> L21
        L39:
            r0[SoloShowEntrance.GameTab.ordinal()] = 8;     // Catch: NoSuchFieldError -> L22
        L29:
            r0[SoloShowEntrance.ProfileCard_2D.ordinal()] = 9;     // Catch: NoSuchFieldError -> L23
        L33:
            r0[SoloShowEntrance.MeProfilePage.ordinal()] = 10;     // Catch: NoSuchFieldError -> L24
        L13:
            a = r0;
        }
    }

    static {
        a = new SoloShowReport();
        b = k.b(SoloShowReport$dressService$2.INSTANCE);
    }

    private SoloShowReport() {
    }

    public static /* synthetic */ void a(long r0, g r2, String r3, com.duowan.hiyo.dress.base.bean.j r4) {
        t(r0, r2, r3, r4);
    }

    public static /* synthetic */ void b(long r0, g r2, String r3, Long r4) {
        j(r0, r2, r3, r4);
    }

    public static /* synthetic */ void c(long r0, g r2, com.duowan.hiyo.dress.base.bean.j r3) {
        q(r0, r2, r3);
    }

    private final com.yy.yylite.commonbase.hiido.a e(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    private final com.duowan.hiyo.dress.base.b f() {
        return (com.duowan.hiyo.dress.base.b) b.getValue();
    }

    private static final void j(long r4, g r6, String r7, Long r8) {
        Intrinsics.checkNotNullParameter(r6, "$soloParam");
        Intrinsics.checkNotNullParameter(r7, "$expireType");
        SoloShowReport r0 = a;
        com.yy.yylite.commonbase.hiido.a r5 = r0.e("20028823").p("function_id", "soloshow_page_button_click").p("other_uid", String.valueOf(r4)).p("soloshow_page_source", r0.g(r6.b())).p("subject_object", r0.h(r4)).p("soloshow_countdown", r7);
        if (r8 != null) goto L6;
    L8:
        String r9 = "1";
    L9:
        i.O(r5.p("if_soloshow", r9));
        return;
    L6:
        if (r8.longValue() != 0) goto L8;
        r9 = "0";
        goto L9
    }

    private static final void q(long r8, g r10, com.duowan.hiyo.dress.base.bean.j r11) {
        Intrinsics.checkNotNullParameter(r10, "$soloParam");
        boolean r0 = true;
        if (r11 == null) goto L9;
        List<com.duowan.hiyo.dress.base.bean.a> r2 = r11.a();
        if (r2 == null) goto L9;
        if ((!r2.isEmpty()) != true) goto L9;
    L10:
        if (r0 == false) goto L12;
        long r1 = r11.a().get(0).a().getIdKey().b();
    L13:
        a.o(r8, r10, r1);
        return;
    L12:
        r1 = 0;
    L9:
        r0 = false;
        goto L10
    }

    private static final void t(long r9, g r11, String r12, com.duowan.hiyo.dress.base.bean.j r13) {
        Intrinsics.checkNotNullParameter(r11, "$soloParam");
        Intrinsics.checkNotNullParameter(r12, "$tabType");
        boolean r0 = true;
        if (r13 == null) goto L9;
        List<com.duowan.hiyo.dress.base.bean.a> r2 = r13.a();
        if (r2 == null) goto L9;
        if ((!r2.isEmpty()) != true) goto L9;
    L10:
        if (r0 == false) goto L12;
        long r1 = r13.a().get(0).a().getIdKey().b();
    L13:
        a.r(r9, r11, r12, r1);
        return;
    L12:
        r1 = 0;
    L9:
        r0 = false;
        goto L10
    }

    public final void d(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "switchType");
        i.O(e("20028823").p("function_id", "all_switch_click").p("switch_source", r4).p("switch_type", r5));
    }

    @NotNull
    public final String g(@NotNull SoloShowEntrance r2) {
        Intrinsics.checkNotNullParameter(r2, "source");
        switch(a.a[r2.ordinal()]) {
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return "0";
    L6:
        return "10";
    L8:
        return "9";
    L10:
        return "8";
    L12:
        return "7";
    L14:
        return "6";
    L16:
        return "5";
    L18:
        return "4";
    L20:
        return "3";
    L22:
        return "2";
    L24:
        return "1";
    }

    @NotNull
    public final String h(long r4) {
        if (com.yy.appbase.account.b.n() != r4) goto L5;
        return "1";
    L5:
        return "2";
    }

    public final void i(final long r3, @NotNull final g r5, @NotNull final String r6) {
        Intrinsics.checkNotNullParameter(r5, "soloParam");
        Intrinsics.checkNotNullParameter(r6, "expireType");
        ((e) ServiceManagerProxy.getService(e.class)).UN(r3, new c(r3, r5, r6));
    }

    public final void k(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "source");
        i.O(e("20028823").p("function_id", "question_click").p("switch_source", r4));
    }

    public final void l(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "soloshow_page_room_click").p("game_id", r4));
    }

    public final void m(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "soloshow_page_room_expose").p("game_id", r4));
    }

    public final void n(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "source");
        Intrinsics.checkNotNullParameter(r5, "id");
        Intrinsics.checkNotNullParameter(r6, "switchType");
        i.O(e("20028823").p("function_id", "small_switch_click").p("switch_source", r4).p("switch_id", r5).p("switch_type", r6));
    }

    public final void o(long r5, @NotNull g r7, long r8) {
        Intrinsics.checkNotNullParameter(r7, "soloParam");
        com.yy.yylite.commonbase.hiido.a r0 = e("20028823").p("function_id", "solo_mall_expose");
        if (r8 == 0) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("if_soloshow", r1).p("soloshow_page_source", g(r7.b())).p("subject_object", h(r5)).p("soloshow_id", String.valueOf(r8)));
        return;
    L5:
        r1 = "0";
        goto L6
    }

    public final void p(final long r12, @NotNull final g r14) {
        Intrinsics.checkNotNullParameter(r14, "soloParam");
        if (r14.e() == (-1)) goto L5;
        o(r12, r14, r14.e());
        return;
    L5:
        f().ht(r12, new com.duowan.hiyo.soloshow.report.a(r12, r14));
    }

    public final void r(long r5, @NotNull g r7, @NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r7, "soloParam");
        Intrinsics.checkNotNullParameter(r8, "tabType");
        com.yy.yylite.commonbase.hiido.a r0 = e("20028823").p("function_id", "soloshow_page_expose").p("other_uid", String.valueOf(r5));
        if (r9 == 0) goto L5;
        String r10 = "1";
    L6:
        i.O(r0.p("if_soloshow", r10).p("soloshow_tab_type", r8).p("soloshow_page_source", g(r7.b())).p("subject_object", h(r5)));
        return;
    L5:
        r10 = "0";
        goto L6
    }

    public final void s(final long r10, @NotNull final g r12, @NotNull final String r13) {
        Intrinsics.checkNotNullParameter(r12, "soloParam");
        Intrinsics.checkNotNullParameter(r13, "tabType");
        if (r12.e() == (-1)) goto L5;
        r(r10, r12, r13, r12.e());
        return;
    L5:
        f().ht(r10, new b(r10, r12, r13));
    }

    public final void u() {
        i.O(e("20028823").p("function_id", "space_switch_page_expose"));
    }

    public final void v(@NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "switchPositionType");
        Intrinsics.checkNotNullParameter(r7, "switchType");
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.e();
    L6:
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r0.R2();
        if (r3 == null) goto L12;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L12;
        r1 = r4.getId();
    L12:
        i.O(e("20028823").p("function_id", "space_shut_switch_object_up").p("room_id ", r2).p("game_id", r1).p("switch_situation", r6).p("switch_click_type", r7));
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void w(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "switchType");
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).T0();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.e();
    L6:
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r0.R2();
        if (r3 == null) goto L12;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L12;
        r1 = r4.getId();
    L12:
        i.O(e("20028823").p("function_id", "synchro_turn_click").p("switch_click_type", r6).p("game_id", r1).p("room_id", r2).p("switch_type", r6));
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void x(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "switchType");
        Intrinsics.checkNotNullParameter(r5, "syncSource");
        i.O(e("20028823").p("function_id", "space_all_synchronize").p("switch_click_type", r4).p("sync_image_source", r5).p("group_type", "2"));
    }
}
