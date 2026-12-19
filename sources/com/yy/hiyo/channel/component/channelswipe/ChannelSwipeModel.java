package com.yy.hiyo.channel.component.channelswipe;

import biz.CInfo;
import biz.PluginType;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.config.k2;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.callback.n;
import com.yy.hiyo.channel.module.recommend.base.bean.k0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import common.Page;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.ELabel;
import net.ihago.room.api.rrec.FamilyUserInfo;
import net.ihago.room.api.rrec.QuickSwitchInnerRoomReq;
import net.ihago.room.api.rrec.QuickSwitchInnerRoomRes;
import net.ihago.room.api.rrec.QuickSwitchPath;
import net.ihago.room.api.rrec.RLabel;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelSwipeModel implements com.yy.hiyo.channel.base.callback.i {

    @NotNull
    public static final a o = null;

    @Nullable
    private WeakReference<Function0<Unit>> a;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> b;
    private long c;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> d;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> e;

    @NotNull
    private List<String> f;

    @Nullable
    private WeakReference<com.yy.hiyo.channel.base.callback.i.b> g;
    private int h;

    @NotNull
    private String i;
    private int j;
    private boolean k;

    @NotNull
    private final com.yy.base.cache.e<PartySwipeBean> l;
    private long m;

    @NotNull
    private n n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PartySwipeBean.From.values().length];
            r0[PartySwipeBean.From.FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[PartySwipeBean.From.CHAT_TAB.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[PartySwipeBean.From.KTV_TAB.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[PartySwipeBean.From.DATE_TAB.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[PartySwipeBean.From.FAMILY_TAB.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[PartySwipeBean.From.GAME_TAB.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[PartySwipeBean.From.QUICK_JOIN.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ChannelSwipeModel a;

        public c(ChannelSwipeModel r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("ChannelSwipeModel", "load more data, " + ChannelSwipeModel.w(this.a) + ", currentIndex=" + ChannelSwipeModel.u(this.a) + " dataList.size=" + ChannelSwipeModel.v(this.a).size(), new Object[0]);
            if (com.yy.base.env.a.e() == false) goto L5;
            ChannelSwipeModel.A(this.a);
            return;
        L5:
            ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).Q9(ChannelSwipeModel.w(this.a), ChannelSwipeModel$changeChannelPage$1$1.INSTANCE);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.k<QuickSwitchInnerRoomRes> {
        final /* synthetic */ PartySwipeBean g;
        final /* synthetic */ ChannelSwipeModel h;

        d(PartySwipeBean r1, ChannelSwipeModel r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((QuickSwitchInnerRoomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            com.yy.base.logger.m.l("ChannelSwipeModel", "onError = " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((QuickSwitchInnerRoomRes) r1, r2, r4);
        }

        public void x(@NotNull QuickSwitchInnerRoomRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            ArrayList r4 = new ArrayList();
            List<RoomTabItem> r6 = r2.rooms;
            Intrinsics.checkNotNullExpressionValue(r6, "res.rooms");
            ChannelSwipeModel r7 = this.h;
            Iterator<T> r8 = r6.iterator();
        L4:
            if (r8.hasNext() == false) goto L6;
            RoomTabItem r9 = (RoomTabItem) r8.next();
            Intrinsics.checkNotNullExpressionValue(r9, "it");
            r4.add(ChannelSwipeModel.t(r7, r9));
            goto L4
        L6:
            this.g.e(r4);
            if ((ChannelSwipeModel.z(this.h) instanceof g) == false) goto L17;
            ChannelSwipeModel r10 = this.h;
            if (ChannelSwipeModel.B(r10, ChannelSwipeModel.x(r10)) != this.g.c()) goto L18;
            WeakReference r11 = ChannelSwipeModel.y(this.h);
            if (r11 == null) goto L19;
            Function0 r12 = (Function0) r11.get();
            if (r12 == null) goto L20;
            Unit r13 = (Unit) r12.invoke();
            return;
        L20:
            return;
        L19:
            return;
        L18:
            return;
        }
    }

    public static final class e extends com.yy.base.cache.e.c<PartySwipeBean> {
        e() {
        }

        @Override // com.yy.base.cache.e.c
        public /* bridge */ /* synthetic */ PartySwipeBean b(com.yy.base.cache.h r1) {
            return d(r1);
        }

        @NotNull
        public PartySwipeBean d(@NotNull com.yy.base.cache.h r4) {
            Intrinsics.checkNotNullParameter(r4, "cacheKey");
            Object r1 = r4.b(0);
            Intrinsics.checkNotNullExpressionValue(r1, "cacheKey.keyAt(0)");
            Object r5 = r4.b(1);
            Intrinsics.checkNotNullExpressionValue(r5, "cacheKey.keyAt(1)");
            return new PartySwipeBean((PartySwipeBean.From) r1, (String) r5);
        }
    }

    static {
        o = new a(null);
    }

    public ChannelSwipeModel() {
        this.b = new ArrayList();
        this.c = -1;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.i = "";
        this.k = true;
        com.yy.base.cache.e<PartySwipeBean> r0 = com.yy.base.cache.g.a(new com.yy.base.cache.g.a().b(PartySwipeBean.class).d(TJ.FLAG_FORCESSE3).a(new e()));
        Intrinsics.checkNotNullExpressionValue(r0, "buildCache(\n        JCac…   }\n            })\n    )");
        this.l = r0;
        this.n = new h();
    }

    public static final /* synthetic */ void A(ChannelSwipeModel r0) {
        r0.P();
    }

    public static final /* synthetic */ PartySwipeBean.From B(ChannelSwipeModel r0, int r1) {
        return r0.Q(r1);
    }

    private final com.yy.appbase.recommend.bean.c C(RoomTabItem r5) {
        String r1 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r1, "from.id");
        com.yy.appbase.recommend.bean.g r0 = new com.yy.appbase.recommend.bean.g(r1);
        String r2 = r5.gameid;
        String r3 = "";
        if (r2 != null) goto L5;
        r2 = "";
    L6:
        r0.setGid(r2);
        String r4 = r5.song;
        if (r4 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r4, "from.song ?: \"\"");
        r3 = r4;
    L10:
        r0.setSong(r3);
        Integer r6 = r5.ktv_av_mode;
        Intrinsics.checkNotNullExpressionValue(r6, "from.ktv_av_mode");
        r0.setKtvMode(r6.intValue());
        String r7 = r5.cover;
        Intrinsics.checkNotNullExpressionValue(r7, "from.cover");
        r0.setChannelAvatar(r7);
        Long r8 = r5.all_player_num;
        Intrinsics.checkNotNullExpressionValue(r8, "from.all_player_num");
        r0.setChannelOnlineCount(r8.longValue());
        E(r0, r5);
        return r0;
    L5:
        Intrinsics.checkNotNullExpressionValue(r2, "from.gameid ?: \"\"");
        goto L6
    }

    private final void D(long r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.b.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        com.yy.appbase.recommend.bean.c r2 = (com.yy.appbase.recommend.bean.c) r1.next();
        if (this.n.e(r5, r2) == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        this.b.removeAll(r0);
    }

    private final void E(com.yy.appbase.recommend.bean.c r12, RoomTabItem r13) {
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

    private final RoomTabItem F(String r3, List<RoomTabItem> r4) {
        Iterator<RoomTabItem> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        RoomTabItem r0 = r5.next();
        if (this.n.c(r0) == false) goto L4;
        if (Intrinsics.c(r0.id, r3) == false) goto L4;
        return r0;
    L10:
        return null;
    }

    private final List<String> G(List<com.yy.appbase.recommend.bean.c> r6) {
        ArrayList r0 = new ArrayList();
        if (r6.size() > 100) goto L8;
        Iterator<com.yy.appbase.recommend.bean.c> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L24;
        r0.add(r7.next().getId());
    L24:
        return r0;
    L8:
        int r3 = this.j;
        if (r3 >= 50) goto L15;
        Iterator<com.yy.appbase.recommend.bean.c> r8 = r6.subList(0, 100).iterator();
    L12:
        if (r8.hasNext() == false) goto L24;
        r0.add(r8.next().getId());
        goto L12
    L15:
        if ((r3 + 50) >= r6.size()) goto L20;
        int r2 = this.j;
        Iterator<com.yy.appbase.recommend.bean.c> r9 = r6.subList(r2 - 50, r2 + 50).iterator();
    L18:
        if (r9.hasNext() == false) goto L24;
        r0.add(r9.next().getId());
        goto L18
    L20:
        Iterator<com.yy.appbase.recommend.bean.c> r10 = r6.subList(r6.size() - 100, r6.size()).iterator();
    L22:
        if (r10.hasNext() == false) goto L24;
        r0.add(r10.next().getId());
        goto L22
    }

    private final int H(int r4) {
        if (this.e.size() > 1) goto L5;
        return -1;
    L5:
        int r5 = r4 + 1;
        if (r5 <= (this.e.size() - 1)) goto L9;
        r5 = 0;
    L9:
        if (r5 != this.j) goto L11;
        return -1;
    L11:
        if (r5 < 0) goto L18;
        if (r5 >= this.e.size()) goto L18;
        if (this.n.b(this.e.get(r5)) == false) goto L18;
        return r5;
    L18:
        return H(r5);
    }

    private final QuickSwitchPath I(PartySwipeBean.From r2) {
        switch(b.a[r2.ordinal()]) {
            case 1: goto L12;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 7: goto L14;
            default: goto L13;
        };
    L13:
        return QuickSwitchPath.QUICK_SWITCH_COMMON;
    L14:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_QUICK_JOIN;
    L15:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_TAB_GAME;
    L16:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_TAB_FAMILY;
    L17:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_TAB_DATING;
    L18:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_TAB_KTV;
    L19:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_TAB_CHAT;
    L12:
        return QuickSwitchPath.QUICK_SWITCH_SPECIAL_FOLLOWER;
    }

    private final int J(int r4) {
        if (this.e.size() > 1) goto L5;
        return -1;
    L5:
        int r5 = r4 - 1;
        if (r5 >= 0) goto L9;
        r5 = this.e.size() - 1;
    L9:
        if (r5 != this.j) goto L11;
        return -1;
    L11:
        if (r5 < 0) goto L18;
        if (r5 >= this.e.size()) goto L18;
        if (this.n.b(this.e.get(r5)) == false) goto L18;
        return r5;
    L18:
        return J(r5);
    }

    private final PartySwipeBean K(int r4, String r5) {
        PartySwipeBean r6 = this.l.m(com.yy.base.cache.h.a(new Object[]{Q(r4), r5}));
        Intrinsics.checkNotNullExpressionValue(r6, "swipeDataCache.get(JCach…JoinFrom(joinFrom), gid))");
        return r6;
    }

    private final void L(String r6, List<com.yy.appbase.recommend.bean.c> r7) {
        if (CommonExtensionsKt.k(r6) == false) goto L36;
        int r0 = r7.size();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (Intrinsics.c(r7.get(r2).getId(), r6) == true) goto L12;
        r2 = r2 + 1;
    L12:
        if (r2 <= (-1)) goto L14;
        r7.add(0, r7.remove(r2));
    L32:
        this.j = 0;
        return;
    L14:
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r6);
        if (r1 == null) goto L32;
        Intrinsics.e(r6);
        com.yy.appbase.recommend.bean.g r3 = new com.yy.appbase.recommend.bean.g(r6);
        ChannelDetailInfo r8 = r1.x().a1();
        if (r8 == null) goto L21;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L21;
        String r10 = r9.roomAvatar;
    L23:
        if (CommonExtensionsKt.k(r10) == false) goto L26;
        Intrinsics.e(r10);
    L25:
        r3.setOwnerAvatar(r10);
    L31:
        r3.setPluginType(r1.R2().yf().mode);
        r7.add(0, r3);
        goto L32
    L26:
        ChannelDetailInfo r11 = r1.x().a1();
        if (r11 == null) goto L31;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L31;
        long r4 = r12.ownerUid;
        UserInfoKS r13 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r4);
        Intrinsics.checkNotNullExpressionValue(r13, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        r10 = r13.avatar;
        Intrinsics.checkNotNullExpressionValue(r10, "userInfo.avatar");
    L21:
        r10 = null;
        goto L23
    L11:
        r2 = -1;
        goto L12
    }

    private final boolean M(List<? extends com.yy.appbase.recommend.bean.c> r6) {
        if (this.b.size() == r6.size()) goto L5;
        return false;
    L5:
        Iterator<T> r0 = this.b.iterator();
        int r1 = 0;
    L7:
        if (r0.hasNext() == false) goto L15;
        Object r3 = r0.next();
        int r4 = r1 + 1;
        if (r1 >= 0) goto L12;
        r.v();
    L12:
        if (Intrinsics.c(r6.get(r1).getId(), ((com.yy.appbase.recommend.bean.c) r3).getId()) == false) goto L13;
        r1 = r4;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    private final boolean N(long r4) {
        long r0 = this.c;
        if (r0 != r4) goto L5;
    L7:
        return false;
    L5:
        if (r0 == (-1)) goto L7;
        return true;
    }

    private final boolean O(List<String> r2, String r3) {
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        if (Intrinsics.c((String) r4.next(), r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private final void P() {
        com.yy.base.logger.m.l("ChannelSwipeModel", "loadMoreOla, currentIndex=" + this.j + " dataList.size=" + this.e.size(), new Object[0]);
        if (this.h != 19) goto L5;
        v r0 = v.r();
        int r1 = com.yy.appbase.a.c.c;
    L6:
        r0.e(r1, Long.valueOf(this.c));
        return;
    L5:
        r0 = v.r();
        r1 = com.yy.appbase.a.g.l;
        goto L6
    }

    private final PartySwipeBean.From Q(int r3) {
        if (r3 != 11) goto L6;
        return PartySwipeBean.From.FOLLOW;
    L6:
        if (r3 != EnterParam.e.i) goto L9;
        return PartySwipeBean.From.CHAT_TAB;
    L9:
        if (r3 != EnterParam.e.j) goto L12;
        return PartySwipeBean.From.DATE_TAB;
    L12:
        if (r3 != EnterParam.e.l) goto L15;
        return PartySwipeBean.From.FAMILY_TAB;
    L15:
        if (r3 != EnterParam.e.k) goto L18;
        return PartySwipeBean.From.KTV_TAB;
    L18:
        if (r3 == EnterParam.e.m) goto L36;
        boolean r1 = true;
        if (r3 != 12) goto L24;
    L27:
        if (r1 == false) goto L30;
        return PartySwipeBean.From.QUICK_JOIN;
    L30:
        return PartySwipeBean.From.COMMON;
    L24:
        if (r3 == EnterParam.e.p) goto L27;
        r1 = false;
        goto L27
    L36:
        return PartySwipeBean.From.GAME_TAB;
    }

    private final void R(String r6) {
        if (CommonExtensionsKt.k(r6) == false) goto L18;
        int r0 = this.e.size();
        int r1 = 0;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (Intrinsics.c(this.e.get(r2).getId(), r6) == true) goto L12;
        r2 = r2 + 1;
    L12:
        if (r2 <= (-1)) goto L14;
        r1 = r2;
    L14:
        this.j = r1;
        return;
    L11:
        r2 = -1;
        goto L12
    }

    private final void S(String r5, boolean r6, boolean r7) {
        PartySwipeBean r0 = K(this.h, this.i);
        com.yy.base.logger.m.l("ChannelSwipeModel", "getSwipeBean joinFrom = " + this.h + ", data size = " + r0.a().size(), new Object[0]);
        if (r6 == false) goto L5;
        R(r5);
        return;
    L5:
        this.e.clear();
        if (r7 == true) goto L8;
    L10:
        this.e.addAll(r0.a());
        L(r5, this.e);
        return;
    L8:
        if (r0.d() == true) goto L10;
        r0.a().clear();
        U(r0);
    }

    private final void T(String r3) {
        this.e.clear();
        if (this.h != 19) goto L8;
        if ((!this.d.isEmpty()) == false) goto L11;
        List<com.yy.appbase.recommend.bean.c> r0 = this.e;
        List<com.yy.appbase.recommend.bean.c> r1 = this.d;
    L10:
        r0.addAll(r1);
    L11:
        R(r3);
        return;
    L8:
        if ((!this.b.isEmpty()) == false) goto L11;
        r0 = this.e;
        r1 = this.b;
        goto L10
    }

    private final void U(PartySwipeBean r5) {
        Page r0 = new Page.Builder().limit(Long.valueOf(k2.b.a())).offset(0L).snap(0L).build();
        QuickSwitchPath r1 = I(r5.c());
        QuickSwitchInnerRoomReq r2 = new QuickSwitchInnerRoomReq.Builder().page(r0).path(r1).gid(r5.b()).build();
        com.yy.base.logger.m.l("ChannelSwipeModel", "refreshPartyData joinFrom=" + r5.c() + ",path = " + r1 + " gid=" + r5.b(), new Object[0]);
        com.yy.hiyo.proto.r.o().M(r2, new d(r5, this));
    }

    private final void V(List<com.yy.appbase.recommend.bean.c> r5, List<RoomTabItem> r6) {
        Iterator<com.yy.appbase.recommend.bean.c> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L12;
        com.yy.appbase.recommend.bean.c r0 = r7.next();
        if (O(this.f, r0.getId()) == false) goto L4;
        RoomTabItem r1 = F(r0.getId(), r6);
        if (r1 == null) goto L10;
        Integer r2 = r1.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r2, "remoteInfo.plugin_type");
        r0.setPluginType(r2.intValue());
        Boolean r3 = r1.video;
        Intrinsics.checkNotNullExpressionValue(r3, "remoteInfo.video");
        boolean r4 = r3.booleanValue();
    L11:
        r0.setVideo(r4);
        goto L4
    L10:
        r4 = false;
        goto L11
    }

    public static final /* synthetic */ com.yy.appbase.recommend.bean.c t(ChannelSwipeModel r0, RoomTabItem r1) {
        return r0.C(r1);
    }

    public static final /* synthetic */ int u(ChannelSwipeModel r0) {
        return r0.j;
    }

    public static final /* synthetic */ List v(ChannelSwipeModel r0) {
        return r0.e;
    }

    public static final /* synthetic */ long w(ChannelSwipeModel r2) {
        return r2.c;
    }

    public static final /* synthetic */ int x(ChannelSwipeModel r0) {
        return r0.h;
    }

    public static final /* synthetic */ WeakReference y(ChannelSwipeModel r0) {
        return r0.a;
    }

    public static final /* synthetic */ n z(ChannelSwipeModel r0) {
        return r0.n;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    @Nullable
    public com.yy.appbase.recommend.bean.c T0() {
        int r0 = this.j;
        if (r0 >= 0) goto L5;
        return null;
    L5:
        if (r0 < this.e.size()) goto L7;
        return null;
    L7:
        return this.e.get(this.j);
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void a(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "swipeData");
        this.n = r2;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void b(long r8, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r10) {
        Intrinsics.checkNotNullParameter(r10, "list");
        if (this.n.a(r8) == true) goto L6;
        return;
    L6:
        if (this.c == r8) goto L8;
    L9:
        this.c = r8;
        e(r8, r10, false, true);
        return;
    L8:
        if (M(r10) == false) goto L9;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void c(@NotNull Function0<Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void d(@NotNull com.yy.hiyo.channel.base.callback.i.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void e(long r5, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r7, boolean r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r7, "list");
        if (this.n.a(r5) == true) goto L6;
        return;
    L6:
        if (N(r5) == false) goto L9;
        com.yy.base.logger.m.l("ChannelSwipeModel", "mCurrentTabId: " + this.c + ", tabId: " + r5 + ", return", new Object[0]);
        return;
    L9:
        if (r8 == true) goto L16;
        if (r9 == true) goto L12;
    L15:
        D(r5);
        goto L16
    L12:
        if (M(r7) == false) goto L15;
        return;
    L16:
        Iterator<? extends com.yy.appbase.recommend.bean.c> r10 = r7.iterator();
    L18:
        if (r10.hasNext() == false) goto L22;
        com.yy.appbase.recommend.bean.c r0 = r10.next();
        if (this.n.d(r0) == false) goto L18;
        this.b.add(r0);
        goto L18
    L22:
        com.yy.base.logger.m.l("ChannelSwipeModel", "addChannelData after " + this.b.size() + ", mCurrentTabId: " + r5 + ", isLoadMore: " + r8 + ", isFromEnterRoom: " + r9, new Object[0]);
        this.m = System.currentTimeMillis();
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public int f() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    @NotNull
    public List<String> g(int r2) {
        this.f.clear();
        if (r2 != 19) goto L5;
        List<com.yy.appbase.recommend.bean.c> r3 = this.d;
    L6:
        List<String> r4 = G(r3);
        this.f.addAll(r4);
        return r4;
    L5:
        r3 = this.b;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void h(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "list");
        i(r3);
        if (this.h != 19) goto L17;
        String r4 = null;
        int r0 = this.j;
        if (r0 >= 0) goto L7;
    L9:
        this.e.clear();
        this.e.addAll(this.d);
        if (r4 == null) goto L18;
        R(r4);
        WeakReference<com.yy.hiyo.channel.base.callback.i.b> r5 = this.g;
        if (r5 == null) goto L19;
        com.yy.hiyo.channel.base.callback.i.b r6 = r5.get();
        if (r6 == null) goto L20;
        r6.a();
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (r0 >= this.e.size()) goto L9;
        r4 = this.e.get(this.j).getId();
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void i(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r5) {
        Intrinsics.checkNotNullParameter(r5, "list");
        if (r5.isEmpty() == false) goto L6;
        com.yy.base.logger.m.l("ChannelSwipeModel", "addSubjectChannelData isEmpty", new Object[0]);
        return;
    L6:
        Iterator<? extends com.yy.appbase.recommend.bean.c> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L12;
        com.yy.appbase.recommend.bean.c r0 = r6.next();
        if ((r0 instanceof y0) == false) goto L8;
        this.d.add(r0);
        goto L8
    L12:
        com.yy.base.logger.m.l("ChannelSwipeModel", "addSubjectChannelData after " + this.d.size(), new Object[0]);
        this.m = System.currentTimeMillis();
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void j(int r2, @NotNull List<RoomTabItem> r3) {
        Intrinsics.checkNotNullParameter(r3, "curChannels");
        if (r2 != 19) goto L5;
        List<com.yy.appbase.recommend.bean.c> r4 = this.d;
    L6:
        V(r4, r3);
        WeakReference<com.yy.hiyo.channel.base.callback.i.b> r5 = this.g;
        if (r5 == null) goto L11;
        com.yy.hiyo.channel.base.callback.i.b r6 = r5.get();
        if (r6 == null) goto L11;
        r6.a();
    L11:
        this.m = System.currentTimeMillis();
        return;
    L5:
        r4 = this.b;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void k() {
        this.d.clear();
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public boolean l(long r6) {
        if (r6 <= 0) goto L10;
        long r2 = this.m;
        if (r2 > 0) goto L7;
        return false;
    L7:
        if ((r6 - r2) <= 60000) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    @Nullable
    public com.yy.appbase.recommend.bean.c m() {
        int r0 = J(this.j);
        if (r0 >= 0) goto L5;
        return null;
    L5:
        if (r0 < this.e.size()) goto L7;
        return null;
    L7:
        return this.e.get(r0);
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void n(boolean r4) {
        this.k = r4;
        if (this.e.isEmpty() == false) goto L5;
        return;
    L5:
        int r0 = 0;
        if (r4 == false) goto L12;
        int r5 = H(this.j);
        if (r5 >= 0) goto L10;
    L17:
        this.j = r0;
        if ((this.n instanceof g) == true) goto L26;
        int r6 = this.e.size();
        int r1 = this.j;
        if ((r6 - r1) >= 10) goto L27;
        long r2 = 500;
        if (r1 == (this.e.size() - 1)) goto L24;
        r2 = 2500;
    L24:
        u.X(new c(this), r2);
        return;
    L27:
        return;
    L26:
        return;
    L10:
        if (r5 >= this.e.size()) goto L17;
    L16:
        r0 = r5;
        goto L17
    L12:
        r5 = J(this.j);
        if (r5 < 0) goto L17;
        if (r5 >= this.e.size()) goto L17;
        goto L16
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public boolean n1(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r.j0(r3.a()) instanceof y0) == false) goto L8;
    L9:
        return true;
    L8:
        if ((r3 instanceof k0) == true) goto L9;
        return false;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void o(@Nullable String r3, int r4, @NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        if (r4 == 24) goto L6;
        this.h = r4;
        this.i = r5;
    L6:
        if ((this.n instanceof g) == false) goto L11;
        if (r4 != 24) goto L9;
        boolean r7 = true;
    L10:
        S(r3, r7, r6);
    L12:
        com.yy.base.logger.m.l("ChannelSwipeModel", "Enter " + this.j + ", " + r3, new Object[0]);
        return;
    L9:
        r7 = false;
        goto L10
    L11:
        T(r3);
        goto L12
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public void p(long r10, @NotNull List<? extends com.yy.appbase.recommend.bean.c> r12) {
        Intrinsics.checkNotNullParameter(r12, "list");
        if (N(r10) == false) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.callback.i.a.a(this, r10, r12, true, false, 8, null);
        if (this.h == 19) goto L20;
        String r11 = null;
        int r13 = this.j;
        if (r13 >= 0) goto L10;
    L12:
        this.e.clear();
        this.e.addAll(this.b);
        if (r11 == null) goto L21;
        R(r11);
        WeakReference<com.yy.hiyo.channel.base.callback.i.b> r14 = this.g;
        if (r14 == null) goto L22;
        com.yy.hiyo.channel.base.callback.i.b r15 = r14.get();
        if (r15 == null) goto L23;
        r15.a();
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L10:
        if (r13 >= this.e.size()) goto L12;
        r11 = this.e.get(this.j).getId();
        goto L12
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    @Nullable
    public com.yy.appbase.recommend.bean.c q() {
        int r0 = H(this.j);
        if (r0 >= 0) goto L5;
        return null;
    L5:
        if (r0 < this.e.size()) goto L7;
        return null;
    L7:
        return this.e.get(r0);
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    public boolean r() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.base.callback.i
    @NotNull
    public n s() {
        return this.n;
    }
}
