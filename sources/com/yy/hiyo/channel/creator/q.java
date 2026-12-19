package com.yy.hiyo.channel.creator;

import android.text.TextUtils;
import biz.PluginInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ShowPageTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class q {

    @NotNull
    public static final a b = null;

    @NotNull
    private final c0 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final String b(com.yy.hiyo.channel.creator.bean.g r3) {
            if (r3.g() == false) goto L6;
            return "2";
        L6:
            int r4 = r3.f();
            if (r4 != 1) goto L9;
            return "8";
        L9:
            if (r4 != 10) goto L11;
            return "1";
        L11:
            if (r4 == 11) goto L16;
            switch(r4) {
                case 13: goto L15;
                case 14: goto L14;
                case 15: goto L20;
                default: goto L20;
            };
        L14:
            return "7";
        L15:
            return "4";
        L20:
            return "";
        L16:
            return "5";
        }

        private final String c(int r2) {
            if (r2 != 14) goto L5;
            return "3";
        L5:
            if (r2 == 15) goto L7;
            return "1";
        L7:
            return "2";
        }

        public final void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129469").p("function_id", "invite_page_room_show").p("room_id", r4));
        }

        public final void d(@NotNull com.yy.hiyo.channel.creator.bean.g r16, int r17, long r18, @NotNull String r20, boolean r21, int r22) {
            Intrinsics.checkNotNullParameter(r16, "enterRoomTypeData");
            Intrinsics.checkNotNullParameter(r20, RemoteMessageConst.Notification.CHANNEL_ID);
            String r4 = b(r16);
            String r5 = c(r16.f());
            String r3 = "";
            String r9 = d1.p("key_h5_to_start_page_activity_id" + com.yy.appbase.account.b.n(), "");
            if (TextUtils.isEmpty(r9) == true) goto L6;
            String r0 = "h5";
        L5:
            String r6 = r0;
            ChannelDetailInfo r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).tm(r20).x().a1();
            String r7 = null;
            if (r1 == null) goto L17;
            ChannelInfo r2 = r1.baseInfo;
            if (r2 == null) goto L17;
            String r8 = r2.name;
        L18:
            RoomTrack r10 = RoomTrack.INSTANCE;
            String r11 = String.valueOf(r18);
            if (r17 == 0) goto L22;
            r3 = String.valueOf(r17);
        L22:
            String r12 = r3;
            GameInfo r13 = r16.e();
            if (r13 == null) goto L25;
            r7 = r13.gid;
        L25:
            if (r7 != null) goto L27;
            String r14 = r16.b();
        L28:
            r10.reportNewRoomSuccess(r6, r20, r8, r4, r5, r11, r12, r14, r9, r16.d());
            return;
        L27:
            r14 = r7;
        L17:
            r8 = null;
            goto L18
        L6:
            if (r21 == true) goto L8;
            r0 = "2";
            goto L5
        L8:
            if (r22 != com.yy.hiyo.channel.base.bean.create.a.b.t) goto L10;
            r0 = "3";
            goto L5
        L10:
            r0 = "1";
            goto L5
        }
    }

    static {
        b = new a(null);
    }

    public q(@NotNull c0 r2) {
        Intrinsics.checkNotNullParameter(r2, "serviceManager");
        this.a = r2;
    }

    private final PluginInfo a(GameInfo r5) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("plugin_launcher", String.valueOf(com.yy.appbase.account.b.n()));
        PluginInfo.Builder r1 = new PluginInfo.Builder().type(Integer.valueOf(com.yy.hiyo.channel.cbase.utils.a.c(r5))).pid(r5.gid).templ(Long.valueOf(r5.getRoomTemplate()));
        String r6 = r5.getModulerVer();
        if (r6 == null) goto L7;
        Long r7 = kotlin.text.h.p(r6);
        if (r7 == null) goto L7;
        long r2 = r7.longValue();
    L8:
        PluginInfo r8 = r1.ver(Long.valueOf(r2)).ext(r0.toString()).build();
        Intrinsics.checkNotNullExpressionValue(r8, "Builder()\n            .t…g())\n            .build()");
        return r8;
    L7:
        r2 = 0;
        goto L8
    }

    private final int d() {
        String r0 = d1.o("key_deeplink_to_start_page_gid" + com.yy.appbase.account.b.n());
        if (r0 != null) goto L5;
        return 0;
    L5:
        switch(r0.hashCode()) {
            case -988477063: goto L28;
            case 106541: goto L23;
            case 3052376: goto L18;
            case 108270587: goto L13;
            case 1270520546: goto L8;
            default: goto L34;
        };
    L34:
        return 0;
    L8:
        if (r0.equals("multivideo") == false) goto L35;
        return 15;
    L35:
        return 0;
    L13:
        if (r0.equals("radio") == false) goto L36;
        return 14;
    L36:
        return 0;
    L18:
        if (r0.equals("chat") == false) goto L37;
        return 10;
    L37:
        return 0;
    L23:
        if (r0.equals("ktv") == false) goto L38;
        return 11;
    L38:
        return 0;
    L28:
        if (r0.equals("pickme") == false) goto L39;
        return 13;
    L39:
        return 0;
    }

    public final void b() {
        d1.y("key_h5_to_start_page_activity_id" + com.yy.appbase.account.b.n(), "");
    }

    public final void c() {
        d1.y("key_deeplink_to_start_page_type" + com.yy.appbase.account.b.n(), "");
        d1.y("key_deeplink_to_start_page_gid" + com.yy.appbase.account.b.n(), "");
    }

    @NotNull
    public final ArrayList<com.yy.hiyo.channel.creator.bean.g> e() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.yy.appbase.service.s r1 = (com.yy.appbase.service.s) r0.U(com.yy.appbase.service.s.class);
        boolean r2 = r1.Wx();
        ArrayList<com.yy.hiyo.channel.creator.bean.g> r3 = new ArrayList();
        String r6 = x0.k(R.string.room_type_chat);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.room_type_chat)");
        r3.add(new com.yy.hiyo.channel.creator.bean.g("chat", 10, r6, 0, 8, null));
        String r14 = x0.k(R.string.room_type_game);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.room_type_game)");
        r3.add(new com.yy.hiyo.channel.creator.bean.g("chat", 300, r14, 0, 8, null));
        List<GameInfo> r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getInVoiceRoomGameInfoList();
        if (r4 == null) goto L23;
        Iterator<GameInfo> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L23;
        GameInfo r7 = r5.next();
        if (r7 == null) goto L6;
        if (r7.isHide() == true) goto L6;
        if (r2 == false) goto L17;
        if (r1.oI(r7.gid) == true) goto L6;
    L17:
        if (Intrinsics.c("ktv", r7.gid) == true) goto L18;
        if (Intrinsics.c("pickme", r7.gid) == false) goto L6;
        String r8 = x0.k(R.string.new_page_room_type_date_new);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.new_page_room_type_date_new)");
        com.yy.hiyo.channel.creator.bean.g r9 = new com.yy.hiyo.channel.creator.bean.g("pickme", 13, r8, 0, 8, null);
    L19:
        r3.add(r9);
        goto L6
    L18:
        String r10 = x0.k(R.string.new_page_room_type_ktv);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.new_page_room_type_ktv)");
        r9 = new com.yy.hiyo.channel.creator.bean.g("ktv", 11, r10, 0, 8, null);
    L23:
        return r3;
    }

    @Nullable
    public final PluginInfo f(@Nullable com.yy.hiyo.channel.creator.bean.g r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        int r0 = r6.f();
        if (r6.g() == false) goto L13;
        if (r6.e() == null) goto L11;
        GameInfo r7 = r6.e();
        Intrinsics.e(r7);
        return a(r7);
    L11:
        r0 = 10;
    L13:
        if (r6.h() == false) goto L18;
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("is_video_open", true);
        if (r6.a() != ShowPageTab.SPT_PAID_SHOW.getValue()) goto L17;
        r1.put("is_paid_show", true);
    L17:
        String r2 = r1.toString();
        Intrinsics.checkNotNullExpressionValue(r2, "extJson.toString()");
        com.yy.base.logger.m.l("RoomCreateManager", "start room from video ext:" + r2, new Object[0]);
    L20:
        return new PluginInfo.Builder().type(Integer.valueOf(r0)).ext(r2).pid(r6.b()).build();
    L18:
        r2 = "";
        goto L20
    }

    public final int g(int r4, boolean r5, int r6) {
        com.yy.base.logger.m.l("RoomCreateManager", "paresPluginTypeToRoomType isGame:" + r5 + " firstRoomType:" + r6, new Object[0]);
        if (Intrinsics.c(d1.o("key_deeplink_to_start_page_type" + com.yy.appbase.account.b.n()), "game") == false) goto L5;
        return 300;
    L5:
        int r0 = d();
        if (r0 == 0) goto L9;
        return r0;
    L9:
        if (r6 != 5) goto L12;
        return 300;
    L12:
        if (r4 != 10) goto L17;
        if (r5 == false) goto L15;
        return 300;
    L15:
        return 10;
    L17:
        return r4;
    }

    public final void h(@NotNull com.yy.hiyo.channel.base.service.j r8, @NotNull com.yy.framework.core.ui.dialog.frame.h r9, @NotNull h0 r10) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        Intrinsics.checkNotNullParameter(r9, "dialogManager");
        Intrinsics.checkNotNullParameter(r10, "listener");
        com.yy.base.logger.m.l("RoomCreateManager", "showConfirmDialog", new Object[0]);
        if (Intrinsics.c(com.yy.base.env.l.n(), "radio") == false) goto L6;
        String r11 = x0.k(R.string.tips_radio_close);
    L28:
        r9.x(new f0(r11, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, false, r10));
        return;
    L6:
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) this.a.U(com.yy.hiyo.game.service.i.class);
        String r2 = null;
        if (r1 == null) goto L9;
        GameInfo r3 = r1.getGameInfoByGid(r8.R2().yf().getPluginId());
    L10:
        Object[] r4 = new Object[1];
        if (r3 == null) goto L14;
        String r5 = r3.getGname();
        if (r5 == null) goto L14;
    L15:
        r4[0] = r5;
        x0.l(R.string.tips_other_game_close, r4);
        if (r3 != null) goto L18;
    L20:
        Object[] r6 = new Object[1];
        y r12 = r8.x();
        if (r12 == null) goto L27;
        ChannelDetailInfo r13 = r12.a1();
        if (r13 == null) goto L27;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L27;
        r2 = r14.name;
    L27:
        r6[0] = r2;
        r11 = x0.l(R.string.tips_exit_confirm_in_room, r6);
        goto L28
    L18:
        if (p1.G(r3.getGname()) == false) goto L20;
        r11 = x0.l(R.string.tips_other_game_close, new Object[]{r3.getGname()});
    L14:
        r5 = x0.k(R.string.default_chat_room_name);
        goto L15
    L9:
        r3 = null;
        goto L10
    }
}
