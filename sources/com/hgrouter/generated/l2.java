package com.hgrouter.generated;

import com.hgrouter.HgRouter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsService;
import com.yy.hiyo.channel.component.familygroup.setting.FamilyMemberService;
import com.yy.hiyo.channel.component.hat.HatService;
import com.yy.hiyo.channel.component.invite.friendV2.recent.ShareRecentPlayerService;
import com.yy.hiyo.channel.component.invite.friendV2.recommend.RecommendPageService;
import com.yy.hiyo.channel.component.profile.giftflashlv.GfPrivilegeService;
import com.yy.hiyo.channel.component.profile.honor.ChannelHonorService;
import com.yy.hiyo.channel.component.setting.theme.ChannelThemeService;
import com.yy.hiyo.channel.module.mycreated.CreatedChannelService;
import com.yy.hiyo.channel.service.ChannelPushStatService;
import com.yy.hiyo.channel.service.channelgroup.GroupActivityService;
import com.yy.hiyo.channel.service.paidlive.PaidLiveService;
import com.yy.hiyo.channel.service.party3d.ChannelSceneHistoryService;
import com.yy.hiyo.channel.service.recommend.DeepLinkChannelService;
import com.yy.hiyo.channel.service.role.ChannelJoinStatusService;
import com.yy.hiyo.channel.service.roomrecord.ChannelRoomRecordService;

/* JADX INFO: loaded from: classes3.dex */
public class l2 implements com.hgrouter.service.e {

    private static class a {
        static final l2 a = null;

        static {
            a = new l2();
        }
    }

    public l2() {
    }

    public static void a() {
        HgRouter.h().u(a.a);
    }

    @Override // com.hgrouter.service.e
    public <T> T create(Class<T> r2) {
        if (com.yy.hiyo.channel.base.service.q1.class.equals(r2) == false) goto L6;
        return (T) new com.yy.hiyo.channel.service.theme.b();
    L6:
        if (com.yy.hiyo.channel.base.q.class.equals(r2) == false) goto L9;
        return (T) new com.yy.hiyo.channel.service.g();
    L9:
        if (com.yy.hiyo.channel.base.service.x.class.equals(r2) == false) goto L12;
        return (T) new CreatedChannelService();
    L12:
        if (com.yy.hiyo.channel.y2.class.equals(r2) == false) goto L15;
        return (T) new com.yy.hiyo.channel.module.roomrecordpage.e();
    L15:
        if (com.yy.hiyo.channel.component.hat.c.class.equals(r2) == false) goto L18;
        return (T) new HatService();
    L18:
        if (com.yy.hiyo.channel.family.b.class.equals(r2) == false) goto L21;
        return (T) new FamilyMemberService();
    L21:
        if (com.yy.hiyo.channel.theme.a.class.equals(r2) == false) goto L24;
        return (T) new ChannelThemeService();
    L24:
        if (com.yy.hiyo.channel.base.service.e.class.equals(r2) == false) goto L27;
        return (T) new com.yy.hiyo.channel.component.bigface.p();
    L27:
        if (com.yy.hiyo.channel.base.service.t.class.equals(r2) == false) goto L30;
        return (T) new ChannelToolsService();
    L30:
        if (com.yy.hiyo.channel.component.invite.friendV2.recent.a.class.equals(r2) == false) goto L33;
        return (T) new ShareRecentPlayerService();
    L33:
        if (com.yy.hiyo.channel.component.invite.friendV2.recommend.a.class.equals(r2) == false) goto L36;
        return (T) new RecommendPageService();
    L36:
        if (com.yy.hiyo.channel.component.invite.friendV2.channel.d.class.equals(r2) == false) goto L39;
        return (T) new com.yy.hiyo.channel.component.invite.friendV2.channel.f();
    L39:
        if (com.yy.hiyo.channel.component.invite.friendV2.b.class.equals(r2) == false) goto L42;
        return (T) new com.yy.hiyo.channel.component.invite.friendV2.d();
    L42:
        if (com.yy.hiyo.channel.base.service.l.class.equals(r2) == false) goto L45;
        return (T) new ChannelHonorService();
    L45:
        if (com.yy.hiyo.channel.base.service.n0.class.equals(r2) == false) goto L48;
        return (T) new GfPrivilegeService();
    L48:
        if (com.yy.hiyo.channel.base.service.c0.class.equals(r2) == false) goto L51;
        return (T) new DeepLinkChannelService();
    L51:
        if (com.yy.hiyo.channel.base.service.f0.class.equals(r2) == false) goto L54;
        return (T) new com.yy.hiyo.channel.service.family.luckybag.c();
    L54:
        if (com.yy.hiyo.channel.base.service.familypartyactivity.d.class.equals(r2) == false) goto L57;
        return (T) new com.yy.hiyo.channel.service.family.party.c();
    L57:
        if (com.yy.hiyo.channel.base.service.n1.class.equals(r2) == false) goto L60;
        return (T) new com.yy.hiyo.channel.service.h0();
    L60:
        if (com.yy.appbase.service.k.class.equals(r2) == false) goto L63;
        return (T) new ChannelPushStatService();
    L63:
        if (com.yy.hiyo.channel.base.service.m.class.equals(r2) == false) goto L66;
        return (T) new ChannelJoinStatusService();
    L66:
        if (com.yy.hiyo.channel.common.b.class.equals(r2) == false) goto L69;
        return (T) new com.yy.hiyo.channel.service.common.a();
    L69:
        if (com.yy.hiyo.channel.base.service.channelpartyactivity.b.class.equals(r2) == false) goto L72;
        return (T) new GroupActivityService();
    L72:
        if (com.yy.hiyo.channel.base.v.class.equals(r2) == false) goto L75;
        return (T) new com.yy.hiyo.channel.service.sign.a();
    L75:
        if (com.yy.hiyo.channel.base.service.a1.class.equals(r2) == false) goto L78;
        return (T) new PaidLiveService();
    L78:
        if (com.yy.hiyo.channel.module.recommend.base.j.class.equals(r2) == false) goto L81;
        return (T) new ChannelRoomRecordService();
    L81:
        if (com.yy.hiyo.channel.base.service.r.class.equals(r2) == true) goto L111;
        return null;
    L111:
        return (T) new ChannelSceneHistoryService();
    }
}
