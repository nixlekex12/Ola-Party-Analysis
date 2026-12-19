package com.yy.hiyo.component.publicscreen;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.EnvSettingType;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.invite.InviteFriendKvoData;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.d6;
import com.yy.appbase.unifyconfig.config.e8;
import com.yy.appbase.unifyconfig.config.ec;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCallMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.JoinInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.LinkTagGuideMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TextImageMsg;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.component.bigface.FacePresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.bottombar.quickanswer.QuickAnswerManager;
import com.yy.hiyo.channel.component.categorysettingguide.CategorySettingGuidePresenter;
import com.yy.hiyo.channel.component.categorysettingguide.CategoryStatusKvoData;
import com.yy.hiyo.channel.component.extbiz.CommonBizPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyGroupPresenter;
import com.yy.hiyo.channel.component.interactivegame.AbsInteractiveGamePresenter;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.component.mention.MentionDataManager;
import com.yy.hiyo.channel.component.profile.honor.HonorPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.tag.LinkTagPresenter;
import com.yy.hiyo.channel.component.teamup.startgame.StartGamePresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengePresenter;
import com.yy.hiyo.channel.component.updatetip.UpdateTipPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.bean.MedalConfig;
import com.yy.hiyo.component.publicscreen.msg.BubbleMessage;
import com.yy.hiyo.component.publicscreen.msg.GameMatchMsg;
import com.yy.hiyo.component.publicscreen.msg.GiftMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetEmojiListMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetHelloMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelInviteMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelState;
import com.yy.hiyo.component.publicscreen.msg.RequestPermissionMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBbsCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBigCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareSmallCardMsg;
import com.yy.hiyo.component.publicscreen.msg.VoiceMsg;
import com.yy.hiyo.component.publicscreen.publicscreen.PublicScreenTranslatePresenter;
import com.yy.hiyo.component.publicscreen.reply.guide.ReplyGuidePresenter;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.YYPlaceHolderView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import net.ihago.im.srv.emoji.ECode;
import net.ihago.im.srv.emoji.FavorItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public abstract class PublicScreenPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.publicscreen.callback.j, com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final b z = null;

    @NotNull
    private final MedalConfig h;

    @Nullable
    private PublicScreenView i;

    @Nullable
    private com.yy.hiyo.channel.base.service.v0.b j;

    @Nullable
    private com.yy.hiyo.im.view.d k;

    @Nullable
    private com.yy.hiyo.component.publicscreen.biz.g l;

    @Nullable
    private JoinChannelState m;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.i n;

    @NotNull
    private List<Function1<Message, Unit>> o;

    @NotNull
    private String p;
    private long q;

    @Nullable
    private WeakReference<com.yy.hiyo.channel.cbase.publicscreen.callback.h> r;

    @Nullable
    private com.yy.hiyo.channel.base.service.v0.a s;

    @NotNull
    private final PublicScreenPresenter$mMsgCallback$1 t;

    @Nullable
    private a u;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.callback.e v;

    @NotNull
    private final CopyOnWriteArraySet<WeakReference<com.yy.hiyo.channel.cbase.publicscreen.callback.k>> w;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.callback.f x;

    @NotNull
    private final Runnable y;

    public interface a {
        void a(@NotNull Runnable r1);
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements d1.k {
        final /* synthetic */ PublicScreenPresenter a;

        c(PublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onError!!! cid" + r3 + ", code:" + r4 + ", tips:" + r5 + ", e:" + r6, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r2, int r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onFailByJoinedFrozeLimit cid" + r2, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onError!!! onHaveJoinedFamily cid" + r3, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r3, @Nullable String r4, @Nullable ChannelUser r5) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel success!!! cid:" + r3 + ", applyId:" + r4 + ", user:" + r5, new Object[0]);
            if (TextUtils.isEmpty(r4) == false) goto L6;
            if (r5 == null) goto L6;
            PublicScreenPresenter r6 = this.a;
            int r7 = 3;
        L7:
            PublicScreenPresenter.Pf(r6, r7);
            return;
        L6:
            r6 = this.a;
            r7 = 6;
            goto L7
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onFailByJoinedChannelLimit cid" + r3, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onAlreadyJoined " + r3, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 3);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r2, @Nullable String r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onFailByInOwnerBlackList cid" + r2, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onJoinBanForever cid" + r3, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void p(@Nullable String r2, @NotNull JoinApplyRes r3) {
            Intrinsics.checkNotNullParameter(r3, "res");
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onFailByJoinedChannelLimit cid" + r2, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r3) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "applyJoinChannel onFailByMemberReachLimit cid:" + r3, new Object[0]);
            PublicScreenPresenter.Pf(this.a, 4);
        }
    }

    public static final class d implements com.yy.hiyo.component.publicscreen.callback.f {
        final /* synthetic */ PublicScreenPresenter a;

        d(PublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        @NotNull
        public androidx.lifecycle.n G2() {
            return ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).G2();
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        public boolean J2() {
            return this.a.Gg();
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        public int L9() {
            return this.a.jg();
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        @NotNull
        public com.yy.hiyo.component.publicscreen.theme.c V5(boolean r10) {
            return com.yy.hiyo.component.publicscreen.theme.themepack.j.a.c(com.yy.hiyo.component.publicscreen.theme.themepack.j.a, this.a.jg(), r10, this.a.Gg(), this.a.Fg(), this.a.Ig(), false, 32, null);
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        public void Wd(@NotNull int[] r3) {
            Intrinsics.checkNotNullParameter(r3, "location");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            Iterator r0 = PublicScreenPresenter.Bf(this.a).iterator();
        L7:
            if (r0.hasNext() == false) goto L11;
            com.yy.hiyo.channel.cbase.publicscreen.callback.k r1 = (com.yy.hiyo.channel.cbase.publicscreen.callback.k) ((WeakReference) r0.next()).get();
            if (r1 == null) goto L7;
            r1.a(r3);
            goto L7
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        @NotNull
        public Map<String, Object> getExtendInfo() {
            HashMap r0 = new HashMap();
            r0.put("isSameCity", Boolean.valueOf(this.a.Ze().baseInfo.isSameCity));
            return r0;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        @NotNull
        public com.yy.hiyo.component.publicscreen.callback.e pe() {
            return PublicScreenPresenter.Af(this.a);
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.f
        public void v0(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
            Intrinsics.checkNotNullParameter(r2, "layout");
            this.a.Rg(r2);
        }
    }

    public static final class e implements com.yy.base.callback.a<List<r>> {
        final /* synthetic */ String a;
        final /* synthetic */ PublicScreenPresenter b;

        e(String r1, PublicScreenPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<r> r4) {
            if (r4 == null) goto L9;
            Iterator<r> r5 = r4.iterator();
        L5:
            if (r5.hasNext() == false) goto L15;
            r r0 = r5.next();
            if (Intrinsics.c(r0.g, this.a) == false) goto L5;
            PublicScreenPresenter.Jf(this.b, r0);
            goto L5
        L15:
            return;
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(List<r> r1) {
            a(r1);
        }
    }

    public static final class f implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ PublicScreenPresenter a;
        final /* synthetic */ SwitchLBSMsg b;

        f(PublicScreenPresenter r1, SwitchLBSMsg r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            com.yy.base.logger.m.l("PublicScreenPresenter", "lbsSwitchClick onPermissionDenied", new Object[0]);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r10) {
            Intrinsics.checkNotNullParameter(r10, "permission");
            com.yy.location.e r11 = com.yy.location.d.f(true);
            com.yy.base.logger.m.l("PublicScreenPresenter", "locationInfo: " + r11, new Object[0]);
            if (r11 == null) goto L6;
            PublicScreenPresenter.Of(this.a, this.b, r11.f(), r11.e());
            return;
        }
    }

    public static final class g implements com.yy.appbase.service.m {
        final /* synthetic */ PublicScreenPresenter a;

        g(PublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.m
        public void onError(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "errorMsg");
            com.yy.base.logger.m.l("CustomEmoji", " createEmoji failed,errod cod:" + r3 + " msg:" + r4, new Object[0]);
            PublicScreenPresenter.Df(this.a, r3);
        }

        @Override // com.yy.appbase.service.m
        public void onSuccess(@NotNull List<FavorItem> r3) {
            Intrinsics.checkNotNullParameter(r3, "createItem");
            com.yy.base.logger.m.l("CustomEmoji", " createEmoji success,url:" + r3, new Object[0]);
        }
    }

    public static final class h implements com.yy.hiyo.channel.base.service.v0.b {
        final /* synthetic */ PublicScreenPresenter a;

        public static final class a implements Runnable {

            @NotNull
            private BaseImMsg a;
            final /* synthetic */ PublicScreenPresenter b;

            a(BaseImMsg r1, PublicScreenPresenter r2) {
                this.b = r2;
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.pg().k(this.a, true);
            }
        }

        public static final class b implements Runnable {
            final /* synthetic */ BaseImMsg a;
            final /* synthetic */ PublicScreenPresenter b;

            b(BaseImMsg r1, PublicScreenPresenter r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseImMsg r0 = this.a;
                if ((r0 instanceof SysTextMsg) == true) goto L5;
            L8:
                this.b.pg().k(this.a, true);
                return;
            L5:
                if (((SysTextMsg) r0).getType() != 1) goto L8;
                if (this.b.jg() == 1) goto L8;
            }
        }

        h(PublicScreenPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ boolean a(String r0, BaseImMsg r1, int r2, BaseImMsg r3, int r4) {
            return b(r0, r1, r2, r3, r4);
        }

        private static final boolean b(String r0, BaseImMsg r1, int r2, BaseImMsg r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "$baseImMsg");
            Intrinsics.e(r3);
            if (Intrinsics.c(r0, r3.getCseq()) == false) goto L6;
            r3.onUpdate(r1);
            r3.setMsgState(r2);
            return true;
        L6:
            return false;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void Hb(@NotNull BaseImMsg r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, "baseImMsg");
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("PublicScreenPresenter", "onMsgSendErrored, msgId:%s errorType:%d, msg:%s", new Object[]{r5.getMsgId(), Long.valueOf(r6), r5});
            if (r6 != 1000) goto L7;
            FragmentActivity r7 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            int r9 = R.string.tips_baned_send_msg;
        L5:
            ToastUtils.k(r7, r9, 0);
            return;
        L7:
            if (r6 != 1003) goto L10;
            r7 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            r9 = R.string.tips_send_too_fast;
            goto L5
        L10:
            if (r6 != 1004) goto L13;
            r7 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            r9 = R.string.tips_too_many_people;
            goto L5
        L13:
            if (r6 != 1005) goto L16;
            r7 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            r9 = R.string.tips_baned_role;
            goto L5
        L16:
            if (r6 != 1006) goto L19;
            r7 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            r9 = R.string.tips_baned_words;
            goto L5
        L19:
            if (r6 != 1308) goto L21;
        L26:
            ToastUtils.q(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), r8, 0);
            return;
        L21:
            if (r6 == 1309) goto L26;
            if (r6 == 1968) goto L29;
            r7 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
            r9 = R.string.tips_send_message_failed;
            goto L5
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void He(@Nullable BaseImMsg r3, @Nullable BaseImMsg r4, int r5) {
            com.yy.base.logger.m.l("PublicScreenPresenter", "onMsgReplaced, originMsg:%s, replace;%s, reason:%s", new Object[]{r3, r4, Integer.valueOf(r5)});
            if (r3 == null) goto L7;
            if (r4 == null) goto L8;
            this.a.pg().K(r3, r4);
            return;
        L8:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void S(boolean r1) {
            w0.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
            return w0.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void W(@NotNull final BaseImMsg r6, final int r7) {
            Intrinsics.checkNotNullParameter(r6, "baseImMsg");
            com.yy.base.logger.m.l("PublicScreenPresenter", "onMsgStatuChanged msg:%s, matchState:%d", new Object[]{r6, Integer.valueOf(r7)});
            if (r7 != 1) goto L6;
            this.a.Sg(r6);
        L6:
            if (this.a.isDestroyed() == false) goto L9;
            com.yy.base.logger.m.d("PublicScreenPresenter", "onMsgStatuChanged isDestroyed!!!", new Object[0]);
            return;
        L9:
            final String r0 = r6.getCseq();
            if (p1.E(r0) == false) goto L13;
            com.yy.base.logger.m.d("PublicScreenPresenter", "onMsgStatuChanged error!!! target cseq empty!!!", new Object[0]);
            return;
        L13:
            this.a.pg().G(new y(r0, r6, r7));
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void af(String r1, long r2) {
            w0.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void lg(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MSGID);
            com.yy.base.logger.m.l("PublicScreenPresenter", "onDeleteMsg cid:%s, msgId:%s", new Object[]{r3, r4});
            this.a.pg().w(r4);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public boolean y(int r2) {
            return this.a.Kg(r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void ye(@NotNull BaseImMsg r11) {
            Intrinsics.checkNotNullParameter(r11, "section");
            PublicScreenPresenter r0 = this.a;
            String r1 = r11.getCid();
            Intrinsics.checkNotNullExpressionValue(r1, "section.cid");
            if (PublicScreenPresenter.uf(r0, r1, "onReceiveMsg") == true) goto L5;
            return;
        L5:
            MentionDataManager.INSTANCE.addData(com.yy.hiyo.channel.component.mention.bean.a.b(r11));
            com.yy.base.logger.m.l("PublicScreenPresenter", "onReceiveMsg :%s", new Object[]{r11});
            if ((r11 instanceof GameLobbyMatchStateMsg) == false) goto L13;
            GameLobbyMatchStateMsg r2 = (GameLobbyMatchStateMsg) r11;
            if (r2.getMatchState() != 4) goto L13;
            if (r2.getFrom() != com.yy.appbase.account.b.n()) goto L13;
            Runnable r3 = new a(r11, this.a);
        L15:
            com.yy.base.taskexecutor.u.X(r3, 200);
            return;
        L13:
            if ((r11 instanceof SysTextMsg) == false) goto L17;
            r3 = new b(r11, this.a);
            goto L15
        L17:
            if (this.a.jg() != 1) goto L21;
            this.a.pg().k(r11, true);
            if (this.a.isDestroyed() == true) goto L31;
            ((ReplyGuidePresenter) this.a.getPresenter(ReplyGuidePresenter.class)).lf(r11);
            return;
        L31:
            return;
        L21:
            List<MsgSection> r4 = r11.getSections();
            Intrinsics.checkNotNullExpressionValue(r4, "section.sections");
            if ((!r4.isEmpty()) == true) goto L24;
        L28:
            this.a.pg().k(r11, true);
            return;
        L24:
            if (r11.getSections().get(0).getType() != IMSecType.IST_SET_ROLE.getValue()) goto L26;
        L27:
            com.yy.base.logger.m.l("PublicScreenPresenter", "onReceiveMsg voice room, hide setRole or join apply", new Object[0]);
            return;
        L26:
            if (r11.getSections().get(0).getType() != IMSecType.IST_JOIN_APPLY.getValue()) goto L28;
            goto L27
        }
    }

    public static final class i implements d1.f {
        final /* synthetic */ com.yy.base.callback.a<Integer> a;
        final /* synthetic */ PublicScreenPresenter b;

        i(com.yy.base.callback.a<Integer> r1, PublicScreenPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.callback.a<Integer> r5 = this.a;
            d1 r6 = this.b.getChannel().q().t3();
            if (r6 == null) goto L5;
            int r7 = r6.d4();
        L6:
            r5.onResponse(Integer.valueOf(r7));
            return;
        L5:
            r7 = 1;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r1, int r2) {
            if (r2 <= 5) goto L5;
            r2 = 5;
        L5:
            this.a.onResponse(Integer.valueOf(r2));
        }
    }

    public static final class j implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ PublicScreenPresenter a;

        j(PublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            if (Intrinsics.c(Boolean.TRUE, this.a.isDestroyData().f()) == true) goto L5;
            PublicScreenPresenter.Ff(this.a);
        L5:
            com.yy.hiyo.channel.cbase.context.pagelifecycle.c r0 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).E5();
            if (r0 == null) goto L9;
            r0.t6(this);
            return;
        }
    }

    public static final class k implements com.yy.hiyo.channel.component.invite.callback.b {
        final /* synthetic */ InviteFriendKvoData a;
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h b;

        k(InviteFriendKvoData r1, com.yy.framework.core.ui.dialog.frame.h r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.invite.callback.b
        public void a(int r1) {
            this.b.a();
        }

        @Override // com.yy.hiyo.channel.component.invite.callback.b
        public void onSuccess() {
            if (this.a.getInviteState() != 1) goto L5;
            InviteFriendKvoData r0 = this.a;
            int r1 = 2;
        L6:
            r0.setInviteState(r1);
            com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "send_message").p(RemoteMessageConst.MSGTYPE, "14");
            com.yy.appbase.invite.a r3 = this.a.getInviteFriendData();
            if (r3 == null) goto L11;
            com.yy.appbase.kvo.a r4 = r3.a;
            if (r4 == null) goto L11;
            Long r5 = Long.valueOf(r4.i());
        L12:
            com.yy.yylite.commonbase.hiido.i.O(r2.p("act_uid", String.valueOf(r5)));
            this.b.a();
            return;
        L11:
            r5 = null;
            goto L12
        L5:
            r0 = this.a;
            r1 = 4;
            goto L6
        }
    }

    public static final class l implements com.yy.hiyo.component.publicscreen.callback.e {
        final /* synthetic */ PublicScreenPresenter a;

        public static final class a implements d1.a {
            final /* synthetic */ JoinChannelInviteMsg a;
            final /* synthetic */ String b;
            final /* synthetic */ boolean c;

            a(JoinChannelInviteMsg r1, String r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onError:sid:" + this.b + ", cid:" + r3 + ", errorCode:" + r4 + "errorTips:" + r5 + ", e:" + r6, new Object[0]);
                ToastUtils.l(com.yy.base.g.b, R.string.tips_join_channel_failed);
                this.a.setClickState(0);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void b(@Nullable String r4, int r5) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onFailByJoinedFrozeLimit:" + r4 + ", leftFrozeTime:" + r5, new Object[0]);
                this.a.setClickState(4);
                int r6 = (int) s1.d.a((long) r5);
                if (r6 > 0) goto L5;
                r6 = 1;
            L5:
                ToastUtils.q(com.yy.base.g.b, x0.l(R.string.tips_join_family_froze, new Object[]{Integer.valueOf(r6)}), 0);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void c(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onAlreadyJoined cid:" + r3 + ",inviteId:" + r4, new Object[0]);
                this.a.setClickState(3);
                ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_has_join);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void d(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void e(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onFailByJoinedChannelLimit cid:" + r3 + ",inviteId:" + r4, new Object[0]);
                this.a.setClickState(4);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void f(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void g(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void h(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void i(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onFailByMemberReachLimitcid:" + r3 + ",inviteId:" + r4, new Object[0]);
                this.a.setClickState(4);
                ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_join_failed_by_counts_limit);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void j(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void l(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void m(@Nullable String r3, @Nullable ChannelUser r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onSuccess:sid:" + this.b + ", cid:" + r3 + ", user:" + r4, new Object[0]);
                JoinChannelInviteMsg r5 = this.a;
                if (this.c == false) goto L5;
                ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_has_join);
                int r6 = 3;
            L6:
                r5.setClickState(r6);
                return;
            L5:
                r6 = 2;
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.d1.a
            public void n(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg onInviteAlreadyInvalidError: sid:" + this.b + ", cid:" + r3 + ", inviteId:" + r4, new Object[0]);
                this.a.setClickState(4);
            }
        }

        public static final class b implements d1.l {
            final /* synthetic */ PublicScreenPresenter a;
            final /* synthetic */ JoinChannelInviteMsg b;
            final /* synthetic */ boolean c;

            b(PublicScreenPresenter r1, JoinChannelInviteMsg r2, boolean r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onError cid:" + r3 + ", errorCode:" + r4 + ", errorTips " + r5 + ", e:" + r6, new Object[0]);
                this.b.setClickState(0);
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_join_net_error);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void b(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onApplyAlreadyInvalidError cid:" + r3 + ", applyId:" + r4, new Object[0]);
                this.b.setClickState(4);
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_notice_already_changed);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void c(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onAlreadyJoined cid:" + r3 + ", applyId:" + r4, new Object[0]);
                this.b.setClickState(3);
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_notice_still_in_channel);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void d(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void e(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onFailByJoinedChannelLimit cid:" + r3 + ", applyId:" + r4, new Object[0]);
                this.b.setClickState(4);
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_other_join_count_limit);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void f(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void g(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void h(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void i(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onFailByMemberReachLimit:" + r3 + ", applyId:" + r4, new Object[0]);
                this.b.setClickState(4);
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_members_reach_limit);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void j(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void k(@Nullable String r3, @Nullable String r4, @Nullable ChannelUser r5) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onSuccess cid:" + r3 + ", applyId:" + r4 + ", user:" + r5, new Object[0]);
                JoinChannelInviteMsg r6 = this.b;
                if (this.c == false) goto L5;
                int r7 = 3;
            L6:
                r6.setClickState(r7);
                FragmentActivity r8 = ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext();
                if (this.c == false) goto L9;
                int r9 = R.string.tips_channel_notice_status_agreeed;
            L10:
                ToastUtils.l(r8, r9);
                return;
            L9:
                r9 = R.string.tips_channel_notice_status_rejected;
                goto L10
            L5:
                r7 = 2;
                goto L6
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void l(@Nullable String r1, long r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void m(@Nullable String r1, long r2) {
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_already_in_other_family);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.l
            public void n(@Nullable String r3, @Nullable String r4) {
                com.yy.base.logger.m.l("PublicScreenPresenter", "joinApprove onNoPermissionError cid:" + r3 + ", applyId:" + r4, new Object[0]);
                this.b.setClickState(4);
                ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_no_permission);
            }
        }

        public static final class c implements com.yy.appbase.service.callback.t {
            final /* synthetic */ PublicScreenPresenter a;

            c(PublicScreenPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<UserInfoKS> r5) {
                Intrinsics.checkNotNullParameter(r5, "userInfoList");
                com.yy.base.logger.m.l("PublicScreenPresenter", "onUISuccess", new Object[0]);
                if ((!r5.isEmpty()) == false) goto L6;
                PublicScreenPresenter.Nf(this.a, r5.get(0));
                return;
            }
        }

        public static final class d implements d1.k {
            final /* synthetic */ JoinInviteMsg a;

            d(JoinInviteMsg r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.d("PublicScreenPresenter", "applyJoin error, code=" + r2 + ", msg=" + r3, new Object[0]);
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void b(@Nullable String r1, int r2) {
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void c(@Nullable String r3) {
                com.yy.base.logger.m.d("PublicScreenPresenter", "applyJoin error applyCId=" + r3, new Object[0]);
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void k(@Nullable String r2, @Nullable String r3, @Nullable ChannelUser r4) {
                this.a.setInviteStatus(2);
                if (r3 != null) goto L5;
            L8:
                boolean r5 = true;
            L9:
                if (r5 == false) goto L12;
                if (r4 == null) goto L12;
                com.yy.hiyo.channel.cbase.channelhiido.a r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
                String r7 = "1";
            L13:
                r6.n2(r7);
                return;
            L12:
                r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
                r7 = "2";
                goto L13
            L5:
                if (r3.length() == 0) goto L8;
                r5 = false;
                goto L9
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void l(@Nullable String r2) {
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void m(@Nullable String r2) {
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void n(@Nullable String r1, @Nullable String r2) {
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void o(@Nullable String r2) {
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void p(@Nullable String r1, @NotNull JoinApplyRes r2) {
                Intrinsics.checkNotNullParameter(r2, "res");
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }

            @Override // com.yy.hiyo.channel.base.service.d1.k
            public void q(@Nullable String r2) {
                com.yy.hiyo.channel.cbase.channelhiido.a.a.n2("3");
            }
        }

        l(PublicScreenPresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void d(PublicScreenPresenter r0, long r1) {
            l(r0, r1);
        }

        public static /* synthetic */ void e(l r0, Message r1) {
            k(r0, r1);
        }

        public static /* synthetic */ void f(PublicScreenPresenter r0, long r1) {
            n(r0, r1);
        }

        public static /* synthetic */ void g(PublicScreenPresenter r0, long r1) {
            j(r0, r1);
        }

        public static /* synthetic */ void h(long r0) {
            m(r0);
        }

        private final void i(Message r5, boolean r6) {
            Object r7 = r5.obj;
            if ((r7 instanceof JoinChannelInviteMsg) == false) goto L23;
            Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.JoinChannelInviteMsg");
            JoinChannelInviteMsg r8 = (JoinChannelInviteMsg) r7;
            r8.setClickState(1);
            String r0 = r8.getSetId();
            com.yy.base.logger.m.l("PublicScreenPresenter", "dealWithJoinInviteMsg ,sid:" + r0 + ", accept:" + r6 + ", approveData:" + r8.getJoinApprove(), new Object[0]);
            String r2 = "2";
            if (p1.G(r0) == false) goto L10;
            if (r6 == false) goto L8;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.C2("2");
        L8:
            this.a.getChannel().t3().Hd(r0, r6, new a(r8, r0, r6));
            return;
        L10:
            if (r8.getJoinApprove() == null) goto L25;
            com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (r6 == false) goto L14;
            r2 = "1";
        L14:
            r1.m2(r2);
            if (r6 == false) goto L17;
            r1.C2("4");
        L17:
            com.yy.hiyo.channel.base.bean.n0 r3 = r8.getJoinApprove();
            if (r3 == null) goto L21;
            r3.b = r6;
        L21:
            this.a.getChannel().t3().t5(r8.getJoinApprove(), new b(this.a, r8, r6));
            return;
        L25:
            return;
        }

        private static final void j(PublicScreenPresenter r7, long r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            if (r7.getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
            String r0 = "3";
        L9:
            RoomTrack r1 = RoomTrack.INSTANCE;
            String r2 = r7.getChannel().e();
            r1.onInviteFriendClick(r2, r0, String.valueOf(r8), "8", 1);
            return;
        L5:
            if (PublicScreenPresenter.If(r7) == false) goto L7;
            r0 = "1";
            goto L9
        L7:
            r0 = "2";
            goto L9
        }

        private static final void k(l r1, Message r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.b(r2);
        }

        private static final void l(PublicScreenPresenter r0, long r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            com.yy.hiyo.channel.cbase.channelhiido.a.a.T3(r0.e());
            com.yy.base.logger.m.l("PublicScreenPresenter", "share channel succuss!!", new Object[0]);
        }

        private static final void m(long r0) {
        }

        private static final void n(PublicScreenPresenter r7, long r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            if (r7.getChannel().T2().Fa(com.yy.appbase.account.b.n()) == true) goto L5;
            String r0 = "3";
        L9:
            RoomTrack r1 = RoomTrack.INSTANCE;
            String r2 = r7.getChannel().e();
            r1.onInviteFriendClick(r2, r0, String.valueOf(r8), "8", 2);
            return;
        L5:
            if (PublicScreenPresenter.If(r7) == false) goto L7;
            r0 = "1";
            goto L9
        L7:
            r0 = "2";
            goto L9
        }

        private final void o(Message r2) {
            Object r3 = r2.obj;
            if ((r3 instanceof JoinChannelInviteMsg) == false) goto L10;
            Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.JoinChannelInviteMsg");
            if (p1.G(((JoinChannelInviteMsg) r3).getSetId()) == false) goto L7;
            com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            String r0 = "2";
        L8:
            r4.E2(r0);
            return;
        L7:
            r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            r0 = "4";
            goto L8
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.e
        public void a(@Nullable BaseImMsg r2, int r3) {
            PublicScreenView r0 = PublicScreenPresenter.yf(this.a);
            if (r0 == null) goto L6;
            r0.n1(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.e
        public boolean b(@Nullable final Message r22) {
            if (com.yy.base.env.l.E() == false) goto L13;
            StringBuilder r8 = new StringBuilder();
            r8.append("onAction what:");
            if (r22 == null) goto L7;
            Integer r12 = Integer.valueOf(r22.what);
        L8:
            r8.append(r12);
            r8.append(" obj:");
            if (r22 == null) goto L11;
            Object r13 = r22.obj;
        L12:
            r8.append(r13);
            com.yy.base.logger.m.l("PublicScreenPresenter", r8.toString(), new Object[0]);
            goto L13
        L11:
            r13 = null;
            goto L12
        L7:
            r12 = null;
        L13:
            if (r22 == null) goto L445;
            int r9 = r22.what;
            String r14 = "";
            if (r9 != com.yy.hiyo.channel.base.bean.a.c) goto L35;
            Object r2 = r22.obj;
            if ((r2 instanceof Bundle) == false) goto L443;
            Intrinsics.f(r2, "null cannot be cast to non-null type android.os.Bundle");
            Bundle r3 = (Bundle) r2;
            String r4 = r3.getString("localPath");
            String r5 = r3.getString("imageUrl");
            String r6 = r3.getString(RemoteMessageConst.MSGID);
            if (p1.G(r4) == false) goto L22;
            String r11 = r4;
        L24:
            Message r7 = Message.obtain();
            Bundle r10 = new Bundle();
            ArrayList<String> r15 = new ArrayList();
            ArrayList<String> r16 = new ArrayList();
            PublicScreenPresenter r17 = this.a;
            if (r6 == null) goto L28;
            r14 = r6;
        L28:
            int r18 = PublicScreenPresenter.zf(r17, r14, r15, r16);
            if (com.yy.base.utils.r.f(r15) == false) goto L31;
            r10.putString(RemoteMessageConst.Notification.URL, r4);
            r10.putString("thumbnail", r11);
        L32:
            r10.putBoolean("hide_down_load", true);
            r10.putParcelable("view_dimension", r3.getParcelable("view_dimension"));
            r10.putInt("from_entrance", 1);
            r7.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
            r7.setData(r10);
            com.yy.framework.core.v.r().v(r7);
            goto L443
        L31:
            r10.putInt("index", r18);
            r10.putStringArrayList("photo_list", r15);
            r10.putStringArrayList("thumbnail_list", r16);
            goto L32
        L22:
            if (p1.G(r5) == false) goto L33;
            r4 = r5;
            r11 = null;
            goto L24
        L33:
            return true;
        L443:
            this.a.Lg(r22);
            return PublicScreenPresenter.Kf(this.a, r22);
        L35:
            if (r9 != com.yy.hiyo.channel.base.bean.a.e) goto L40;
            InvitePresenter r19 = (InvitePresenter) this.a.getPresenter(InvitePresenter.class);
            InvitePanelFrom r20 = InvitePanelFrom.LIST_SOURCE_ONE;
            final PublicScreenPresenter r21 = this.a;
            InvitePresenter.j r23 = new z(r21);
        L37:
            r19.Tf(r20, r23);
            com.yy.yylite.commonbase.hiido.a r24 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "friend_more_rec_messages_click");
        L38:
            com.yy.yylite.commonbase.hiido.i.O(r24);
            goto L443
        L40:
            if (r9 != com.yy.hiyo.channel.base.bean.a.f) goto L45;
            if ((r22.obj instanceof List) == false) goto L443;
            com.yy.appbase.kvomodule.d r25 = com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
            Intrinsics.e(r25);
            Object r26 = r22.obj;
            Intrinsics.f(r26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Long>");
            ((com.yy.appbase.kvomodule.module.c) r25).z((List) r26, null);
            goto L443
        L45:
            if (r9 != com.yy.hiyo.channel.base.bean.a.k) goto L64;
            if (this.a.og() == null) goto L53;
            a r27 = this.a.og();
            if (r27 == null) goto L447;
            r27.a(new a0(this, r22));
            Unit r1 = Unit.a;
            return true;
        L447:
            return true;
        L53:
            int r28 = r22.arg1;
            if (r28 != 0) goto L59;
            Object r29 = r22.obj;
            if ((r29 instanceof Long) == false) goto L443;
            PublicScreenPresenter r30 = this.a;
            Intrinsics.f(r29, "null cannot be cast to non-null type kotlin.Long");
            r30.kh(((Long) r29).longValue());
            com.yy.hiyo.channel.cbase.channelhiido.a.a.m3();
            goto L443
        L59:
            if (r28 != 1) goto L443;
            Object r31 = r22.obj;
            if ((r31 instanceof r) == false) goto L443;
        L62:
            PublicScreenPresenter r32 = this.a;
            Intrinsics.f(r31, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelRobotInfo");
            PublicScreenPresenter.tf(r32, (r) r31);
            goto L443
        L64:
            if (r9 != com.yy.hiyo.channel.base.bean.a.r) goto L69;
            com.yy.hiyo.channel.base.service.l r33 = (com.yy.hiyo.channel.base.service.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.l.class);
            int r34 = r22.arg1;
            Object r35 = r22.obj;
            Intrinsics.f(r35, "null cannot be cast to non-null type kotlin.Long");
            r33.u6(r34, ((Long) r35).longValue());
            if (r22.arg2 <= 0) goto L443;
            com.yy.hiyo.channel.cbase.channelhiido.a.a.Z1(this.a.e(), r22.arg1, r22.arg2);
            goto L443
        L69:
            if (r9 != com.yy.hiyo.channel.base.bean.a.s) goto L80;
            Object r36 = r22.obj;
            if ((r36 instanceof com.yy.hiyo.channel.component.profile.fanslv.b) == false) goto L443;
            Intrinsics.f(r36, "null cannot be cast to non-null type com.yy.hiyo.channel.component.profile.fanslv.FansGroupData");
            com.yy.hiyo.channel.component.profile.fanslv.b r37 = (com.yy.hiyo.channel.component.profile.fanslv.b) r36;
            com.yy.hiyo.channel.component.profile.fanslv.a r38 = r37.b().f();
            if (r38 == null) goto L77;
            com.yy.hiyo.channel.component.profile.fanslv.a.b r39 = r38.b();
            if (r39 == null) goto L77;
            String r110 = r39.a();
        L78:
            String r40 = t1.a(r110, "uid", "" + r37.a());
            com.yy.appbase.service.c0 r41 = ServiceManagerProxy.d();
            Intrinsics.e(r41);
            ((com.yy.appbase.service.i0) r41.U(com.yy.appbase.service.i0.class)).nO(r40);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.j3(r37.a(), r37.c(), r37.e());
        L77:
            r110 = null;
            goto L78
        L80:
            if (r9 != com.yy.hiyo.channel.base.bean.a.g) goto L85;
            Object r42 = r22.obj;
            if ((r42 instanceof JoinChannelState) == false) goto L443;
            PublicScreenPresenter r43 = this.a;
            Intrinsics.f(r42, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.JoinChannelState");
            PublicScreenPresenter.rf(r43, (JoinChannelState) r42);
            goto L443
        L85:
            if (r9 != com.yy.hiyo.channel.base.bean.a.h) goto L90;
            Object r44 = r22.obj;
            if ((r44 instanceof JoinChannelState) == false) goto L443;
            PublicScreenPresenter r45 = this.a;
            Intrinsics.f(r44, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.JoinChannelState");
            PublicScreenPresenter.sf(r45, (JoinChannelState) r44);
            goto L443
        L90:
            if (r9 != com.yy.hiyo.channel.base.bean.a.l) goto L93;
            o(r22);
            goto L443
        L93:
            if (r9 != com.yy.hiyo.channel.base.bean.a.m) goto L97;
            boolean r111 = true;
        L95:
            i(r22, r111);
            goto L443
        L97:
            if (r9 != com.yy.hiyo.channel.base.bean.a.n) goto L100;
            r111 = false;
            goto L95
        L100:
            if (r9 != com.yy.hiyo.channel.base.bean.a.o) goto L103;
            PublicScreenPresenter r46 = this.a;
            Object r47 = r22.obj;
            Intrinsics.f(r47, "null cannot be cast to non-null type com.yy.hiyo.channel.publicscreen.BaseImMsg");
            r46.l0((BaseImMsg) r47);
            goto L443
        L103:
            if (r9 != com.yy.hiyo.channel.base.bean.a.i) goto L106;
            this.a.xg(r22);
            goto L443
        L106:
            if (r9 != com.yy.hiyo.channel.base.bean.a.q) goto L110;
            Object r48 = r22.obj;
            if ((r48 instanceof RequestPermissionMsg) == false) goto L443;
            Intrinsics.f(r48, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.msg.RequestPermissionMsg");
            PublicScreenPresenter.Lf(this.a, (RequestPermissionMsg) r48);
            goto L443
        L110:
            String r49 = "1";
            if (r9 != com.yy.hiyo.channel.base.bean.a.y) goto L116;
            Object r50 = r22.obj;
            if ((r50 instanceof SwitchLBSMsg) == false) goto L443;
            Intrinsics.f(r50, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg");
            PublicScreenPresenter.wf(this.a, (SwitchLBSMsg) r50);
            com.yy.hiyo.channel.cbase.channelhiido.a.a.w0(this.a.e(), "1", "1");
            goto L443
        L116:
            if (r9 != com.yy.hiyo.channel.base.bean.a.g0) goto L134;
            Object r51 = r22.obj;
            if ((r51 instanceof InviteFriendKvoData) == false) goto L443;
            Intrinsics.f(r51, "null cannot be cast to non-null type com.yy.appbase.invite.InviteFriendKvoData");
            InviteFriendKvoData r52 = (InviteFriendKvoData) r51;
            com.yy.appbase.invite.a r53 = r52.getInviteFriendData();
            if (r53 == null) goto L122;
            String r54 = r53.d;
        L124:
            if (Intrinsics.c("lastItem", r54) == false) goto L126;
            r19 = (InvitePresenter) this.a.getPresenter(InvitePresenter.class);
            r20 = InvitePanelFrom.LIST_SOURCE_FROM_MORE;
            final PublicScreenPresenter r55 = this.a;
            r23 = new b0(r55);
            goto L37
        L126:
            PublicScreenPresenter.Gf(this.a, r52);
            com.yy.yylite.commonbase.hiido.a r56 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "friend_rec_messages_click");
            com.yy.appbase.invite.a r57 = r52.getInviteFriendData();
            if (r57 == null) goto L131;
            com.yy.appbase.kvo.a r58 = r57.a;
            if (r58 == null) goto L131;
            Long r112 = Long.valueOf(r58.i());
        L132:
            r24 = r56.p("other_uid", String.valueOf(r112));
        L131:
            r112 = null;
            goto L132
        L122:
            r54 = null;
            goto L124
        L134:
            if (r9 != com.yy.hiyo.channel.base.bean.a.A) goto L139;
            Object r59 = r22.obj;
            if ((r59 instanceof GameLobbyMatchMsg) == false) goto L443;
            Intrinsics.f(r59, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg");
            GameLobbyMatchMsg r60 = (GameLobbyMatchMsg) r59;
            ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).N2(r60.getTeamId(), r60.getGid(), true, 1);
            goto L443
        L139:
            if (r9 != com.yy.hiyo.channel.base.bean.a.B) goto L144;
            Object r61 = r22.obj;
            if ((r61 instanceof GameLobbyMatchMsg) == false) goto L443;
            Intrinsics.f(r61, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg");
            GameLobbyMatchMsg r62 = (GameLobbyMatchMsg) r61;
            ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).C4(r62.getTeamId(), r62.getGid(), 1);
            goto L443
        L144:
            if (r9 != com.yy.hiyo.channel.base.bean.a.C) goto L149;
            Object r63 = r22.obj;
            if ((r63 instanceof GameLobbyMatchMsg) == false) goto L443;
            Intrinsics.f(r63, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg");
            GameLobbyMatchMsg r64 = (GameLobbyMatchMsg) r63;
            ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).Y3(r64.getOwnerUid(), r64.getTeamId(), r64.getGid(), 1, 1);
            goto L443
        L149:
            if (r9 != com.yy.hiyo.channel.base.bean.a.D) goto L152;
            ChallengePresenter r65 = (ChallengePresenter) this.a.getPresenter(ChallengePresenter.class);
            Object r66 = r22.obj;
            Intrinsics.f(r66, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg");
            r65.xf((GameChallengeMsg) r66);
            goto L443
        L152:
            if (r9 != com.yy.hiyo.channel.base.bean.a.E) goto L166;
            Object r67 = r22.obj;
            if ((r67 instanceof PureTextMsg) == false) goto L443;
            Intrinsics.f(r67, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg");
            PureTextMsg r68 = (PureTextMsg) r67;
            if (r68.getMsgType() != IMSecType.IST_CLG_ESTPICKMEHATMSG.getValue()) goto L164;
            IRevenueToolsModulePresenter r69 = (IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class);
            if (r69 == null) goto L160;
            r69.Kf();
            Unit r70 = Unit.a;
        L160:
            IRevenueToolsModulePresenter r71 = (IRevenueToolsModulePresenter) this.a.getPresenter(IRevenueToolsModulePresenter.class);
            if (r71 == null) goto L443;
            r71.vf();
        L163:
            Unit r72 = Unit.a;
            goto L443
        L164:
            PublicScreenPresenter r73 = this.a;
        L170:
            PublicScreenPresenter.bg(r73, r68, false, 2, null);
            goto L443
        L166:
            if (r9 != com.yy.hiyo.channel.base.bean.a.F) goto L172;
            Object r74 = r22.obj;
            if ((r74 instanceof PureTextMsg) == false) goto L443;
            r73 = this.a;
            Intrinsics.f(r74, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg");
            r68 = (PureTextMsg) r74;
            goto L170
        L172:
            if (r9 != com.yy.hiyo.channel.base.bean.a.G) goto L175;
            ChallengePresenter r75 = (ChallengePresenter) this.a.getPresenter(ChallengePresenter.class);
            Object r76 = r22.obj;
            Intrinsics.f(r76, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg");
            r75.Af((GameChallengeMsg) r76);
            goto L443
        L175:
            if (r9 != com.yy.hiyo.channel.base.bean.a.H) goto L183;
            com.yy.appbase.service.c0 r77 = ServiceManagerProxy.d();
            if (r77 == null) goto L181;
            com.yy.appbase.service.h0 r78 = (com.yy.appbase.service.h0) r77.U(com.yy.appbase.service.h0.class);
            if (r78 == null) goto L181;
            r78.sw(UriProvider.m1(this.a.e()), "");
            Unit r79 = Unit.a;
        L181:
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.j(this.a.e(), this.a.getChannel().t3().d4(), 3);
            goto L443
        L183:
            if (r9 != com.yy.hiyo.channel.base.bean.a.u) goto L186;
        L184:
            boolean r80 = true;
        L189:
            if (r80 == false) goto L192;
        L190:
            boolean r81 = true;
        L195:
            if (r81 == false) goto L198;
            LinkTagPresenter r82 = (LinkTagPresenter) this.a.getPresenter(LinkTagPresenter.class);
            Object r83 = r22.obj;
            Intrinsics.f(r83, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.LinkTagGuideMsg");
            r82.qf(r9, (LinkTagGuideMsg) r83);
            goto L443
        L198:
            if (r9 != com.yy.hiyo.channel.base.bean.a.x) goto L206;
            Object r84 = r22.obj;
            if ((r84 instanceof String) == false) goto L202;
            String r113 = (String) r84;
        L203:
            if (r113 == null) goto L443;
            ((LinkTagPresenter) this.a.getPresenter(LinkTagPresenter.class)).rf(r113);
            goto L163
        L202:
            r113 = null;
            goto L203
        L206:
            if (r9 != com.yy.hiyo.channel.base.bean.a.I) goto L218;
            Object r85 = r22.obj;
            if ((r85 instanceof String) == false) goto L210;
            String r114 = (String) r85;
        L211:
            if (r114 == null) goto L443;
            com.yy.appbase.service.c0 r86 = ServiceManagerProxy.d();
            if (r86 == null) goto L443;
            com.yy.appbase.service.h0 r87 = (com.yy.appbase.service.h0) r86.U(com.yy.appbase.service.h0.class);
            if (r87 == null) goto L443;
            r87.sw(r114, "");
            goto L163
        L210:
            r114 = null;
            goto L211
        L218:
            if (r9 != com.yy.hiyo.channel.base.bean.a.f926J) goto L221;
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).ti();
            goto L443
        L221:
            if (r9 != com.yy.hiyo.channel.base.bean.a.K) goto L229;
            Object r88 = r22.obj;
            if ((r88 instanceof GroupGreetHelloMsg) == false) goto L225;
            GroupGreetHelloMsg r115 = (GroupGreetHelloMsg) r88;
        L226:
            if (r115 == null) goto L443;
            PublicScreenPresenter r89 = this.a;
            ((BottomPresenter) r89.getPresenter(BottomPresenter.class)).pi(r89.e(), '@' + r115.nickName, true, r115.nickName, r115.memberUid);
            goto L443
        L225:
            r115 = null;
            goto L226
        L229:
            if (r9 != com.yy.hiyo.channel.base.bean.a.L) goto L237;
            Object r90 = r22.obj;
            if ((r90 instanceof GroupGreetEmojiListMsg) == false) goto L233;
            GroupGreetEmojiListMsg r116 = (GroupGreetEmojiListMsg) r90;
        L234:
            if (r116 == null) goto L443;
            this.a.l0(r116);
            goto L443
        L233:
            r116 = null;
            goto L234
        L237:
            if (r9 != com.yy.hiyo.channel.base.bean.a.M) goto L242;
            if ((r22.obj instanceof String) == false) goto L443;
            FavorItem.Builder r91 = new FavorItem.Builder();
            Object r92 = r22.obj;
            Intrinsics.f(r92, "null cannot be cast to non-null type kotlin.String");
            FavorItem r93 = r91.url((String) r92).build();
            Intrinsics.checkNotNullExpressionValue(r93, "Builder()\n              …                 .build()");
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).Nh(r93);
            goto L443
        L242:
            if (r9 != com.yy.hiyo.channel.base.bean.a.N) goto L252;
            Object r94 = r22.obj;
            if ((r94 instanceof JoinInviteMsg) == false) goto L246;
            JoinInviteMsg r117 = (JoinInviteMsg) r94;
        L247:
            if (r117 == null) goto L443;
            d1 r95 = this.a.getChannel().q().t3();
            if (r95 == null) goto L443;
            r95.kg("70", new d(r117));
            goto L163
        L246:
            r117 = null;
            goto L247
        L252:
            if (r9 != com.yy.hiyo.channel.base.bean.a.P) goto L268;
            Object r96 = r22.obj;
            if ((r96 instanceof ShareSmallCardMsg) == false) goto L256;
            ShareSmallCardMsg r118 = (ShareSmallCardMsg) r96;
        L257:
            if (r118 == null) goto L443;
            PublicScreenPresenter r97 = this.a;
            if (Intrinsics.c(r118.getId(), r97.e()) == false) goto L261;
        L260:
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) r97.getMvpContext()).getContext(), R.string.tips_already_in_base_channel);
            goto L163
        L261:
            String r98 = t1.a(r118.getJumpUrl(), "backRoomId", r97.e());
            Intrinsics.checkNotNullExpressionValue(r98, "addParam(it.jumpUrl, Lin….BACK_ROOM_ID, channelId)");
            r118.setJumpUrl(r98);
            com.yy.appbase.service.c0 r99 = ServiceManagerProxy.c();
            if (r99 == null) goto L443;
            com.yy.appbase.service.i0 r100 = (com.yy.appbase.service.i0) r99.U(com.yy.appbase.service.i0.class);
            if (r100 == null) goto L443;
            String r101 = r118.getJumpUrl();
        L266:
            r100.nO(r101);
            goto L443
        L256:
            r118 = null;
            goto L257
        L268:
            if (r9 != com.yy.hiyo.channel.base.bean.a.R) goto L283;
            Object r102 = r22.obj;
            if ((r102 instanceof ShareBbsCardMsg) == false) goto L272;
            ShareBbsCardMsg r119 = (ShareBbsCardMsg) r102;
        L273:
            if (r119 == null) goto L443;
            r97 = this.a;
            if (Intrinsics.c(r119.getId(), r97.e()) == true) goto L260;
            com.yy.appbase.service.c0 r103 = ServiceManagerProxy.c();
            if (r103 == null) goto L443;
            r100 = (com.yy.appbase.service.i0) r103.U(com.yy.appbase.service.i0.class);
            if (r100 == null) goto L443;
            r101 = r119.getJumpUrl();
            goto L266
        L272:
            r119 = null;
            goto L273
        L283:
            if (r9 != com.yy.hiyo.channel.base.bean.a.O) goto L298;
            Object r104 = r22.obj;
            if ((r104 instanceof ShareBigCardMsg) == false) goto L287;
            ShareBigCardMsg r120 = (ShareBigCardMsg) r104;
        L288:
            if (r120 == null) goto L443;
            r97 = this.a;
            if (Intrinsics.c(r120.getId(), r97.e()) == true) goto L260;
            com.yy.appbase.service.c0 r105 = ServiceManagerProxy.c();
            if (r105 == null) goto L443;
            r100 = (com.yy.appbase.service.i0) r105.U(com.yy.appbase.service.i0.class);
            if (r100 == null) goto L443;
            r101 = r120.getJumpUrl();
            goto L266
        L287:
            r120 = null;
            goto L288
        L298:
            if (r9 != com.yy.hiyo.channel.base.bean.a.Q) goto L303;
            r31 = r22.obj;
            if ((r31 instanceof r) == false) goto L443;
        L303:
            if (r9 != com.yy.hiyo.channel.base.bean.a.z) goto L313;
            if (r22.arg1 != 0) goto L443;
            Object r106 = r22.obj;
            if ((r106 instanceof Long) == false) goto L443;
            com.yy.base.logger.m.l("PublicScreenPresenter", "onLongClick:%s", new Object[]{r106});
            Object r107 = r22.obj;
            Intrinsics.f(r107, "null cannot be cast to non-null type kotlin.Long");
            long r108 = ((Long) r107).longValue();
            if (r108 != com.yy.appbase.account.b.n()) goto L311;
            return true;
        L311:
            UserInfoKS r109 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r108);
            Intrinsics.checkNotNullExpressionValue(r109, "getService(IUserInfoServ…        .getUserInfo(uid)");
            com.yy.hiyo.mvp.base.e r121 = this.a.getPresenter(BottomPresenter.class);
            Intrinsics.checkNotNullExpressionValue(r121, "getPresenter(BottomPresenter::class.java)");
            com.yy.hiyo.channel.component.bottombar.e.a.d((com.yy.hiyo.channel.component.bottombar.e) r121, '@' + r109.nick, true, r109.nick, r109.uid, null, 16, null);
            goto L443
        L313:
            if (r9 != com.yy.hiyo.channel.base.bean.a.S) goto L325;
            Object r122 = r22.obj;
            if ((r122 instanceof Pair) == false) goto L317;
            Pair r123 = (Pair) r122;
        L318:
            if (r123 == null) goto L443;
            PublicScreenPresenter r124 = this.a;
            Object r125 = r123.getFirst();
            Intrinsics.f(r125, "null cannot be cast to non-null type com.yy.appbase.kvo.UserInfoKS");
            UserInfoKS r126 = (UserInfoKS) r125;
            Object r127 = r123.getSecond();
            Intrinsics.f(r127, "null cannot be cast to non-null type kotlin.String");
            String r128 = (String) r127;
            if (((BottomPresenter) r124.getPresenter(BottomPresenter.class)).vh() == false) goto L322;
            ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) r124.getMvpContext()).getContext(), R.string.tips_channel_baned);
        L323:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.X3();
            goto L443
        L322:
            com.yy.hiyo.mvp.base.e r129 = r124.getPresenter(BottomPresenter.class);
            Intrinsics.checkNotNullExpressionValue(r129, "getPresenter(BottomPresenter::class.java)");
            com.yy.hiyo.channel.component.bottombar.e.a.d((com.yy.hiyo.channel.component.bottombar.e) r129, '@' + r126.nick + ' ' + r128, true, r126.nick, r126.uid, null, 16, null);
            goto L323
        L317:
            r123 = null;
            goto L318
        L325:
            if (r9 != com.yy.hiyo.channel.base.bean.a.T) goto L328;
            ((NoticePresenter) this.a.getPresenter(NoticePresenter.class)).Df();
            com.yy.hiyo.channel.cbase.channelhiido.a r130 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            long r131 = com.yy.appbase.account.b.n();
            Object r132 = r22.obj;
            Intrinsics.f(r132, "null cannot be cast to non-null type kotlin.Long");
            r130.d4(r131, ((Long) r132).longValue(), this.a.e());
            goto L443
        L328:
            if (r9 != com.yy.hiyo.channel.base.bean.a.U) goto L338;
            if (this.a.Ze().baseInfo.isPrivate == true) goto L332;
        L336:
            com.yy.hiyo.channel.cbase.channelhiido.a.a.R3(this.a.e());
            InvitePresenter r133 = (InvitePresenter) this.a.getPresenter(InvitePresenter.class);
            InvitePanelFrom r134 = InvitePanelFrom.NONE;
            final PublicScreenPresenter r135 = this.a;
            r133.Tf(r134, new c0(r135));
            goto L443
        L332:
            if (this.a.getChannel().t3().d4() > 5) goto L336;
            if (this.a.Ze().baseInfo.isAmongUs() == true) goto L336;
            ToastUtils.k(((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getContext(), R.string.tips_channel_share_private, 0);
            goto L443
        L338:
            if (r9 != com.yy.hiyo.channel.base.bean.a.V) goto L341;
            ((FamilyGroupPresenter) this.a.getPresenter(FamilyGroupPresenter.class)).Sf();
            goto L443
        L341:
            if (r9 != com.yy.hiyo.channel.base.bean.a.W) goto L344;
            PublicScreenPresenter.Ef(this.a, r22);
            goto L443
        L344:
            if (r9 != com.yy.hiyo.channel.base.bean.a.X) goto L354;
            ((InvitePresenter) this.a.getPresenter(InvitePresenter.class)).Tf(InvitePanelFrom.NONE, new d0());
            com.yy.base.utils.d1.u("key_share_guide", true);
            if (this.a.getChannel().t3().I8(com.yy.appbase.account.b.n()) == false) goto L349;
        L352:
            RoomTrack.INSTANCE.onShareGuideMsgClick(r49);
            goto L443
        L349:
            if (this.a.getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L351;
            r49 = "2";
            goto L352
        L351:
            r49 = "3";
            goto L352
        L354:
            if (r9 != com.yy.hiyo.channel.base.bean.a.Z) goto L372;
            WebEnvSettings r136 = new WebEnvSettings();
            if (this.a.Ze().baseInfo.isAmongUs() == false) goto L361;
            String r137 = "index.html";
        L358:
            String r138 = UriProvider.m(r137);
        L359:
            r136.url = r138;
            r136.isShowBackBtn = false;
            r136.isFullScreen = true;
            r136.disablePullRefresh = true;
            r136.usePageTitle = false;
            r136.webViewBackgroundColor = x0.b(R.color.transparent);
            r136.webWindowAnimator = false;
            r136.hideLastWindow = false;
            if (CommonExtensionsKt.k(r136.url) == false) goto L443;
            com.yy.appbase.service.c0 r139 = ServiceManagerProxy.d();
            if (r139 == null) goto L443;
            com.yy.appbase.service.h0 r140 = (com.yy.appbase.service.h0) r139.U(com.yy.appbase.service.h0.class);
            if (r140 == null) goto L443;
            r140.loadUrl(r136);
            goto L163
        L361:
            if (this.a.Ze().baseInfo.isAmongUsUser() == false) goto L363;
            r137 = "invite.html";
            goto L358
        L363:
            r138 = UriProvider.o1();
            goto L359
        L372:
            if (r9 != com.yy.hiyo.channel.base.bean.a.a0) goto L379;
            Object r141 = r22.obj;
            Intrinsics.f(r141, "null cannot be cast to non-null type android.os.Bundle");
            Bundle r142 = (Bundle) r141;
            String r143 = r142.getString("deepLink");
            String r144 = r142.getString("invitedUid");
            String r145 = r142.getString("cardId");
            StartGamePresenter r146 = (StartGamePresenter) this.a.getPresenter(StartGamePresenter.class);
            if (r143 == null) goto L377;
            r14 = r143;
        L377:
            r146.wf(true, r14);
            String r147 = ((StartGamePresenter) this.a.getPresenter(StartGamePresenter.class)).pf();
            this.a.getChannel().s3().nd();
            com.yy.hiyo.channel.cbase.channelhiido.a.a.F4(this.a.e(), this.a.getChannel().R2().yf().getPluginId(), String.valueOf(this.a.getChannel().t3().d4()), String.valueOf(this.a.getChannel().T2().Af().size()), r144, r147, r145, this.a.getChannel().s3().G1());
            goto L443
        L379:
            if (r9 != com.yy.hiyo.channel.base.bean.a.b0) goto L382;
            Object r148 = r22.obj;
            Intrinsics.f(r148, "null cannot be cast to non-null type android.os.Bundle");
            com.yy.hiyo.channel.cbase.channelhiido.a.a.Z4(this.a.e(), this.a.getChannel().R2().yf().getPluginId(), String.valueOf(this.a.getChannel().t3().d4()), String.valueOf(this.a.getChannel().T2().Af().size()), ((Bundle) r148).getString("invitedUid"));
            goto L443
        L382:
            if (r9 != com.yy.hiyo.channel.base.bean.a.d0) goto L385;
            com.yy.hiyo.channel.cbase.channelhiido.a r149 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            String r150 = this.a.e();
            Object r151 = r22.obj;
            Intrinsics.f(r151, "null cannot be cast to non-null type kotlin.String");
            r149.A4(r150, (String) r151, String.valueOf(this.a.getChannel().t3().d4()));
            goto L443
        L385:
            if (r9 != com.yy.hiyo.channel.base.bean.a.e0) goto L388;
            com.yy.hiyo.channel.cbase.channelhiido.a r152 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            String r153 = this.a.e();
            Object r154 = r22.obj;
            Intrinsics.f(r154, "null cannot be cast to non-null type kotlin.String");
            r152.z4(r153, (String) r154, String.valueOf(this.a.getChannel().t3().d4()));
            goto L443
        L388:
            if (r9 != com.yy.hiyo.channel.base.bean.a.f0) goto L396;
            Object r155 = r22.obj;
            if ((r155 instanceof CategoryStatusKvoData) == false) goto L392;
            CategoryStatusKvoData r156 = (CategoryStatusKvoData) r155;
        L393:
            if (r156 == null) goto L443;
            ((CategorySettingGuidePresenter) this.a.getPresenter(CategorySettingGuidePresenter.class)).Af(r156);
            Unit r157 = Unit.a;
            goto L163
        L392:
            r156 = null;
            goto L393
        L396:
            if (r9 != com.yy.hiyo.channel.base.bean.a.h0) goto L401;
            if ((r22.obj instanceof GameMatchMsg) == false) goto L443;
            com.yy.hiyo.channel.base.hiido.a.a.r(this.a.e(), this.a.cf());
            goto L443
        L401:
            if (r9 != com.yy.hiyo.channel.base.bean.a.i0) goto L406;
            UpdateTipPresenter r158 = (UpdateTipPresenter) this.a.getPresenter(UpdateTipPresenter.class);
            if (r158 == null) goto L443;
            r158.kf(true);
            goto L163
        L406:
            if (r9 != com.yy.hiyo.channel.base.bean.a.j0) goto L420;
            if ((r22.obj instanceof Long) == false) goto L443;
            h1 r159 = this.a.getChannel().T2();
            Object r160 = r22.obj;
            Intrinsics.f(r160, "null cannot be cast to non-null type kotlin.Long");
            r159.Z1(-1, ((Long) r160).longValue(), null);
            com.yy.hiyo.channel.base.hiido.c r161 = com.yy.hiyo.channel.base.hiido.c.a;
            Object r162 = r22.obj;
            Intrinsics.f(r162, "null cannot be cast to non-null type kotlin.Long");
            r161.j(((Long) r162).longValue(), this.a.e(), this.a.cf());
            if (this.a.getChannel().v() == null) goto L417;
            com.yy.hiyo.channel.base.bean.h1 r163 = (com.yy.hiyo.channel.base.bean.h1) this.a.getChannel().v().getExtra("from_recommend_info", null);
            if (r163 == null) goto L417;
            String r164 = r163.a();
            if (r164 == null) goto L417;
            r14 = r164;
        L417:
            SeatTrack r165 = SeatTrack.INSTANCE;
            String r166 = this.a.e();
            String r167 = "5";
        L418:
            r165.upVoiceClick(r166, r167, r14);
            goto L443
        L420:
            if (r9 != com.yy.hiyo.channel.base.bean.a.k0) goto L431;
            Object r168 = r22.obj;
            if ((r168 instanceof Long) == false) goto L443;
            com.yy.base.logger.m.l("PublicScreenPresenter", "on AT_NEW_COMER_CLICK:%s", new Object[]{r168});
            Object r169 = r22.obj;
            Intrinsics.f(r169, "null cannot be cast to non-null type kotlin.Long");
            long r170 = ((Long) r169).longValue();
            if (r170 != com.yy.appbase.account.b.n()) goto L426;
            return true;
        L426:
            UserInfoKS r171 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r170);
            Intrinsics.checkNotNullExpressionValue(r171, "getService(IUserInfoServ…        .getUserInfo(uid)");
            if (r171.ver <= 0) goto L429;
            PublicScreenPresenter.Nf(this.a, r171);
            goto L443
        L429:
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r170, new c(this.a));
            goto L443
        L431:
            if (r9 != com.yy.hiyo.channel.base.bean.a.l0) goto L443;
            if (this.a.getChannel().T2().W8() == true) goto L443;
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).Rg();
            com.yy.hiyo.channel.base.hiido.c.a.l(com.yy.appbase.account.b.n(), this.a.e(), this.a.cf());
            if (this.a.getChannel().v() == null) goto L442;
            com.yy.hiyo.channel.base.bean.h1 r172 = (com.yy.hiyo.channel.base.bean.h1) this.a.getChannel().v().getExtra("from_recommend_info", null);
            if (r172 == null) goto L442;
            String r173 = r172.a();
            if (r173 == null) goto L442;
            r14 = r173;
        L442:
            r165 = SeatTrack.INSTANCE;
            r166 = this.a.e();
            r167 = "6";
            goto L418
        L192:
            if (r9 == com.yy.hiyo.channel.base.bean.a.w) goto L190;
            r81 = false;
            goto L195
        L186:
            if (r9 == com.yy.hiyo.channel.base.bean.a.v) goto L184;
            r80 = false;
            goto L189
        L445:
            return false;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.e
        @Nullable
        public Object c(@Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "config");
            return this.a.lg(r3, Arrays.copyOf(r4, r4.length));
        }
    }

    public static final class m implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ RequestPermissionMsg a;

        m(RequestPermissionMsg r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            com.yy.location.d.h();
            this.a.setValue("clickState", 1);
        }
    }

    public static final class n implements com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c {
        final /* synthetic */ PublicScreenPresenter a;

        n(PublicScreenPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void c() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "quick_say_click").p("click_type", "2"));
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void n(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).bh(r4, false);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "quick_say_click").p("click_type", "1").p("paperwork", r4));
        }

        @Override // com.yy.hiyo.channel.component.bottombar.quickanswer.ui.c
        public void p() {
            ((BottomPresenter) this.a.getPresenter(BottomPresenter.class)).ch(false);
        }
    }

    public static final class o implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ SwitchLBSMsg a;

        o(SwitchLBSMsg r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("PublicScreenPresenter", "switchLbs fail, errCode:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void a(@Nullable Boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("PublicScreenPresenter", "switchLBS success: show: " + r2, new Object[0]);
            this.a.setClickState(1);
        }
    }

    static {
        z = new b(null);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.yy.hiyo.component.publicscreen.PublicScreenPresenter$mMsgCallback$1] */
    public PublicScreenPresenter() {
        this.h = new MedalConfig();
        this.n = new com.yy.hiyo.component.publicscreen.i();
        this.o = new ArrayList();
        this.p = "";
        this.t = new PublicScreenPresenter$mMsgCallback$1(this);
        this.v = new l(this);
        this.w = new CopyOnWriteArraySet();
        this.x = new d(this);
        this.y = new u(this);
    }

    public static final /* synthetic */ com.yy.hiyo.component.publicscreen.callback.e Af(PublicScreenPresenter r0) {
        return r0.v;
    }

    private static final void Ag(PublicScreenPresenter r1, BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.b8(r2);
    }

    public static final /* synthetic */ CopyOnWriteArraySet Bf(PublicScreenPresenter r0) {
        return r0.w;
    }

    private final boolean C8() {
        if (getChannel().t3().d4() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    public static final /* synthetic */ WeakReference Cf(PublicScreenPresenter r0) {
        return r0.r;
    }

    private final void Cg(InviteFriendKvoData r7) {
        PublicScreenView r1 = this.i;
        if (r1 == null) goto L5;
        Context r2 = r1.getContext();
    L6:
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r2);
        r0.x(new com.yy.appbase.ui.dialog.m0("", true, false, null));
        InvitePresenter r3 = (InvitePresenter) getPresenter(InvitePresenter.class);
        com.yy.appbase.invite.a r4 = r7.getInviteFriendData();
        if (r4 == null) goto L11;
        com.yy.appbase.kvo.a r5 = r4.a;
        if (r5 == null) goto L11;
        long r6 = r5.i();
    L12:
        r3.Sf(r6, new k(r7, r0));
        return;
    L11:
        r6 = 0;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ void Df(PublicScreenPresenter r0, int r1) {
        r0.vg(r1);
    }

    private final boolean Dg() {
        return ChannelDefine.b(jg());
    }

    public static final /* synthetic */ void Ef(PublicScreenPresenter r0, Message r1) {
        r0.wg(r1);
    }

    private final boolean Eg(com.yy.hiyo.channel.cbase.publicscreen.callback.k r4) {
        Iterator<T> r0 = this.w.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        WeakReference r1 = (WeakReference) r0.next();
        if (r1.get() == null) goto L4;
        if (Intrinsics.c(r1.get(), r4) == false) goto L4;
        return true;
    L11:
        return false;
    }

    public static final /* synthetic */ void Ff(PublicScreenPresenter r0) {
        r0.zg();
    }

    public static final /* synthetic */ void Gf(PublicScreenPresenter r0, InviteFriendKvoData r1) {
        r0.Cg(r1);
    }

    public static final /* synthetic */ boolean Hf(PublicScreenPresenter r0) {
        return r0.Dg();
    }

    private final boolean Hg(BaseImMsg r7) {
        if (com.yy.base.utils.d1.g("key_translate_switch", false) == true) goto L6;
        return false;
    L6:
        if ((r7 instanceof PureTextMsg) == true) goto L8;
        return false;
    L8:
        PureTextMsg r0 = (PureTextMsg) r7;
        if (r0.getMsgType() != IMSecType.IST_CLG_ESTPICKMEHATMSG.getValue()) goto L12;
        return false;
    L12:
        if ((r7 instanceof GiftMsg) == false) goto L14;
    L26:
        return false;
    L14:
        if ((r7 instanceof BubbleMessage) == true) goto L26;
        if (r0.getFrom() <= 0) goto L26;
        if (r0.isOfficial() == true) goto L26;
        if (r0.getFrom() != com.yy.appbase.account.b.n()) goto L24;
        return false;
    L24:
        return true;
    }

    public static final /* synthetic */ boolean If(PublicScreenPresenter r0) {
        return r0.C8();
    }

    public static final /* synthetic */ void Jf(PublicScreenPresenter r0, r r1) {
        r0.Jg(r1);
    }

    private final void Jg(r r5) {
        WebEnvSettings r0 = new WebEnvSettings();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        String r1 = com.yy.hiyo.channel.component.robot.f.a();
    L6:
        r0.url = r1 + '?' + ng(r5);
        r0.isFullScreen = true;
        r0.hideTitleBar = true;
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        ((com.yy.appbase.service.h0) r2.U(com.yy.appbase.service.h0.class)).loadUrl(r0);
        com.yy.hiyo.channel.cbase.channelhiido.a r3 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r6 = r5.a;
        Intrinsics.checkNotNullExpressionValue(r6, "robotInfo.robotId");
        r3.m4(r6, true);
        return;
    L5:
        r1 = com.yy.hiyo.channel.component.robot.f.b();
        goto L6
    }

    public static final /* synthetic */ boolean Kf(PublicScreenPresenter r0, Message r1) {
        return r0.Pg(r1);
    }

    public static final /* synthetic */ void Lf(PublicScreenPresenter r0, RequestPermissionMsg r1) {
        r0.Vg(r1);
    }

    public static final /* synthetic */ void Mf(PublicScreenPresenter r0, BaseImMsg r1) {
        r0.Wg(r1);
    }

    public static final /* synthetic */ void Nf(PublicScreenPresenter r0, UserInfoKS r1) {
        r0.jh(r1);
    }

    public static final /* synthetic */ void Of(PublicScreenPresenter r0, SwitchLBSMsg r1, double r2, double r4) {
        r0.mh(r1, r2, r4);
    }

    private static final void Og(EnterParam r4, PublicScreenPresenter r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Boolean r0 = Boolean.FALSE;
        Object r2 = r4.getExtra("SEND_UN_SUPPORT_BELOW_3_3", r0);
        Intrinsics.checkNotNullExpressionValue(r2, "getExtra(EnterKey.SEND_U…SUPPORT_BELOW_3_3, false)");
        if (((Boolean) r2).booleanValue() == false) goto L6;
        r4.setExtra("SEND_UN_SUPPORT_BELOW_3_3", r0);
        r5.eh();
        return;
    }

    public static final /* synthetic */ void Pf(PublicScreenPresenter r0, int r1) {
        r0.nh(r1);
    }

    private final boolean Pg(Message r3) {
        Iterator<T> r0 = this.o.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Function1) r0.next()).invoke(r3);
        goto L4
    L6:
        return true;
    }

    private final void Rf(BaseImMsg r8) {
        if (r8.getSections() != null) goto L5;
        return;
    L5:
        MsgSection r0 = new MsgSection();
        r0.setType(IMSecType.IST_LOCATION.getValue());
        if (com.yy.base.utils.r.e(this.p) == true) goto L9;
        r0.setContent(this.p);
        r8.getSections().add(r0);
        return;
    L9:
        UserInfoKS r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r1, "getService(\n            …nfo(AccountUtil.getUid())");
        JSONObject r2 = com.yy.base.utils.json.a.e();
        String r3 = r1.locationTude;     // Catch: JSONException -> L30
        String[] r4 = null;
        if (TextUtils.isEmpty(r3) == true) goto L25;
        Intrinsics.checkNotNullExpressionValue(r3, "myLoactionStr");     // Catch: JSONException -> L30
        List<String> r5 = new Regex("_").split(r3, 0);     // Catch: JSONException -> L30
        if (r5.isEmpty() == true) goto L23;
        ListIterator<String> r6 = r5.listIterator(r5.size());     // Catch: JSONException -> L30
    L16:
        if (r6.hasPrevious() == false) goto L23;
        if (r6.previous().length() != 0) goto L20;
        boolean r7 = true;
    L21:
        if (r7 == true) goto L16;
        List r9 = kotlin.collections.r.N0(r5, r6.nextIndex() + 1);     // Catch: JSONException -> L30
    L24:
        r4 = (String[]) r9.toArray(new String[0]);     // Catch: JSONException -> L30
        goto L25
    L20:
        r7 = false;
    L23:
        r9 = kotlin.collections.r.m();     // Catch: JSONException -> L30
    L25:
        if (r4 != null) goto L27;
        return;
    L27:
        if (r4.length != 2) goto L41;
        r2.put("lng", r4[0]);     // Catch: JSONException -> L30
        r2.put("lat", r4[1]);     // Catch: JSONException -> L30
        String r10 = r2.toString();     // Catch: JSONException -> L30
        Intrinsics.checkNotNullExpressionValue(r10, "jsonObject.toString()");     // Catch: JSONException -> L30
        this.p = r10;     // Catch: JSONException -> L30
        r0.setContent(r10);     // Catch: JSONException -> L30
        r8.getSections().add(r0);     // Catch: JSONException -> L30
        return;
    L41:
        return;
    L30:
        e = move-exception;
        e.printStackTrace();
    }

    private static final void Sf(BaseImMsg r1, PublicScreenPresenter r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "$msg");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.setRole(r3.intValue());
        r2.Yf(r1);
    }

    private static final void Tg(PublicScreenPresenter r1, WeakReference r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$ref");
        if (((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).isDestroy() == false) goto L6;
        com.yy.base.logger.m.d("PublicScreenPresenter", "context has destroy!!!", new Object[0]);
        return;
    L6:
        com.yy.hiyo.channel.cbase.publicscreen.callback.k r3 = (com.yy.hiyo.channel.cbase.publicscreen.callback.k) r2.get();
        if (r3 == null) goto L15;
        PublicScreenView r4 = r1.gg();
        if (r4 == null) goto L12;
        int[] r5 = r4.getChatViewLocation();
        if (r5 == null) goto L12;
    L13:
        r3.a(r5);
        return;
    L12:
        r5 = new int[2];
        goto L13
    }

    private final void Uf(JoinChannelState r3) {
        this.m = r3;
        nh(1);
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.tm(r3.getCid());
        if (r1 == null) goto L11;
        d1 r2 = r1.t3();
        if (r2 == null) goto L12;
        r2.kg(r3.getJoinChannelFrom(), new c(this));
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void Vf(JoinChannelState r1) {
        Uf(r1);
    }

    private final void Vg(RequestPermissionMsg r4) {
        if (r4.getPermissionType() != 1) goto L6;
        com.yy.appbase.permission.helper.e.H(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), new m(r4), true);
        return;
    }

    private final void Wg(BaseImMsg r3) {
        r3.setQuoteRevoked(true);
        MsgSection r0 = r3.getSections().get(0);
        Intrinsics.checkNotNullExpressionValue(r0, "msg.sections[0]");
        r0.setType(IMSecType.IST_REVOKE_MSG.getValue());
        Ug(r3, r3);
    }

    private final void Xf(r r4) {
        if (r4.a() == false) goto L5;
        String r5 = r4.g;
        com.yy.hiyo.channel.component.robot.e.g.f(e(), new e(r5, this));
        return;
    L5:
        Jg(r4);
    }

    private final void Yf(BaseImMsg r3) {
        com.yy.hiyo.channel.component.textgroup.a.c(r3);
        this.n.k(r3, true);
        U3(r3);
    }

    private final boolean Zf(String r4, String r5) {
        if (getChannel() != null) goto L5;
    L10:
        return false;
    L5:
        if (p1.G(r4) == false) goto L10;
        boolean r0 = Intrinsics.c(r4, getChannel().e());
        if (r0 == true) goto L9;
        com.yy.base.logger.m.d("PublicScreenPresenter", r5 + " not same channel!!! cid:%d, cur:%s", new Object[]{r4, getChannel().e()});
    L9:
        return r0;
    }

    private final void ag(PureTextMsg r3, boolean r4) {
        if (B() != 1) goto L5;
        return;
    L5:
        if (Hg(r3) == false) goto L9;
        ((PublicScreenTranslatePresenter) getPresenter(PublicScreenTranslatePresenter.class)).rf(r3, r4);
        return;
    }

    private static final void ah(PublicScreenPresenter r4, List r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L5;
        return;
    L5:
        if ((!r5.isEmpty()) == false) goto L9;
        GroupGreetEmojiListMsg r0 = new GroupGreetEmojiListMsg();
        MsgSection r1 = new MsgSection();
        r1.setType(IMSecType.IST_CHANNEL_NEW_MEMBER_EMOJI_LIST.getValue());
        r0.mEmojiList = r5;
        r0.setFlags(0);
        r0.setFrom(com.yy.appbase.account.b.n());
        r0.getSections().add(r1);
        r4.b8(r0);
        return;
    }

    static /* synthetic */ void bg(PublicScreenPresenter r0, PureTextMsg r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.ag(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkShowTranslate");
    }

    private final void bh(String r9, String r10, String r11, long r12, int r14, BaseImMsg r15) {
        if (r15 == null) goto L6;
        PureTextMsg r13 = com.yy.hiyo.component.publicscreen.j.P(r15, r9, r14, r10, r11, r12);
        Intrinsics.checkNotNullExpressionValue(r13, "replyMsg");
    L4:
        w6(r13);
        return;
    L6:
        if (r12 > 0) goto L8;
    L22:
        r13 = com.yy.hiyo.component.publicscreen.j.E(r9, r10, r14);
    L23:
        com.yy.hiyo.component.publicscreen.transform.k0.i(r13);
        Intrinsics.checkNotNullExpressionValue(r13, "generateLocalPureTextMsg");
        goto L4
    L8:
        if (p1.G(r11) == false) goto L22;
        if (r10 == null) goto L11;
        StringBuilder r0 = new StringBuilder();
        r0.append('@');
        Intrinsics.e(r11);
        r0.append(r11);
        String r16 = kotlin.text.h.L(r10, r0.toString(), "", false, 4, null);
    L12:
        r13 = com.yy.hiyo.component.publicscreen.j.E(r9, r16, r14);
        com.yy.hiyo.channel.component.robot.e.a r17 = com.yy.hiyo.channel.component.robot.e.g;
        if (r17.c() == false) goto L18;
        List<MsgSection> r18 = r13.getSections();
        com.yy.hiyo.component.publicscreen.msg.d.a r2 = com.yy.hiyo.component.publicscreen.msg.d.a;
        if (r11 != null) goto L17;
        r11 = "";
    L17:
        r18.add(0, r2.a(r11, r12, r17.e()));
        goto L23
    L18:
        List<MsgSection> r19 = r13.getSections();
        com.yy.hiyo.component.publicscreen.msg.d.a r110 = com.yy.hiyo.component.publicscreen.msg.d.a;
        if (r11 != null) goto L21;
        r11 = "";
    L21:
        r19.add(0, r110.b(r11, r12));
        goto L23
    L11:
        r16 = null;
        goto L12
    }

    private final void dg(SwitchLBSMsg r11) {
        if (com.yy.appbase.permission.helper.e.v(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()) == false) goto L7;
        com.yy.location.e r0 = com.yy.location.d.f(true);
        com.yy.base.logger.m.l("PublicScreenPresenter", "locationInfo: " + r0, new Object[0]);
        if (r0 == null) goto L9;
        mh(r11, r0.f(), r0.e());
        return;
    L9:
        return;
    L7:
        com.yy.appbase.permission.helper.e.H(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), new f(this, r11), true);
    }

    private static final void dh(PublicScreenPresenter r9, String r10, String r11, String r12, long r13, Integer r15) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$channelId");
        Intrinsics.checkNotNullExpressionValue(r15, "it");
        r9.bh(r10, r11, r12, r13, r15.intValue(), null);
    }

    private final void eg(String r4, int r5, int r6, int r7) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        com.yy.appbase.service.n r1 = (com.yy.appbase.service.n) r0.U(com.yy.appbase.service.n.class);
    L6:
        ArrayList r2 = new ArrayList();
        r2.add(Integer.valueOf(r5));
        ArrayList r8 = new ArrayList();
        r8.add(r4);
        ArrayList r9 = new ArrayList();
        r9.add(Integer.valueOf(com.yy.hiyo.emotion.base.d.a.h(r6, r7)));
        if (r1 == null) goto L10;
        r1.cq(r2, r8, r9, new g(this));
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void eh() {
        SysTextMsg r0 = com.yy.hiyo.component.publicscreen.j.l0(e());
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.MessageBody.MSG);
        U3(r0);
    }

    private static final void fg(PublicScreenPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PublicScreenView r2 = r1.i;
        if (r2 == null) goto L6;
        r2.p2();
        return;
    }

    private final void initView() {
        if (Wf() == false) goto L7;
        com.yy.hiyo.component.publicscreen.helper.e.a.c(getChannel(), this.n.F(), kg(), this);
        if (this.n.F().size() <= 0) goto L7;
        this.q = SystemClock.elapsedRealtime();
    L7:
        this.s = new s(this);
        com.yy.hiyo.channel.base.service.v0 r0 = getChannel().u3();
        if (r0 == null) goto L10;
        r0.Fb(this.s);
    L10:
        com.yy.hiyo.channel.base.service.v0 r1 = getChannel().u3();
        if (r1 == null) goto L13;
        r1.n0(kg());
    L13:
        com.yy.hiyo.component.publicscreen.bean.b r2 = hg();
        PublicScreenView r3 = gg();
        if (r3 == null) goto L16;
        r3.U1(r2, this.n.F(), this.x);
    L16:
        com.yy.hiyo.component.publicscreen.i r4 = this.n;
        PublicScreenPresenter$mMsgCallback$1 r5 = this.t;
        PublicScreenView r6 = this.i;
        if (r6 == null) goto L19;
        RecyclerView r7 = r6.getChatList();
    L20:
        PublicScreenView r8 = this.i;
        if (r8 == null) goto L23;
        LinearLayoutManager r9 = r8.getLayoutManager();
    L24:
        r4.M(r5, r7, r9, jg(), e());
        if (this.l != null) goto L27;
        this.l = new com.yy.hiyo.component.publicscreen.biz.g();
    L27:
        e0.a.c(jg());
        com.yy.hiyo.channel.cbase.context.pagelifecycle.c r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5();
        if (r10 == null) goto L30;
        r10.G4(new j(this));
    L30:
        com.yy.base.taskexecutor.u.X(this.y, 6000);
        PublicScreenView r11 = this.i;
        if (r11 == null) goto L34;
        int[] r12 = r11.getChatViewLocation();
        if (r12 == null) goto L34;
    L35:
        Iterator<T> r13 = this.w.iterator();
    L37:
        if (r13.hasNext() == false) goto L41;
        com.yy.hiyo.channel.cbase.publicscreen.callback.k r14 = (com.yy.hiyo.channel.cbase.publicscreen.callback.k) ((WeakReference) r13.next()).get();
        if (r14 == null) goto L37;
        r14.a(r12);
        goto L37
    L41:
        return;
    L34:
        r12 = new int[2];
        goto L35
    L23:
        r9 = null;
        goto L24
    L19:
        r7 = null;
        goto L20
    }

    public static /* synthetic */ void jf(EnterParam r0, PublicScreenPresenter r1) {
        Og(r0, r1);
    }

    private final void jh(UserInfoKS r9) {
        ((BottomPresenter) getPresenter(BottomPresenter.class)).ui('@' + r9.nick + ' ' + e8.b.b(), true, r9.nick, r9.uid, 1);
        com.yy.hiyo.channel.base.hiido.c.a.h(r9.uid, e(), cf());
    }

    public static /* synthetic */ void kf(PublicScreenPresenter r0, String r1, String r2, String r3, long r4, Integer r6) {
        dh(r0, r1, r2, r3, r4, r6);
    }

    private final com.yy.hiyo.channel.base.service.v0.b kg() {
        com.yy.hiyo.channel.base.service.v0.b r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        h r1 = new h(this);
        this.j = r1;
        return r1;
    }

    public static /* synthetic */ void lf(PublicScreenPresenter r0) {
        fg(r0);
    }

    public static /* synthetic */ void mf(BaseImMsg r0, PublicScreenPresenter r1, Integer r2) {
        Sf(r0, r1, r2);
    }

    private final int mg(String r6, ArrayList<String> r7, ArrayList<String> r8) {
        List<BaseImMsg> r0 = this.n.F();
        int r2 = 0;
        if (com.yy.base.utils.r.t(r0) <= 0) goto L26;
        Iterator<BaseImMsg> r1 = r0.iterator();
        int r3 = 0;
    L6:
        if (r1.hasNext() == false) goto L26;
        BaseImMsg r4 = r1.next();
        if ((r4 instanceof ImageMsg) == true) goto L12;
        if ((r4 instanceof TextImageMsg) == false) goto L6;
    L12:
        if (r4.isRevokeMsg() == true) goto L6;
        if ((r4 instanceof ImageMsg) == false) goto L17;
        ImageMsg r5 = (ImageMsg) r4;
    L19:
        if (p1.k(r5.getMsgId(), r6) == false) goto L21;
        r2 = r3;
    L21:
        r7.add(r5.getImageUrl());
        if (com.yy.base.imageloader.o.l(r5.getImageUrl()) == false) goto L24;
        String r9 = r5.getImageUrl();
    L25:
        r8.add(r9);
        r3 = r3 + 1;
        goto L6
    L24:
        r9 = r5.getImageUrl() + x1.s(75);
        goto L25
    L17:
        r5 = ((TextImageMsg) r4).getImageMsg();
    L26:
        return r2;
    }

    private final void mh(SwitchLBSMsg r10, double r11, double r13) {
        com.yy.hiyo.channel.base.l r1 = getChannel().y3();
        if (r1 == null) goto L6;
        r1.Jh(e(), true, r11, r13, new o(r10));
        return;
    }

    public static /* synthetic */ void nf(PublicScreenPresenter r0, BaseImMsg r1) {
        Ag(r0, r1);
    }

    private final String ng(r r10) {
        String r0 = r10.d;
        Intrinsics.checkNotNullExpressionValue(r0, "robotInfo.detail");
        boolean r1 = true;
        if (r0.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        String r4 = "";
        if (r2 == false) goto L9;
        String r3 = Uri.encode(r10.d, "UTF-8");
    L10:
        String r5 = r10.i;
        Intrinsics.checkNotNullExpressionValue(r5, "robotInfo.ext");
        if (r5.length() <= 0) goto L13;
        boolean r6 = true;
    L14:
        if (r6 == false) goto L16;
        String r7 = Uri.encode(r10.i, "UTF-8");
    L17:
        String r8 = r10.e;
        Intrinsics.checkNotNullExpressionValue(r8, "robotInfo.avatar");
        if (r8.length() <= 0) goto L20;
        boolean r9 = true;
    L21:
        if (r9 == false) goto L23;
        String r11 = Uri.encode(r10.e, "UTF-8");
    L24:
        String r12 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r12, "robotInfo.robotName");
        if (r12.length() > 0) goto L28;
        r1 = false;
    L28:
        if (r1 == false) goto L31;
        r4 = Uri.encode(r10.c, "UTF-8");
    L31:
        return "insid=" + r10.g + "&cid=" + e() + "&tid=" + r10.a + "&name=" + r4 + "&desc=" + r3 + "&avatar=" + r11 + "&ext=" + r7 + "&ttype=" + r10.b + "&userRole=" + com.yy.hiyo.channel.cbase.channelhiido.a.a.k0();
    L23:
        r11 = "";
        goto L24
    L20:
        r9 = false;
        goto L21
    L16:
        r7 = "";
        goto L17
    L13:
        r6 = false;
        goto L14
    L9:
        r3 = "";
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    private final void nh(int r2) {
        JoinChannelState r0 = this.m;
        if (r0 == null) goto L7;
        r0.setState(r2);
        return;
    }

    public static /* synthetic */ void pf(PublicScreenPresenter r0, List r1) {
        ah(r0, r1);
    }

    public static /* synthetic */ void qf(PublicScreenPresenter r0, WeakReference r1) {
        Tg(r0, r1);
    }

    public static final /* synthetic */ void rf(PublicScreenPresenter r0, JoinChannelState r1) {
        r0.Uf(r1);
    }

    public static final /* synthetic */ void sf(PublicScreenPresenter r0, JoinChannelState r1) {
        r0.Vf(r1);
    }

    public static final /* synthetic */ void tf(PublicScreenPresenter r0, r r1) {
        r0.Xf(r1);
    }

    public static final /* synthetic */ boolean uf(PublicScreenPresenter r0, String r1, String r2) {
        return r0.Zf(r1, r2);
    }

    public static final /* synthetic */ void vf(PublicScreenPresenter r0, PureTextMsg r1, boolean r2) {
        r0.ag(r1, r2);
    }

    private final void vg(int r2) {
        if (r2 != ECode.NUMBER_LIMIT.getValue()) goto L7;
        Context r3 = com.yy.base.g.b;
        int r0 = R.string.emoji_num_limit;
    L5:
        ToastUtils.l(r3, r0);
        return;
    L7:
        if (r2 != ECode.REVIEW_FAIL.getValue()) goto L10;
        r3 = com.yy.base.g.b;
        r0 = R.string._create_emoji_failed;
        goto L5
    }

    public static final /* synthetic */ void wf(PublicScreenPresenter r0, SwitchLBSMsg r1) {
        r0.dg(r1);
    }

    private final void wg(Message r12) {
        if (r12 != null) goto L6;
        return;
    L6:
        if (r12.arg1 != 0) goto L8;
        boolean r1 = true;
    L9:
        Object r13 = r12.obj;
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCallMsg");
        FamilyCallMsg r14 = (FamilyCallMsg) r13;
        String r3 = com.yy.appbase.extensions.a.a();
        com.yy.base.logger.m.l("PublicScreenPresenter", "click family call msg target cid: " + r14.getRoomId() + " , current cid: " + r3, new Object[0]);
        if (r1 == false) goto L16;
        if (Intrinsics.c(r14.getRoomId(), r3) == false) goto L14;
        com.yy.hiyo.channel.base.service.g0 r5 = getChannel().E3();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.familyService");
        com.yy.hiyo.channel.base.service.g0.a.a(r5, r14.getFid(), r14.getRoomId(), null, 4, null);
    L14:
        com.yy.hiyo.channel.base.t r0 = (com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class);
        EnterParam.b r15 = EnterParam.of(r14.getRoomId()).Z(130);
        EntryInfo r7 = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "13", null, 4, null);
    L19:
        r0.zd(r15.a0(r7).V());
        return;
    L16:
        if (Intrinsics.c(r14.getRoomId(), r3) == false) goto L18;
        com.yy.hiyo.channel.base.service.g0 r4 = getChannel().E3();
        Intrinsics.checkNotNullExpressionValue(r4, "channel.familyService");
        com.yy.hiyo.channel.base.service.g0.a.a(r4, r14.getFid(), r14.getRoomId(), null, 4, null);
        ((FamilyGroupPresenter) getPresenter(FamilyGroupPresenter.class)).Rf();
        return;
    L18:
        r0 = (com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class);
        r15 = EnterParam.of(r14.getRoomId()).Z(130);
        r7 = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "13", null, 4, null);
        goto L19
    L8:
        r1 = false;
        goto L9
    }

    public static final /* synthetic */ void xf(PublicScreenPresenter r0, String r1, int r2, int r3, int r4) {
        r0.eg(r1, r2, r3, r4);
    }

    public static final /* synthetic */ PublicScreenView yf(PublicScreenPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ int zf(PublicScreenPresenter r0, String r1, ArrayList r2, ArrayList r3) {
        return r0.mg(r1, r2, r3);
    }

    private final void zg() {
        getPresenter(CommonBizPresenter.class);
    }

    protected boolean Bg(@NotNull BaseImMsg r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "section");
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        getPresenter(SimpleMsgPresenter.class);
        return;
    }

    protected boolean Fg() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void G7() {
        Xg();
    }

    protected boolean Gg() {
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void I0(@NotNull com.yy.hiyo.channel.cbase.publicscreen.callback.e r2) {
        Intrinsics.checkNotNullParameter(r2, "matcher");
        this.n.G(r2);
    }

    protected boolean Ig() {
        return false;
    }

    protected boolean Kg(int r1) {
        return false;
    }

    protected void Lg(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, "actionMsg");
    }

    public final void Mg() {
        PublicScreenView r0 = this.i;
        if (r0 == null) goto L6;
        r0.U0();
        return;
    }

    public void Ng(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
    }

    public final void Qf(@NotNull Function1<? super Message, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.o.add(r2);
    }

    protected void Qg(@NotNull BaseImMsg r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "first");
    }

    protected void Rg(@NotNull com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r2, "layout");
    }

    protected void Sg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "baseImMsg");
    }

    public final void Tf(@NotNull List<BaseImMsg> r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r6, "msgs");
        if ((SystemClock.elapsedRealtime() - this.q) <= ec.c.e()) goto L24;
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r6.iterator();
    L6:
        if (r8.hasNext() == false) goto L10;
        Object r1 = r8.next();
        if ((!Bg((BaseImMsg) r1, 1)) == false) goto L6;
        r0.add(r1);
        goto L6
    L10:
        List<BaseImMsg> r9 = kotlin.collections.r.X0(r0);
        PublicScreenView r2 = gg();
        if (r2 == null) goto L13;
        r2.A0(r9, r7);
    L13:
        WeakReference<com.yy.hiyo.channel.cbase.publicscreen.callback.h> r10 = this.r;
        if (r10 == null) goto L25;
        com.yy.hiyo.channel.cbase.publicscreen.callback.h r11 = r10.get();
        if (r11 == null) goto L26;
        r11.ja(r9);
        return;
    L26:
        return;
    L25:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void U3(@NotNull BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        r4.setMsgState(0);
        r4.setSendTime(System.currentTimeMillis());
        r4.setLocalMsg(false);
        if (Ze().baseInfo.isSameCity == false) goto L5;
        Rf(r4);
    L5:
        T r0 = getMvpContext();
        Integer r2 = null;
        if ((r0 instanceof ChannelPageContext) == false) goto L8;
        ChannelPageContext r1 = (ChannelPageContext) r0;
    L9:
        if (r1 == null) goto L12;
        int r3 = r1.t;
    L11:
        r2 = Integer.valueOf(r3);
    L18:
        if (r2 != null) goto L21;
    L23:
        com.yy.hiyo.channel.base.service.v0 r5 = getChannel().u3();
        if (r5 == null) goto L27;
        r5.Sd(r4);
    L27:
        if (r2 != null) goto L30;
        return;
    L30:
        if (r2.intValue() != 103) goto L33;
        ((AbsInteractiveGamePresenter) getPresenter(AbsInteractiveGamePresenter.class)).jf(r4);
        return;
    L33:
        return;
    L21:
        if (r2.intValue() != 14) goto L23;
        com.yy.hiyo.channel.statistics.a.a.h();
        goto L23
    L12:
        com.yy.hiyo.channel.base.service.plugin.a r6 = getChannel().R2();
        if (r6 == null) goto L18;
        ChannelPluginData r7 = r6.yf();
        if (r7 == null) goto L18;
        r3 = r7.mode;
        goto L11
    L8:
        r1 = null;
        goto L9
    }

    public void Ug(@NotNull BaseImMsg r2, @NotNull BaseImMsg r3) {
        Intrinsics.checkNotNullParameter(r2, "origin");
        Intrinsics.checkNotNullParameter(r3, "replaceMsg");
        this.n.K(r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void V1(@Nullable String r6) {
        if ((SystemClock.elapsedRealtime() - this.q) <= ec.c.e()) goto L7;
        if (r6 == null) goto L8;
        PureTextMsg r7 = com.yy.hiyo.component.publicscreen.j.F("", r6, 15, Ze().baseInfo.ownerUid);
        Intrinsics.checkNotNullExpressionValue(r7, "generateLocalPureTextMsg…Uid\n                    )");
        b8(r7);
        return;
    L8:
        return;
    }

    public boolean Wf() {
        return com.yy.hiyo.channel.cbase.publicscreen.callback.j.a.a(this);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void Xa(@NotNull BaseImMsg r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        r3.setLocalMsg(true);
        this.n.k(r3, false);
        if (this.n.H() == true) goto L8;
        com.yy.hiyo.channel.base.service.v0 r0 = getChannel().u3();
        if (r0 == null) goto L9;
        r0.X4(r3);
        return;
    L9:
        return;
    }

    protected final void Xg() {
        PublicScreenView r0 = gg();
        if (r0 == null) goto L6;
        r0.O1();
        return;
    }

    public final void Yg(long r7) {
        if (r7 <= 0) goto L13;
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        if (r2 == null) goto L7;
        UserInfoKS r3 = r2.u3(r7);
    L8:
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.ver <= 0) goto L15;
        String r0 = r3.nick;
        Intrinsics.checkNotNullExpressionValue(r0, "userinfoList.nick");
        String r1 = x0.k(R.string.bgm_pause_tip_public_screen);
        SpannableString r4 = new SpannableString(r0 + r1);
        SysTextMsg r5 = com.yy.hiyo.component.publicscreen.j.e0(e(), r0 + r1);
        com.yy.hiyo.component.publicscreen.transform.x0.f(r0, r7, r4, r5);
        r5.setSysMsg(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "pauseMusicSystemMsg");
        b8(r5);
        return;
    L15:
        return;
    L7:
        r3 = null;
        goto L8
    }

    public final void Zg() {
        com.yy.hiyo.channel.component.publicscreen.biz.a.a.d(e(), new x(this));
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void b1(int r2) {
        PublicScreenView r0 = gg();
        if (r0 == null) goto L6;
        r0.P1(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void b8(@NotNull BaseImMsg r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
        if ((SystemClock.elapsedRealtime() - this.q) <= ec.c.e()) goto L10;
        r6.setLocalMsg(true);
        this.n.k(r6, true);
        if (this.n.H() == true) goto L11;
        com.yy.hiyo.channel.base.service.v0 r0 = getChannel().u3();
        if (r0 == null) goto L12;
        r0.X4(r6);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void cg() {
        PublicScreenView r0 = gg();
        if (r0 == null) goto L6;
        r0.t1();
        return;
    }

    public final void ch(@NotNull final String r10, @Nullable final String r11, @Nullable final String r12, final long r13, @NotNull String r15, @Nullable BaseImMsg r16) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r15, "ext");
        if (com.yy.hiyo.channel.utils.b.a.b() == false) goto L6;
        ((SimpleMsgPresenter) getPresenter(SimpleMsgPresenter.class)).Bf();
    L6:
        if (jg() != 1) goto L8;
        bh(r10, r11, r12, r13, getChannel().t3().d4(), r16);
        return;
    L8:
        tg(new w(this, r10, r11, r12, r13));
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void f2(boolean r2) {
        PublicScreenView r0 = this.i;
        if (r0 == null) goto L6;
        r0.C1(r2);
        return;
    }

    @Nullable
    public final PublicScreenView gg() {
        return this.i;
    }

    public final void gh(boolean r1) {
        if (r1 == false) goto L6;
        PublicScreenView r2 = gg();
        if (r2 == null) goto L10;
        com.yy.weight.extensions.k.Y(r2);
        return;
    L10:
        return;
    L6:
        PublicScreenView r3 = gg();
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.J(r3);
        return;
    }

    @NotNull
    protected abstract com.yy.hiyo.component.publicscreen.bean.b hg();

    public final void hh(@Nullable a r1) {
        this.u = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        final EnterParam r0 = r3.F7();
        com.yy.base.taskexecutor.u.X(com.yy.hiyo.mvp.base.callback.n.f(r3, new q(r0, this)), 5000);
    }

    public final String ig() {
        return getChannel().R2().yf().getPluginId();
    }

    public final void ih(@Nullable com.yy.hiyo.channel.cbase.publicscreen.callback.h r2) {
        this.r = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void j9(@Nullable com.yy.hiyo.channel.cbase.publicscreen.callback.k r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (Eg(r5) == true) goto L10;
        final WeakReference<com.yy.hiyo.channel.cbase.publicscreen.callback.k> r0 = new WeakReference(r5);
        this.w.add(r0);
        PublicScreenView r6 = gg();
        if (r6 == null) goto L11;
        r6.postDelayed(new v(this, r0), 500);
        return;
    L11:
        return;
    }

    public abstract int jg();

    public final void kh(long r4) {
        if (r4 > 0) goto L5;
    L11:
        com.yy.base.logger.m.d("PublicScreenPresenter", "onVideoClick uid:" + r4, new Object[0]);
        return;
    L5:
        if (r4 == 10000) goto L11;
        if (r4 == 10) goto L11;
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r4, OpenProfileFrom.FROM_PUBLICSCREEN);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void l0(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        this.n.v(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        yg();
    }

    @Nullable
    protected Object lg(@Nullable String r10, @NotNull Object... r11) {
        Intrinsics.checkNotNullParameter(r11, "config");
        if (r10 == null) goto L99;
        BaseImMsg r1 = null;
        boolean r2 = false;
        switch(r10.hashCode()) {
            case -1859618898: goto L94;
            case -1060090814: goto L89;
            case -739265409: goto L79;
            case -607826642: goto L69;
            case -387232906: goto L64;
            case -41840293: goto L55;
            case 2539596: goto L43;
            case 558056312: goto L38;
            case 982921465: goto L33;
            case 1766048712: goto L28;
            case 1778568099: goto L15;
            case 2121976363: goto L8;
            default: goto L99;
        };
    L8:
        if (r10.equals("FaceDbBean") == false) goto L99;
        if ((r11[0] instanceof String) == false) goto L99;
        FacePresenter r12 = (FacePresenter) getPresenter(FacePresenter.class);
        Object r13 = r11[0];
        Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.String");
        return r12.xf((String) r13);
    L15:
        if (r10.equals("FansBadge") == false) goto L99;
        Object r14 = r11[0];
        if ((r14 instanceof BaseImMsg) == false) goto L20;
        BaseImMsg r15 = (BaseImMsg) r14;
    L21:
        if (r15 == null) goto L99;
        if (r15.getFansBadge() != null) goto L26;
        return null;
    L26:
        return new FansBadgeBean(r15.getFansBadge().a(), r15.getFansBadge().c(), r15.getFansBadge().b(), r15.getFansBadge().d(), true);
    L20:
        r15 = null;
        goto L21
    L28:
        if (r10.equals("mvpContext") == false) goto L99;
        return getMvpContext();
    L33:
        if (r10.equals("MedalConfig") == false) goto L99;
        return this.h;
    L38:
        if (r10.equals("isNewComer") == false) goto L99;
        return Boolean.valueOf(((SimpleMsgPresenter) getPresenter(SimpleMsgPresenter.class)).yf());
    L43:
        if (r10.equals("Rank") == false) goto L99;
        Object r16 = r11[0];
        if ((r16 instanceof BaseImMsg) == false) goto L48;
        BaseImMsg r17 = (BaseImMsg) r16;
    L49:
        if (r17 == null) goto L101;
        long r3 = r17.getFrom();
        List<Integer> r18 = r17.getHonerIds();
        com.yy.hiyo.component.publicscreen.biz.g r19 = this.l;
        if (r19 == null) goto L102;
        BasePresenter r0 = getPresenter(HonorPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(HonorPresenter::class.java)");
        return r19.b(r3, r18, (HonorPresenter) r0);
    L102:
        return null;
    L101:
        return null;
    L48:
        r17 = null;
        goto L49
    L55:
        if (r10.equals("anchorUid") == false) goto L99;
        long r110 = getChannel().t3().K();
        com.yy.hiyo.channel.base.service.e0 r111 = getChannel();
        if (r110 == 0) goto L60;
        long r112 = r111.t3().K();
    L62:
        return Long.valueOf(r112);
    L60:
        r112 = r111.getOwnerUid();
        goto L62
    L64:
        if (r10.equals("pluginMode") == false) goto L99;
        return Integer.valueOf(jg());
    L69:
        if (r10.equals("isFamily") == false) goto L99;
        if (jg() != 1) goto L77;
        if (getChannel().t().baseInfo.isFamily() == false) goto L77;
        r2 = true;
    L77:
        return Boolean.valueOf(r2);
    L79:
        if (r10.equals("isAnchor") == false) goto L99;
        Object r113 = r11[0];
        if ((r113 instanceof BaseImMsg) == false) goto L84;
        r1 = (BaseImMsg) r113;
    L84:
        if (r1 == null) goto L87;
        r2 = getChannel().t3().ig(r1.getFrom());
    L87:
        return Boolean.valueOf(r2);
    L89:
        if (r10.equals("myRole") == false) goto L99;
        return Integer.valueOf(getChannel().t3().d4());
    L94:
        if (r10.equals("pluginId") == false) goto L99;
        return ig();
    L99:
        return new Object();
    }

    public final void lh() {
        PublicScreenView r0 = this.i;
        if (r0 == null) goto L6;
        r0.setQuickMsgItemListener(new n(this));
        r0.F0(QuickAnswerManager.INSTANCE.getQuickAnswer(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), getChannel().R2().yf().getPluginId()));
        return;
    }

    @Nullable
    public final a og() {
        return this.u;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (Wf() == false) goto L5;
        com.yy.hiyo.component.publicscreen.helper.e.a.b(getChannel(), this.n.F());
    L5:
        com.yy.hiyo.component.publicscreen.biz.g r0 = this.l;
        if (r0 == null) goto L8;
        r0.a();
    L8:
        this.n.t();
        this.n.z();
        PublicScreenView r1 = gg();
        if (r1 == null) goto L11;
        r1.destroy();
    L11:
        this.s = null;
        com.yy.hiyo.channel.base.service.v0 r2 = getChannel().u3();
        if (r2 == null) goto L14;
        r2.Fb(null);
    L14:
        com.yy.hiyo.channel.base.service.v0 r3 = getChannel().u3();
        if (r3 == null) goto L17;
        r3.Fc(kg());
    L17:
        this.w.clear();
        if (ff() == false) goto L22;
        PublicScreenView r4 = this.i;
        if (r4 == null) goto L22;
        r4.ec();
    L22:
        this.i = null;
        Ye();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r1, int r2) {
        super.onMyRoleChanged(r1, r2);
        if (r2 != 5) goto L6;
        nh(3);
        return;
    }

    @NotNull
    protected final com.yy.hiyo.component.publicscreen.i pg() {
        return this.n;
    }

    @NotNull
    protected final MedalConfig qg() {
        return this.h;
    }

    @NotNull
    protected com.yy.hiyo.im.view.d rg(@NotNull Context r2, @NotNull com.yy.hiyo.im.view.d.a r3, @NotNull com.yy.hiyo.im.view.d.b r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "config");
        Intrinsics.checkNotNullParameter(r4, "callback");
        return new com.yy.hiyo.im.view.a(r2, r3, r4);
    }

    @NotNull
    public final List<BaseImMsg> sg() {
        PublicScreenView r0 = this.i;
        if (r0 == null) goto L7;
        List<BaseImMsg> r1 = r0.getShowingMsgs();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new ArrayList();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void t7(boolean r2) {
        PublicScreenView r0 = this.i;
        if (r0 == null) goto L6;
        r0.N0(r2);
        return;
    }

    public void ta(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        boolean r0 = false;
        com.yy.base.logger.m.l("PublicScreenPresenter", "setContainer", new Object[0]);
        com.yy.hiyo.channel.base.service.plugin.a r1 = getChannel().R2();
        if (r1 == null) goto L8;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L8;
        r0 = ChannelDefine.b(r2.mode);
    L8:
        if ((r5 instanceof YYPlaceHolderView) == false) goto L11;
        PublicScreenView r3 = new PublicScreenView(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), null, r0);
        this.i = r3;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.component.publicscreen.PublicScreenView");
        ((YYPlaceHolderView) r5).c(r3);
    L18:
        initView();
        return;
    L11:
        if (ff() == true) goto L13;
        return;
    L13:
        if (this.i == null) goto L16;
        return;
    L16:
        if ((r5 instanceof PublicScreenView) == false) goto L18;
        com.yy.hiyo.channel.cbase.utils.a.a(r5.getClass());
        this.i = (PublicScreenView) r5;
        goto L18
    }

    public final void tg(@NotNull com.yy.base.callback.a<Integer> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if (getChannel().t3().d4() < 10) goto L5;
        r3.onResponse(Integer.valueOf(getChannel().t3().d4()));
        return;
    L5:
        d1 r0 = getChannel().q().t3();
        if (r0 == null) goto L10;
        r0.wd(new i(r3, this));
        return;
    }

    protected final void ug(@NotNull final Message r4, @NotNull com.yy.hiyo.im.view.d.a r5, @Nullable final ImageMsg r6, @Nullable final BaseImMsg r7) {
        Intrinsics.checkNotNullParameter(r4, "actionMsg");
        Intrinsics.checkNotNullParameter(r5, "config");
        if (r5.a() != 0) goto L5;
        return;
    L5:
        int r0 = r4.arg1;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.k = rg(r1, r5, new PublicScreenPresenter$handleCheckEmojiBack$1(r7, this, r6, r4));
        PublicScreenView r8 = this.i;
        PopupWindow r9 = null;
        if (r8 == null) goto L10;
        RecyclerView r10 = r8.getChatList();
        if (r10 == null) goto L10;
        RecyclerView.a0 r11 = r10.findViewHolderForAdapterPosition(r0);
    L11:
        int[] r12 = new int[2];
        if (r11 == null) goto L16;
        View r2 = r11.itemView;
        if (r2 == null) goto L16;
        r2.getLocationInWindow(r12);
    L16:
        if (r11 == null) goto L36;
        View r13 = r11.itemView;
        if (r13 == null) goto L37;
        int r14 = r5.a();
        int r15 = com.yy.base.utils.w0.d(40.0f);
        int r3 = com.yy.base.utils.w0.d(28.0f);
        PublicScreenView r16 = this.i;
        if (r16 == null) goto L22;
        int r17 = r16.getTouchY();
    L23:
        int r18 = (r17 - (r15 * r14)) - r3;
        if (r18 >= 0) goto L26;
        r18 = 0;
    L26:
        Object r19 = this.k;
        if ((r19 instanceof PopupWindow) == false) goto L29;
        r9 = (PopupWindow) r19;
    L29:
        if (r9 == null) goto L38;
        PublicScreenView r20 = this.i;
        if (r20 == null) goto L33;
        int r21 = r20.getTouchX();
    L34:
        r9.showAtLocation(r13, 0, r21, r18);
        return;
    L33:
        r21 = 0;
        goto L34
    L38:
        return;
    L22:
        r17 = 0;
        goto L23
    L37:
        return;
    L36:
        return;
    L10:
        r11 = null;
        goto L11
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.j
    public void w6(@NotNull final BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        boolean r1 = true;
        if (r0 == null) goto L9;
        ChannelPluginData r2 = r0.yf();
        if (r2 == null) goto L9;
        if (r2.mode != 1) goto L9;
    L10:
        if (r1 == true) goto L12;
        tg(new t(r4, this));
        return;
    L12:
        Yf(r4);
        return;
    L9:
        r1 = false;
        goto L10
    }

    protected void xg(@NotNull Message r14) {
        Intrinsics.checkNotNullParameter(r14, "actionMsg");
        Object r0 = r14.obj;
        if ((r0 instanceof PureTextMsg) == false) goto L5;
    L14:
        Boolean r2 = null;
        if ((r0 instanceof BaseImMsg) == false) goto L17;
        BaseImMsg r1 = (BaseImMsg) r0;
    L19:
        if ((r0 instanceof PureTextMsg) == false) goto L21;
        PureTextMsg r3 = (PureTextMsg) r0;
    L23:
        if ((r0 instanceof ImageMsg) == false) goto L25;
        ImageMsg r4 = (ImageMsg) r0;
    L27:
        if ((r0 instanceof VoiceMsg) == false) goto L29;
        VoiceMsg r5 = (VoiceMsg) r0;
    L30:
        boolean r6 = true;
        com.yy.hiyo.im.view.d.a r7 = new com.yy.hiyo.im.view.d.a(1);
        long r8 = 0;
        if (r1 == null) goto L33;
        long r9 = r1.getFrom();
    L35:
        if (r9 <= 0) goto L41;
        if (r1 == null) goto L39;
        r8 = r1.getFrom();
    L39:
        if (r8 == com.yy.appbase.account.b.n()) goto L41;
        boolean r10 = true;
    L42:
        if (r3 == null) goto L44;
        boolean r11 = true;
    L45:
        r7.b = r11;
        boolean r12 = Gg();
        if (r12 == false) goto L48;
    L63:
        if (r4 == null) goto L65;
        r2 = Boolean.valueOf(r4.isEmojiImage());
    L65:
        r7.d = com.yy.appbase.extension.a.a(r2);
        r7.g = Hg(r1);
        r7.e = d6.a.a();
        ug(r14, r7, r4, r1);
        return;
    L48:
        if (((BottomPresenter) getPresenter(BottomPresenter.class)).vh() == true) goto L50;
    L52:
        r7.a = r10;
    L53:
        if (r12 == true) goto L61;
        if (r4 != null) goto L59;
        if (r5 != null) goto L59;
        if (r3 == null) goto L61;
        if (r3.isCanBeReported() == false) goto L61;
    L59:
        if (r10 == false) goto L61;
    L62:
        r7.c = r6;
    L61:
        r6 = false;
        goto L62
    L50:
        if (getChannel().t3().d4() > 1) goto L52;
        r7.a = false;
        goto L53
    L44:
        r11 = false;
    L41:
        r10 = false;
        goto L42
    L33:
        r9 = 0;
        goto L35
    L29:
        r5 = null;
        goto L30
    L25:
        r4 = null;
        goto L27
    L21:
        r3 = null;
        goto L23
    L17:
        r1 = null;
        goto L19
    L5:
        if ((r0 instanceof ImageMsg) == true) goto L14;
        if ((r0 instanceof VoiceMsg) == true) goto L14;
        if ((r0 instanceof ShareBigCardMsg) == true) goto L14;
        if ((r0 instanceof ShareSmallCardMsg) == true) goto L14;
        if ((r0 instanceof ShareBbsCardMsg) == true) goto L14;
    }

    public final void yg() {
        Object r0 = this.k;
        if ((r0 instanceof PopupWindow) == false) goto L5;
        PopupWindow r1 = (PopupWindow) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.isShowing() == false) goto L12;
        r1.dismiss();
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
