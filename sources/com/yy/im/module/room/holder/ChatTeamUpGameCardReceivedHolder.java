package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.cbase.module.teamup.utils.TeamUpShowInfoUtils;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ChatTeamUpGameCardReceivedHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final HeadFrameImageView avatar;

    @NotNull
    private final RoundImageView gameAvatar;

    @NotNull
    private String gameGid;

    @NotNull
    private final YYTextView gameId;

    @NotNull
    private String gameIdText;

    @NotNull
    private final YYTextView gameName;

    @NotNull
    private final YYTextView gameNick;

    @NotNull
    private final YYTextView threeText;

    @NotNull
    private final YYTextView timeTv;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatTeamUpGameCardReceivedHolder$a$a, reason: collision with other inner class name */
        public static final class C2604a extends BaseItemBinder<com.yy.im.model.a, ChatTeamUpGameCardReceivedHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2604a(com.yy.hiyo.mvp.base.h r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected ChatTeamUpGameCardReceivedHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_im_team_up_game_card_received, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…_received, parent, false)");
                return new ChatTeamUpGameCardReceivedHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatTeamUpGameCardReceivedHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2604a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatTeamUpGameCardReceivedHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super(r2, r3);
        View r4 = r2.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_game_name)");
        this.gameName = (YYTextView) r4;
        View r5 = r2.findViewById(R.id.ownerGameAvatar);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.ownerGameAvatar)");
        this.gameAvatar = (RoundImageView) r5;
        View r6 = r2.findViewById(R.id.game_id);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.game_id)");
        this.gameId = (YYTextView) r6;
        View r7 = r2.findViewById(R.id.game_nick);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.game_nick)");
        this.gameNick = (YYTextView) r7;
        View r8 = r2.findViewById(R.id.three_text);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.three_text)");
        this.threeText = (YYTextView) r8;
        this.gameIdText = "";
        this.gameGid = "";
        View r9 = r2.findViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_time)");
        this.timeTv = (YYTextView) r9;
        View r10 = r2.findViewById(R.id.iv_user_avatar);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.iv_user_avatar)");
        this.avatar = (HeadFrameImageView) r10;
        r2.setOnClickListener(new w1(this));
    }

    private static final void _init_$lambda$2(ChatTeamUpGameCardReceivedHolder r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        String r6 = CommonExtensionsKt.h(r4.gameGid);
        if (r6 == null) goto L10;
        com.yy.im.model.a r7 = r4.getData();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        com.yy.im.model.a r8 = r7;
        if (r8 == null) goto L11;
        ImMessageDBBean r9 = r8.a;
        if (r9 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r9, CrashHianalyticsData.MESSAGE);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.hideTitleBar = true;
        r0.url = UriProvider.n1(r6, Boolean.TRUE, Long.valueOf(r9.getUid()), false);
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r0);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void s(ChatTeamUpGameCardReceivedHolder r0, View r1) {
        _init_$lambda$2(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        super.setData(r11);
        ImMessageDBBean r0 = r11.a();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getExtra();
    L7:
        if (TextUtils.isEmpty(r2) == false) goto L33;
        return;
    L33:
        setFormatTimeInfo(this.timeTv, r11);     // Catch: Exception -> L27
        showAvatar(this.avatar.getCircleImageView(), getUserInfo(r11.a.getUid()));     // Catch: Exception -> L27
        TeamUpGameInfoBean r5 = (TeamUpGameInfoBean) com.yy.base.utils.json.a.j(r2, TeamUpGameInfoBean.class);     // Catch: Exception -> L27
        if (r5 == null) goto L35;
        String r12 = r5.getGid();     // Catch: Exception -> L27
        this.gameGid = r12;     // Catch: Exception -> L27
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);     // Catch: Exception -> L27
        if (r3 == null) goto L14;
        GameInfo r13 = r3.getGameInfoByGid(r12);     // Catch: Exception -> L27
    L15:
        YYTextView r4 = this.gameName;     // Catch: Exception -> L27
        if (r13 == null) goto L18;
        String r6 = r13.getGname();     // Catch: Exception -> L27
    L19:
        r4.setText(r6);     // Catch: Exception -> L27
        RoundImageView r7 = this.gameAvatar;     // Catch: Exception -> L27
        StringBuilder r8 = new StringBuilder();     // Catch: Exception -> L27
        if (r13 == null) goto L22;
        r1 = r13.getIconUrl();     // Catch: Exception -> L27
    L22:
        r8.append(r1);     // Catch: Exception -> L27
        r8.append(com.yy.base.utils.x1.s(75));     // Catch: Exception -> L27
        com.yy.base.imageloader.g.Q(r7, r8.toString());     // Catch: Exception -> L27
        com.yy.im.module.room.refactor.a r14 = getEventCallback();     // Catch: Exception -> L27
        if (r14 == null) goto L25;
        r14.z(r2);     // Catch: Exception -> L27
    L25:
        this.gameId.setText(com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.im_team_up_game_id), new Object[]{r5.getId()}));     // Catch: Exception -> L27
        this.gameIdText = r5.getId();     // Catch: Exception -> L27
        this.gameNick.setText(r5.getNick());     // Catch: Exception -> L27
        TeamUpShowInfoUtils.c(TeamUpShowInfoUtils.a, 11, r5, kotlin.collections.r.p(new YYTextView[]{this.gameId, this.gameNick, this.threeText}), 0, 8, null);     // Catch: Exception -> L27
        return;
    L18:
        r6 = null;
        goto L19
    L14:
        r13 = null;
        goto L15
    L35:
        return;
    L27:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L31;
        com.yy.base.logger.m.w("ChatTeamUpGameCardReceivedHolder", e.toString(), new Object[0]);
        return;
    L31:
        throw e;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
