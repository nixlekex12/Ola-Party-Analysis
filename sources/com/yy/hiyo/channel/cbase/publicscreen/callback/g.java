package com.yy.hiyo.channel.cbase.publicscreen.callback;

import android.graphics.Bitmap;
import android.text.Spannable;
import biz.IMMsgItem;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameFriendsBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.bean.p1;
import com.yy.hiyo.channel.base.bean.q1;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface g {
    @NotNull
    BaseImMsg A(@Nullable String r1, @Nullable String r2, long r3, int r5, @Nullable String r6, @Nullable String r7, @Nullable String r8);

    @NotNull
    PureTextMsg B(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4);

    @NotNull
    BaseImMsg C(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.revenue.gift.param.a r2, int r3, int r4, int r5, boolean r6, boolean r7);

    @Nullable
    BaseImMsg D(@NotNull String r1, @NotNull String r2, int r3, long r4);

    @NotNull
    BaseImMsg E(@Nullable String r1, int r2, int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, boolean r11, int r12, @Nullable String r13, boolean r14);

    @NotNull
    BaseImMsg F(@NotNull String r1);

    @NotNull
    BaseImMsg G(@Nullable String r1, @Nullable String r2, int r3, int r4);

    @Nullable
    BaseImMsg H(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4);

    @NotNull
    BaseImMsg I(@Nullable String r1, int r2, long r3, @NotNull TeamUpInfoBean r5);

    @NotNull
    BaseImMsg J(@NotNull String r1, @NotNull List<GroupChatClassificationData> r2, @Nullable r r3);

    @NotNull
    BaseImMsg K(@NotNull String r1, int r2, int r3);

    @NotNull
    BaseImMsg L(@Nullable String r1, int r2, @Nullable String r3);

    @NotNull
    BaseImMsg M();

    @NotNull
    BaseImMsg N(@Nullable String r1, @NotNull q1 r2, int r3);

    @NotNull
    BaseImMsg O(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4, @Nullable String r6, int r7);

    @NotNull
    BaseImMsg P(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.revenue.redpacket.room.c r2, long r3, int r5);

    @NotNull
    PureTextMsg Q(@Nullable String r1, @Nullable CharSequence r2, int r3);

    @NotNull
    BaseImMsg R(@NotNull String r1, @NotNull String r2, @Nullable String r3);

    @NotNull
    BaseImMsg S(@Nullable String r1, int r2, long r3);

    @NotNull
    BaseImMsg T(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4);

    @NotNull
    BaseImMsg U(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.revenue.redpacket.room.c r2, long r3, int r5);

    @NotNull
    BaseImMsg V(@Nullable CharSequence r1);

    @NotNull
    BaseImMsg W(@Nullable String r1, int r2, @Nullable String r3, @Nullable String r4);

    @NotNull
    BaseImMsg X(@Nullable String r1, @Nullable CharSequence r2, long r3, int r5, boolean r6);

    @NotNull
    BaseImMsg Y(@Nullable String r1, int r2, int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, boolean r11, @Nullable String r12, int r13);

    @NotNull
    BaseImMsg Z(@Nullable String r1, @NotNull String r2, long r3, int r5);

    void a(@NotNull String r1, @NotNull BaseImMsg r2);

    @NotNull
    ChallengeStateMsg a0(@Nullable String r1, int r2, long r3, @Nullable String r5, int r6, @Nullable String r7);

    @NotNull
    BaseImMsg b(@Nullable String r1, @Nullable IMMsgItem r2, @Nullable ChannelPushContent r3);

    @NotNull
    BigFaceMsg b0(@Nullable String r1, long r2, int r4, @Nullable FaceDbBean r5, boolean r6, @Nullable Bitmap r7, @Nullable String r8);

    boolean c(@Nullable IMMsgItem r1);

    @NotNull
    VideoMsg c0(@Nullable String r1, int r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, int r6, int r7, long r8);

    @NotNull
    PlanTicketMsg d(@Nullable String r1, @Nullable String r2, int r3);

    @NotNull
    PureTextMsg d0(@NotNull String r1, @NotNull String r2, int r3, long r4, @NotNull String r6, long r7);

    @NotNull
    SysTextMsg e(@Nullable String r1, @Nullable String r2);

    @NotNull
    BaseImMsg e0(@Nullable String r1, @Nullable IMMsgItem r2, @Nullable ChannelPushContent r3, boolean r4, boolean r5, boolean r6);

    @NotNull
    BaseImMsg f(@Nullable r r1);

    @NotNull
    SysTextMsg f0(@Nullable Spannable r1, boolean r2, int r3);

    @NotNull
    ImageMsg g(@Nullable String r1, int r2, @Nullable String r3, @Nullable ImageMsg.a r4, int r5);

    void g0(@Nullable String r1, int r2, @Nullable BaseImMsg r3, long r4);

    @NotNull
    BaseImMsg h(@Nullable String r1, long r2, int r4);

    @NotNull
    OutsideGameInviteMsg h0(@Nullable String r1, @Nullable String r2, int r3, @Nullable GameInfo r4, int r5);

    @NotNull
    BaseImMsg i(@Nullable String r1, @Nullable p1 r2, int r3);

    @NotNull
    BaseImMsg i0(@Nullable String r1, long r2, @Nullable String r4, @Nullable String r5);

    @NotNull
    PureTextMsg j(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4);

    @NotNull
    PureTextMsg j0(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4, @NotNull UserInfoKS r6);

    @NotNull
    BaseImMsg k();

    @NotNull
    ImageMsg k0(@Nullable String r1, @Nullable String r2, int r3, @Nullable ImageMsg.a r4);

    @NotNull
    SysTextMsg l(@Nullable CharSequence r1, int r2);

    @NotNull
    BaseImMsg l0(long r1, @NotNull String r3, @NotNull String r4);

    @NotNull
    BaseImMsg m(@Nullable String r1, @Nullable String r2, @NotNull String r3, int r4);

    @NotNull
    BaseImMsg m0(@Nullable String r1, int r2, long r3, @NotNull AssistGameFriendsBean r5);

    @NotNull
    PureTextMsg n(@Nullable String r1, @Nullable CharSequence r2, int r3, int r4);

    @NotNull
    BaseImMsg n0(@NotNull String r1, @NotNull String r2);

    @NotNull
    BaseImMsg o(@NotNull String r1, @NotNull String r2, @NotNull String r3, @NotNull String r4);

    @NotNull
    BaseImMsg o0(long r1, int r3, @NotNull String r4, int r5, @NotNull String r6);

    @NotNull
    GrabCusPacketMsg p(@Nullable String r1, @Nullable com.yy.hiyo.channel.cbase.publicscreen.msg.a r2, long r3, int r5);

    @NotNull
    BaseImMsg p0(@Nullable String r1, @Nullable String r2, int r3, long r4);

    @NotNull
    SwitchLBSMsg q(@Nullable String r1, @Nullable String r2);

    @NotNull
    BaseImMsg q0(@Nullable String r1, int r2, long r3, @NotNull TeamUpGameInfoBean r5);

    @NotNull
    BaseImMsg r(long r1, @NotNull String r3, @NotNull String r4, boolean r5, @NotNull String r6);

    @NotNull
    BaseImMsg r0(@Nullable String r1, int r2, long r3, @NotNull TeamUpGameFriendsBean r5);

    @NotNull
    BaseImMsg s(@NotNull String r1, @NotNull List<? extends com.yy.appbase.invite.a> r2, @Nullable r r3);

    @NotNull
    BaseImMsg s0(@Nullable String r1, int r2, int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, boolean r11, int r12, @Nullable String r13, boolean r14, @Nullable String r15, @Nullable String r16);

    @NotNull
    BaseImMsg t(@Nullable String r1, @Nullable String r2, int r3, int r4, int r5);

    @NotNull
    BaseImMsg t0(@NotNull String r1);

    @NotNull
    BaseImMsg u(long r1, @NotNull String r3, @NotNull String r4);

    @NotNull
    BaseImMsg u0(@Nullable String r1, @Nullable String r2, long r3, int r5);

    @NotNull
    BaseImMsg v(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, int r5, int r6, int r7, int r8);

    @NotNull
    String w();

    @NotNull
    BaseImMsg x(@NotNull String r1, @NotNull String r2, @NotNull String r3, @Nullable String r4);

    @NotNull
    SysTextMsg y(@Nullable String r1);

    @NotNull
    BaseImMsg z(@Nullable String r1, int r2, @Nullable ShareLinkBean r3);
}
