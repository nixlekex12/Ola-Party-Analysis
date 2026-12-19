package com.yy.hiyo.channel.module.recommend.v2.data;

import biz.CInfo;
import biz.ChannelCarouselType;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.recommend.bean.s;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.r;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.module.recommend.base.bean.a1;
import com.yy.hiyo.channel.module.recommend.base.bean.b0;
import com.yy.hiyo.channel.module.recommend.base.bean.d0;
import com.yy.hiyo.channel.module.recommend.base.bean.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.e0;
import com.yy.hiyo.channel.module.recommend.base.bean.e1;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.g0;
import com.yy.hiyo.channel.module.recommend.base.bean.g1;
import com.yy.hiyo.channel.module.recommend.base.bean.h0;
import com.yy.hiyo.channel.module.recommend.base.bean.i0;
import com.yy.hiyo.channel.module.recommend.base.bean.i1;
import com.yy.hiyo.channel.module.recommend.base.bean.j0;
import com.yy.hiyo.channel.module.recommend.base.bean.j1;
import com.yy.hiyo.channel.module.recommend.base.bean.k1;
import com.yy.hiyo.channel.module.recommend.base.bean.m0;
import com.yy.hiyo.channel.module.recommend.base.bean.n0;
import com.yy.hiyo.channel.module.recommend.base.bean.o0;
import com.yy.hiyo.channel.module.recommend.base.bean.p0;
import com.yy.hiyo.channel.module.recommend.base.bean.q;
import com.yy.hiyo.channel.module.recommend.base.bean.q0;
import com.yy.hiyo.channel.module.recommend.base.bean.s0;
import com.yy.hiyo.channel.module.recommend.base.bean.t;
import com.yy.hiyo.channel.module.recommend.base.bean.u;
import com.yy.hiyo.channel.module.recommend.base.bean.u0;
import com.yy.hiyo.channel.module.recommend.base.bean.v;
import com.yy.hiyo.channel.module.recommend.base.bean.v0;
import com.yy.hiyo.channel.module.recommend.base.bean.w;
import com.yy.hiyo.channel.module.recommend.base.bean.w0;
import com.yy.hiyo.channel.module.recommend.base.bean.x;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import com.yy.hiyo.channel.module.recommend.base.bean.z0;
import com.yy.hiyo.game.base.bean.GameInfo;
import common.Page;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.channel.srv.edge.NoticeChannelInfo;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import net.ihago.money.api.charm.RankItem;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import net.ihago.room.api.relationchainrrec.GroupTab;
import net.ihago.room.api.rrec.Banner;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.ELabel;
import net.ihago.room.api.rrec.EStyle;
import net.ihago.room.api.rrec.EventTracking;
import net.ihago.room.api.rrec.FamilyUserInfo;
import net.ihago.room.api.rrec.FollowNnoticeModule;
import net.ihago.room.api.rrec.GetModuleChannelsRes;
import net.ihago.room.api.rrec.GetTabChannelsRes;
import net.ihago.room.api.rrec.GlobalLiveInfo;
import net.ihago.room.api.rrec.Module;
import net.ihago.room.api.rrec.PartyMaster;
import net.ihago.room.api.rrec.PlaceHolderModule;
import net.ihago.room.api.rrec.QuickJoinModule;
import net.ihago.room.api.rrec.RLabel;
import net.ihago.room.api.rrec.RankModule;
import net.ihago.room.api.rrec.RoomTabItem;
import net.ihago.room.api.rrec.SpecialModule;
import net.ihago.room.api.rrec.Tab;
import net.ihago.room.api.rrec.TopTab;
import net.ihago.room.api.rrec.UserInfo;
import net.ihago.room.srv.follow.PullNoticeChannelListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DataBeanFactory implements com.yy.hiyo.channel.module.recommend.base.l {

    @NotNull
    public static final DataBeanFactory a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final kotlin.j c = null;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((RankItem) r1).rank, ((RankItem) r2).rank);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((RankItem) r1).rank, ((RankItem) r2).rank);
        }
    }

    static {
        a = new DataBeanFactory();
        b = kotlin.k.b(DataBeanFactory$channelService$2.INSTANCE);
        c = kotlin.k.b(DataBeanFactory$listHolderService$2.INSTANCE);
    }

    private DataBeanFactory() {
    }

    private final void B(com.yy.appbase.recommend.bean.c r13, RoomTabItem r14) {
        String r0 = r14.name;
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r13.setName(r0);
        Integer r2 = r14.new_label;
        Intrinsics.checkNotNullExpressionValue(r2, "from.new_label");
        r13.setLabel(r2.intValue());
        Long r3 = r14.owner;
        Intrinsics.checkNotNullExpressionValue(r3, "from.owner");
        r13.setOwnerUid(r3.longValue());
        String r4 = r14.nick_name;
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        r13.setOwnerNick(r4);
        String r5 = r14.url;
        if (r5 != null) goto L11;
        r5 = "";
    L11:
        r13.setOwnerAvatar(r5);
        Long r6 = r14.sex;
        Intrinsics.checkNotNullExpressionValue(r6, "from.sex");
        r13.setOwnerGender(r6.longValue());
        String r7 = r14.birthday;
        if (r7 != null) goto L14;
        r7 = "";
    L14:
        r13.setOwnerBirthday(r7);
        String r8 = r14.anchor_avatar;
        if (r8 != null) goto L17;
        r8 = "";
    L17:
        r13.setAnchorAvatar(r8);
        Long r9 = r14.player_num;
        Intrinsics.checkNotNullExpressionValue(r9, "from.player_num");
        r13.setPlayerNum(r9.longValue());
        Integer r10 = r14.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r10, "from.plugin_type");
        r13.setPluginType(r10.intValue());
        Long r11 = r14.dist;
        Intrinsics.checkNotNullExpressionValue(r11, "from.dist");
        r13.setDistance(r11.longValue());
        String r12 = r14.city;
        if (r12 != null) goto L20;
        r12 = "";
    L20:
        r13.setCity(r12);
        String r15 = r14.city_icon;
        if (r15 != null) goto L23;
        r15 = "";
    L23:
        r13.setCityIcon(r15);
        String r16 = r14.text;
        if (r16 != null) goto L26;
        r16 = "";
    L26:
        r13.setText(r16);
        Long r17 = r14.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r17, "from.all_player_num");
        r13.setChannelOnlineCount(r17.longValue());
        String r18 = r14.cover;
        Intrinsics.checkNotNullExpressionValue(r18, "from.cover");
        r13.setChannelAvatar(r18);
        List<String> r19 = r14.avartars;
        if (r19 == null) goto L29;
        r13.getAvatarList().addAll(r19);
    L29:
        String r20 = r14.friend_msg;
        if (r20 != null) goto L32;
        r20 = "";
    L32:
        r13.setFriendMsg(r20);
        boolean r21 = false;
        if (r14.avartars.size() <= 0) goto L35;
        String r22 = r14.avartars.get(0);
        Intrinsics.checkNotNullExpressionValue(r22, "from.avartars[0]");
        String r23 = r22;
    L36:
        r13.setFriendAvatar(r23);
        String r24 = r14.owner_country;
        if (r24 != null) goto L39;
        r24 = "";
    L39:
        r13.setOwnerCountry(r24);
        Integer r25 = r14.card_label_icon;
        Intrinsics.checkNotNullExpressionValue(r25, "from.card_label_icon");
        r13.setCardLabelId(r25.intValue());
        r13.setCardLabelMsg(r14.card_label_msg);
        Integer r26 = r14.plugin_label_icon;
        Intrinsics.checkNotNullExpressionValue(r26, "from.plugin_label_icon");
        r13.setPluginLabelId(r26.intValue());
        r13.setPluginLabelMsg(r14.plugin_label_msg);
        Long r27 = r14.content_tag_id;
        Intrinsics.checkNotNullExpressionValue(r27, "from.content_tag_id");
        r13.setContentTagId(r27.longValue());
        String r28 = r14.content_tag_name;
        Intrinsics.checkNotNullExpressionValue(r28, "from.content_tag_name");
        r13.setContentTagName(r28);
        String r29 = r14.game_item_background_pic;
        Intrinsics.checkNotNullExpressionValue(r29, "from.game_item_background_pic");
        r13.setGameBackgroundPic(r29);
        String r30 = r14.game_channel_background_pic;
        Intrinsics.checkNotNullExpressionValue(r30, "from.game_channel_background_pic");
        r13.setGameBackground(r30);
        String r31 = r14.game_item_head_pic;
        Intrinsics.checkNotNullExpressionValue(r31, "from.game_item_head_pic");
        r13.setGameHeadPic(r31);
        Long r32 = r14.recom_tag_id;
        Intrinsics.checkNotNullExpressionValue(r32, "from.recom_tag_id");
        r13.setRecomTagId(r32.longValue());
        String r33 = r14.mic_connected_avatar;
        Intrinsics.checkNotNullExpressionValue(r33, "from.mic_connected_avatar");
        r13.setMicConnectAvatar(r33);
        Long r34 = r14.mic_connected_uid;
        Intrinsics.checkNotNullExpressionValue(r34, "from.mic_connected_uid");
        r13.setMicConnectUid(r34.longValue());
        Boolean r35 = r14.mic_connected;
        Intrinsics.checkNotNullExpressionValue(r35, "from.mic_connected");
        r13.setVideoPkConnected(r35.booleanValue());
        Integer r36 = r14.join_mic_status;
        if (r36 != null) goto L43;
    L45:
        boolean r37 = false;
    L46:
        r13.setUserLinkMic(r37);
        Integer r38 = r14.deep_link_label;
        int r39 = ELabel.EDeepLinkLabel_Recommend.getValue();
        if (r38 != null) goto L50;
    L52:
        boolean r40 = false;
    L53:
        r13.setDeepLinkFlag(r40);
        Boolean r41 = r14.video;
        Intrinsics.checkNotNullExpressionValue(r41, "from.video");
        r13.setVideo(r41.booleanValue());
        List<String> r42 = r14.cover_avatars;
        if (r42 == null) goto L56;
        r13.getFriendAvatarList().addAll(r42);
    L56:
        Boolean r43 = r14.is_city;
        Intrinsics.checkNotNullExpressionValue(r43, "from.is_city");
        r13.setCityChannel(r43.booleanValue());
        if (r14.label != RLabel.OfficialLabel) goto L59;
        boolean r44 = true;
    L60:
        r13.setOfficialChannel(r44);
        Integer r45 = r14.free_seat_num;
        Intrinsics.checkNotNullExpressionValue(r45, "from.free_seat_num");
        r13.setFreeSeatNum(r45.intValue());
        List<String> r46 = r14.boys_avatar_on_seat;
        if (r46 == null) goto L63;
        r13.getBoysOnSeatAvatar().addAll(r46);
    L63:
        List<String> r47 = r14.girls_avatar_on_seat;
        if (r47 == null) goto L66;
        r13.getGirlsOnSeatAvatar().addAll(r47);
    L66:
        List<String> r48 = r14.avatar_on_game_seat;
        if (r48 == null) goto L69;
        r13.getAvatarOnGameSeat().addAll(r48);
    L69:
        Long r49 = r14.cmember_joined;
        Intrinsics.checkNotNullExpressionValue(r49, "from.cmember_joined");
        r13.setCmemberJoined(r49.longValue());
        Long r50 = r14.cmember_total;
        Intrinsics.checkNotNullExpressionValue(r50, "from.cmember_total");
        r13.setCmemberTotal(r50.longValue());
        CInfo r51 = r14.cinfo;
        if (r51 == null) goto L72;
        Integer r52 = r51.first_type;
        Intrinsics.checkNotNullExpressionValue(r52, "first_type");
        r13.setFirstType(r52.intValue());
        Integer r53 = r51.second_type;
        Intrinsics.checkNotNullExpressionValue(r53, "second_type");
        r13.setSecondType(r53.intValue());
        Integer r54 = r51.room_show_type;
        Intrinsics.checkNotNullExpressionValue(r54, "room_show_type");
        r13.setRoomShowType(r54.intValue());
    L72:
        Integer r55 = r14.version;
        Intrinsics.checkNotNullExpressionValue(r55, "from.version");
        r13.setChannelVersion(r55.intValue());
        List<String> r56 = r14.cmember_avatars;
        if (r56 == null) goto L75;
        r13.getCmemberAvatars().addAll(r56);
    L75:
        Boolean r57 = r14.is_joined;
        Intrinsics.checkNotNullExpressionValue(r57, "from.is_joined");
        r13.setJoined(r57.booleanValue());
        Boolean r58 = r14.is_fixed_channel;
        Intrinsics.checkNotNullExpressionValue(r58, "from.is_fixed_channel");
        r13.setFixedChannel(r58.booleanValue());
        Integer r59 = r14.text_label;
        Intrinsics.checkNotNullExpressionValue(r59, "from.text_label");
        r13.setTextLabel(r59.intValue());
        CInfo r60 = r14.cinfo;
        if (r60 == null) goto L78;
        String r61 = r60.source;
    L79:
        if (r61 == null) goto L82;
        r1 = r61;
    L82:
        r13.setSource(r1);
        Boolean r62 = r14.pking;
        Intrinsics.checkNotNullExpressionValue(r62, "from.pking");
        r13.setPking(r62.booleanValue());
        FamilyUserInfo r63 = r14.family_user;
        if (r63 == null) goto L85;
        r13.setFamilyUserInfo(new com.yy.appbase.recommend.bean.i(r63.family_name, r63.level, r63.uid, r63.sex, r63.nick, r63.avatar, r63.is_my_family));
    L85:
        r13.setOnSeatNum((int) r14.on_seat_num.longValue());
        r13.setTotalSeatNum((int) r14.all_seat_num.longValue());
        r13.setOnGameSeatNum((int) r14.on_game_seat_num.longValue());
        r13.setAllGameSeatNum((int) r14.all_game_seat_num.longValue());
        Integer r64 = r14.room_style;
        Intrinsics.checkNotNullExpressionValue(r64, "from.room_style");
        r13.setRoomStyle(r64.intValue());
        Integer r65 = r14.game_status;
        Intrinsics.checkNotNullExpressionValue(r65, "from.game_status");
        r13.setGameStatus(r65.intValue());
        Integer r66 = r14.game_convene_status;
        Intrinsics.checkNotNullExpressionValue(r66, "from.game_convene_status");
        r13.setGameConveneStatus(r66.intValue());
        Integer r67 = r14.plugin_type;
        int r68 = PluginType.PT_RADIO.getValue();
        if (r67 != null) goto L89;
    L91:
        int r69 = 0;
    L92:
        r13.setRadioRtc(r69);
        String r70 = r14.middleware_info;
        Intrinsics.checkNotNullExpressionValue(r70, "from.middleware_info");
        r13.setMiddlewareInfo(r70);
        r13.setGangupRoomInfo(r14.gangup_info);
        r13.setRoomTabItemExtra(r14.extra);
        Boolean r71 = r14.is_same_state;
        Intrinsics.checkNotNullExpressionValue(r71, "from.is_same_state");
        r13.setSameState(r71.booleanValue());
        if (r14.event_tracking_id != EventTracking.EVENT_TRACKING_COLD_BOOST) goto L95;
        r21 = true;
    L95:
        r13.setFromColdStart(r21);
        Boolean r72 = r14.sharing_gangup_screen;
        Intrinsics.checkNotNullExpressionValue(r72, "from.sharing_gangup_screen");
        r13.setScreenLiving(r72.booleanValue());
        D().e(r14, r13);
        return;
    L89:
        if (r67.intValue() != r68) goto L91;
        Integer r73 = r14.radio_rtc;
        Intrinsics.checkNotNullExpressionValue(r73, "from.radio_rtc");
        r69 = r73.intValue();
        goto L92
    L78:
        r61 = null;
        goto L79
    L59:
        r44 = false;
        goto L60
    L50:
        if (r38.intValue() != r39) goto L52;
        r40 = true;
        goto L53
    L43:
        if (r36.intValue() != 1) goto L45;
        r37 = true;
        goto L46
    L35:
        r23 = "";
        goto L36
    }

    private final com.yy.hiyo.channel.base.l C() {
        return (com.yy.hiyo.channel.base.l) b.getValue();
    }

    private final com.yy.hiyo.newchannellist.g D() {
        return (com.yy.hiyo.newchannellist.g) c.getValue();
    }

    private final com.yy.appbase.recommend.bean.b c(RoomBanner r4) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.yy.hiyo.channel.module.recommend.base.bean.k1] */
    /* JADX WARN: Type inference failed for: r1v19, types: [com.yy.hiyo.channel.module.recommend.base.bean.x] */
    /* JADX WARN: Type inference failed for: r1v21, types: [com.yy.hiyo.channel.module.recommend.base.bean.w] */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.yy.hiyo.channel.module.recommend.base.bean.v] */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.yy.hiyo.channel.module.recommend.base.bean.h0] */
    /* JADX WARN: Type inference failed for: r1v27, types: [com.yy.hiyo.channel.module.recommend.base.bean.t] */
    /* JADX WARN: Type inference failed for: r1v33, types: [com.yy.hiyo.channel.module.recommend.base.bean.v] */
    /* JADX WARN: Type inference failed for: r1v35, types: [com.yy.hiyo.channel.module.recommend.base.bean.q] */
    /* JADX WARN: Type inference failed for: r1v39, types: [com.yy.hiyo.channel.module.recommend.base.bean.g] */
    /* JADX WARN: Type inference failed for: r1v41, types: [com.yy.hiyo.channel.module.recommend.base.bean.x0] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v48, types: [com.yy.hiyo.channel.module.recommend.base.bean.d1] */
    /* JADX WARN: Type inference failed for: r1v50, types: [com.yy.hiyo.channel.module.recommend.base.bean.k] */
    /* JADX WARN: Type inference failed for: r1v52, types: [com.yy.hiyo.channel.module.recommend.base.bean.o0] */
    /* JADX WARN: Type inference failed for: r1v53, types: [com.yy.hiyo.channel.module.recommend.base.bean.n] */
    /* JADX WARN: Type inference failed for: r1v55, types: [com.yy.hiyo.channel.module.recommend.base.bean.k1] */
    /* JADX WARN: Type inference failed for: r1v59, types: [com.yy.hiyo.channel.module.recommend.base.bean.k1] */
    /* JADX WARN: Type inference failed for: r1v60, types: [com.yy.hiyo.channel.module.recommend.base.bean.f] */
    /* JADX WARN: Type inference failed for: r1v61, types: [com.yy.hiyo.channel.module.recommend.base.bean.i1] */
    /* JADX WARN: Type inference failed for: r1v62, types: [com.yy.hiyo.channel.module.recommend.base.bean.e] */
    /* JADX WARN: Type inference failed for: r1v63, types: [com.yy.hiyo.channel.module.recommend.base.bean.m] */
    /* JADX WARN: Type inference failed for: r1v66, types: [com.yy.hiyo.channel.module.recommend.base.bean.k1] */
    /* JADX WARN: Type inference failed for: r1v70, types: [com.yy.hiyo.channel.module.recommend.base.bean.d0] */
    /* JADX WARN: Type inference failed for: r1v71, types: [com.yy.hiyo.channel.module.recommend.base.bean.e0] */
    /* JADX WARN: Type inference failed for: r1v72, types: [com.yy.hiyo.channel.module.recommend.base.bean.b] */
    /* JADX WARN: Type inference failed for: r1v74, types: [com.yy.hiyo.channel.module.recommend.base.bean.k1] */
    /* JADX WARN: Type inference failed for: r1v78, types: [com.yy.hiyo.channel.module.recommend.base.bean.j] */
    /* JADX WARN: Type inference failed for: r1v79, types: [com.yy.hiyo.channel.module.recommend.base.bean.n] */
    /* JADX WARN: Type inference failed for: r1v81, types: [com.yy.hiyo.channel.module.recommend.base.bean.b0] */
    /* JADX WARN: Type inference failed for: r1v82, types: [com.yy.hiyo.channel.module.recommend.base.bean.s0] */
    /* JADX WARN: Type inference failed for: r1v83, types: [com.yy.hiyo.channel.module.recommend.base.bean.e1] */
    /* JADX WARN: Type inference failed for: r1v84, types: [com.yy.hiyo.channel.module.recommend.base.bean.i0] */
    /* JADX WARN: Type inference failed for: r1v85, types: [com.yy.hiyo.channel.module.recommend.base.bean.w0] */
    /* JADX WARN: Type inference failed for: r1v86, types: [com.yy.hiyo.channel.module.recommend.base.bean.w0] */
    /* JADX WARN: Type inference failed for: r1v87, types: [com.yy.hiyo.channel.module.recommend.base.bean.j0] */
    /* JADX WARN: Type inference failed for: r1v88 */
    /* JADX WARN: Type inference failed for: r1v89 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v91 */
    /* JADX WARN: Type inference failed for: r1v92 */
    /* JADX WARN: Type inference failed for: r5v37 */
    private final com.yy.hiyo.channel.module.recommend.base.bean.n k(Module r28) {
        Integer r1 = r28.special_module_type;
        Intrinsics.checkNotNullExpressionValue(r1, "from.special_module_type");
        com.yy.appbase.recommend.bean.g r6 = null;
        boolean r7 = true;
        String r9 = "";
        if (r1.intValue() <= SpecialModule.SPECIAL_MODULE_NONE.getValue()) goto L134;
        Integer r2 = r28.special_module_type;
        int r3 = SpecialModule.SPECIAL_MODULE_RANDOM_MATCH_CHAT.getValue();
        if (r2 != null) goto L8;
    L10:
        int r4 = SpecialModule.SPECIAL_MODULE_RANDOM_MATCH_PICKME.getValue();
        if (r2 != null) goto L14;
    L16:
        int r5 = SpecialModule.SPECIAL_MODULE_RANDOM_MATCH_KTV.getValue();
        if (r2 != null) goto L20;
    L22:
        int r8 = SpecialModule.SPECIAL_MODULE_RANDOM_MATCH_MULTIVIDEO.getValue();
        if (r2 != null) goto L26;
    L28:
        int r10 = SpecialModule.SPECIAL_MODULE_SECRET_CALL_MATCH.getValue();
        if (r2 != null) goto L32;
    L34:
        int r11 = SpecialModule.SPECIAL_MODULE_PARTY_MASTER.getValue();
        if (r2 != null) goto L38;
    L40:
        int r12 = SpecialModule.SPECIAL_MODULE_LISTEN_TOGETHER.getValue();
        if (r2 != null) goto L44;
    L46:
        int r13 = SpecialModule.SPECIAL_MODULE_PK_CHAT_ROOM.getValue();
        if (r2 != null) goto L50;
    L52:
        int r14 = SpecialModule.SPECIAL_MODULE_AMONG_US.getValue();
        if (r2 != null) goto L56;
    L58:
        boolean r15 = false;
    L60:
        if (r15 == false) goto L63;
        Long r16 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r16, "from.id");
        long r17 = r16.longValue();
        String r18 = r28.sub_title;
        Intrinsics.checkNotNullExpressionValue(r18, "from.sub_title");
        List<String> r19 = r28.channelIcons;
        Intrinsics.checkNotNullExpressionValue(r19, "from.channelIcons");
        String r20 = r28.cover;
        Intrinsics.checkNotNullExpressionValue(r20, "from.cover");
        String r110 = r28.jump_url;
        Intrinsics.checkNotNullExpressionValue(r110, "from.jump_url");
        String r111 = r28.icon_msg;
        Intrinsics.checkNotNullExpressionValue(r111, "from.icon_msg");
        ?? r21 = new y(r17, r18, r19, r20, r110, r111);
    L62:
        String r22 = r28.main_title;
        Intrinsics.checkNotNullExpressionValue(r22, "from.main_title");
        r21.k(r22);
    L322:
        String r23 = r28.name;
        if (r23 != null) goto L325;
        r23 = "";
    L326:
        r21.k(r23);
        Integer r24 = r28.pos;
        Intrinsics.checkNotNullExpressionValue(r24, "from.pos");
        r21.l(r24.intValue());
        Integer r25 = r28.total_player_num;
        Intrinsics.checkNotNullExpressionValue(r25, "from.total_player_num");
        r21.p(r25.intValue());
        Boolean r26 = r28.support_custom;
        Intrinsics.checkNotNullExpressionValue(r26, "from.support_custom");
        r21.m(r26.booleanValue());
        String r27 = r28.Description;
        Intrinsics.checkNotNullExpressionValue(r27, "from.Description");
        r21.j(r27);
        String r29 = r28.token;
        if (r29 == null) goto L330;
        Intrinsics.checkNotNullExpressionValue(r29, "from.token ?: \"\"");
        r9 = r29;
    L330:
        r21.o(r9);
        if ((r21 instanceof v) == false) goto L350;
        List<RoomTabItem> r30 = r28.rooms;
        if (r30 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r30, "rooms");
        Iterator r31 = r30.iterator();
    L336:
        if (r31.hasNext() == false) goto L348;
        RoomTabItem r32 = (RoomTabItem) r31.next();
        Integer r33 = r32.plugin_type;
        int r34 = PluginType.PT_MULTIVIDEO.getValue();
        if (r33 != null) goto L341;
    L342:
        Integer r35 = r28.style;
        int r36 = EStyle.StyleRubyGameModule.getValue();
        if (r35 == null) goto L336;
        if (r35.intValue() != r36) goto L336;
    L347:
        List<com.yy.appbase.recommend.bean.c> r37 = r21.a();
        DataBeanFactory r38 = a;
        Intrinsics.checkNotNullExpressionValue(r32, "it");
        com.yy.appbase.recommend.bean.c r39 = r38.d(r32);
        r39.setToken(r28.token);
        String r40 = r28.background;
        Intrinsics.checkNotNullExpressionValue(r40, "from.background");
        r39.setBackgroundColor(r40);
        r37.add(r39);
        goto L336
    L341:
        if (r33.intValue() == r34) goto L347;
    L348:
        Unit r0 = Unit.a;
    L417:
        return r21;
    L350:
        if ((r21 instanceof d1) == false) goto L363;
        List<RoomTabItem> r41 = r28.rooms;
        if (r41 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r41, "rooms");
        Iterator r42 = r41.iterator();
    L355:
        if (r42.hasNext() == false) goto L348;
        RoomTabItem r43 = (RoomTabItem) r42.next();
        DataBeanFactory r44 = a;
        Intrinsics.checkNotNullExpressionValue(r43, "it");
        com.yy.appbase.recommend.bean.c r45 = r44.d(r43);
        r45.setToken(r28.token);
        if ((r45 instanceof n0) == false) goto L361;
        d1 r46 = (d1) r21;
        if (r46.s() != null) goto L361;
        r46.u((n0) r45);
    L361:
        r21.a().add(r45);
        goto L355
    L363:
        if ((r21 instanceof x0) == false) goto L373;
        List<RoomTabItem> r47 = r28.rooms;
        if (r47 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r47, "rooms");
        Iterator r48 = r47.iterator();
    L368:
        if (r48.hasNext() == false) goto L348;
        RoomTabItem r49 = (RoomTabItem) r48.next();
        DataBeanFactory r50 = a;
        Intrinsics.checkNotNullExpressionValue(r49, "it");
        com.yy.appbase.recommend.bean.c r51 = r50.d(r49);
        r51.setToken(r28.token);
        if ((r51 instanceof y0) == false) goto L368;
        r21.a().add(r51);
        goto L368
    L373:
        if ((r21 instanceof o0) == false) goto L381;
        List<RoomTabItem> r52 = r28.rooms;
        if (r52 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r52, "rooms");
        Iterator r53 = r52.iterator();
    L378:
        if (r53.hasNext() == false) goto L348;
        RoomTabItem r54 = (RoomTabItem) r53.next();
        DataBeanFactory r55 = a;
        Intrinsics.checkNotNullExpressionValue(r54, "it");
        com.yy.appbase.recommend.bean.f r56 = r55.m(r54);
        r56.setToken(r28.token);
        r21.a().add(r56);
        goto L378
    L381:
        if ((r21 instanceof u) == false) goto L391;
        List<RoomTabItem> r57 = r28.rooms;
        if (r57 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r57, "rooms");
        Iterator r58 = r57.iterator();
    L386:
        if (r58.hasNext() == false) goto L348;
        RoomTabItem r59 = (RoomTabItem) r58.next();
        DataBeanFactory r60 = a;
        Intrinsics.checkNotNullExpressionValue(r59, "it");
        com.yy.appbase.recommend.bean.c r61 = r60.d(r59);
        r61.setToken(r28.token);
        if ((r61 instanceof y0) == false) goto L386;
        r21.a().add(r61);
        goto L386
    L391:
        if ((r21 instanceof com.yy.hiyo.channel.module.recommend.base.bean.e) == false) goto L411;
        List<RoomTabItem> r62 = r28.rooms;
        if (r62 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r62, "rooms");
        Iterator r63 = r62.iterator();
    L396:
        if (r63.hasNext() == false) goto L348;
        RoomTabItem r64 = (RoomTabItem) r63.next();
        DataBeanFactory r65 = a;
        Intrinsics.checkNotNullExpressionValue(r64, "it");
        com.yy.appbase.recommend.bean.c r66 = r65.d(r64);
        r66.setToken(r28.token);
        String r67 = r28.background;
        Intrinsics.checkNotNullExpressionValue(r67, "from.background");
        r66.setBackgroundColor(r67);
        String r68 = r64.current_bg_url;
        Intrinsics.checkNotNullExpressionValue(r68, "it.current_bg_url");
        r66.setGroupBgUrl(r68);
        List<String> r69 = r64.tags;
        Intrinsics.checkNotNullExpressionValue(r69, "it.tags");
        if ((r69.isEmpty() ^ r7) == false) goto L402;
        String r70 = r64.tags.get(0);
        Intrinsics.checkNotNullExpressionValue(r70, "it.tags[0]");
        r66.setTagId(r70);
    L402:
        if ((r66 instanceof com.yy.appbase.recommend.bean.g) == false) goto L404;
        com.yy.appbase.recommend.bean.g r71 = (com.yy.appbase.recommend.bean.g) r66;
    L405:
        if (r71 == null) goto L410;
        List<UserInfo> r72 = r64.user_on_seat;
        Intrinsics.checkNotNullExpressionValue(r72, "it.user_on_seat");
        Iterator r73 = r72.iterator();
    L408:
        if (r73.hasNext() == false) goto L410;
        UserInfo r112 = (UserInfo) r73.next();
        List<s> r113 = r71.getUserOnSeats();
        Long r114 = r112.uid;
        Intrinsics.checkNotNullExpressionValue(r114, "it.uid");
        long r115 = r114.longValue();
        Long r116 = r112.sex;
        Intrinsics.checkNotNullExpressionValue(r116, "it.sex");
        long r117 = r116.longValue();
        String r74 = r112.nick;
        Intrinsics.checkNotNullExpressionValue(r74, "it.nick");
        String r118 = r112.avatar;
        Intrinsics.checkNotNullExpressionValue(r118, "it.avatar");
        String r75 = r112.birthday;
        Intrinsics.checkNotNullExpressionValue(r75, "it.birthday");
        String r119 = r112.contry_code;
        Iterator r210 = r63;
        Intrinsics.checkNotNullExpressionValue(r119, "it.contry_code");
        Long r76 = r112.distance;
        Intrinsics.checkNotNullExpressionValue(r76, "it.distance");
        long r211 = r76.longValue();
        Boolean r77 = r112.selected;
        Intrinsics.checkNotNullExpressionValue(r77, "it.selected");
        r113.add(new s(r115, r117, r74, r118, r75, r119, r211, r77.booleanValue()));
        r63 = r210;
        r73 = r73;
    L410:
        r21.a().add(r66);
        r63 = r63;
        r6 = null;
        r7 = true;
        goto L396
    L404:
        r71 = r6;
        goto L405
    L411:
        List<RoomTabItem> r78 = r28.rooms;
        if (r78 == null) goto L417;
        Intrinsics.checkNotNullExpressionValue(r78, "rooms");
        Iterator r79 = r78.iterator();
    L415:
        if (r79.hasNext() == false) goto L348;
        RoomTabItem r80 = (RoomTabItem) r79.next();
        List<com.yy.appbase.recommend.bean.c> r81 = r21.a();
        DataBeanFactory r82 = a;
        Intrinsics.checkNotNullExpressionValue(r80, "it");
        com.yy.appbase.recommend.bean.c r83 = r82.d(r80);
        r83.setToken(r28.token);
        String r84 = r28.background;
        Intrinsics.checkNotNullExpressionValue(r84, "from.background");
        r83.setBackgroundColor(r84);
        r81.add(r83);
        goto L415
    L325:
        Intrinsics.checkNotNullExpressionValue(r23, "from.name ?: \"\"");
        goto L326
    L63:
        int r85 = SpecialModule.SPECIAL_MODULE_FRIEND_BROADCAST.getValue();
        if (r2 != null) goto L67;
    L77:
        int r86 = SpecialModule.SPECIAL_MODULE_GAME_TAB_AMONG_US.getValue();
        if (r2 != null) goto L81;
    L83:
        int r87 = SpecialModule.SPECIAL_MODULE_GAME_TAB_LUDO.getValue();
        if (r2 != null) goto L87;
    L89:
        int r88 = SpecialModule.SPECIAL_MODULE_PROBABILISTIC_GAME.getValue();
        if (r2 != null) goto L93;
    L95:
        int r89 = SpecialModule.SPECIAL_MODULE_MLBB_GANGUP.getValue();
        if (r2 != null) goto L99;
    L106:
        int r90 = SpecialModule.SPECIAL_MODULE_GANGUP_RECOM.getValue();
        if (r2 != null) goto L110;
    L112:
        int r91 = SpecialModule.SPECIAL_MODULE_THEME_ROOM.getValue();
        if (r2 != null) goto L116;
    L118:
        int r92 = SpecialModule.SPECIAL_MODULE_RECOM_GROUP_FOR_NEW_USER.getValue();
        if (r2 != null) goto L122;
    L124:
        int r93 = SpecialModule.SPECIAL_MODULE_CP.getValue();
        if (r2 != null) goto L128;
    L133:
        Long r94 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r94, "from.id");
        r21 = new k1(r94.longValue());
        goto L322
    L128:
        if (r2.intValue() != r93) goto L133;
        if (r28.rooms.size() < 3) goto L132;
        Long r95 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r95, "from.id");
        long r96 = r95.longValue();
        String r97 = r28.jump_url;
        Intrinsics.checkNotNullExpressionValue(r97, "from.jump_url");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.f(r96, r97);
        goto L322
    L132:
        Long r98 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r98, "from.id");
        r21 = new k1(r98.longValue());
        goto L322
    L122:
        if (r2.intValue() != r92) goto L124;
        Long r99 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r99, "from.id");
        r21 = new i1(r99.longValue());
        goto L322
    L116:
        if (r2.intValue() != r91) goto L118;
        Long r100 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r100, "from.id");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.e(r100.longValue());
        goto L322
    L110:
        if (r2.intValue() != r90) goto L112;
        Long r101 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r101, "from.id");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.m(r101.longValue());
        goto L322
    L99:
        if (r2.intValue() != r89) goto L106;
        Object r102 = com.yy.framework.core.v.r().i(com.yy.appbase.growth.l.q0);
        if ((r102 instanceof Boolean) == true) goto L103;
    L105:
        Long r103 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r103, "from.id");
        r21 = new k1(r103.longValue());
        goto L322
    L103:
        if (((Boolean) r102).booleanValue() == false) goto L105;
        Long r104 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r104, "from.id");
        long r120 = r104.longValue();
        String r105 = r28.sub_title;
        Intrinsics.checkNotNullExpressionValue(r105, "from.sub_title");
        List<String> r106 = r28.channelIcons;
        Intrinsics.checkNotNullExpressionValue(r106, "from.channelIcons");
        String r107 = r28.cover;
        Intrinsics.checkNotNullExpressionValue(r107, "from.cover");
        String r108 = r28.jump_url;
        Intrinsics.checkNotNullExpressionValue(r108, "from.jump_url");
        String r121 = r28.icon_msg;
        Intrinsics.checkNotNullExpressionValue(r121, "from.icon_msg");
        r21 = new g0(r120, r105, r106, r107, r108, r121);
        goto L62
    L93:
        if (r2.intValue() != r88) goto L95;
        Long r109 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r109, "from.id");
        r21 = new d0(r109.longValue());
        goto L322
    L87:
        if (r2.intValue() != r87) goto L89;
        Long r122 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r122, "from.id");
        long r123 = r122.longValue();
        String r124 = r28.cover;
        Intrinsics.checkNotNullExpressionValue(r124, "from.cover");
        r21 = new e0(r123, r124);
        goto L322
    L81:
        if (r2.intValue() != r86) goto L83;
        Long r125 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r125, "from.id");
        long r126 = r125.longValue();
        String r127 = r28.cover;
        Intrinsics.checkNotNullExpressionValue(r127, "from.cover");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.b(r126, r127);
        goto L322
    L67:
        if (r2.intValue() != r85) goto L77;
        Integer r128 = r28.cat_id;
        int r129 = ECategory.ESpecialModule.getValue();
        if (r128 != null) goto L72;
    L76:
        Long r130 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r130, "from.id");
        r21 = new k1(r130.longValue());
        goto L322
    L72:
        if (r128.intValue() != r129) goto L76;
        if (r.f(r28.published_items) == true) goto L76;
        Long r131 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r131, "from.id");
        long r132 = r131.longValue();
        List<PublishedItem> r133 = r28.published_items;
        Intrinsics.checkNotNullExpressionValue(r133, "from.published_items");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.j(r132, r133);
        goto L322
    L56:
        if (r2.intValue() != r14) goto L58;
    L51:
        r15 = true;
        goto L60
    L50:
        if (r2.intValue() != r13) goto L52;
    L44:
        if (r2.intValue() != r12) goto L46;
        Long r134 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r134, "from.id");
        long r135 = r134.longValue();
        List<String> r136 = r28.listen_together_icons;
        Intrinsics.checkNotNullExpressionValue(r136, "from.listen_together_icons");
        r21 = new b0(r135, r136);
        goto L322
    L38:
        if (r2.intValue() != r11) goto L40;
        Long r137 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r137, "from.id");
        long r138 = r137.longValue();
        String r139 = r28.main_title;
        Intrinsics.checkNotNullExpressionValue(r139, "from.main_title");
        List<String> r140 = r28.party_master_icons;
        Intrinsics.checkNotNullExpressionValue(r140, "from.party_master_icons");
        r21 = new s0(r138, r139, r140);
        goto L322
    L32:
        if (r2.intValue() != r10) goto L34;
        Long r141 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r141, "from.id");
        long r142 = r141.longValue();
        List<String> r143 = r28.channelIcons;
        Intrinsics.checkNotNullExpressionValue(r143, "from.channelIcons");
        r21 = new e1(r142, r143);
        goto L322
    L26:
        if (r2.intValue() != r8) goto L28;
        Long r144 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r144, "from.id");
        r21 = new i0(r144.longValue());
        goto L322
    L20:
        if (r2.intValue() != r5) goto L22;
        Long r145 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r145, "from.id");
        r21 = new w0(r145.longValue(), 3, "ktv");
        goto L322
    L14:
        if (r2.intValue() != r4) goto L16;
        Long r146 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r146, "from.id");
        r21 = new w0(r146.longValue(), 2, "pickme");
        goto L322
    L8:
        if (r2.intValue() != r3) goto L10;
        Long r147 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r147, "from.id");
        r21 = new j0(r147.longValue());
        goto L322
    L134:
        Integer r148 = r28.cat_id;
        int r149 = ECategory.EOfficialTop.getValue();
        if (r148 != null) goto L138;
    L144:
        Integer r150 = r28.cat_id;
        int r151 = ECategory.EFriend.getValue();
        if (r150 != null) goto L148;
    L154:
        Integer r152 = r28.cat_id;
        int r153 = ECategory.ESameCity.getValue();
        if (r152 != null) goto L158;
    L164:
        Integer r154 = r28.cat_id;
        ECategory r155 = ECategory.ERadioVideo;
        int r156 = r155.getValue();
        if (r154 != null) goto L168;
    L180:
        Integer r157 = r28.cat_id;
        int r158 = r155.getValue();
        if (r157 != null) goto L184;
    L236:
        Integer r159 = r28.cat_id;
        int r160 = ECategory.ERecommend.getValue();
        if (r159 != null) goto L240;
    L247:
        Integer r161 = r28.style;
        int r162 = EStyle.StyleOne.getValue();
        if (r161 != null) goto L251;
    L257:
        Integer r163 = r28.style;
        int r164 = EStyle.StyleRubyGameModule.getValue();
        if (r163 != null) goto L261;
    L267:
        Integer r165 = r28.style;
        int r166 = EStyle.StyleTwo.getValue();
        if (r165 != null) goto L271;
    L277:
        Integer r167 = r28.style;
        int r168 = EStyle.StyleThree.getValue();
        if (r167 != null) goto L281;
    L287:
        Integer r169 = r28.style;
        int r170 = EStyle.StyleFour.getValue();
        if (r169 != null) goto L291;
    L297:
        Integer r171 = r28.style;
        int r172 = EStyle.StyleSix.getValue();
        if (r171 != null) goto L301;
    L303:
        Integer r173 = r28.style;
        int r174 = EStyle.StyleSeven.getValue();
        if (r173 != null) goto L307;
    L309:
        Integer r175 = r28.style;
        int r176 = EStyle.StyleChatBroadcast.getValue();
        if (r175 != null) goto L313;
    L315:
        Integer r177 = r28.style;
        int r178 = EStyle.StyleGroup.getValue();
        if (r177 != null) goto L319;
    L321:
        Long r179 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r179, "from.id");
        r21 = new k1(r179.longValue());
        goto L322
    L319:
        if (r177.intValue() != r178) goto L321;
        Long r180 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r180, "from.id");
        r21 = new x(r180.longValue());
        String r181 = r28.name;
        Intrinsics.checkNotNullExpressionValue(r181, "from.name");
        r21.r(r181);
        Integer r182 = r28.channelNum;
        Intrinsics.checkNotNullExpressionValue(r182, "from.channelNum");
        r21.q(r182.intValue());
        goto L322
    L313:
        if (r175.intValue() != r176) goto L315;
        Long r183 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r183, "from.id");
        r21 = new w(r183.longValue());
        String r184 = r28.name;
        Intrinsics.checkNotNullExpressionValue(r184, "from.name");
        r21.r(r184);
        Integer r185 = r28.channelNum;
        Intrinsics.checkNotNullExpressionValue(r185, "from.channelNum");
        r21.q(r185.intValue());
        goto L322
    L307:
        if (r173.intValue() != r174) goto L309;
        Long r186 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r186, "from.id");
        r21 = new v(r186.longValue());
        String r187 = r28.icon;
        Intrinsics.checkNotNullExpressionValue(r187, "from.icon");
        r21.s(r187);
        goto L322
    L301:
        if (r171.intValue() != r172) goto L303;
        Long r188 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r188, "from.id");
        r21 = new h0(r188.longValue());
        r21.r(r28.total_player_num.intValue());
        goto L322
    L291:
        if (r169.intValue() != r170) goto L297;
        Long r189 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r189, "from.id");
        r21 = new t(r189.longValue());
        String r190 = r28.icon;
        if (r190 != null) goto L295;
        r190 = "";
    L296:
        r21.t(r190);
        Integer r191 = r28.channelNum;
        Intrinsics.checkNotNullExpressionValue(r191, "from.channelNum");
        r21.u(r191.intValue());
        List<String> r192 = r21.r();
        List<String> r193 = r28.channelIcons;
        Intrinsics.checkNotNullExpressionValue(r193, "from.channelIcons");
        r192.addAll(r193);
        String r194 = r28.name;
        Intrinsics.checkNotNullExpressionValue(r194, "from.name");
        r21.v(r194);
        goto L322
    L295:
        Intrinsics.checkNotNullExpressionValue(r190, "from.icon ?: \"\"");
        goto L296
    L281:
        if (r167.intValue() != r168) goto L287;
        Long r195 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r195, "from.id");
        com.yy.hiyo.channel.module.recommend.base.bean.s r196 = new com.yy.hiyo.channel.module.recommend.base.bean.s(r195.longValue());
        String r197 = r28.icon;
        if (r197 != null) goto L285;
        r197 = "";
    L286:
        r196.t(r197);
        Integer r198 = r28.channelNum;
        Intrinsics.checkNotNullExpressionValue(r198, "from.channelNum");
        r196.u(r198.intValue());
        List<String> r199 = r196.r();
        r21 = r196;
    L179:
        List<String> r200 = r28.channelIcons;
        Intrinsics.checkNotNullExpressionValue(r200, "from.channelIcons");
        r199.addAll(r200);
        goto L322
    L285:
        Intrinsics.checkNotNullExpressionValue(r197, "from.icon ?: \"\"");
        goto L286
    L271:
        if (r165.intValue() != r166) goto L277;
        Long r201 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r201, "from.id");
        com.yy.hiyo.channel.module.recommend.base.bean.r r202 = new com.yy.hiyo.channel.module.recommend.base.bean.r(r201.longValue());
        String r203 = r28.icon;
        if (r203 != null) goto L275;
        r203 = "";
    L276:
        r202.t(r203);
        Integer r204 = r28.channelNum;
        Intrinsics.checkNotNullExpressionValue(r204, "from.channelNum");
        r202.u(r204.intValue());
        r199 = r202.r();
        r21 = r202;
        goto L179
    L275:
        Intrinsics.checkNotNullExpressionValue(r203, "from.icon ?: \"\"");
        goto L276
    L261:
        if (r163.intValue() != r164) goto L267;
        Long r205 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r205, "from.id");
        r21 = new v(r205.longValue());
        String r206 = r28.icon;
        if (r206 != null) goto L265;
        r206 = "";
    L266:
        r21.s(r206);
        r21.t(true);
        goto L322
    L265:
        Intrinsics.checkNotNullExpressionValue(r206, "from.icon ?: \"\"");
        goto L266
    L251:
        if (r161.intValue() != r162) goto L257;
        Long r207 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r207, "from.id");
        r21 = new q(r207.longValue());
        String r208 = r28.icon;
        if (r208 != null) goto L255;
        r208 = "";
    L256:
        r21.r(r208);
        goto L322
    L255:
        Intrinsics.checkNotNullExpressionValue(r208, "from.icon ?: \"\"");
        goto L256
    L240:
        if (r159.intValue() != r160) goto L247;
        Integer r209 = r28.style;
        int r212 = EStyle.StyleFour.getValue();
        if (r209 == null) goto L247;
        if (r209.intValue() != r212) goto L247;
        Long r213 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r213, "from.id");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.g(r213.longValue());
        String r214 = r28.Description;
        Intrinsics.checkNotNullExpressionValue(r214, "from.Description");
        r21.r(r214);
        goto L322
    L184:
        if (r157.intValue() != r158) goto L236;
        Long r215 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r215, "from.id");
        r21 = new x0(r215.longValue());
        String r216 = r28.icon;
        if (r216 != null) goto L188;
        r216 = "";
    L189:
        r21.w(r216);
        GlobalLiveInfo r217 = r28.global_live_info;
        if (r217 == null) goto L192;
        String r218 = r217.country_code;
    L193:
        if (r218 != null) goto L195;
        r218 = "";
    L196:
        r21.t(r218);
        GlobalLiveInfo r219 = r28.global_live_info;
        if (r219 == null) goto L199;
        String r220 = r219.country_text;
    L200:
        if (r220 != null) goto L202;
        r220 = "";
    L203:
        r21.u(r220);
        GlobalLiveInfo r221 = r28.global_live_info;
        if (r221 == null) goto L206;
        String r222 = r221.country_flag_url;
    L207:
        if (r222 != null) goto L209;
        r222 = "";
    L210:
        r21.v(r222);
        if (r21.q().length() != 0) goto L213;
        boolean r223 = true;
    L214:
        if (r223 == false) goto L217;
        String r224 = com.yy.appbase.account.b.v();
        Intrinsics.checkNotNullExpressionValue(r224, "realCountry()");
        r21.t(r224);
    L217:
        if (r21.r().length() != 0) goto L219;
        boolean r225 = true;
    L220:
        if (r225 == false) goto L228;
        com.yy.appbase.nation.a r226 = GlobalNationManager.h(GlobalNationManager.a, r21.q(), null, 2, null);
        if (r226 == null) goto L225;
        String r227 = r226.c();
        if (r227 == null) goto L225;
    L226:
        r21.u(r227);
    L225:
        r227 = SystemUtils.o();
        Intrinsics.checkNotNullExpressionValue(r227, "getTheSystemCountry()");
    L228:
        if (r21.s().length() != 0) goto L230;
        boolean r228 = true;
    L231:
        if (r228 == false) goto L322;
        String r229 = GlobalNationManager.a.j(r21.q());
        if (r229 != null) goto L235;
        r229 = "";
    L235:
        r21.v(r229);
        goto L322
    L230:
        r228 = false;
        goto L231
    L219:
        r225 = false;
        goto L220
    L213:
        r223 = false;
        goto L214
    L209:
        Intrinsics.checkNotNullExpressionValue(r222, "from.global_live_info?.country_flag_url ?: \"\"");
        goto L210
    L206:
        r222 = null;
        goto L207
    L202:
        Intrinsics.checkNotNullExpressionValue(r220, "from.global_live_info?.country_text ?: \"\"");
        goto L203
    L199:
        r220 = null;
        goto L200
    L195:
        Intrinsics.checkNotNullExpressionValue(r218, "from.global_live_info?.country_code ?: \"\"");
        goto L196
    L192:
        r218 = null;
        goto L193
    L188:
        Intrinsics.checkNotNullExpressionValue(r216, "from.icon ?: \"\"");
        goto L189
    L168:
        if (r154.intValue() != r156) goto L180;
        Integer r230 = r28.style;
        int r1100 = EStyle.StyleFive.getValue();
        if (r230 == null) goto L180;
        if (r230.intValue() != r1100) goto L180;
        Long r231 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r231, "from.id");
        u r232 = new u(r231.longValue());
        String r233 = r28.icon;
        if (r233 != null) goto L177;
        r233 = "";
    L178:
        r232.r(r233);
        Integer r234 = r28.channelNum;
        Intrinsics.checkNotNullExpressionValue(r234, "from.channelNum");
        r232.s(r234.intValue());
        r199 = r232.q();
        r21 = r232;
        goto L179
    L177:
        Intrinsics.checkNotNullExpressionValue(r233, "from.icon ?: \"\"");
        goto L178
    L158:
        if (r152.intValue() != r153) goto L164;
        Long r235 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r235, "from.id");
        r21 = new d1(r235.longValue());
        String r236 = r28.icon;
        if (r236 != null) goto L162;
        r236 = "";
    L163:
        r21.t(r236);
        goto L322
    L162:
        Intrinsics.checkNotNullExpressionValue(r236, "from.icon ?: \"\"");
        goto L163
    L148:
        if (r150.intValue() != r151) goto L154;
        Long r237 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r237, "from.id");
        r21 = new com.yy.hiyo.channel.module.recommend.base.bean.k(r237.longValue());
        String r238 = r28.icon;
        if (r238 != null) goto L152;
        r238 = "";
    L153:
        r21.r(r238);
        goto L322
    L152:
        Intrinsics.checkNotNullExpressionValue(r238, "from.icon ?: \"\"");
        goto L153
    L138:
        if (r148.intValue() != r149) goto L144;
        Long r239 = r28.id;
        Intrinsics.checkNotNullExpressionValue(r239, "from.id");
        r21 = new o0(r239.longValue());
        String r240 = r28.icon;
        if (r240 != null) goto L142;
        r240 = "";
    L143:
        r21.q(r240);
        goto L322
    L142:
        Intrinsics.checkNotNullExpressionValue(r240, "from.icon ?: \"\"");
        goto L143
    }

    private final com.yy.appbase.recommend.bean.f m(RoomTabItem r4) {
        String r1 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r1, "tabItem.id");
        com.yy.appbase.recommend.bean.f r0 = new com.yy.appbase.recommend.bean.f(r1);
        String r2 = r4.gameid;
        Intrinsics.checkNotNullExpressionValue(r2, "tabItem.gameid");
        r0.setGid(r2);
        Integer r3 = r4.card_label_icon;
        Intrinsics.checkNotNullExpressionValue(r3, "tabItem.card_label_icon");
        r0.d(r3.intValue());
        String r5 = r4.card_label_msg;
        Intrinsics.checkNotNullExpressionValue(r5, "tabItem.card_label_msg");
        r0.c(r5);
        a.B(r0, r4);
        return r0;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.r A(@NotNull TopTab r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        ArrayList r0 = new ArrayList();
        List<Tab> r1 = r7.tabs;
        Intrinsics.checkNotNullExpressionValue(r1, "from.tabs");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L16;
        Tab r3 = (Tab) r2.next();
        Integer r4 = r3.cat_id;
        int r5 = ECategory.EMyOwnChannel.getValue();
        if (r4 == null) goto L10;
        if (r4.intValue() == r5) goto L4;
    L10:
        Integer r6 = r3.cat_id;
        int r8 = ECategory.EBBSTopic.getValue();
        if (r6 == null) goto L15;
        if (r6.intValue() == r8) goto L4;
    L15:
        DataBeanFactory r9 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.add(r9.u(r3));
        goto L4
    L16:
        int r10 = 0;
        Iterator r11 = r0.iterator();
    L18:
        if (r11.hasNext() == false) goto L23;
        Object r12 = r11.next();
        int r13 = r10 + 1;
        if (r10 >= 0) goto L22;
        kotlin.collections.r.v();
    L22:
        com.yy.appbase.recommend.bean.p r14 = (com.yy.appbase.recommend.bean.p) r12;
        r14.E(r10);
        Integer r15 = r7.top_tab_type;
        Intrinsics.checkNotNullExpressionValue(r15, "from.top_tab_type");
        r14.G(r15.intValue());
        r10 = r13;
        goto L18
    L23:
        kotlin.collections.r.H(r0, DataBeanFactory$buildTopTab$3.INSTANCE);
        String r16 = r7.name;
        Intrinsics.checkNotNullExpressionValue(r16, "from.name");
        Integer r17 = r7.top_tab_type;
        Intrinsics.checkNotNullExpressionValue(r17, "from.top_tab_type");
        int r18 = r17.intValue();
        Boolean r19 = r7.is_default;
        Intrinsics.checkNotNullExpressionValue(r19, "from.is_default");
        return new com.yy.appbase.recommend.bean.r(r16, r18, r19.booleanValue(), r0);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.l
    @NotNull
    public com.yy.appbase.recommend.bean.j a(@NotNull GroupTab r6) {
        Intrinsics.checkNotNullParameter(r6, "groupTab");
        Long r1 = r6.tab_id;
        Intrinsics.checkNotNullExpressionValue(r1, "groupTab.tab_id");
        com.yy.appbase.recommend.bean.j r0 = new com.yy.appbase.recommend.bean.j(r1.longValue());
        String r2 = r6.name;
        Intrinsics.checkNotNullExpressionValue(r2, "groupTab.name");
        r0.j(r2);
        Integer r3 = r6.tag_id;
        Intrinsics.checkNotNullExpressionValue(r3, "groupTab.tag_id");
        r0.g(r3.intValue());
        r0.k(r6.page);
        String r4 = r6.icon;
        Intrinsics.checkNotNullExpressionValue(r4, "groupTab.icon");
        r0.i(r4);
        ArrayList r5 = new ArrayList();
        List<GroupInfo> r7 = r6.channels;
        if (r7 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r7, "channels");
        Iterator<T> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L8;
        GroupInfo r9 = (GroupInfo) r8.next();
        DataBeanFactory r10 = a;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        r5.add(r10.i(r9));
    L8:
        r0.h(r5);
        return r0;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.a b(@NotNull Banner r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        com.yy.appbase.recommend.bean.a r0 = new com.yy.appbase.recommend.bean.a();
        List<RoomBanner> r1 = r7.room_banner;
        Intrinsics.checkNotNullExpressionValue(r1, "from.room_banner");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        RoomBanner r3 = (RoomBanner) r2.next();
        List<com.yy.appbase.recommend.bean.b> r4 = r0.a();
        DataBeanFactory r5 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r4.add(r5.c(r3));
        goto L4
    L6:
        r0.d((int) r7.pos.longValue());
        a.D().d(r7, r0);
        return r0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final com.yy.appbase.recommend.bean.c d(@NotNull RoomTabItem r19) {
        Intrinsics.checkNotNullParameter(r19, RemoteMessageConst.FROM);
        Integer r1 = r19.plugin_type;
        int r2 = PluginType.PLUGIN_TYPE_NONE.getValue();
        String r6 = "";
        if (r1 != null) goto L6;
    L7:
        Integer r3 = r19.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r3, "from.plugin_type");
        if (r3.intValue() < PluginType.PT_CHAT.getValue()) goto L11;
    L19:
        Integer r4 = r19.plugin_type;
        int r5 = PluginType.PT_RADIO.getValue();
        if (r4 != null) goto L23;
    L56:
        Integer r7 = r19.plugin_type;
        int r8 = PluginType.PT_MULTIVIDEO.getValue();
        if (r7 != null) goto L60;
    L74:
        String r9 = r19.id;
        Intrinsics.checkNotNullExpressionValue(r9, "from.id");
        com.yy.appbase.recommend.bean.g r10 = new com.yy.appbase.recommend.bean.g(r9);
        String r11 = r19.gameid;
        if (r11 != null) goto L77;
        r11 = "";
    L78:
        r10.setGid(r11);
        String r12 = r19.song;
        if (r12 == null) goto L82;
        Intrinsics.checkNotNullExpressionValue(r12, "from.song ?: \"\"");
        r6 = r12;
    L82:
        r10.setSong(r6);
        Integer r13 = r19.ktv_av_mode;
        Intrinsics.checkNotNullExpressionValue(r13, "from.ktv_av_mode");
        r10.setKtvMode(r13.intValue());
        com.yy.appbase.recommend.bean.c r14 = r10;
    L18:
        String r15 = r19.cover;
        Intrinsics.checkNotNullExpressionValue(r15, "from.cover");
        r14.setChannelAvatar(r15);
        Long r16 = r19.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r16, "from.all_player_num");
        r14.setChannelOnlineCount(r16.longValue());
        com.yy.appbase.recommend.bean.c r17 = r14;
    L83:
        a.B(r17, r19);
        return r17;
    L77:
        Intrinsics.checkNotNullExpressionValue(r11, "from.gameid ?: \"\"");
        goto L78
    L60:
        if (r7.intValue() != r8) goto L74;
        String r18 = r19.id;
        Intrinsics.checkNotNullExpressionValue(r18, "from.id");
        com.yy.appbase.recommend.bean.l r20 = new com.yy.appbase.recommend.bean.l(r18);
        String r21 = r19.gameid;
        if (r21 != null) goto L64;
        r21 = "";
    L65:
        r20.setGid(r21);
        String r22 = r19.song;
        if (r22 == null) goto L69;
        Intrinsics.checkNotNullExpressionValue(r22, "from.song ?: \"\"");
        r6 = r22;
    L69:
        r20.setSong(r6);
        String r23 = r19.cover;
        Intrinsics.checkNotNullExpressionValue(r23, "from.cover");
        r20.setChannelAvatar(r23);
        Long r24 = r19.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r24, "from.all_player_num");
        r20.setChannelOnlineCount(r24.longValue());
        Integer r25 = r19.biz_strategy_type;
        Intrinsics.checkNotNullExpressionValue(r25, "from.biz_strategy_type");
        r20.b(r25.intValue());
        List<UserInfo> r26 = r19.user_on_seat;
        Intrinsics.checkNotNullExpressionValue(r26, "from.user_on_seat");
        Iterator<T> r27 = r26.iterator();
        com.yy.appbase.recommend.bean.l r28 = r20;
    L71:
        if (r27.hasNext() == false) goto L73;
        UserInfo r29 = (UserInfo) r27.next();
        List<s> r30 = r28.getUserOnSeats();
        Long r31 = r29.uid;
        Intrinsics.checkNotNullExpressionValue(r31, "it.uid");
        long r32 = r31.longValue();
        Long r33 = r29.sex;
        Intrinsics.checkNotNullExpressionValue(r33, "it.sex");
        long r34 = r33.longValue();
        String r110 = r29.nick;
        Intrinsics.checkNotNullExpressionValue(r110, "it.nick");
        String r111 = r29.avatar;
        Intrinsics.checkNotNullExpressionValue(r111, "it.avatar");
        String r112 = r29.birthday;
        Intrinsics.checkNotNullExpressionValue(r112, "it.birthday");
        String r113 = r29.contry_code;
        Intrinsics.checkNotNullExpressionValue(r113, "it.contry_code");
        Long r35 = r29.distance;
        Intrinsics.checkNotNullExpressionValue(r35, "it.distance");
        long r114 = r35.longValue();
        Boolean r36 = r29.selected;
        Intrinsics.checkNotNullExpressionValue(r36, "it.selected");
        r30.add(new s(r32, r34, r110, r111, r112, r113, r114, r36.booleanValue()));
        r28 = r28;
        goto L71
    L73:
        r17 = r28;
        goto L83
    L64:
        Intrinsics.checkNotNullExpressionValue(r21, "from.gameid ?: \"\"");
        goto L65
    L23:
        if (r4.intValue() != r5) goto L56;
        String r37 = r19.id;
        Intrinsics.checkNotNullExpressionValue(r37, "from.id");
        y0 r38 = new y0(r37);
        String r39 = r19.gameid;
        if (r39 != null) goto L27;
        r39 = "";
    L28:
        r38.setGid(r39);
        String r40 = r19.song;
        if (r40 != null) goto L31;
        r40 = "";
    L32:
        r38.setSong(r40);
        String r41 = r19.cover;
        Intrinsics.checkNotNullExpressionValue(r41, "from.cover");
        r38.setChannelAvatar(r41);
        Long r42 = r19.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r42, "from.all_player_num");
        r38.setChannelOnlineCount(r42.longValue());
        String r43 = r19.carousel_icon_url;
        Intrinsics.checkNotNullExpressionValue(r43, "from.carousel_icon_url");
        r38.i(r43);
        Boolean r44 = r19.is_superior_carousel_anchor;
        Intrinsics.checkNotNullExpressionValue(r44, "from.is_superior_carousel_anchor");
        r38.l(r44.booleanValue());
        Integer r45 = r19.carousel_cover_style;
        Intrinsics.checkNotNullExpressionValue(r45, "from.carousel_cover_style");
        r38.h(r45.intValue());
        r38.m(r19.user_on_seat);
        CInfo r46 = r19.cinfo;
        if (r46 == null) goto L44;
        Integer r47 = r46.carousel_type;
        if (r47 == null) goto L44;
        Intrinsics.checkNotNullExpressionValue(r47, "carousel_type");
        r38.setCarouselType(r47.intValue());
        if (r38.getCarouselType() != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L39;
    L42:
        a.C().E3(r19.id, r38.getCarouselType());
        goto L44
    L39:
        if (r38.getCarouselType() == ChannelCarouselType.CCT_UNION.getValue()) goto L42;
        a.C().e5(r19.id);
    L44:
        if (r.e(r19.video_cover) == true) goto L47;
        String r48 = r19.video_cover;
        Intrinsics.checkNotNullExpressionValue(r48, "{\n                      …                        }");
    L52:
        r38.n(r48);
        if (r.e(r19.cover_video) == true) goto L55;
        r6 = r19.cover_video;
        Intrinsics.checkNotNullExpressionValue(r6, "{\n                      …                        }");
    L55:
        r38.j(r6);
        r17 = r38;
        goto L83
    L47:
        if (r.e(r19.anchor_avatar) == true) goto L49;
        r48 = r19.anchor_avatar;
    L50:
        if (r48 != null) goto L52;
        r48 = "";
        goto L52
    L49:
        r48 = r19.url;
        goto L50
    L31:
        Intrinsics.checkNotNullExpressionValue(r40, "from.song ?: \"\"");
        goto L32
    L27:
        Intrinsics.checkNotNullExpressionValue(r39, "from.gameid ?: \"\"");
        goto L28
    L11:
        if (r19.label != RLabel.OfficialLabel) goto L17;
        String r49 = r19.id;
        Intrinsics.checkNotNullExpressionValue(r49, "from.id");
        n0 r50 = new n0(r49);
        String r51 = r19.city_icon;
        if (r51 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r51, "from.city_icon ?: \"\"");
        r6 = r51;
    L16:
        r50.f(r6);
        r14 = r50;
        goto L18
    L17:
        String r52 = r19.id;
        Intrinsics.checkNotNullExpressionValue(r52, "from.id");
        r14 = new com.yy.appbase.recommend.bean.d(r52);
        goto L18
    L6:
        if (r1.intValue() == r2) goto L19;
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.h e(@NotNull List<NoticeChannelInfo> r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        com.yy.hiyo.channel.module.recommend.base.bean.h r0 = new com.yy.hiyo.channel.module.recommend.base.bean.h();
        r0.b(0);
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        NoticeChannelInfo r1 = (NoticeChannelInfo) r6.next();
        com.yy.hiyo.channel.module.recommend.base.bean.i r2 = a.g(r1);
        r2.y(r5);
        r0.a().add(r2);
        goto L4
    L6:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.h f(@NotNull FollowNnoticeModule r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        com.yy.hiyo.channel.module.recommend.base.bean.h r0 = new com.yy.hiyo.channel.module.recommend.base.bean.h();
        Integer r1 = r6.pos;
        Intrinsics.checkNotNullExpressionValue(r1, "from.pos");
        r0.b(r1.intValue());
        PullNoticeChannelListRes r7 = r6.follow;
        if (r7 == null) goto L10;
        List<net.ihago.room.srv.follow.NoticeChannelInfo> r8 = r7.list;
        if (r8 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r8, "list");
        Iterator<T> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        net.ihago.room.srv.follow.NoticeChannelInfo r2 = (net.ihago.room.srv.follow.NoticeChannelInfo) r9.next();
        List<com.yy.hiyo.channel.module.recommend.base.bean.i> r3 = r0.a();
        DataBeanFactory r4 = a;
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r3.add(r4.h(r2));
    L10:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.i g(@NotNull NoticeChannelInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        com.yy.hiyo.channel.module.recommend.base.bean.i r0 = new com.yy.hiyo.channel.module.recommend.base.bean.i();
        Long r1 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.uid");
        r0.x(r1.longValue());
        String r2 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r2, "from.nick");
        r0.q(r2);
        String r3 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "from.avatar");
        r0.k(r3);
        Integer r5 = r4.gender;
        Intrinsics.checkNotNullExpressionValue(r5, "from.gender");
        r0.o(r5.intValue());
        Boolean r6 = r4.on_seat;
        Intrinsics.checkNotNullExpressionValue(r6, "from.on_seat");
        r0.r(r6.booleanValue());
        String r7 = r4.channel_id;
        Intrinsics.checkNotNullExpressionValue(r7, "from.channel_id");
        r0.l(r7);
        String r8 = r4.channel_name;
        Intrinsics.checkNotNullExpressionValue(r8, "from.channel_name");
        r0.m(r8);
        Integer r9 = r4.player_num;
        Intrinsics.checkNotNullExpressionValue(r9, "from.player_num");
        r0.t(r9.intValue());
        Long r10 = r4.owner;
        Intrinsics.checkNotNullExpressionValue(r10, "from.owner");
        r0.s(r10.longValue());
        Long r11 = r4.mode;
        Intrinsics.checkNotNullExpressionValue(r11, "from.mode");
        r0.p(r11.longValue());
        String r12 = r4.plugin_id;
        Intrinsics.checkNotNullExpressionValue(r12, "from.plugin_id");
        r0.u(r12);
        Integer r13 = r4.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r13, "from.plugin_type");
        r0.v(r13.intValue());
        Boolean r14 = r4.is_friends;
        Intrinsics.checkNotNullExpressionValue(r14, "from.is_friends");
        r0.n(r14.booleanValue());
        List<Tag> r15 = r4.ttags;
        Intrinsics.checkNotNullExpressionValue(r15, "from.ttags");
        if ((!r15.isEmpty()) == false) goto L5;
        DataBeanFactory r16 = a;
        Tag r17 = r4.ttags.get(0);
        Intrinsics.checkNotNullExpressionValue(r17, "from.ttags[0]");
        r0.w(r16.x(r17));
    L5:
        return r0;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.i h(@NotNull net.ihago.room.srv.follow.NoticeChannelInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        com.yy.hiyo.channel.module.recommend.base.bean.i r0 = new com.yy.hiyo.channel.module.recommend.base.bean.i();
        Long r1 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.uid");
        r0.x(r1.longValue());
        String r2 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r2, "from.nick");
        r0.q(r2);
        String r3 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "from.avatar");
        r0.k(r3);
        Integer r5 = r4.gender;
        Intrinsics.checkNotNullExpressionValue(r5, "from.gender");
        r0.o(r5.intValue());
        Boolean r6 = r4.on_seat;
        Intrinsics.checkNotNullExpressionValue(r6, "from.on_seat");
        r0.r(r6.booleanValue());
        String r7 = r4.channel_id;
        Intrinsics.checkNotNullExpressionValue(r7, "from.channel_id");
        r0.l(r7);
        String r8 = r4.channel_name;
        Intrinsics.checkNotNullExpressionValue(r8, "from.channel_name");
        r0.m(r8);
        Integer r9 = r4.player_num;
        Intrinsics.checkNotNullExpressionValue(r9, "from.player_num");
        r0.t(r9.intValue());
        Long r10 = r4.owner;
        Intrinsics.checkNotNullExpressionValue(r10, "from.owner");
        r0.s(r10.longValue());
        Long r11 = r4.mode;
        Intrinsics.checkNotNullExpressionValue(r11, "from.mode");
        r0.p(r11.longValue());
        String r12 = r4.plugin_id;
        Intrinsics.checkNotNullExpressionValue(r12, "from.plugin_id");
        r0.u(r12);
        Integer r13 = r4.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r13, "from.plugin_type");
        r0.v(r13.intValue());
        Boolean r14 = r4.is_friends;
        Intrinsics.checkNotNullExpressionValue(r14, "from.is_friends");
        r0.n(r14.booleanValue());
        List<Tag> r15 = r4.ttags;
        Intrinsics.checkNotNullExpressionValue(r15, "from.ttags");
        if ((!r15.isEmpty()) == false) goto L5;
        DataBeanFactory r16 = a;
        Tag r17 = r4.ttags.get(0);
        Intrinsics.checkNotNullExpressionValue(r17, "from.ttags[0]");
        r0.w(r16.x(r17));
    L5:
        return r0;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.c i(@NotNull GroupInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "groupInfo");
        String r1 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r1, "groupInfo.id");
        com.yy.appbase.recommend.bean.d r0 = new com.yy.appbase.recommend.bean.d(r1);
        Integer r2 = r8.first_type;
        Intrinsics.checkNotNullExpressionValue(r2, "groupInfo.first_type");
        r0.setFirstType(r2.intValue());
        Integer r3 = r8.second_type;
        Intrinsics.checkNotNullExpressionValue(r3, "groupInfo.second_type");
        r0.setSecondType(r3.intValue());
        Integer r4 = r8.label;
        Intrinsics.checkNotNullExpressionValue(r4, "groupInfo.label");
        r0.setTextLabel(r4.intValue());
        Integer r5 = r8.active_label;
        Intrinsics.checkNotNullExpressionValue(r5, "groupInfo.active_label");
        r0.setActiveLabel(r5.intValue());
        Long r6 = r8.level;
        Intrinsics.checkNotNullExpressionValue(r6, "groupInfo.level");
        r0.setChannelLevel(r6.longValue());
        Long r7 = r8.cmember_joined;
        Intrinsics.checkNotNullExpressionValue(r7, "groupInfo.cmember_joined");
        r0.setCmemberJoined(r7.longValue());
        Long r9 = r8.cmember_total;
        Intrinsics.checkNotNullExpressionValue(r9, "groupInfo.cmember_total");
        r0.setCmemberTotal(r9.longValue());
        Long r10 = r8.owner;
        Intrinsics.checkNotNullExpressionValue(r10, "groupInfo.owner");
        r0.setOwnerUid(r10.longValue());
        String r11 = r8.name;
        Intrinsics.checkNotNullExpressionValue(r11, "groupInfo.name");
        r0.setName(r11);
        String r12 = r8.cover_url;
        Intrinsics.checkNotNullExpressionValue(r12, "groupInfo.cover_url");
        r0.setChannelAvatar(r12);
        r0.setChannelVersion((int) r8.version.longValue());
        String r13 = r8.url;
        Intrinsics.checkNotNullExpressionValue(r13, "groupInfo.url");
        r0.setOwnerAvatar(r13);
        Long r14 = r8.dist;
        Intrinsics.checkNotNullExpressionValue(r14, "groupInfo.dist");
        r0.setDistance(r14.longValue());
        Integer r15 = r8.rec_type;
        Intrinsics.checkNotNullExpressionValue(r15, "groupInfo.rec_type");
        r0.d(r15.intValue());
        List<String> r16 = r8.friend_nick;
        Intrinsics.checkNotNullExpressionValue(r16, "groupInfo.friend_nick");
        String r17 = "";
        if ((!r16.isEmpty()) == false) goto L5;
        String r18 = r8.friend_nick.get(0);
        Intrinsics.checkNotNullExpressionValue(r18, "groupInfo.friend_nick[0]");
        String r19 = r18;
    L6:
        r0.c(r19);
        List<String> r20 = r8.friend_avatar;
        Intrinsics.checkNotNullExpressionValue(r20, "groupInfo.friend_avatar");
        if ((!r20.isEmpty()) == false) goto L9;
        String r21 = r8.friend_avatar.get(0);
        Intrinsics.checkNotNullExpressionValue(r21, "groupInfo.friend_avatar[0]");
        r17 = r21;
    L9:
        r0.setFriendAvatar(r17);
        String r22 = r8.bg_url;
        Intrinsics.checkNotNullExpressionValue(r22, "groupInfo.bg_url");
        r0.setGroupBgUrl(r22);
        String r23 = r8.brief;
        Intrinsics.checkNotNullExpressionValue(r23, "groupInfo.brief");
        r0.setBrief(r23);
        Integer r24 = r8.first_type;
        Intrinsics.checkNotNullExpressionValue(r24, "groupInfo.first_type");
        r0.setFirstType(r24.intValue());
        Integer r25 = r8.second_type;
        Intrinsics.checkNotNullExpressionValue(r25, "groupInfo.second_type");
        r0.setSecondType(r25.intValue());
        List<String> r26 = r0.getCmemberAvatars();
        List<String> r27 = r8.member_avatar;
        Intrinsics.checkNotNullExpressionValue(r27, "groupInfo.member_avatar");
        r26.addAll(r27);
        return r0;
    L5:
        r19 = "";
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.n j(long r2, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "name");
        if (r5 != ECategory.EFriend.getValue()) goto L6;
        com.yy.hiyo.channel.module.recommend.base.bean.n r6 = new com.yy.hiyo.channel.module.recommend.base.bean.k(r2);
    L15:
        r6.k(r4);
        return r6;
    L6:
        if (r5 != ECategory.ESameCity.getValue()) goto L9;
        r6 = new d1(r2);
        goto L15
    L9:
        if (r5 != ECategory.ERadioVideo.getValue()) goto L12;
        r6 = new x0(r2);
        goto L15
    L12:
        if (r5 != ECategory.EOfficialTop.getValue()) goto L14;
        r6 = new o0(r2);
        goto L15
    L14:
        r6 = new k1(r2);
        goto L15
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.o l(@NotNull GetModuleChannelsRes r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.FROM);
        ArrayList r0 = new ArrayList();
        List<RoomTabItem> r1 = r7.channels;
        Intrinsics.checkNotNullExpressionValue(r1, "from.channels");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        RoomTabItem r3 = (RoomTabItem) r2.next();
        DataBeanFactory r4 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        com.yy.appbase.recommend.bean.c r5 = r4.d(r3);
        r5.setToken(r7.token);
        r0.add(r5);
        goto L4
    L6:
        Long r6 = r7.offset;
        Intrinsics.checkNotNullExpressionValue(r6, "from.offset");
        long r8 = r6.longValue();
        Boolean r9 = r7.has_more;
        Intrinsics.checkNotNullExpressionValue(r9, "from.has_more");
        q0 r10 = new q0(r0, r8, r9.booleanValue());
        ArrayList r11 = new ArrayList();
        List<String> r12 = r7.room_countries;
        Intrinsics.checkNotNullExpressionValue(r12, "from.room_countries");
        r11.addAll(r12);
        return new com.yy.hiyo.channel.module.recommend.base.bean.o(r10, r11);
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.n n(@NotNull PartyMaster r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        String r1 = r4.room_id;
        Intrinsics.checkNotNullExpressionValue(r1, "data.room_id");
        com.yy.appbase.recommend.bean.n r0 = new com.yy.appbase.recommend.bean.n(r1);
        Long r2 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "data.uid");
        r0.setOwnerUid(r2.longValue());
        String r3 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r3, "data.avatar");
        r0.setOwnerAvatar(r3);
        String r5 = r4.name;
        Intrinsics.checkNotNullExpressionValue(r5, "data.name");
        r0.setOwnerNick(r5);
        String r6 = r4.game_id;
        Intrinsics.checkNotNullExpressionValue(r6, "data.game_id");
        r0.setGid(r6);
        Integer r7 = r4.sex;
        Intrinsics.checkNotNullExpressionValue(r7, "data.sex");
        r0.e(r7.intValue());
        Integer r8 = r4.age;
        Intrinsics.checkNotNullExpressionValue(r8, "data.age");
        r0.d(r8.intValue());
        r0.setDistance(r4.distance_m.intValue());
        r0.f(r4.status.getValue());
        return r0;
    }

    @NotNull
    public final m0<com.yy.appbase.recommend.bean.n> o(@Nullable List<PartyMaster> r19, @NotNull Page r20) {
        Intrinsics.checkNotNullParameter(r20, "page");
        ArrayList r1 = new ArrayList();
        if (r19 == null) goto L8;
        Iterator<T> r2 = r19.iterator();
    L6:
        if (r2.hasNext() == false) goto L8;
        PartyMaster r3 = (PartyMaster) r2.next();
        r1.add(a.n(r3));
    L8:
        Long r4 = r20.snap;
        Intrinsics.checkNotNullExpressionValue(r4, "page.snap");
        long r5 = r4.longValue();
        Long r6 = r20.offset;
        Intrinsics.checkNotNullExpressionValue(r6, "page.offset");
        long r7 = r6.longValue();
        Long r8 = r20.limit;
        Intrinsics.checkNotNullExpressionValue(r8, "page.limit");
        long r9 = r8.longValue();
        Long r10 = r20.total;
        Intrinsics.checkNotNullExpressionValue(r10, "page.total");
        long r14 = r10.longValue();
        Long r11 = r20.offset;
        Intrinsics.checkNotNullExpressionValue(r11, "page.offset");
        long r16 = r11.longValue();
        Long r0 = r20.total;
        Intrinsics.checkNotNullExpressionValue(r0, "page.total");
        if (r16 >= r0.longValue()) goto L11;
        boolean r12 = true;
    L13:
        return new m0(r1, new p0(r5, r7, r9, r14, r12));
    L11:
        r12 = false;
        goto L13
    }

    @NotNull
    public final u0 p(@NotNull QuickJoinModule r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        u0 r0 = new u0();
        Integer r4 = r3.pos;
        Intrinsics.checkNotNullExpressionValue(r4, "from.pos");
        r0.a(r4.intValue());
        return r0;
    }

    @NotNull
    public final v0 q(@NotNull GameInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        v0 r0 = new v0();
        String r1 = r4.getImIconUrl();
        if (r1 != null) goto L5;
        r1 = r4.getIconUrl();
        String r2 = "from.iconUrl";
    L6:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
        r0.g(r1);
        String r3 = r4.getGname();
        Intrinsics.checkNotNullExpressionValue(r3, "from.gname");
        r0.h(r3);
        r0.f(r4);
        return r0;
    L5:
        r2 = "from.imIconUrl ?: from.iconUrl";
        goto L6
    }

    @NotNull
    public final v0 r(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "fromName");
        Intrinsics.checkNotNullParameter(r3, "fromIcon");
        v0 r0 = new v0();
        r0.h(r2);
        r0.g(r3);
        r0.i(r4);
        return r0;
    }

    @NotNull
    public final z0 s(@NotNull RankModule r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.FROM);
        z0 r0 = new z0();
        List<RankItem> r1 = r8.rank.charm_ranks;
        Intrinsics.checkNotNullExpressionValue(r1, "list");
        Iterator r2 = kotlin.collections.r.J0(r1, new a()).iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        RankItem r3 = (RankItem) r2.next();
        List<a1> r5 = r0.a();
        DataBeanFactory r6 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r5.add(r6.t(r3));
        goto L4
    L6:
        List<RankItem> r4 = r8.rank.contribution_ranks;
        Intrinsics.checkNotNullExpressionValue(r4, "list");
        Iterator r7 = kotlin.collections.r.J0(r4, new b()).iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        RankItem r9 = (RankItem) r7.next();
        List<a1> r10 = r0.b();
        DataBeanFactory r11 = a;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        r10.add(r11.t(r9));
        goto L8
    L10:
        Boolean r12 = r8.rank.send_revice_gift;
        Intrinsics.checkNotNullExpressionValue(r12, "from.rank.send_revice_gift");
        r0.d(r12.booleanValue());
        Integer r13 = r8.pos;
        Intrinsics.checkNotNullExpressionValue(r13, "from.pos");
        r0.c(r13.intValue());
        return r0;
    }

    @NotNull
    public final a1 t(@NotNull RankItem r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        a1 r0 = new a1();
        Long r1 = r4.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.uid");
        r0.g(r1.longValue());
        Long r2 = r4.vid;
        Intrinsics.checkNotNullExpressionValue(r2, "from.vid");
        r0.i(r2.longValue());
        String r3 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r3, "from.nick");
        r0.d(r3);
        String r5 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r5, "from.avatar");
        r0.c(r5);
        Long r6 = r4.value;
        Intrinsics.checkNotNullExpressionValue(r6, "from.value");
        r0.h(r6.longValue());
        Long r7 = r4.rank;
        Intrinsics.checkNotNullExpressionValue(r7, "from.rank");
        r0.f(r7.longValue());
        Boolean r8 = r4.on_show;
        Intrinsics.checkNotNullExpressionValue(r8, "from.on_show");
        r0.e(r8.booleanValue());
        return r0;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.p u(@NotNull Tab r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        Long r1 = r6.id;
        Intrinsics.checkNotNullExpressionValue(r1, "from.id");
        com.yy.appbase.recommend.bean.p r0 = new com.yy.appbase.recommend.bean.p(r1.longValue());
        String r2 = r6.name;
        if (r2 != null) goto L5;
        r2 = "";
    L6:
        r0.C(r2);
        Integer r3 = r6.cat_id;
        int r4 = ECategory.EMyOwnChannel.getValue();
        int r5 = 5;
        if (r3 != null) goto L10;
    L12:
        int r7 = ECategory.ERecommend.getValue();
        if (r3 != null) goto L16;
    L18:
        int r8 = ECategory.EPickMe.getValue();
        if (r3 != null) goto L22;
    L24:
        int r9 = ECategory.EKTV.getValue();
        if (r3 != null) goto L28;
    L30:
        int r10 = ECategory.EGame.getValue();
        if (r3 != null) goto L34;
    L36:
        int r11 = ECategory.EBBSTopic.getValue();
        if (r3 != null) goto L40;
    L42:
        int r12 = ECategory.ERadio.getValue();
        if (r3 != null) goto L46;
    L48:
        int r13 = ECategory.ENearby.getValue();
        if (r3 != null) goto L52;
    L54:
        int r14 = ECategory.EChat.getValue();
        if (r3 != null) goto L58;
    L60:
        int r15 = ECategory.GCC.getValue();
        if (r3 != null) goto L64;
    L66:
        int r16 = ECategory.EMultiVideo.getValue();
        if (r3 != null) goto L70;
    L72:
        int r17 = ECategory.EShowRrecTag.getValue();
        if (r3 != null) goto L76;
    L78:
        int r18 = ECategory.EShowGlobalLive.getValue();
        if (r3 != null) goto L82;
    L84:
        int r19 = ECategory.EGlobalChannel.getValue();
        if (r3 != null) goto L88;
    L90:
        int r20 = ECategory.EFamilyChannel.getValue();
        if (r3 != null) goto L94;
    L96:
        int r21 = ECategory.EV5Event.getValue();
        if (r3 != null) goto L100;
    L102:
        r5 = 0;
    L103:
        r0.H(r5);
        Integer r22 = r6.pos;
        Intrinsics.checkNotNullExpressionValue(r22, "from.pos");
        r0.E(r22.intValue());
        Boolean r23 = r6.is_default;
        Intrinsics.checkNotNullExpressionValue(r23, "from.is_default");
        r0.w(r23.booleanValue());
        Integer r24 = r6.cat_id;
        Intrinsics.checkNotNullExpressionValue(r24, "from.cat_id");
        r0.u(r24.intValue());
        List<String> r25 = r6.game_ids;
        Intrinsics.checkNotNullExpressionValue(r25, "from.game_ids");
        r0.z(r25);
        String r26 = r6.color;
        Intrinsics.checkNotNullExpressionValue(r26, "from.color");
        r0.t(r26);
        String r27 = r6.end_color;
        Intrinsics.checkNotNullExpressionValue(r27, "from.end_color");
        r0.s(r27);
        String r28 = r6.icon;
        Intrinsics.checkNotNullExpressionValue(r28, "from.icon");
        r0.B(r28);
        r0.D(r6.all_country);
        r0.y(r6.folded_country_code);
        Boolean r29 = r6.global_tab;
        Intrinsics.checkNotNullExpressionValue(r29, "from.global_tab");
        r0.A(r29.booleanValue());
        String r30 = r6.default_country_code;
        Intrinsics.checkNotNullExpressionValue(r30, "from.default_country_code");
        r0.v(r30);
        String r31 = r6.default_icon;
        Intrinsics.checkNotNullExpressionValue(r31, "from.default_icon");
        r0.x(r31);
        Integer r32 = r6.room_style;
        Intrinsics.checkNotNullExpressionValue(r32, "from.room_style");
        r0.F(r32.intValue());
        return r0;
    L100:
        if (r3.intValue() != r21) goto L102;
        r5 = 15;
        goto L103
    L94:
        if (r3.intValue() != r20) goto L96;
        r5 = 14;
        goto L103
    L88:
        if (r3.intValue() != r19) goto L90;
        r5 = 13;
        goto L103
    L82:
        if (r3.intValue() != r18) goto L84;
    L76:
        if (r3.intValue() != r17) goto L78;
    L70:
        if (r3.intValue() != r16) goto L72;
        r5 = 12;
        goto L103
    L64:
        if (r3.intValue() != r15) goto L66;
        r5 = 11;
        goto L103
    L58:
        if (r3.intValue() != r14) goto L60;
        r5 = 8;
        goto L103
    L52:
        if (r3.intValue() != r13) goto L54;
        r5 = 6;
        goto L103
    L46:
        if (r3.intValue() != r12) goto L48;
    L40:
        if (r3.intValue() != r11) goto L42;
        r5 = 4;
        goto L103
    L34:
        if (r3.intValue() != r10) goto L36;
        r5 = 2;
        goto L103
    L28:
        if (r3.intValue() != r9) goto L30;
        r5 = 10;
        goto L103
    L22:
        if (r3.intValue() != r8) goto L24;
        r5 = 9;
        goto L103
    L16:
        if (r3.intValue() != r7) goto L18;
        r5 = 1;
        goto L103
    L10:
        if (r3.intValue() != r4) goto L12;
        r5 = 3;
        goto L103
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, "from.name ?: \"\"");
        goto L6
    }

    @NotNull
    public final f1 v(@NotNull Tab r7) {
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
        DataBeanFactory r6 = a;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        com.yy.appbase.recommend.bean.c r8 = r6.d(r4);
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
        DataBeanFactory r14 = a;
        Intrinsics.checkNotNullExpressionValue(r13, "it");
        com.yy.hiyo.channel.module.recommend.base.bean.n r15 = r14.k(r13);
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
        DataBeanFactory r20 = a;
        Intrinsics.checkNotNullExpressionValue(r18, "it");
        r19.add(r20.b(r18));
        goto L14
    L17:
        if (r7.rank.__isDefaultInstance() == true) goto L20;
        g1 r21 = r0.d();
        DataBeanFactory r22 = a;
        RankModule r23 = r7.rank;
        Intrinsics.checkNotNullExpressionValue(r23, "from.rank");
        r21.l(r22.s(r23));
    L20:
        if (r7.quick_join.__isDefaultInstance() == true) goto L23;
        g1 r24 = r0.d();
        DataBeanFactory r25 = a;
        QuickJoinModule r26 = r7.quick_join;
        Intrinsics.checkNotNullExpressionValue(r26, "from.quick_join");
        r24.k(r25.p(r26));
    L23:
        if (r7.follow.__isDefaultInstance() == true) goto L26;
        g1 r27 = r0.d();
        DataBeanFactory r28 = a;
        FollowNnoticeModule r29 = r7.follow;
        Intrinsics.checkNotNullExpressionValue(r29, "from.follow");
        r27.i(r28.f(r29));
    L26:
        if (r7.place_holder.__isDefaultInstance() == true) goto L28;
        g1 r30 = r0.d();
        DataBeanFactory r31 = a;
        PlaceHolderModule r32 = r7.place_holder;
        Intrinsics.checkNotNullExpressionValue(r32, "from.place_holder");
        r30.m(r31.z(r32));
    L28:
        List<String> r33 = r7.all_country;
        if (r33 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue(r33, "all_country");
        if ((!r33.isEmpty()) == false) goto L33;
        r0.d().g(r7.all_country);
    L33:
        List<String> r34 = r7.folded_country_code;
        if (r34 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue(r34, "folded_country_code");
        if ((!r34.isEmpty()) == false) goto L38;
        r0.d().h(r7.folded_country_code);
    L38:
        return r0;
    }

    @NotNull
    public final q0<com.yy.appbase.recommend.bean.c> w(@NotNull GetTabChannelsRes r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        ArrayList r0 = new ArrayList();
        List<RoomTabItem> r1 = r6.channels;
        Intrinsics.checkNotNullExpressionValue(r1, "from.channels");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        RoomTabItem r3 = (RoomTabItem) r2.next();
        DataBeanFactory r4 = a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        com.yy.appbase.recommend.bean.c r5 = r4.d(r3);
        r5.setToken(r6.token);
        r0.add(r5);
        goto L4
    L6:
        Long r7 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r7, "from.offset");
        long r8 = r7.longValue();
        Boolean r9 = r6.has_more;
        Intrinsics.checkNotNullExpressionValue(r9, "from.has_more");
        return new q0(r0, r8, r9.booleanValue());
    }

    @NotNull
    public final TagBean x(@NotNull Tag r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.FROM);
        TagBean.a r0 = TagBean.Companion.a();
        String r1 = r4.tid;
        Intrinsics.checkNotNullExpressionValue(r1, "from.tid");
        TagBean.a r2 = r0.Y(r1);
        String r3 = r4.desc;
        Intrinsics.checkNotNullExpressionValue(r3, "from.desc");
        TagBean.a r5 = r2.l(r3);
        String r6 = r4.gid;
        Intrinsics.checkNotNullExpressionValue(r6, "from.gid");
        TagBean.a r7 = r5.V(r6);
        Long r8 = r4.mode;
        Intrinsics.checkNotNullExpressionValue(r8, "from.mode");
        TagBean.a r9 = r7.h0(r8.longValue());
        String r10 = r4.image;
        Intrinsics.checkNotNullExpressionValue(r10, "from.image");
        TagBean.a r11 = r9.Z(r10);
        String r12 = r4.text;
        Intrinsics.checkNotNullExpressionValue(r12, "from.text");
        TagBean.a r13 = r11.o0(r12);
        String r14 = r4.topic_id;
        Intrinsics.checkNotNullExpressionValue(r14, "from.topic_id");
        TagBean.a r15 = r13.q0(r14);
        Integer r16 = r4.status;
        Intrinsics.checkNotNullExpressionValue(r16, "from.status");
        return r15.n0(r16.intValue()).h();
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.q y(@NotNull GroupInfo r8) {
        Intrinsics.checkNotNullParameter(r8, "groupInfo");
        String r1 = r8.id;
        Intrinsics.checkNotNullExpressionValue(r1, "groupInfo.id");
        com.yy.appbase.recommend.bean.q r0 = new com.yy.appbase.recommend.bean.q(r1);
        Integer r2 = r8.first_type;
        Intrinsics.checkNotNullExpressionValue(r2, "groupInfo.first_type");
        r0.setFirstType(r2.intValue());
        Integer r3 = r8.second_type;
        Intrinsics.checkNotNullExpressionValue(r3, "groupInfo.second_type");
        r0.setSecondType(r3.intValue());
        Integer r4 = r8.label;
        Intrinsics.checkNotNullExpressionValue(r4, "groupInfo.label");
        r0.setTextLabel(r4.intValue());
        Long r5 = r8.cmember_joined;
        Intrinsics.checkNotNullExpressionValue(r5, "groupInfo.cmember_joined");
        r0.setCmemberJoined(r5.longValue());
        Long r6 = r8.cmember_total;
        Intrinsics.checkNotNullExpressionValue(r6, "groupInfo.cmember_total");
        r0.setCmemberTotal(r6.longValue());
        Long r7 = r8.owner;
        Intrinsics.checkNotNullExpressionValue(r7, "groupInfo.owner");
        r0.setOwnerUid(r7.longValue());
        String r9 = r8.name;
        Intrinsics.checkNotNullExpressionValue(r9, "groupInfo.name");
        r0.setName(r9);
        String r10 = r8.cover_url;
        Intrinsics.checkNotNullExpressionValue(r10, "groupInfo.cover_url");
        r0.setChannelAvatar(r10);
        r0.setChannelVersion((int) r8.version.longValue());
        String r11 = r8.url;
        Intrinsics.checkNotNullExpressionValue(r11, "groupInfo.url");
        r0.setOwnerAvatar(r11);
        Long r12 = r8.dist;
        Intrinsics.checkNotNullExpressionValue(r12, "groupInfo.dist");
        r0.setDistance(r12.longValue());
        Integer r13 = r8.rec_type;
        Intrinsics.checkNotNullExpressionValue(r13, "groupInfo.rec_type");
        r0.d(r13.intValue());
        List<String> r14 = r8.friend_nick;
        Intrinsics.checkNotNullExpressionValue(r14, "groupInfo.friend_nick");
        String r15 = "";
        if ((!r14.isEmpty()) == false) goto L5;
        String r16 = r8.friend_nick.get(0);
        Intrinsics.checkNotNullExpressionValue(r16, "groupInfo.friend_nick[0]");
        String r17 = r16;
    L6:
        r0.c(r17);
        List<String> r18 = r8.friend_avatar;
        Intrinsics.checkNotNullExpressionValue(r18, "groupInfo.friend_avatar");
        if ((!r18.isEmpty()) == false) goto L9;
        String r19 = r8.friend_avatar.get(0);
        Intrinsics.checkNotNullExpressionValue(r19, "groupInfo.friend_avatar[0]");
        r15 = r19;
    L9:
        r0.setFriendAvatar(r15);
        String r20 = r8.bg_url;
        Intrinsics.checkNotNullExpressionValue(r20, "groupInfo.bg_url");
        r0.setGroupBgUrl(r20);
        String r21 = r8.brief;
        Intrinsics.checkNotNullExpressionValue(r21, "groupInfo.brief");
        r0.setBrief(r21);
        Integer r22 = r8.first_type;
        Intrinsics.checkNotNullExpressionValue(r22, "groupInfo.first_type");
        r0.setFirstType(r22.intValue());
        Integer r23 = r8.second_type;
        Intrinsics.checkNotNullExpressionValue(r23, "groupInfo.second_type");
        r0.setSecondType(r23.intValue());
        List<String> r24 = r0.getCmemberAvatars();
        List<String> r25 = r8.member_avatar;
        Intrinsics.checkNotNullExpressionValue(r25, "groupInfo.member_avatar");
        r24.addAll(r25);
        return r0;
    L5:
        r17 = "";
        goto L6
    }

    @NotNull
    public final j1 z(@NotNull PlaceHolderModule r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.FROM);
        j1 r0 = new j1();
        String r1 = r5.name;
        String r2 = "";
        if (r1 != null) goto L5;
        r1 = "";
    L6:
        r0.d(r1);
        String r3 = r5.icon_url;
        if (r3 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r3, "from.icon_url ?: \"\"");
        r2 = r3;
    L10:
        r0.c(r2);
        Integer r6 = r5.pos;
        Intrinsics.checkNotNullExpressionValue(r6, "from.pos");
        r0.e(r6.intValue());
        return r0;
    L5:
        Intrinsics.checkNotNullExpressionValue(r1, "from.name ?: \"\"");
        goto L6
    }
}
