package com.yy.hiyo.component.publicscreen.transform;

import android.text.TextUtils;
import biz.CInfo;
import biz.FanGroupBadge;
import biz.IMMsgItem;
import biz.IMMsgSection;
import biz.RobotIns;
import biz.SimpleCardInfo;
import biz.UserInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.u1;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsgWrap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public d() {
    }

    private static void a(BaseImMsg r2, IMMsgItem r3) {
        if (r3.robotIns == null) goto L5;
        r2.setRobotMsgType(1);
        com.yy.hiyo.channel.base.bean.r r0 = new com.yy.hiyo.channel.base.bean.r();
        RobotIns r4 = r3.robotIns;
        r0.e = r4.avatar;
        r0.j = r4.cid;
        r0.g = r4.insId;
        r0.d = r4.desc;
        r0.c = r4.name;
        r0.a = r4.tid;
        r0.b = r4.ttype;
        r2.setChannelRobotInfo(r0);
        return;
    L5:
        r2.setRobotMsgType(0);
    }

    private static void b(BaseImMsg r3) {
        if (d1.g("key_high_frequency_request ", true) == false) goto L6;
        return;
    L6:
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class) == null) goto L16;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r3.getCid());
        if (r0 == null) goto L17;
        r3.setChannelTitleBg(r0.V2().xG(r3.getChannelTitle()));
        if (r0.x().a1() == null) goto L13;
        r3.setShowChannelTitle(r0.x().a1().baseInfo.isShowChannelTitle);
    L13:
        if (r0.t3().O(r3.getFrom()) == false) goto L18;
        r3.setShowChannelTitle(false);
        return;
    L18:
        return;
    L17:
        return;
    }

    private static boolean c(IMMsgItem r3) {
        if (com.yy.hiyo.channel.component.textgroup.a.a(r3.flags.longValue(), 8) == true) goto L12;
        RobotIns r0 = r3.robotIns;
        if (r0 != null) goto L7;
    L11:
        return false;
    L7:
        if (TextUtils.isEmpty(r0.insId) == true) goto L11;
        if (TextUtils.isEmpty(r3.robotIns.cid) == true) goto L11;
    L12:
        return true;
    }

    public static BaseImMsg d(String r1, IMMsgItem r2, ChannelPushContent r3) {
        return e(r1, r2, r3, true, true);
    }

    public static BaseImMsg e(String r9, IMMsgItem r10, ChannelPushContent r11, boolean r12, boolean r13) {
        BaseImMsgWrap r0 = new BaseImMsgWrap();
        r0.setFlags(r10.flags.longValue());
        UserInfo r1 = r10.from_uinfo;
        if (r1 == null) goto L5;
        r0.setFrom(r1.uid.longValue());
        r0.setNick(r10.from_uinfo.nick);
        r0.setSex(r10.from_uinfo.sex.intValue());
    L5:
        boolean r2 = false;
        if (c(r10) == false) goto L8;
        a(r0, r10);
    L9:
        CInfo r3 = r10.cinfo;
        if (r3 == null) goto L12;
        r0.setCid(r3.cid);
        r0.setChannelName(r10.cinfo.name);
        r0.setChannelOwnerId(r10.cinfo.owner.longValue());
        r0.setPwd(r10.cinfo.password);
        r0.setChannelType(r10.cinfo.channel_type.intValue());
        r0.setChannelAvatar(r10.cinfo.avatar);
        r0.setVersion(r10.cinfo.version.intValue());
        r0.setChannelSource(r10.cinfo.source);
        r0.setHighActiveTitle(r10.cinfo.high_active_title);
        r0.setMidActiveTitle(r10.cinfo.mid_active_title);
        r0.setLowActiveTitle(r10.cinfo.low_active_title);
        r0.setShowChannelNick(!r10.cinfo.hidden_channel_nick.booleanValue());
        r0.setShowChannelTitle(r10.cinfo.show_channel_title.booleanValue());
    L12:
        r0.setChannelNick(r10.remark);
        r0.setChannelTitle(r10.title.intValue());
        if (r10.title.intValue() != 1) goto L17;
        String r4 = r0.getHighActiveTitle();
    L15:
        r0.setChannelTitleName(r4);
        if (r13 == false) goto L22;
        b(r0);
    L22:
        r0.setSeqid(r10.seqid.longValue());
        r0.setMsgId(r9);
        r0.setRole(r10.role.intValue());
        r0.setCseq(r10.cseq);
        r0.setAvatarUrl(r10.from_uinfo.avatar);
        r0.setTs(r10.ts.longValue());
        if (r10.from_umark.new_user_label.user_type.intValue() != 1) goto L25;
        r2 = true;
    L25:
        r0.setIsNewComer(r2);
        r0.setHasPartyLabel(r10.from_umark.party_label.booleanValue());
        r0.setFirstCharge(r10.from_umark.first_recharge.booleanValue());
        r0.setUpgradeLabelId(r10.from_umark.ncg_label_id.longValue());
        if (r11 == null) goto L28;
        ChannelPushContent r14 = new ChannelPushContent();
        r14.setTitle(r11.getTitle());
        r14.setPayload(r11.getPayload());
        r14.setContent(r11.getContent());
        r14.setAvatar(r11.getAvatar());
        r14.setPayloadString(new String(r11.getPayload()));
        r0.setGroupPushContent(r14);
    L28:
        List<IMMsgSection> r15 = r10.sections;
        if (r15 != null) goto L31;
    L58:
        return r0;
    L31:
        if (r15.isEmpty() == true) goto L58;
        Iterator<IMMsgSection> r16 = r15.iterator();
    L34:
        if (r16.hasNext() == false) goto L58;
        IMMsgSection r17 = r16.next();
        MsgSection r18 = new MsgSection();
        r18.setContent(r17.content);
        r18.setType(r17.type.intValue());
        r18.setExtention(r17.extention);
        r18.setColor(r17.color);
        r18.setJump(r17.jump);
        r18.setTrans(r17.trans);
        r18.setLinkMap(r17.link_security_level);
        r0.getSections().add(r18);
        if (r10.from_umark == null) goto L34;
        if (r12 == false) goto L34;
        r0.setHonerIds(new ArrayList(r10.from_umark.medal_id));
        FanGroupBadge r19 = r10.from_umark.fan_group_badge;
        if (r19 == null) goto L44;
        if (r19.anchor_uid.longValue() == 0) goto L44;
        FanGroupBadge r110 = r10.from_umark.fan_group_badge;
        r0.setFansBadge(new FansBadgeBean(r110.anchor_uid.longValue(), r110.lv.intValue(), r110.name, FansBadgeBean.Type.Companion.a(r110.type.longValue()), true));
    L44:
        if (r10.from_umark.cards == null) goto L50;
        ArrayList r111 = new ArrayList();
        Iterator<SimpleCardInfo> r112 = r10.from_umark.cards.iterator();
    L47:
        if (r112.hasNext() == false) goto L49;
        SimpleCardInfo r5 = r112.next();
        r111.add(new u1(r5.card_type.intValue(), r5.level.intValue(), r5.name, r5.fid, r5.sub_type));
        goto L47
    L49:
        r0.updateUserCards(r111);
    L50:
        Integer r113 = r10.from_umark.ktv_popularity_level;
        if (r113 != null) goto L53;
    L55:
        UserInfo r114 = r10.from_uinfo;
        if (r114 == null) goto L34;
        PrivilegeHelper.a.h(r114.uid.longValue(), r10.from_umark.chat_bubble_id.intValue(), r10.from_umark.nick_color_id.intValue());
        goto L34
    L53:
        if (r113.intValue() <= 0) goto L55;
        ArrayList r115 = new ArrayList();
        r115.add(r10.from_umark.ktv_popularity_level);
        r0.getMedalList().n(r115);
        goto L55
    L17:
        if (r10.title.intValue() != 2) goto L19;
        r4 = r0.getMidActiveTitle();
        goto L15
    L19:
        r4 = r0.getLowActiveTitle();
        goto L15
    L8:
        r0.setRobotMsgType(0);
        goto L9
    }
}
