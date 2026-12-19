package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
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
public final class ChatTeamUpGameCardSendHolder extends ChatBaseHolder {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final RoundImageView gameAvatar;

    @NotNull
    private String gameGid;

    @NotNull
    private final YYTextView gameId;

    @NotNull
    private final YYTextView gameName;

    @NotNull
    private final YYTextView gameNick;

    @NotNull
    private final YYTextView threeText;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.holder.ChatTeamUpGameCardSendHolder$a$a, reason: collision with other inner class name */
        public static final class C2605a extends BaseItemBinder<com.yy.im.model.a, ChatTeamUpGameCardSendHolder> {
            final /* synthetic */ com.yy.hiyo.mvp.base.h b;

            C2605a(com.yy.hiyo.mvp.base.h r1) {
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
            protected ChatTeamUpGameCardSendHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_im_team_up_game_card_send, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…card_send, parent, false)");
                return new ChatTeamUpGameCardSendHolder(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.im.model.a, ChatTeamUpGameCardSendHolder> a(@NotNull com.yy.hiyo.mvp.base.h r2) {
            Intrinsics.checkNotNullParameter(r2, "mvpContext");
            return new C2605a(r2);
        }
    }

    static {
        Companion = new a(null);
    }

    public ChatTeamUpGameCardSendHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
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
        this.gameGid = "";
        r2.setOnClickListener(new x1(this));
    }

    private static final void _init_$lambda$1(ChatTeamUpGameCardSendHolder r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        String r5 = CommonExtensionsKt.h(r3.gameGid);
        if (r5 == null) goto L6;
        WebEnvSettings r6 = new WebEnvSettings();
        r6.hideTitleBar = true;
        r6.url = UriProvider.n1(r5, Boolean.FALSE, Long.valueOf(com.yy.appbase.account.b.n()), false);
        ((com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class)).loadUrl(r6);
        return;
    }

    public static /* synthetic */ void s(ChatTeamUpGameCardSendHolder r0, View r1) {
        _init_$lambda$1(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        ImMessageDBBean r11 = r10.a();
        String r0 = null;
        if (r11 == null) goto L5;
        String r12 = r11.getExtra();
    L7:
        if (TextUtils.isEmpty(r12) == false) goto L30;
        return;
    L30:
        TeamUpGameInfoBean r4 = (TeamUpGameInfoBean) com.yy.base.utils.json.a.j(r12, TeamUpGameInfoBean.class);     // Catch: Exception -> L24
        if (r4 == null) goto L32;
        String r13 = r4.getGid();     // Catch: Exception -> L24
        this.gameGid = r13;     // Catch: Exception -> L24
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);     // Catch: Exception -> L24
        if (r2 == null) goto L14;
        GameInfo r14 = r2.getGameInfoByGid(r13);     // Catch: Exception -> L24
    L15:
        YYTextView r3 = this.gameName;     // Catch: Exception -> L24
        if (r14 == null) goto L18;
        String r5 = r14.getGname();     // Catch: Exception -> L24
    L19:
        r3.setText(r5);     // Catch: Exception -> L24
        RoundImageView r6 = this.gameAvatar;     // Catch: Exception -> L24
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L24
        if (r14 == null) goto L22;
        r0 = r14.getIconUrl();     // Catch: Exception -> L24
    L22:
        r7.append(r0);     // Catch: Exception -> L24
        r7.append(com.yy.base.utils.x1.s(75));     // Catch: Exception -> L24
        com.yy.base.imageloader.g.Q(r6, r7.toString());     // Catch: Exception -> L24
        TeamUpShowInfoUtils.c(TeamUpShowInfoUtils.a, 11, r4, kotlin.collections.r.p(new YYTextView[]{this.gameId, this.gameNick, this.threeText}), 0, 8, null);     // Catch: Exception -> L24
        return;
    L18:
        r5 = null;
        goto L19
    L14:
        r14 = null;
        goto L15
    L32:
        return;
    L24:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L28;
        com.yy.base.logger.m.w("ChatTeamUpGameCardSendHolder", e.toString(), new Object[0]);
        return;
    L28:
        throw e;
    L5:
        r12 = null;
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
