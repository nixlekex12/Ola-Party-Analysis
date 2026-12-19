package com.yy.hiyo.channel.plugins.general.party.panel.room;

import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.im.session.base.view.PartySource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.party.panel.room.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C1583a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PartySource.values().length];
            r0[PartySource.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[PartySource.VOICE_ROOM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    private final com.yy.hiyo.channel.base.service.j b(PartySource r3, String r4) {
        int r5 = C1583a.a[r3.ordinal()];
        if (r5 == 1) goto L9;
        if (r5 == 2) goto L11;
        return null;
    L11:
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
    L9:
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r4);
    }

    private final String c(PartySource r3, String r4) {
        if (r3 == PartySource.CHANNEL) goto L17;
        com.yy.hiyo.channel.base.service.j r5 = b(r3, r4);
        if (r5 == null) goto L12;
        com.yy.hiyo.channel.base.service.plugin.a r6 = r5.R2();
        if (r6 == null) goto L12;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L12;
        String r8 = r7.getPluginId();
    L13:
        if (r8 != null) goto L16;
        return "";
    L16:
        return r8;
    L12:
        r8 = null;
        goto L13
    L17:
        return "";
    }

    private final String d(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "0";
    L5:
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L8;
        String r1 = r0.e();
    L10:
        if (Intrinsics.c(r1, r3) == false) goto L13;
        return "1";
    L13:
        return "0";
    L8:
        r1 = null;
        goto L10
    }

    private final String e(String r2) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.j r3 = r0.tm(r2);
        if (r3 == null) goto L11;
        d1 r4 = r3.t3();
        if (r4 == null) goto L11;
        String r5 = Integer.valueOf(r4.d4()).toString();
        if (r5 == null) goto L11;
        return r5;
    L11:
        return "";
    }

    private final String f(PartySource r2, String r3) {
        if (r2 != PartySource.CHANNEL) goto L17;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r4 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r5 = r4.tm(r3);
        if (r5 == null) goto L15;
        y r6 = r5.x();
        if (r6 == null) goto L15;
        ChannelDetailInfo r7 = r6.a1();
        if (r7 == null) goto L15;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L15;
        Integer r9 = Integer.valueOf(r8.firstType);
    L19:
        return String.valueOf(r9);
    L15:
        r9 = null;
        goto L19
    L17:
        return "";
    }

    private final String g(PartySource r2, String r3) {
        if (r2 != PartySource.CHANNEL) goto L17;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r4 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r5 = r4.tm(r3);
        if (r5 == null) goto L15;
        y r6 = r5.x();
        if (r6 == null) goto L15;
        ChannelDetailInfo r7 = r6.a1();
        if (r7 == null) goto L15;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L15;
        Integer r9 = Integer.valueOf(r8.secondType);
    L19:
        return String.valueOf(r9);
    L15:
        r9 = null;
        goto L19
    L17:
        return "";
    }

    public final void h(@NotNull PartySource r4, @Nullable String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r4, "source");
        int r0 = C1583a.a[r4.ordinal()];
        if (r0 != 1) goto L5;
        String r1 = "channel_create_room_Click";
    L9:
        com.yy.yylite.commonbase.hiido.a r2 = a("20028823").p("function_id", r1).p("room_id", r5).p("user_role", e(r5));
        if (r6 == false) goto L12;
        String r7 = "1";
    L13:
        com.yy.yylite.commonbase.hiido.i.O(r2.p("isFamily", r7).p("gid", c(r4, r5)));
        return;
    L12:
        r7 = "0";
        goto L13
    L5:
        if (r0 == 2) goto L7;
        return;
    L7:
        r1 = "Party_sidebar_create_room_Click";
        goto L9
    }

    public final void i(@NotNull PartySource r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "source");
        int r0 = C1583a.a[r4.ordinal()];
        if (r0 != 1) goto L5;
        String r1 = "channel_create_room_show";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(a("20028823").p("function_id", r1).p("room_id", r5).p("user_role", e(r5)).p("gid", c(r4, r5)));
        return;
    L5:
        if (r0 == 2) goto L7;
        return;
    L7:
        r1 = "Party_sidebar_create_room_show";
        goto L9
    }

    public final void j(@NotNull PartySource r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, boolean r8, int r9, boolean r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r4, "source");
        int r0 = C1583a.a[r4.ordinal()];
        if (r0 != 1) goto L5;
        String r1 = "channel_sidebar_party_list_room_Click";
    L9:
        com.yy.yylite.commonbase.hiido.a r12 = a("20028823").p("function_id", r1).p("room_id", r6).p("user_role", e(r5)).p("gid", r7).p("party_position", String.valueOf(r9));
        String r13 = "1";
        if (r10 == false) goto L12;
        String r14 = "1";
    L13:
        com.yy.yylite.commonbase.hiido.a r15 = r12.p("manage_tag", r14);
        if (r11 == false) goto L16;
        String r16 = "1";
    L17:
        com.yy.yylite.commonbase.hiido.a r17 = r15.p("isFamily", r16);
        if (r8 == true) goto L21;
        r13 = "0";
    L21:
        com.yy.yylite.commonbase.hiido.a r18 = r17.p("Top_or_not", r13);
        if (r4 != PartySource.CHANNEL) goto L25;
        a r19 = a;
        r18.p("themeone_id", r19.f(r4, r5));
        r18.p("themetwo_id", r19.g(r4, r5));
    L25:
        if (r4 != PartySource.VOICE_ROOM) goto L27;
        r18.p("Current_room", a.d(r6));
    L27:
        com.yy.yylite.commonbase.hiido.i.O(r18);
        return;
    L16:
        r16 = "0";
        goto L17
    L12:
        r14 = "0";
        goto L13
    L5:
        if (r0 == 2) goto L7;
        r1 = "channel_page_room_click";
        goto L9
    L7:
        r1 = "Party_sidebar_party_list_room_Click";
        goto L9
    }

    public final void k(@NotNull PartySource r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, boolean r8, int r9, boolean r10, boolean r11, boolean r12) {
        Intrinsics.checkNotNullParameter(r4, "source");
        int r0 = C1583a.a[r4.ordinal()];
        if (r0 != 1) goto L5;
        String r1 = "channel_sidebar_party_list_room_show";
    L9:
        com.yy.yylite.commonbase.hiido.a r13 = a("20028823").p("function_id", r1).p("room_id", r6).p("user_role", e(r5)).p("gid", r7).p("party_position", String.valueOf(r9));
        String r14 = "1";
        if (r10 == false) goto L12;
        String r15 = "1";
    L13:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("manage_tag", r15);
        if (r11 == false) goto L16;
        String r17 = "1";
    L17:
        com.yy.yylite.commonbase.hiido.a r18 = r16.p("if_screen", r17);
        if (r12 == false) goto L20;
        String r19 = "1";
    L21:
        com.yy.yylite.commonbase.hiido.a r20 = r18.p("isFamily", r19);
        if (r8 == true) goto L25;
        r14 = "0";
    L25:
        com.yy.yylite.commonbase.hiido.a r21 = r20.p("Top_or_not", r14);
        if (r4 != PartySource.CHANNEL) goto L29;
        a r22 = a;
        r21.p("themeone_id", r22.f(r4, r5));
        r21.p("themetwo_id", r22.g(r4, r5));
    L29:
        if (r4 != PartySource.VOICE_ROOM) goto L31;
        r21.p("Current_room", a.d(r6));
    L31:
        com.yy.yylite.commonbase.hiido.i.O(r21);
        return;
    L20:
        r19 = "0";
        goto L21
    L16:
        r17 = "0";
        goto L17
    L12:
        r15 = "0";
        goto L13
    L5:
        if (r0 == 2) goto L7;
        r1 = "channel_page_room_show";
        goto L9
    L7:
        r1 = "Party_sidebar_party_list_room_show";
        goto L9
    }

    public final void l(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_party_tab").p("room_id", r4).p("user_role", e(r4));
    }
}
