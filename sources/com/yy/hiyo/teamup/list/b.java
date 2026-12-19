package com.yy.hiyo.teamup.list;

import biz.CInfo;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.g1;
import com.yy.hiyo.channel.module.recommend.base.bean.k1;
import com.yy.hiyo.channel.module.recommend.base.bean.u0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import net.ihago.room.api.rrec.Banner;
import net.ihago.room.api.rrec.ELabel;
import net.ihago.room.api.rrec.FamilyUserInfo;
import net.ihago.room.api.rrec.GangupTeamHall;
import net.ihago.room.api.rrec.Module;
import net.ihago.room.api.rrec.QuickJoinModule;
import net.ihago.room.api.rrec.RLabel;
import net.ihago.room.api.rrec.RoomTabItem;
import net.ihago.room.api.rrec.SpecialModule;
import net.ihago.room.api.rrec.Tab;
import net.ihago.room.api.rrec.UserInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final com.yy.appbase.recommend.bean.a a(Banner r7) {
        com.yy.appbase.recommend.bean.a r0 = new com.yy.appbase.recommend.bean.a();
        List<RoomBanner> r1 = r7.room_banner;
        Intrinsics.checkNotNullExpressionValue(r1, "from.room_banner");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        RoomBanner r3 = (RoomBanner) r2.next();
        List<com.yy.appbase.recommend.bean.b> r4 = r0.a();
        b r5 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r4.add(r5.b(r3));
        goto L4
    L6:
        r0.d((int) r7.pos.longValue());
        return r0;
    }

    private final com.yy.appbase.recommend.bean.b b(RoomBanner r4) {
        com.yy.appbase.recommend.bean.b r0 = new com.yy.appbase.recommend.bean.b(String.valueOf(r4.id));
        String r1 = r4.banner_pic;
        Intrinsics.checkNotNullExpressionValue(r1, "from.banner_pic");
        r0.g(r1);
        String r2 = r4.jump_url;
        Intrinsics.checkNotNullExpressionValue(r2, "from.jump_url");
        r0.f(r2);
        Long r3 = r4.begin_time;
        Intrinsics.checkNotNullExpressionValue(r3, "from.begin_time");
        r0.d(r3.longValue());
        Long r5 = r4.end_time;
        Intrinsics.checkNotNullExpressionValue(r5, "from.end_time");
        r0.e(r5.longValue());
        return r0;
    }

    private final com.yy.appbase.recommend.bean.c c(RoomTabItem r19) {
        String r2 = r19.id;
        Intrinsics.checkNotNullExpressionValue(r2, "from.id");
        com.yy.appbase.recommend.bean.g r1 = new com.yy.appbase.recommend.bean.g(r2);
        String r3 = r19.gameid;
        String r4 = "";
        if (r3 != null) goto L5;
        r3 = "";
    L6:
        r1.setGid(r3);
        String r5 = r19.song;
        if (r5 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r5, "from.song ?: \"\"");
        r4 = r5;
    L10:
        r1.setSong(r4);
        Integer r6 = r19.ktv_av_mode;
        Intrinsics.checkNotNullExpressionValue(r6, "from.ktv_av_mode");
        r1.setKtvMode(r6.intValue());
        String r7 = r19.cover;
        Intrinsics.checkNotNullExpressionValue(r7, "from.cover");
        r1.setChannelAvatar(r7);
        Long r8 = r19.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r8, "from.all_player_num");
        r1.setChannelOnlineCount(r8.longValue());
        List<UserInfo> r9 = r19.user_on_seat;
        Intrinsics.checkNotNullExpressionValue(r9, "from.user_on_seat");
        Iterator r10 = r9.iterator();
    L12:
        if (r10.hasNext() == false) goto L14;
        UserInfo r11 = (UserInfo) r10.next();
        List<com.yy.appbase.recommend.bean.s> r12 = r1.getUserOnSeats();
        Long r13 = r11.uid;
        Intrinsics.checkNotNullExpressionValue(r13, "it.uid");
        long r14 = r13.longValue();
        Long r15 = r11.sex;
        Intrinsics.checkNotNullExpressionValue(r15, "it.sex");
        long r16 = r15.longValue();
        String r17 = r11.nick;
        Intrinsics.checkNotNullExpressionValue(r17, "it.nick");
        String r18 = r11.avatar;
        Intrinsics.checkNotNullExpressionValue(r18, "it.avatar");
        String r110 = r11.birthday;
        Intrinsics.checkNotNullExpressionValue(r110, "it.birthday");
        String r111 = r11.contry_code;
        Intrinsics.checkNotNullExpressionValue(r111, "it.contry_code");
        Long r20 = r11.distance;
        Intrinsics.checkNotNullExpressionValue(r20, "it.distance");
        long r112 = r20.longValue();
        Boolean r21 = r11.selected;
        Intrinsics.checkNotNullExpressionValue(r21, "it.selected");
        r12.add(new com.yy.appbase.recommend.bean.s(r14, r16, r17, r18, r110, r111, r112, r21.booleanValue()));
        r10 = r10;
        goto L12
    L14:
        a.h(r1, r19);
        return r1;
    L5:
        Intrinsics.checkNotNullExpressionValue(r3, "from.gameid ?: \"\"");
        goto L6
    }

    private final com.yy.hiyo.channel.module.recommend.base.bean.l e(GangupTeamHall r5) {
        String r1 = r5.content;
        Intrinsics.checkNotNullExpressionValue(r1, "from.content");
        String r2 = r5.game_id;
        Intrinsics.checkNotNullExpressionValue(r2, "from.game_id");
        Integer r6 = r5.position;
        Intrinsics.checkNotNullExpressionValue(r6, "from.position");
        return new com.yy.hiyo.channel.module.recommend.base.bean.l(r1, r2, r6.intValue());
    }

    private final com.yy.hiyo.channel.module.recommend.base.bean.n f(Module r7) {
        Integer r0 = r7.special_module_type;
        Intrinsics.checkNotNullExpressionValue(r0, "from.special_module_type");
        if (r0.intValue() <= SpecialModule.SPECIAL_MODULE_NONE.getValue()) goto L17;
        Integer r1 = r7.special_module_type;
        int r2 = SpecialModule.SPECIAL_MODULE_GANGUP_PLAYERS.getValue();
        if (r1 != null) goto L8;
    L10:
        int r3 = SpecialModule.SPECIAL_MODULE_GANGUP_HALL.getValue();
        if (r1 != null) goto L14;
    L16:
        Long r4 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r4, "from.id");
        com.yy.hiyo.channel.module.recommend.base.bean.n r5 = new k1(r4.longValue());
    L18:
        String r6 = r7.name;
        String r8 = "";
        if (r6 != null) goto L21;
        r6 = "";
    L22:
        r5.k(r6);
        Integer r9 = r7.pos;
        Intrinsics.checkNotNullExpressionValue(r9, "from.pos");
        r5.l(r9.intValue());
        Integer r10 = r7.total_player_num;
        Intrinsics.checkNotNullExpressionValue(r10, "from.total_player_num");
        r5.p(r10.intValue());
        Boolean r11 = r7.support_custom;
        Intrinsics.checkNotNullExpressionValue(r11, "from.support_custom");
        r5.m(r11.booleanValue());
        String r12 = r7.Description;
        Intrinsics.checkNotNullExpressionValue(r12, "from.Description");
        r5.j(r12);
        String r13 = r7.token;
        if (r13 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue(r13, "from.token ?: \"\"");
        r8 = r13;
    L26:
        r5.o(r8);
        List<RoomTabItem> r14 = r7.rooms;
        if (r14 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue(r14, "rooms");
        Iterator<T> r15 = r14.iterator();
    L30:
        if (r15.hasNext() == false) goto L32;
        RoomTabItem r16 = (RoomTabItem) r15.next();
        List<com.yy.appbase.recommend.bean.c> r17 = r5.a();
        b r18 = a;
        Intrinsics.checkNotNullExpressionValue(r16, "it");
        com.yy.appbase.recommend.bean.c r19 = r18.c(r16);
        r19.setToken(r7.token);
        String r20 = r7.background;
        Intrinsics.checkNotNullExpressionValue(r20, "from.background");
        r19.setBackgroundColor(r20);
        r17.add(r19);
    L32:
        return r5;
    L21:
        Intrinsics.checkNotNullExpressionValue(r6, "from.name ?: \"\"");
        goto L22
    L14:
        if (r1.intValue() != r3) goto L16;
        Long r21 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r21, "from.id");
        r5 = new com.yy.hiyo.teamup.list.bean.b(r21.longValue());
        goto L18
    L8:
        if (r1.intValue() != r2) goto L10;
        Long r22 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r22, "from.id");
        long r23 = r22.longValue();
        String r24 = r7.extra_data;
        Intrinsics.checkNotNullExpressionValue(r24, "from.extra_data");
        r5 = new com.yy.hiyo.teamup.list.bean.f(r23, r24);
        goto L18
    L17:
        Long r25 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r25, "from.id");
        r5 = new k1(r25.longValue());
        goto L18
    }

    private final u0 g(QuickJoinModule r3) {
        u0 r0 = new u0();
        Integer r4 = r3.pos;
        Intrinsics.checkNotNullExpressionValue(r4, "from.pos");
        r0.a(r4.intValue());
        return r0;
    }

    private final void h(com.yy.appbase.recommend.bean.c r12, RoomTabItem r13) {
        String r0 = r13.name;
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r12.setName(r0);
        Integer r2 = r13.new_label;
        Intrinsics.checkNotNullExpressionValue(r2, "from.new_label");
        r12.setLabel(r2.intValue());
        Long r3 = r13.owner;
        Intrinsics.checkNotNullExpressionValue(r3, "from.owner");
        r12.setOwnerUid(r3.longValue());
        String r4 = r13.nick_name;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r12.setOwnerNick(r4);
        String r5 = r13.url;
        if (r5 != null) goto L11;
        r5 = "";
    L11:
        r12.setOwnerAvatar(r5);
        Long r6 = r13.sex;
        Intrinsics.checkNotNullExpressionValue(r6, "from.sex");
        r12.setOwnerGender(r6.longValue());
        String r7 = r13.birthday;
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        r12.setOwnerBirthday(r7);
        String r8 = r13.anchor_avatar;
        if (r8 != null) goto L17;
        r8 = "";
    L17:
        r12.setAnchorAvatar(r8);
        Long r9 = r13.player_num;
        Intrinsics.checkNotNullExpressionValue(r9, "from.player_num");
        r12.setPlayerNum(r9.longValue());
        Integer r10 = r13.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r10, "from.plugin_type");
        r12.setPluginType(r10.intValue());
        Long r11 = r13.dist;
        Intrinsics.checkNotNullExpressionValue(r11, "from.dist");
        r12.setDistance(r11.longValue());
        String r14 = r13.city;
        if (r14 != null) goto L20;
        r14 = "";
    L20:
        r12.setCity(r14);
        String r15 = r13.city_icon;
        if (r15 != null) goto L23;
        r15 = "";
    L23:
        r12.setCityIcon(r15);
        String r16 = r13.text;
        if (r16 != null) goto L26;
        r16 = "";
    L26:
        r12.setText(r16);
        Long r17 = r13.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r17, "from.all_player_num");
        r12.setChannelOnlineCount(r17.longValue());
        String r18 = r13.cover;
        Intrinsics.checkNotNullExpressionValue(r18, "from.cover");
        r12.setChannelAvatar(r18);
        List<String> r19 = r13.avartars;
        if (r19 == null) goto L29;
        r12.getAvatarList().addAll(r19);
    L29:
        String r20 = r13.friend_msg;
        if (r20 != null) goto L32;
        r20 = "";
    L32:
        r12.setFriendMsg(r20);
        int r21 = 0;
        if (r13.avartars.size() <= 0) goto L35;
        String r22 = r13.avartars.get(0);
        Intrinsics.checkNotNullExpressionValue(r22, "from.avartars[0]");
        String r23 = r22;
    L36:
        r12.setFriendAvatar(r23);
        String r24 = r13.owner_country;
        if (r24 != null) goto L39;
        r24 = "";
    L39:
        r12.setOwnerCountry(r24);
        Integer r25 = r13.card_label_icon;
        Intrinsics.checkNotNullExpressionValue(r25, "from.card_label_icon");
        r12.setCardLabelId(r25.intValue());
        r12.setCardLabelMsg(r13.card_label_msg);
        Integer r26 = r13.plugin_label_icon;
        Intrinsics.checkNotNullExpressionValue(r26, "from.plugin_label_icon");
        r12.setPluginLabelId(r26.intValue());
        r12.setPluginLabelMsg(r13.plugin_label_msg);
        Long r27 = r13.content_tag_id;
        Intrinsics.checkNotNullExpressionValue(r27, "from.content_tag_id");
        r12.setContentTagId(r27.longValue());
        String r28 = r13.content_tag_name;
        Intrinsics.checkNotNullExpressionValue(r28, "from.content_tag_name");
        r12.setContentTagName(r28);
        String r29 = r13.game_item_background_pic;
        Intrinsics.checkNotNullExpressionValue(r29, "from.game_item_background_pic");
        r12.setGameBackgroundPic(r29);
        String r30 = r13.game_channel_background_pic;
        Intrinsics.checkNotNullExpressionValue(r30, "from.game_channel_background_pic");
        r12.setGameBackground(r30);
        String r31 = r13.game_item_head_pic;
        Intrinsics.checkNotNullExpressionValue(r31, "from.game_item_head_pic");
        r12.setGameHeadPic(r31);
        Long r32 = r13.recom_tag_id;
        Intrinsics.checkNotNullExpressionValue(r32, "from.recom_tag_id");
        r12.setRecomTagId(r32.longValue());
        String r33 = r13.mic_connected_avatar;
        Intrinsics.checkNotNullExpressionValue(r33, "from.mic_connected_avatar");
        r12.setMicConnectAvatar(r33);
        Long r34 = r13.mic_connected_uid;
        Intrinsics.checkNotNullExpressionValue(r34, "from.mic_connected_uid");
        r12.setMicConnectUid(r34.longValue());
        Boolean r35 = r13.mic_connected;
        Intrinsics.checkNotNullExpressionValue(r35, "from.mic_connected");
        r12.setVideoPkConnected(r35.booleanValue());
        Integer r36 = r13.join_mic_status;
        boolean r37 = true;
        if (r36 != null) goto L43;
    L45:
        boolean r38 = false;
    L46:
        r12.setUserLinkMic(r38);
        Integer r39 = r13.deep_link_label;
        int r40 = ELabel.EDeepLinkLabel_Recommend.getValue();
        if (r39 != null) goto L50;
    L52:
        boolean r41 = false;
    L53:
        r12.setDeepLinkFlag(r41);
        Boolean r42 = r13.video;
        Intrinsics.checkNotNullExpressionValue(r42, "from.video");
        r12.setVideo(r42.booleanValue());
        List<String> r43 = r13.cover_avatars;
        if (r43 == null) goto L56;
        r12.getFriendAvatarList().addAll(r43);
    L56:
        Boolean r44 = r13.is_city;
        Intrinsics.checkNotNullExpressionValue(r44, "from.is_city");
        r12.setCityChannel(r44.booleanValue());
        if (r13.label == RLabel.OfficialLabel) goto L60;
        r37 = false;
    L60:
        r12.setOfficialChannel(r37);
        Integer r45 = r13.free_seat_num;
        Intrinsics.checkNotNullExpressionValue(r45, "from.free_seat_num");
        r12.setFreeSeatNum(r45.intValue());
        List<String> r46 = r13.boys_avatar_on_seat;
        if (r46 == null) goto L63;
        r12.getBoysOnSeatAvatar().addAll(r46);
    L63:
        List<String> r47 = r13.girls_avatar_on_seat;
        if (r47 == null) goto L66;
        r12.getGirlsOnSeatAvatar().addAll(r47);
    L66:
        List<String> r48 = r13.avatar_on_game_seat;
        if (r48 == null) goto L69;
        r12.getAvatarOnGameSeat().addAll(r48);
    L69:
        Long r49 = r13.cmember_joined;
        Intrinsics.checkNotNullExpressionValue(r49, "from.cmember_joined");
        r12.setCmemberJoined(r49.longValue());
        Long r50 = r13.cmember_total;
        Intrinsics.checkNotNullExpressionValue(r50, "from.cmember_total");
        r12.setCmemberTotal(r50.longValue());
        CInfo r51 = r13.cinfo;
        if (r51 == null) goto L72;
        Integer r52 = r51.first_type;
        Intrinsics.checkNotNullExpressionValue(r52, "first_type");
        r12.setFirstType(r52.intValue());
        Integer r53 = r51.second_type;
        Intrinsics.checkNotNullExpressionValue(r53, "second_type");
        r12.setSecondType(r53.intValue());
        Integer r54 = r51.room_show_type;
        Intrinsics.checkNotNullExpressionValue(r54, "room_show_type");
        r12.setRoomShowType(r54.intValue());
    L72:
        Integer r55 = r13.version;
        Intrinsics.checkNotNullExpressionValue(r55, "from.version");
        r12.setChannelVersion(r55.intValue());
        List<String> r56 = r13.cmember_avatars;
        if (r56 == null) goto L75;
        r12.getCmemberAvatars().addAll(r56);
    L75:
        Boolean r57 = r13.is_joined;
        Intrinsics.checkNotNullExpressionValue(r57, "from.is_joined");
        r12.setJoined(r57.booleanValue());
        Boolean r58 = r13.is_fixed_channel;
        Intrinsics.checkNotNullExpressionValue(r58, "from.is_fixed_channel");
        r12.setFixedChannel(r58.booleanValue());
        Integer r59 = r13.text_label;
        Intrinsics.checkNotNullExpressionValue(r59, "from.text_label");
        r12.setTextLabel(r59.intValue());
        CInfo r60 = r13.cinfo;
        if (r60 == null) goto L78;
        String r61 = r60.source;
    L79:
        if (r61 == null) goto L82;
        r1 = r61;
    L82:
        r12.setSource(r1);
        Boolean r62 = r13.pking;
        Intrinsics.checkNotNullExpressionValue(r62, "from.pking");
        r12.setPking(r62.booleanValue());
        FamilyUserInfo r63 = r13.family_user;
        if (r63 == null) goto L85;
        r12.setFamilyUserInfo(new com.yy.appbase.recommend.bean.i(r63.family_name, r63.level, r63.uid, r63.sex, r63.nick, r63.avatar, r63.is_my_family));
    L85:
        r12.setOnSeatNum((int) r13.on_seat_num.longValue());
        r12.setTotalSeatNum((int) r13.all_seat_num.longValue());
        r12.setOnGameSeatNum((int) r13.on_game_seat_num.longValue());
        r12.setAllGameSeatNum((int) r13.all_game_seat_num.longValue());
        Integer r64 = r13.room_style;
        Intrinsics.checkNotNullExpressionValue(r64, "from.room_style");
        r12.setRoomStyle(r64.intValue());
        Integer r65 = r13.game_status;
        Intrinsics.checkNotNullExpressionValue(r65, "from.game_status");
        r12.setGameStatus(r65.intValue());
        Integer r66 = r13.game_convene_status;
        Intrinsics.checkNotNullExpressionValue(r66, "from.game_convene_status");
        r12.setGameConveneStatus(r66.intValue());
        Integer r67 = r13.plugin_type;
        int r68 = PluginType.PT_RADIO.getValue();
        if (r67 != null) goto L89;
    L91:
        r12.setRadioRtc(r21);
        String r69 = r13.middleware_info;
        Intrinsics.checkNotNullExpressionValue(r69, "from.middleware_info");
        r12.setMiddlewareInfo(r69);
        r12.setGangupRoomInfo(r13.gangup_info);
        Boolean r70 = r13.sharing_gangup_screen;
        Intrinsics.checkNotNullExpressionValue(r70, "from.sharing_gangup_screen");
        r12.setScreenLiving(r70.booleanValue());
        r12.setRoomTabItemExtra(r13.extra);
        return;
    L89:
        if (r67.intValue() != r68) goto L91;
        Integer r71 = r13.radio_rtc;
        Intrinsics.checkNotNullExpressionValue(r71, "from.radio_rtc");
        r21 = r71.intValue();
        goto L91
    L78:
        r61 = null;
        goto L79
    L50:
        if (r39.intValue() != r40) goto L52;
        r41 = true;
        goto L53
    L43:
        if (r36.intValue() != 1) goto L45;
        r38 = true;
        goto L46
    L35:
        r23 = "";
        goto L36
    }

    @NotNull
    public final f1 d(@NotNull Tab r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        Long r1 = r7.id;
        Intrinsics.checkNotNullExpressionValue(r1, "from.id");
        f1 r0 = new f1(r1.longValue());
        List<RoomTabItem> r2 = r7.channels;
        Intrinsics.checkNotNullExpressionValue(r2, "from.channels");
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        RoomTabItem r4 = (RoomTabItem) r3.next();
        List<com.yy.appbase.recommend.bean.c> r5 = r0.a();
        b r6 = a;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        com.yy.appbase.recommend.bean.c r8 = r6.c(r4);
        r8.setToken(r7.token);
        r5.add(r8);
        goto L4
    L6:
        Long r9 = r7.offset;
        Intrinsics.checkNotNullExpressionValue(r9, "from.offset");
        r0.h(r9.longValue());
        Boolean r10 = r7.has_more;
        Intrinsics.checkNotNullExpressionValue(r10, "from.has_more");
        r0.g(r10.booleanValue());
        List<Module> r11 = r7.modules;
        Intrinsics.checkNotNullExpressionValue(r11, "from.modules");
        Iterator<T> r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L12;
        Module r13 = (Module) r12.next();
        b r14 = a;
        Intrinsics.checkNotNullExpressionValue(r13, "it");
        com.yy.hiyo.channel.module.recommend.base.bean.n r15 = r14.f(r13);
        if ((r15 instanceof k1) == true) goto L8;
        r0.d().e().add(r15);
        goto L8
    L12:
        List<Banner> r16 = r7.banners;
        Intrinsics.checkNotNullExpressionValue(r16, "from.banners");
        Iterator<T> r17 = r16.iterator();
    L14:
        if (r17.hasNext() == false) goto L17;
        Banner r18 = (Banner) r17.next();
        List<com.yy.appbase.recommend.bean.a> r19 = r0.d().a();
        b r20 = a;
        Intrinsics.checkNotNullExpressionValue(r18, "it");
        r19.add(r20.a(r18));
        goto L14
    L17:
        if (r7.quick_join.__isDefaultInstance() == true) goto L20;
        g1 r21 = r0.d();
        b r22 = a;
        QuickJoinModule r23 = r7.quick_join;
        Intrinsics.checkNotNullExpressionValue(r23, "from.quick_join");
        r21.k(r22.g(r23));
    L20:
        if (r7.gangup_team_hall.__isDefaultInstance() == true) goto L22;
        g1 r24 = r0.d();
        b r25 = a;
        GangupTeamHall r26 = r7.gangup_team_hall;
        Intrinsics.checkNotNullExpressionValue(r26, "from.gangup_team_hall");
        r24.j(r25.e(r26));
    L22:
        return r0;
    }
}
