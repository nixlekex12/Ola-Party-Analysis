package com.yy.hiyo.channel.base;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import biz.CCuteInfo;
import biz.CDynamic;
import biz.CInfo;
import biz.ChannelCarouselType;
import biz.ChannelMember;
import biz.MediaToken;
import biz.PicSendMode;
import biz.PluginInfo;
import biz.SeatUser;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelDynamicInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.EnterInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.SameCityInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.v0;
import com.yy.hiyo.channel.base.bean.w0;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.ihago.base.tag.Tag;
import net.ihago.channel.srv.mgr.BBSUser;
import net.ihago.channel.srv.mgr.Background;
import net.ihago.channel.srv.mgr.EnterUserInfo;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static l a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.a$a, reason: collision with other inner class name */
    public interface InterfaceC1205a {
        void a(String r1, int r2, String r3, Exception r4);

        void b(w0 r1, w0 r2);

        void c(String r1, int r2);
    }

    public interface b {
        void a(String r1, int r2, String r3, Exception r4);

        void b(ChannelInfo r1, int r2);
    }

    public interface c {
        void a(String r1, int r2, String r3, Exception r4);

        void b(List<CInfo> r1, List<CDynamic> r2, List<Integer> r3, List<Integer> r4, ThemeItemBean r5);
    }

    public interface d {
        void a(int r1, String r2, Exception r3);

        void b(y0 r1, r.d r2, r.d r3);
    }

    public interface e {
        void a(int r1, String r2, Exception r3);

        void b(a1 r1, r.d r2, r.d r3);
    }

    public interface f {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, long r2, long r4, long r6);
    }

    public interface g {
        void a(int r1, String r2, Exception r3);

        void c();

        void d();

        void e();

        void f(String r1);

        void g(@Nullable String r1);

        void onSuccess();
    }

    public a() {
    }

    public static BBSUser a(String r1, long r2) {
        BBSUser.Builder r0 = new BBSUser.Builder();
        r0.uid(Long.valueOf(r2));
        r0.post_id(r1);
        return r0.build();
    }

    public static ChannelUser b(ChannelMember r3) {
        ChannelUser r0 = new ChannelUser();
        r0.uid = r3.uid.longValue();
        r0.inviter = r3.inviter.longValue();
        r0.remark = r3.remark;
        r0.source = r3.source.intValue();
        r0.roleType = r3.role.intValue();
        r0.msgReceiveMode = r3.msg_receive_mode.intValue();
        r0.time = r3.time.longValue();
        return r0;
    }

    public static EnterInfo c(net.ihago.channel.srv.mgr.EnterInfo r2) {
        return new EnterInfo(r2.open_game_type.intValue(), r2.open_game_id);
    }

    public static MyJoinChannelItem d(CInfo r7) {
        MyJoinChannelItem r0 = new MyJoinChannelItem();
        r0.cid = r7.cid;
        r0.name = r7.name;
        r0.ownerUid = r7.owner.longValue();
        r0.version = r7.version.intValue();
        r0.time = r7.created_time.longValue();
        r0.channelAvatar = r7.avatar;
        r0.isPrivate = r7.is_private.booleanValue();
        r0.firstType = r7.first_type.intValue();
        r0.secondType = r7.second_type.intValue();
        r0.hide = r7.hide.booleanValue();
        CInterregion r1 = new CInterregion();
        r0.region = r1;
        biz.CInterregion r2 = r7.inter_region;
        if (r2 == null) goto L18;
        r1.region = r2.region;
        r1.countryCode = r2.country_code;
        if (com.yy.base.utils.g.e() == false) goto L18;
        String r3 = r7.inter_region.region.toLowerCase(Locale.US);
        if (r3.equals("cn") == false) goto L9;
    L15:
        String r8 = p1.o("非法频道大区 cid: %s, region: %s", new Object[]{r7.cid, r7.inter_region.region});
        com.yy.base.logger.m.d("BaseRequestManager", r8, new Object[0]);
        throw new IllegalStateException(r8);
    L9:
        if (r3.equals("indonesia") == true) goto L15;
        if (TextUtils.isEmpty(r7.cid) == true) goto L18;
        if (TextUtils.isEmpty(r3) == true) goto L15;
    L18:
        if (r7.post_sync_role.intValue() != 0) goto L20;
        r0.permissionRole = 1;
    L21:
        CCuteInfo r4 = r7.ccute_info;
        if (r4 == null) goto L25;
        r0.cvid = r4.vcid;
    L25:
        if (r7.is_city.booleanValue() == false) goto L27;
        r0.sameCityInfo = new SameCityInfo(r7.location_tude, r7.country, r7.city, r7.location);
    L27:
        List<Tag> r5 = r7.tags;
        if (r5 == null) goto L35;
        if (r5.size() <= 0) goto L35;
        if (r7.tags.get(0) == null) goto L35;
        Tag r6 = r7.tags.get(0);
        r0.tag = TagBean.newBuilder().Y(r6.tid).o0(r6.text).h();
    L35:
        if (com.yy.base.utils.r.e(r7.source) == false) goto L37;
        String r9 = "hago.channel";
    L38:
        r0.source = r9;
        r0.indieGameId = r7.indie_gameid;
        r0.carouselType = r7.carousel_type.intValue();
        return r0;
    L37:
        r9 = r7.source;
        goto L38
    L20:
        r0.permissionRole = r7.post_sync_role.intValue();
        goto L21
    }

    public static v0 e(MediaToken r3) {
        return v0.c(r3.token.toByteArray(), r3.expire.longValue());
    }

    public static ChannelPluginData f(PluginInfo r15, String r16, String r17) {
        ChannelPluginData r4 = new ChannelPluginData(r15.type.intValue(), r15.pid);
        r4.setTemplate(r15.templ.longValue());
        r4.setVersion(r15.ver.longValue());
        r4.update(false, r15.ctx, "");
        r4.putExt("extString", r15.ext);
        if (r4.mode != 14) goto L11;
        if (com.yy.base.utils.r.e(r15.ext) == true) goto L11;
        JSONObject r5 = com.yy.base.utils.json.a.f(r15.ext);     // Catch: Exception -> L8
        Boolean r13 = Boolean.valueOf(r5.optBoolean("is_video_open", false));     // Catch: Exception -> L8
        String r7 = r5.optString("round_id", "");     // Catch: Exception -> L8
        Boolean r14 = Boolean.valueOf(r5.optBoolean("is_ktv_open", false));     // Catch: Exception -> L8
        Boolean r6 = Boolean.valueOf(r5.optBoolean("is_paid_show", false));     // Catch: Exception -> L8
        r4.putExt("is_video_open", r13);     // Catch: Exception -> L8
        r4.putExt("round_id", r7);     // Catch: Exception -> L8
        r4.putExt("is_ktv_open", r14);     // Catch: Exception -> L8
        r4.putExt("is_paid_show", r6);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.d("BaseRequestManager", "parse json:%s, Exception %s", new Object[]{r15.ext, e});
    L11:
        if (r4.mode != 15) goto L19;
        if (com.yy.base.utils.r.e(r15.ext) == true) goto L19;
        r4.putExt("is_ktv_open", Boolean.valueOf(com.yy.base.utils.json.a.f(r15.ext).optBoolean("is_ktv_open", false)));     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.d("BaseRequestManager", "parse json:%s, Exception %s", new Object[]{r15.ext, e});
    L19:
        if (p1.E(r4.getId()) == true) goto L21;
    L23:
        return r4;
    L21:
        if (p1.G(r16) == false) goto L23;
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("sfield", r17);
        r0.h("sfieldtwo", "fromserver");
        r0.h("sfieldthree", r16);
        r0.f("ifield", r15.type.intValue());
        r0.h("perftype", "switchPlugin");
        com.yy.yylite.commonbase.hiido.i.M(r0);
        goto L23
    }

    public static List<m1> g(List<SeatUser> r5) {
        ArrayList r0 = new ArrayList();
        if (r5 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r5.size() <= 0) goto L10;
        Iterator<SeatUser> r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        SeatUser r1 = r6.next();
        m1 r2 = new m1();
        r2.a = r1.seat.intValue();
        r2.b = r1.uid.longValue();
        r2.c = r1.status.longValue();
        r2.d = r1.ts.longValue();
        r0.add(r2);
        goto L8
    }

    public static ChannelMember h(ChannelUser r3) {
        ChannelMember.Builder r0 = new ChannelMember.Builder();
        r0.role(Integer.valueOf(r3.roleType));
        r0.uid(Long.valueOf(r3.uid));
        r0.inviter(Long.valueOf(r3.inviter));
        r0.msg_receive_mode(Integer.valueOf(r3.msgReceiveMode));
        String r1 = r3.remark;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.remark(r1);
        r0.source(Integer.valueOf(r3.source));
        r0.time(Long.valueOf(r3.time));
        r0.title(Integer.valueOf(r3.title));
        return r0.build();
    }

    public static EnterUserInfo i(UserInfoKS r2, long r3, long r5, int r7, String r8, long r9, long r11) {
        EnterUserInfo.Builder r0 = new EnterUserInfo.Builder();
        if (r2 == null) goto L5;
        r0.nick(r2.nick);
        r0.url(r2.avatar);
        r0.sex(Integer.valueOf(r2.sex));
    L5:
        r0.icon_frame(Long.valueOf(r3));
        if (r7 != 41) goto L8;
        r0.bbs_user(a(r8, r9));
    L9:
        r0.interested_player(Long.valueOf(r11));
        return r0.build();
    L8:
        r0.radio_uids(Collections.singletonList(Long.valueOf(r5)));
        goto L9
    }

    public static ThemeItemBean j(Background r0) {
        return ThemeItemBean.toThemeItemBean(r0);
    }

    public static CInfo k(ChannelInfo r4) {
        CInfo.Builder r0 = new CInfo.Builder();
        r0.cid(r4.gid);
        r0.pid(r4.pid);
        r0.creator(Long.valueOf(r4.creator));
        r0.owner(Long.valueOf(r4.ownerUid));
        r0.is_private(Boolean.valueOf(r4.isPrivate));
        r0.offical(Boolean.valueOf(r4.isOffcial));
        r0.name(r4.name);
        r0.bulletin(r4.announcement);
        r0.intro(r4.intro);
        r0.password(r4.password);
        r0.speak_mode(Integer.valueOf(r4.speakMode));
        r0.enter_mode(Integer.valueOf(r4.enterMode));
        r0.join_mode(Integer.valueOf(r4.joinMode));
        r0.voice_mode(Integer.valueOf(r4.openVoiceChatMode));
        r0.channel_voice_enter_mode(Integer.valueOf(r4.voiceEnterMode));
        r0.guest_speak_limit(Integer.valueOf(r4.guestSpeakLimitBitmask));
        r0.created_time(Long.valueOf(r4.createTime));
        r0.post_sync_content(Integer.valueOf(r4.postSyncContent));
        r0.post_sync_role(Integer.valueOf(r4.postSyncRole));
        r0.post_oper_role(Integer.valueOf(r4.postOperRole));
        r0.avatar(r4.avatar);
        r0.version(Integer.valueOf(r4.version));
        r0.master_play_bgm(Integer.valueOf(r4.mBgmMode));
        r0.inter_region(new biz.CInterregion("1", "1"));
        r0.room_avatar(r4.roomAvatar);
        if (p1.G(r4.cvid) == false) goto L5;
        r0.ccute_info(new CCuteInfo.Builder().vcid(r4.cvid).build());
    L5:
        ThemeItemBean r1 = r4.theme;
        if (r1 == null) goto L8;
        r0.current_bg_themeid(Integer.valueOf(r1.getThemeId()));
    L8:
        ThemeItemBean r2 = r4.partyTheme;
        if (r2 == null) goto L11;
        r0.party_bg(Integer.valueOf(r2.getThemeId()));
    L11:
        ChannelTag r3 = r4.tag;
        if (r3 != null) goto L14;
    L24:
        r0.disband_expire_second(Long.valueOf(r4.disbandExpireSecond));
        if (r4.isSameCity == true) goto L27;
    L29:
        int r5 = r4.lockEnterMode;
        if (r5 == (-1)) goto L33;
        r0.lock_enter_mode(Integer.valueOf(r5));
    L33:
        if (r4.region == null) goto L35;
        CInterregion r6 = r4.region;
        r0.inter_region(new biz.CInterregion(r6.region, r6.countryCode));
    L35:
        r0.source(r4.source);
        r0.join_pay_level(Long.valueOf(r4.joinPayLevel));
        r0.join_active_time(Long.valueOf(r4.joinActiveTime));
        r0.join_active_days(Long.valueOf(r4.joinActiveDays));
        r0.join_mic_average_time(Long.valueOf(r4.joinActiveMic));
        r0.join_condition_or(r4.joinConditionOr);
        r0.first_type(Integer.valueOf(r4.firstType));
        r0.second_type(Integer.valueOf(r4.secondType));
        r0.room_show_type(Integer.valueOf(r4.roomShowType));
        r0.channel_show_permit(Integer.valueOf(r4.channelShowPermit));
        r0.relate(Boolean.valueOf(r4.relate));
        r0.light_effect(r4.lightEffect);
        r0.indie_gameid(r4.indieGameId);
        r0.background_img(r4.chatBg);
        r0.hidden_channel_nick(Boolean.TRUE);
        r0.not_show_in_public(Boolean.valueOf(r4.noShowInPublic));
        if (r4.sendPicSwitch == false) goto L38;
        PicSendMode r7 = PicSendMode.PSM_ENABLE;
    L39:
        r0.pic_send_mod(Integer.valueOf(r7.getValue()));
        return r0.build();
    L38:
        r7 = PicSendMode.PSM_DISABLE;
        goto L39
    L27:
        if (r4.sameCityInfo == null) goto L29;
        r0.is_city(Boolean.TRUE);
        r0.location_tude(r4.sameCityInfo.getLocationTude());
        r0.country(r4.sameCityInfo.getCountry());
        r0.city(r4.sameCityInfo.getCity());
        r0.location(r4.sameCityInfo.getLocation());
        goto L29
    L14:
        if (r3.getTags() == null) goto L24;
        if (r4.tag.getTags().size() <= 0) goto L24;
        Iterator<ChannelTagItem> r8 = r4.tag.getTags().iterator();
    L19:
        if (r8.hasNext() == false) goto L24;
        ChannelTagItem r9 = r8.next();
        if (r9 == null) goto L19;
        Tag.Builder r10 = new Tag.Builder();
        r10.tid(p1.I(r9.getTagId()));
        r0.tags(Collections.singletonList(r10.build()));
        goto L19
    }

    public static ChannelDetailInfo l(CInfo r3, CDynamic r4) {
        ChannelDetailInfo r0 = new ChannelDetailInfo();
        r0.baseInfo = m(r3);
        ChannelDynamicInfo r5 = new ChannelDynamicInfo();
        r0.dynamicInfo = r5;
        if (r4 == null) goto L5;
        r5.onlines = r4.onlines.intValue();
    L5:
        return r0;
    }

    public static ChannelInfo m(CInfo r7) {
        ChannelInfo r0 = new ChannelInfo();
        r0.pid = r7.pid;
        r0.gid = r7.cid;
        r0.creator = r7.creator.longValue();
        r0.ownerUid = r7.owner.longValue();
        r0.isPrivate = r7.is_private.booleanValue();
        r0.isOffcial = r7.offical.booleanValue();
        r0.name = r7.name;
        r0.announcement = r7.bulletin;
        r0.intro = r7.intro;
        r0.password = r7.password;
        r0.mBgmMode = r7.master_play_bgm.intValue();
        r0.notAutoInviteMicro = r7.not_auto_invite_micro.booleanValue();
        if (r7.pic_send_mod.intValue() != PicSendMode.PSM_ENABLE.getValue()) goto L5;
        boolean r1 = true;
    L6:
        r0.sendPicSwitch = r1;
        if (r7.speak_mode.intValue() <= 0) goto L10;
        r0.speakMode = r7.speak_mode.intValue();
    L10:
        if (r7.join_mode.intValue() <= 0) goto L13;
        r0.joinMode = r7.join_mode.intValue();
    L13:
        if (r7.enter_mode.intValue() <= 0) goto L16;
        r0.enterMode = r7.enter_mode.intValue();
    L16:
        if (r7.voice_mode.intValue() <= 0) goto L18;
        r0.openVoiceChatMode = r7.voice_mode.intValue();
    L18:
        r0.voiceEnterMode = r7.channel_voice_enter_mode.intValue();
        r0.guestSpeakLimitBitmask = r7.guest_speak_limit.intValue();
        r0.createTime = r7.created_time.longValue();
        CCuteInfo r2 = r7.ccute_info;
        if (r2 == null) goto L21;
        String r3 = r2.vcid;
    L22:
        r0.cvid = r3;
        r0.postSyncContent = r7.post_sync_content.intValue();
        r0.postSyncRole = r7.post_sync_role.intValue();
        r0.postOperRole = r7.post_oper_role.intValue();
        ChannelTag r4 = new ChannelTag();
        r0.tag = r4;
        r4.setTags(new ArrayList(1));
        r0.avatar = r7.avatar;
        r0.version = r7.version.intValue();
        r0.roomAvatar = r7.room_avatar;
        r0.carouselType = r7.carousel_type.intValue();
        r0.whetherHideChannel = r7.hide.booleanValue();
        if (a != null) goto L26;
        a = (l) ServiceManagerProxy.getService(l.class);
    L26:
        if (a == null) goto L35;
        if (r7.carousel_type.intValue() != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L30;
    L33:
        a.E3(r7.cid, r7.carousel_type.intValue());
        goto L35
    L30:
        if (r7.carousel_type.intValue() == ChannelCarouselType.CCT_UNION.getValue()) goto L33;
        a.e5(r7.cid);
    L35:
        if (com.yy.base.utils.r.f(r7.tags) == true) goto L37;
        r4.update(new ChannelTagItem(r7.tags.get(0).tid), true, null);
    L37:
        r0.disbandExpireSecond = r7.disband_expire_second.longValue();
        if (r7.is_city.booleanValue() == false) goto L40;
        r0.isSameCity = true;
        r0.sameCityInfo = new SameCityInfo(r7.location_tude, r7.country, r7.city, r7.location);
    L40:
        r0.type = r7.channel_type.intValue();
        CInterregion r5 = new CInterregion();
        r0.region = r5;
        biz.CInterregion r6 = r7.inter_region;
        if (r6 == null) goto L43;
        r5.region = r6.region;
        r5.countryCode = r6.country_code;
    L43:
        r0.source = r7.source;
        r0.joinPayLevel = r7.join_pay_level.longValue();
        r0.joinActiveTime = r7.join_active_time.longValue();
        r0.joinActiveDays = r7.join_active_days.longValue();
        r0.joinActiveMic = r7.join_mic_average_time.longValue();
        r0.joinConditionOr = r7.join_condition_or;
        r0.roomShowType = r7.room_show_type.intValue();
        r0.channelShowPermit = r7.channel_show_permit.intValue();
        r0.firstType = r7.first_type.intValue();
        r0.secondType = r7.second_type.intValue();
        r0.relate = r7.relate.booleanValue();
        r0.lightEffect = r7.light_effect;
        r0.indieGameId = r7.indie_gameid;
        r0.chatBg = r7.background_img;
        r0.isShowChannelNick = !r7.hidden_channel_nick.booleanValue();
        r0.isShowChannelTitle = r7.show_channel_title.booleanValue();
        r0.highActiveTitle = r7.high_active_title;
        r0.midActiveTitle = r7.mid_active_title;
        r0.lowActiveTitle = r7.low_active_title;
        r0.carouselType = r7.carousel_type.intValue();
        r0.whetherHideChannel = r7.hide.booleanValue();
        r0.noShowInPublic = r7.not_show_in_public.booleanValue();
        return r0;
    L21:
        r3 = "";
        goto L22
    L5:
        r1 = false;
        goto L6
    }

    public static CInfo n() {
        ChannelInfo r0 = new ChannelInfo();
        r0.pid = "1";
        r0.gid = "1";
        r0.creator = 1;
        r0.ownerUid = 1;
        r0.isPrivate = true;
        r0.isOffcial = true;
        r0.name = "1";
        r0.announcement = "1";
        r0.intro = "1";
        r0.password = "1";
        r0.speakMode = 1;
        r0.joinMode = 1;
        r0.enterMode = 1;
        r0.openVoiceChatMode = 1;
        r0.createTime = 1;
        r0.avatar = "1";
        ChannelTag r5 = new ChannelTag();
        ChannelTagItem r6 = new ChannelTagItem();
        r6.setTagId("1");
        r6.setName("1");
        r5.setTags(new ArrayList(1));
        r5.getTags().add(r6);
        r0.tag = r5;
        r0.themeId = 1;
        r0.cvid = "1";
        r0.isSameCity = true;
        r0.sameCityInfo = new SameCityInfo("1", "1", "1", "1");
        r0.disbandExpireSecond = 1;
        r0.version = 1;
        ThemeItemBean r7 = new ThemeItemBean();
        r7.setThemeId(1);
        r0.partyTheme = r7;
        r0.mBgmMode = 1;
        r0.region = new CInterregion("1", "1");
        r0.source = "1";
        r0.joinPayLevel = 1;
        r0.joinActiveTime = 1;
        r0.joinActiveMic = 1;
        r0.joinConditionOr = Boolean.FALSE;
        r0.joinActiveDays = 1;
        r0.roomShowType = 1;
        r0.channelShowPermit = 1;
        r0.firstType = 1;
        r0.secondType = 1;
        r0.relate = true;
        r0.voiceEnterMode = 1;
        r0.roomAvatar = "1";
        r0.indieGameId = "1";
        r0.chatBg = "1";
        r0.lowActiveTitle = "";
        r0.midActiveTitle = "";
        r0.highActiveTitle = "";
        r0.isShowChannelTitle = true;
        r0.isShowChannelNick = true;
        r0.noShowInPublic = true;
        r0.notAutoInviteMicro = true;
        return k(r0);
    }

    public static void o(String r2, long r3, boolean r5, long r6) {
        if (c1.d() == false) goto L5;
    L6:
        if (r5 == false) goto L8;
    L13:
        if (r5 == false) goto L15;
        r6 = 0;
    L15:
        String r7 = String.valueOf(r6);
    L12:
        com.yy.yylite.commonbase.hiido.i.I(r2, r3, r7);
        return;
    L8:
        if (r.o().v() == true) goto L10;
    L11:
        r7 = String.valueOf(250);
        goto L12
    L10:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L13;
    L5:
        if (d1.g("groupmetrics", false) == true) goto L6;
    }
}
