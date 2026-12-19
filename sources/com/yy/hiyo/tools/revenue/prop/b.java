package com.yy.hiyo.tools.revenue.prop;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioInnerPkModulePresenter;
import com.yy.hiyo.channel.cbase.module.audiopk.IAudioPkModulePresenter;
import com.yy.hiyo.channel.cbase.module.chat.IChatModulePresenter;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IVideoLinkMicPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.g;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.roompush.ChannelPushPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.ktv.IKTVPluginPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.tools.revenue.giftmenuv2.quick.QuickGiftMenuPresenter;
import com.yy.hiyo.tools.revenue.roomfloatmsg.RoomFloatPresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroBannerText;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.money.api.broadcast.BroadCastPayloadType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b implements com.yy.hiyo.wallet.base.revenue.gift.event.d {
    public b() {
    }

    private /* synthetic */ void T(com.yy.hiyo.channel.component.roompush.bean.b.C1342b r3) {
        if (j().isDestroy() == true) goto L6;
        ((ChannelPushPresenter) j().getPresenter(ChannelPushPresenter.class)).lf(r3.D());
        return;
    }

    private void U(String r7, com.yy.hiyo.channel.component.roompush.bean.b.C1342b r8) {
        if (p1.E(r7) == false) goto L16;
        m.l("PropBehavior", "notify, payload 为空", new Object[0]);
        return;
    L16:
        JSONObject r9 = com.yy.base.utils.json.a.f(r7);     // Catch: JSONException -> L14
        if (r9.has("bannerJumpLink") == false) goto L11;
        r8.K(r9.optString("bannerJumpLink", ""));     // Catch: JSONException -> L14
    L11:
        if (r9.has("bid") == false) goto L18;
        r8.J(r9.optString("bid", ""));     // Catch: JSONException -> L14
        return;
    L18:
        return;
    L14:
        m.l("PropBehavior", "notify payload 解析错误", new Object[0]);
    }

    private void V(BaseImMsg r3) {
        if (j().isDestroy() == true) goto L6;
        r3.setMsgState(1);
        ((IPublicScreenModulePresenter) j().getPresenter(IPublicScreenModulePresenter.class)).pf().b8(r3);
        return;
    }

    public static /* synthetic */ void c(b r0, com.yy.hiyo.channel.component.roompush.bean.b.C1342b r1) {
        r0.T(r1);
    }

    private void d(UserInfoKS r7, CharSequence r8) {
        if (r7 == null) goto L7;
        if (r8 == null) goto L8;
        PureTextMsg r9 = g().j(i().e(), r8, i().t3().H1(r7.uid), r7.uid);
        r9.setCanBeReported(false);
        V(r9);
        return;
    L8:
        return;
    }

    private void e(com.yy.hiyo.wallet.base.revenue.prop.e r14, com.yy.hiyo.wallet.base.revenue.gift.param.a r15) {
        if (r15 != null) goto L6;
        m.d("PropBehavior", "addPublicScreen param = null", new Object[0]);
        return;
    L6:
        m.o();
        r15.k();
        ArrayList r0 = new ArrayList(2);
        r0.add(Long.valueOf(r15.i()));
        r0.add(Long.valueOf(r15.j()));
        e0 r1 = i();
        ChannelPluginData r2 = r1.R2().yf();
        if (r2.mode == 14) goto L9;
    L11:
        boolean r11 = false;
    L12:
        boolean r12 = ChannelDefine.a(r2.mode);
        BaseImMsg r16 = g().C(r1.e(), r15, r1.T2().g6().getSeatIndex(r15.j()), r1.T2().g6().getSeatIndex(r15.i()), r1.t3().H1(r15.j()), r11, r12);
        r16.setMsgState(1);
        V(r16);
        return;
    L9:
        if (r2.isVideoMode() == false) goto L11;
        r11 = true;
        goto L12
    }

    private void f(CharSequence r3) {
        V(g().e(i().e(), r3.toString()));
    }

    private g g() {
        return ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public /* synthetic */ void A(int r1, String r2, long r3) {
        com.yy.hiyo.wallet.base.revenue.gift.event.c.x(this, r1, r2, r3);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean B() {
        if (l() == 14) goto L5;
    L7:
        return false;
    L5:
        if (((IRadioModulePresenter) j().getPresenter(IRadioModulePresenter.class)).uf() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    @Nullable
    public String C() {
        if (l() == 14) goto L6;
        return null;
    L6:
        return ((IRadioModulePresenter) j().getPresenter(IRadioModulePresenter.class)).Cf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int D() {
        return i().t3().jd();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void E(CharSequence r1) {
        f(r1);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public Point F() {
        return new Point(-1, -1);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void G(GiftPushBroMessage r13) {
        if (r13 == null) goto L39;
        String r0 = r13.getFullBroadcastBgUrl();
        String r1 = r13.getFullBroadcastBgType();
        String r2 = r13.getUserNickName();
        String r3 = r13.getRecvNickName();
        int r4 = r13.getPropsCount();
        GiftPushBroBannerText r5 = r13.getBannerText();
        com.yy.hiyo.channel.component.roompush.bean.d r6 = null;
        if (r5 == null) goto L13;
        ArrayList r7 = new ArrayList();
        if (r5.getTextHighLights() == null) goto L11;
        Iterator<GiftPushBroBannerText.TextHighLight> r8 = r5.getTextHighLights().iterator();
    L9:
        if (r8.hasNext() == false) goto L11;
        GiftPushBroBannerText.TextHighLight r9 = r8.next();
        r7.add(new com.yy.hiyo.channel.component.roompush.bean.d.a(r9.getColor(), r9.getKey(), r9.getValue()));
    L11:
        r6 = new com.yy.hiyo.channel.component.roompush.bean.d(r5.getText(), r5.getTextColor(), r5.getTextSize(), r7);
    L13:
        if (r13.getGiftItemInfo() == null) goto L15;
        String r10 = r13.getGiftItemInfo().getStaticIcon();
    L16:
        int r11 = 3;
        int r12 = 1;
        if (r13.getBannerStyle() != 1) goto L20;
    L25:
        com.yy.hiyo.channel.component.roompush.bean.b.C1342b r14 = new com.yy.hiyo.channel.component.roompush.bean.b.C1342b().V(r11);
        if (p1.E("") == false) goto L28;
        BroadCastPayloadType r15 = BroadCastPayloadType.kBroadCastPayloadShow;
    L29:
        com.yy.hiyo.channel.component.roompush.bean.b.C1342b r16 = r14.N(r15.getValue()).J("").M(r2).R(Long.valueOf(r13.getUid())).A(r0).y(r13.getLeftHeaderUrl()).T(r6);
        if (TextUtils.equals("svga", r1) == false) goto L32;
        r12 = 2;
    L32:
        final com.yy.hiyo.channel.component.roompush.bean.b.C1342b r17 = r16.B(r12).O("").Q(Collections.singletonList(Long.valueOf(r13.getRecvUid()))).P(r3).H(r10).G(r4);
        if (TextUtils.isEmpty(r13.getExpand()) == true) goto L35;
        U(r13.getExpand(), r17);
        r17.N(r13.getBannerJumpType());
    L35:
        u.W(new a(this, r17));
        return;
    L28:
        r15 = BroadCastPayloadType.kBroadCastPayloadVoiceChatInvite;
        goto L29
    L20:
        if (r13.getBannerStyle() != 2) goto L23;
        r11 = 2;
        goto L25
    L23:
        if (r13.getBannerStyle() != 3) goto L36;
        r11 = 7;
        goto L25
    L36:
        m.l("PropBehavior", "addRoomPush getBannerStyle is error ", new Object[0]);
        return;
    L15:
        r10 = "";
        goto L16
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public String H() {
        return i().R2().yf().getVideoRoundId();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int I() {
        return i().t().baseInfo.enterMode;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean J(long r4) {
        if (i().getOwnerUid() != r4) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int K() {
        if (j().isDestroy() == false) goto L5;
        return 0;
    L5:
        if (j().Eb(IVideoLinkMicPresenter.class) == true) goto L7;
        return 0;
    L7:
        if (((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).pf() == false) goto L13;
        return 2;
    L13:
        return 0;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int L() {
        if (l() != 19) goto L8;
        String r0 = ((IGameService) ServiceManagerProxy.d().U(IGameService.class)).mq(getGameId());
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return 0;
    L7:
        return com.yy.hiyo.game.utils.d.a.a(r0);
    L8:
        return 0;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void M(com.yy.hiyo.wallet.base.revenue.prop.e r1, com.yy.hiyo.wallet.base.revenue.gift.param.a r2) {
        m.o();
        e(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public Map<Long, FacePoint> N(com.yy.hiyo.wallet.base.revenue.gift.d r1, Collection<Long> r2) {
        return new HashMap();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean O() {
        if (j().isDestroy() == false) goto L7;
        return false;
    L7:
        return ((BottomPresenter) j().getPresenter(BottomPresenter.class)).ef().getCurWindowShow();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean P(com.yy.hiyo.wallet.base.revenue.gift.d r1, long r2) {
        return i().T2().M4(r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int Q() {
        ChannelPluginData r0 = i().R2().yf();
        if (i().x() != null) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r0.mode == 14) goto L11;
    L15:
        return 0;
    L11:
        if (r0.isVideoMode() == false) goto L15;
        if (r1 == false) goto L15;
        return 1;
    L5:
        if (i().x().a1() == null) goto L7;
        r1 = i().x().a1().baseInfo.isLoopMicRoom();
        goto L9
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean R() {
        return i().T2().M4(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void S(UserInfoKS r1, CharSequence r2) {
        d(r1, r2);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public com.yy.hiyo.wallet.base.bean.d a() {
        if (j().isDestroy() == false) goto L5;
    L9:
        return null;
    L5:
        if (ChannelDefine.h(i().R2().yf().mode) == false) goto L9;
        KTVRoomSongInfo r0 = ((IKTVPluginPresenter) j().getPresenter(IKTVPluginPresenter.class)).uf();
        if (r0 == null) goto L9;
        return new com.yy.hiyo.wallet.base.bean.d(r0.getSongId(), r0.getSongName());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void b(long r1, String r3) {
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int b3() {
        if (j().isDestroy() == false) goto L5;
        return 0;
    L5:
        if (i().R2().yf().mode == 10) goto L7;
        return 0;
    L7:
        if (j().Eb(IChatModulePresenter.class) == true) goto L9;
        return 0;
    L9:
        return ((IChatModulePresenter) j().getPresenter(IChatModulePresenter.class)).jf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public String getGameId() {
        return i().R2().yf().getPluginId();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    @Nullable
    public View getGiftBox() {
        if (j().isDestroy() == false) goto L7;
        return null;
    L7:
        return ((BottomPresenter) j().getPresenter(BottomPresenter.class)).ng();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftButtonParam() {
        if (j().isDestroy() == false) goto L7;
        return null;
    L7:
        return ((BottomPresenter) j().getPresenter(BottomPresenter.class)).og();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public String getPkId() {
        if (j().isDestroy() == false) goto L6;
        return "";
    L6:
        if (i().R2().yf().getMode() != 16) goto L10;
        return ((IAudioPkModulePresenter) j().getPresenter(IAudioPkModulePresenter.class)).mf();
    L10:
        if (i().R2().yf().getMode() != 17) goto L14;
        return ((IAudioInnerPkModulePresenter) j().getPresenter(IAudioInnerPkModulePresenter.class)).mf();
    L14:
        if (j().Eb(IVideoLinkMicPresenter.class) == true) goto L16;
        return "";
    L16:
        return ((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).lf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public com.yy.hiyo.wallet.base.bean.b h() {
        z r0 = i().E3().y6();
        if (r0 == null) goto L8;
        com.yy.hiyo.wallet.base.bean.b r7 = new com.yy.hiyo.wallet.base.bean.b(r0.d(), r0.e(), r0.h(), r0.a(), "");
        if (r0.b().f() == null) goto L7;
        r7.d(r0.b().f().icon);
    L7:
        return r7;
    L8:
        return null;
    }

    @NonNull
    protected abstract e0 i();

    protected abstract h j();

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void k(ShowGiftPanelParam r1) {
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void k0(long r3) {
        if (j().isDestroy() == false) goto L5;
        return;
    L5:
        ((ProfileCardPresenter) j().getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_OTHER);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int l() {
        return i().R2().yf().mode;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int m() {
        if (j().isDestroy() == false) goto L6;
        return 0;
    L6:
        if (i().R2().yf().getMode() != 16) goto L12;
        if (j().Eb(IAudioPkModulePresenter.class) == false) goto L12;
        return ((IAudioPkModulePresenter) j().getPresenter(IAudioPkModulePresenter.class)).nf();
    L12:
        if (i().R2().yf().getMode() != 17) goto L18;
        if (j().Eb(IAudioInnerPkModulePresenter.class) == false) goto L18;
        return ((IAudioInnerPkModulePresenter) j().getPresenter(IAudioInnerPkModulePresenter.class)).nf();
    L18:
        if (j().Eb(IVideoLinkMicPresenter.class) == true) goto L20;
    L27:
        return 0;
    L20:
        if (((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).pf() == false) goto L24;
        return 1;
    L24:
        if (((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).mf() == false) goto L27;
        return 2;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void m1(String r8, long r9, long r11) {
        if (j().isDestroy() == false) goto L5;
        return;
    L5:
        ((BottomPresenter) j().getPresenter(BottomPresenter.class)).oi(r8, r9, r11);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public /* synthetic */ boolean n() {
        return com.yy.hiyo.wallet.base.revenue.gift.event.c.p(this);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.e o() {
        return com.yy.hiyo.wallet.base.revenue.gift.event.c.g(this);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public Pair<List<Long>, List<Long>> p() {
        if (j().isDestroy() == false) goto L5;
        return null;
    L5:
        if (l() == 17) goto L7;
        return null;
    L7:
        if (j().Eb(IAudioInnerPkModulePresenter.class) == true) goto L9;
        return null;
    L9:
        return ((IAudioInnerPkModulePresenter) j().getPresenter(IAudioInnerPkModulePresenter.class)).pf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public String q() {
        return (String) i().v().getExtra("JOIN_SESSION", "");
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int r() {
        if (j().isDestroy() == false) goto L6;
        return 0;
    L6:
        if (i().R2().yf().getMode() != 16) goto L12;
        if (j().Eb(IAudioPkModulePresenter.class) == false) goto L12;
        return ((IAudioPkModulePresenter) j().getPresenter(IAudioPkModulePresenter.class)).kf();
    L12:
        if (i().R2().yf().getMode() != 17) goto L18;
        if (j().Eb(IAudioInnerPkModulePresenter.class) == false) goto L18;
        return ((IAudioInnerPkModulePresenter) j().getPresenter(IAudioInnerPkModulePresenter.class)).kf();
    L18:
        if (j().Eb(IVideoLinkMicPresenter.class) == true) goto L20;
        return 0;
    L20:
        return ((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).jf();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void s() {
        if (j().isDestroy() == false) goto L5;
        return;
    L5:
        ((BottomPresenter) j().getPresenter(BottomPresenter.class)).Mg();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public String t() {
        ChannelDetailInfo r0 = i().x().a1();
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.extInfo.giftTransToken;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public int u() {
        ChannelPluginData r0 = i().R2().yf();
        if (r0.mode == 14) goto L5;
        return 0;
    L5:
        if (r0.isVideoMode() == false) goto L7;
        return 2;
    L7:
        return 1;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean v() {
        if (j().isDestroy() == false) goto L7;
        return false;
    L7:
        return ((QuickGiftMenuPresenter) j().getPresenter(QuickGiftMenuPresenter.class)).Df();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public boolean w() {
        if (j().isDestroy() == false) goto L5;
        return false;
    L5:
        if (j().Eb(IVideoLinkMicPresenter.class) == true) goto L7;
        return false;
    L7:
        if (((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).nf() == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void x(com.yy.weight.reddot.a r3) {
        if (j().isDestroy() == false) goto L5;
        return;
    L5:
        ((BottomPresenter) j().getPresenter(BottomPresenter.class)).Kf(r3);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public void y(com.yy.appbase.roomfloat.a r3) {
        if (j().isDestroy() == false) goto L5;
        return;
    L5:
        ((RoomFloatPresenter) j().getPresenter(RoomFloatPresenter.class)).jf(r3, false);
    }

    @Override // com.yy.hiyo.wallet.base.revenue.gift.event.d
    public long z() {
        if (j().isDestroy() == false) goto L6;
        return 0;
    L6:
        if (i().R2().yf().getMode() != 16) goto L10;
        return ((IAudioPkModulePresenter) j().getPresenter(IAudioPkModulePresenter.class)).lf();
    L10:
        if (i().R2().yf().getMode() != 17) goto L14;
        return ((IAudioInnerPkModulePresenter) j().getPresenter(IAudioInnerPkModulePresenter.class)).lf();
    L14:
        if (j().Eb(IVideoLinkMicPresenter.class) == true) goto L16;
        return 0;
    L16:
        return ((IVideoLinkMicPresenter) j().getPresenter(IVideoLinkMicPresenter.class)).kf();
    }
}
