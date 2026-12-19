package com.yy.hiyo.channel.base.utils;

import biz.CInfo;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import net.ihago.room.api.rrec.BBSTag;
import net.ihago.room.api.rrec.FamilyUserInfo;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    @NotNull
    public final GroupInfo a(@NotNull MyJoinChannelItem r4) {
        Intrinsics.checkNotNullParameter(r4, "channelItem");
        GroupInfo.Builder r0 = new GroupInfo.Builder();
        r0.id = r4.cid;
        r0.name = r4.name;
        r0.cover_url = r4.channelAvatar;
        r0.cmember_joined = r4.roleCount;
        r0.cmember_total = r4.roleLimit;
        r0.first_type = r4.firstType;
        r0.second_type = r4.secondType;
        GroupInfo r5 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder().apply {\n      …ondType\n        }.build()");
        return r5;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.d b(@NotNull GroupInfo r4) {
        Intrinsics.checkNotNullParameter(r4, "groupInfo");
        String r1 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r1, "groupInfo.id");
        com.yy.appbase.recommend.bean.d r0 = new com.yy.appbase.recommend.bean.d(r1);
        Integer r2 = r4.first_type;
        Intrinsics.checkNotNullExpressionValue(r2, "groupInfo.first_type");
        r0.setFirstType(r2.intValue());
        Integer r3 = r4.second_type;
        Intrinsics.checkNotNullExpressionValue(r3, "groupInfo.second_type");
        r0.setSecondType(r3.intValue());
        Integer r5 = r4.label;
        Intrinsics.checkNotNullExpressionValue(r5, "groupInfo.label");
        r0.setTextLabel(r5.intValue());
        Long r6 = r4.cmember_joined;
        Intrinsics.checkNotNullExpressionValue(r6, "groupInfo.cmember_joined");
        r0.setCmemberJoined(r6.longValue());
        Long r7 = r4.cmember_total;
        Intrinsics.checkNotNullExpressionValue(r7, "groupInfo.cmember_total");
        r0.setCmemberTotal(r7.longValue());
        Long r8 = r4.owner;
        Intrinsics.checkNotNullExpressionValue(r8, "groupInfo.owner");
        r0.setOwnerUid(r8.longValue());
        String r9 = r4.name;
        Intrinsics.checkNotNullExpressionValue(r9, "groupInfo.name");
        r0.setName(r9);
        String r10 = r4.cover_url;
        Intrinsics.checkNotNullExpressionValue(r10, "groupInfo.cover_url");
        r0.setChannelAvatar(r10);
        r0.setChannelVersion((int) r4.version.longValue());
        String r11 = r4.url;
        Intrinsics.checkNotNullExpressionValue(r11, "groupInfo.url");
        r0.setOwnerAvatar(r11);
        Long r12 = r4.dist;
        Intrinsics.checkNotNullExpressionValue(r12, "groupInfo.dist");
        r0.setDistance(r12.longValue());
        Integer r13 = r4.rec_type;
        Intrinsics.checkNotNullExpressionValue(r13, "groupInfo.rec_type");
        r0.d(r13.intValue());
        return r0;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.d c(@NotNull RoomTabItem r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.FROM);
        String r1 = r13.id;
        Intrinsics.checkNotNullExpressionValue(r1, "from.id");
        com.yy.appbase.recommend.bean.d r0 = new com.yy.appbase.recommend.bean.d(r1);
        String r2 = r13.name;
        String r3 = "";
        if (r2 != null) goto L5;
        r2 = "";
    L6:
        r0.setName(r2);
        Integer r4 = r13.new_label;
        Intrinsics.checkNotNullExpressionValue(r4, "from.new_label");
        r0.setLabel(r4.intValue());
        Integer r5 = r13.text_label;
        Intrinsics.checkNotNullExpressionValue(r5, "from.text_label");
        r0.setTextLabel(r5.intValue());
        Long r6 = r13.owner;
        Intrinsics.checkNotNullExpressionValue(r6, "from.owner");
        r0.setOwnerUid(r6.longValue());
        String r7 = r13.nick_name;
        if (r7 != null) goto L9;
        r7 = "";
    L10:
        r0.setOwnerNick(r7);
        String r8 = r13.url;
        if (r8 != null) goto L13;
        r8 = "";
    L14:
        r0.setOwnerAvatar(r8);
        Long r9 = r13.player_num;
        Intrinsics.checkNotNullExpressionValue(r9, "from.player_num");
        r0.setPlayerNum(r9.longValue());
        Long r10 = r13.cmember_total;
        Intrinsics.checkNotNullExpressionValue(r10, "from.cmember_total");
        r0.setCmemberTotal(r10.longValue());
        Long r11 = r13.cmember_joined;
        Intrinsics.checkNotNullExpressionValue(r11, "from.cmember_joined");
        r0.setCmemberJoined(r11.longValue());
        Boolean r12 = r13.is_joined;
        Intrinsics.checkNotNullExpressionValue(r12, "from.is_joined");
        r0.setJoined(r12.booleanValue());
        Integer r14 = r13.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r14, "from.plugin_type");
        r0.setPluginType(r14.intValue());
        Long r15 = r13.dist;
        Intrinsics.checkNotNullExpressionValue(r15, "from.dist");
        r0.setDistance(r15.longValue());
        String r16 = r13.city;
        if (r16 != null) goto L17;
        r16 = "";
    L18:
        r0.setCity(r16);
        String r17 = r13.city_icon;
        if (r17 != null) goto L21;
        r17 = "";
    L22:
        r0.setCityIcon(r17);
        String r18 = r13.owner_country;
        if (r18 != null) goto L25;
        r18 = "";
    L25:
        r0.setOwnerCountry(r18);
        String r19 = r13.text;
        if (r19 != null) goto L28;
        r19 = "";
    L29:
        r0.setText(r19);
        List<String> r20 = r13.avartars;
        if (r20 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue(r20, "avartars");
        r0.getAvatarList().addAll(r20);
    L32:
        String r21 = r13.friend_msg;
        if (r21 != null) goto L35;
        r21 = "";
    L36:
        r0.setFriendMsg(r21);
        int r22 = 0;
        if (r13.avartars.size() <= 0) goto L39;
        String r23 = r13.avartars.get(0);
        Intrinsics.checkNotNullExpressionValue(r23, "from.avartars[0]");
        String r24 = r23;
    L40:
        r0.setFriendAvatar(r24);
        List<BBSTag> r25 = r13.bbs_tag;
        boolean r26 = true;
        if (r25 != null) goto L43;
    L48:
        r26 = false;
    L49:
        if (r26 == false) goto L51;
        String r27 = r13.bbs_tag.get(0).tid;
        Intrinsics.checkNotNullExpressionValue(r27, "from.bbs_tag[0].tid");
        r0.setTagId(r27);
    L51:
        Long r28 = r13.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r28, "from.all_player_num");
        r0.setChannelOnlineCount(r28.longValue());
        String r29 = r13.cover;
        Intrinsics.checkNotNullExpressionValue(r29, "from.cover");
        r0.setChannelAvatar(r29);
        Integer r30 = r13.version;
        Intrinsics.checkNotNullExpressionValue(r30, "from.version");
        r0.setChannelVersion(r30.intValue());
        CInfo r31 = r13.cinfo;
        if (r31 == null) goto L54;
        Intrinsics.checkNotNullExpressionValue(r31, "cinfo");
        Integer r32 = r31.first_type;
        Intrinsics.checkNotNullExpressionValue(r32, "first_type");
        r0.setFirstType(r32.intValue());
        Integer r33 = r31.second_type;
        Intrinsics.checkNotNullExpressionValue(r33, "second_type");
        r0.setSecondType(r33.intValue());
        Integer r34 = r31.room_show_type;
        Intrinsics.checkNotNullExpressionValue(r34, "room_show_type");
        r0.setRoomShowType(r34.intValue());
    L54:
        Boolean r35 = r13.is_fixed_channel;
        Intrinsics.checkNotNullExpressionValue(r35, "from.is_fixed_channel");
        r0.setFixedChannel(r35.booleanValue());
        CInfo r36 = r13.cinfo;
        if (r36 == null) goto L57;
        String r37 = r36.source;
    L58:
        if (r37 == null) goto L61;
        Intrinsics.checkNotNullExpressionValue(r37, "from.cinfo?.source ?: \"\"");
        r3 = r37;
    L61:
        r0.setSource(r3);
        FamilyUserInfo r38 = r13.family_user;
        if (r38 == null) goto L64;
        Intrinsics.checkNotNullExpressionValue(r38, "family_user");
        r0.setFamilyUserInfo(new com.yy.appbase.recommend.bean.i(r38.family_name, r38.level, r38.uid, r38.sex, r38.nick, r38.avatar, r38.is_my_family));
    L64:
        r0.setOnSeatNum((int) r13.on_seat_num.longValue());
        r0.setTotalSeatNum((int) r13.all_seat_num.longValue());
        r0.setOnGameSeatNum((int) r13.on_game_seat_num.longValue());
        r0.setAllGameSeatNum((int) r13.all_game_seat_num.longValue());
        Integer r39 = r13.room_style;
        Intrinsics.checkNotNullExpressionValue(r39, "from.room_style");
        r0.setRoomStyle(r39.intValue());
        Integer r40 = r13.game_status;
        Intrinsics.checkNotNullExpressionValue(r40, "from.game_status");
        r0.setGameStatus(r40.intValue());
        Integer r41 = r13.game_convene_status;
        Intrinsics.checkNotNullExpressionValue(r41, "from.game_convene_status");
        r0.setGameConveneStatus(r41.intValue());
        String r42 = r13.middleware_info;
        Intrinsics.checkNotNullExpressionValue(r42, "from.middleware_info");
        r0.setMiddlewareInfo(r42);
        r0.setGangupRoomInfo(r13.gangup_info);
        r0.setRoomTabItemExtra(r13.extra);
        Integer r43 = r13.plugin_type;
        int r44 = PluginType.PT_RADIO.getValue();
        if (r43 != null) goto L68;
    L70:
        r0.setRadioRtc(r22);
        Boolean r45 = r13.is_same_state;
        Intrinsics.checkNotNullExpressionValue(r45, "from.is_same_state");
        r0.setSameState(r45.booleanValue());
        Boolean r110 = r13.sharing_gangup_screen;
        Intrinsics.checkNotNullExpressionValue(r110, "from.sharing_gangup_screen");
        r0.setScreenLiving(r110.booleanValue());
        return r0;
    L68:
        if (r43.intValue() != r44) goto L70;
        Integer r46 = r13.radio_rtc;
        Intrinsics.checkNotNullExpressionValue(r46, "{\n                from.radio_rtc\n            }");
        r22 = r46.intValue();
        goto L70
    L57:
        r37 = null;
        goto L58
    L43:
        if (r25.isEmpty() == false) goto L45;
        boolean r47 = true;
    L46:
        if (r47 == true) goto L48;
    L45:
        r47 = false;
        goto L46
    L39:
        r24 = "";
        goto L40
    L35:
        Intrinsics.checkNotNullExpressionValue(r21, "from.friend_msg ?: \"\"");
        goto L36
    L28:
        Intrinsics.checkNotNullExpressionValue(r19, "from.text ?: \"\"");
        goto L29
    L21:
        Intrinsics.checkNotNullExpressionValue(r17, "from.city_icon ?: \"\"");
        goto L22
    L17:
        Intrinsics.checkNotNullExpressionValue(r16, "from.city ?: \"\"");
        goto L18
    L13:
        Intrinsics.checkNotNullExpressionValue(r8, "from.url ?: \"\"");
        goto L14
    L9:
        Intrinsics.checkNotNullExpressionValue(r7, "from.nick_name ?: \"\"");
        goto L10
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, "from.name ?: \"\"");
        goto L6
    }
}
