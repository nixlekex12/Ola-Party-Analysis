package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.GameMsgBean;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.rclayout.RCRelativeLayout;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractChatGameInviteHolder extends ChatBaseHolder {

    @Nullable
    private final RCRelativeLayout download_view_container;

    @Nullable
    private final GameDownloadingView gameDownloadView;

    @Nullable
    private final RoundImageView inviteIcon;

    @Nullable
    private final YYTextView inviteJoin;

    @Nullable
    private final YYTextView inviteText;
    private boolean isDownloading;

    public AbstractChatGameInviteHolder(@NotNull View r5, @Nullable com.yy.hiyo.mvp.base.h r6) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, r6);
        RCRelativeLayout r0 = (RCRelativeLayout) r5.findViewById(R.id.download_view_container);
        this.download_view_container = r0;
        GameDownloadingView r7 = (GameDownloadingView) r5.findViewById(R.id.download_view_container);
        this.gameDownloadView = r7;
        this.inviteIcon = (RoundImageView) r5.findViewById(R.id.invite_icon);
        YYTextView r1 = (YYTextView) r5.findViewById(R.id.invite_join);
        this.inviteJoin = r1;
        this.inviteText = (YYTextView) r5.findViewById(R.id.invite_text);
        if (com.yy.base.utils.e0.i() == false) goto L8;
        if (r0 == null) goto L6;
        r0.setTopLeftRadius(com.yy.base.utils.w0.d(16.0f));
    L6:
        if (r0 == null) goto L13;
        int r8 = com.yy.base.utils.w0.d(2.0f);
    L12:
        r0.setTopRightRadius(r8);
    L13:
        initDownloadView();
        if (r7 == null) goto L16;
        r7.setDownloadStateListener(new e(this));
    L16:
        if (r1 == null) goto L19;
        r1.setOnClickListener(new f(this));
        return;
    L19:
        return;
    L8:
        if (r0 == null) goto L10;
        r0.setTopLeftRadius(com.yy.base.utils.w0.d(2.0f));
    L10:
        if (r0 == null) goto L13;
        r8 = com.yy.base.utils.w0.d(16.0f);
        goto L12
    }

    private final void initDownloadView() {
        int r0 = com.yy.base.utils.w0.d(100.0f);
        GameDownloadingView r1 = this.gameDownloadView;
        if (r1 == null) goto L5;
        r1.setType(2);
    L5:
        GameDownloadingView r2 = this.gameDownloadView;
        if (r2 == null) goto L8;
        r2.setProgressBarWidth(r0);
    L8:
        GameDownloadingView r3 = this.gameDownloadView;
        if (r3 == null) goto L11;
        r3.setDefaultProgressBarWidth(r0);
    L11:
        GameDownloadingView r4 = this.gameDownloadView;
        if (r4 == null) goto L15;
        r4.setDefaultLightWidth(com.yy.base.utils.w0.d(195.0f));
        return;
    }

    private static final void lambda$2$lambda$0(AbstractChatGameInviteHolder r4, GameDownloadInfo.DownloadState r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("AbstractChatGameInviteHolder", "mDownloadView onStateChange gid: %s, state: %s, isDownloading: %b", new Object[]{r4.gameDownloadView.getGid(), r5, Boolean.valueOf(r4.isDownloading)});
        if (r5 == GameDownloadInfo.DownloadState.download_finish) goto L5;
        return;
    L5:
        if (r4.isDownloading == false) goto L9;
        com.yy.im.module.room.refactor.a r6 = r4.getEventCallback();
        if (r6 == null) goto L9;
        r6.o(r4.inviteJoin, r4.getData());
    L9:
        r4.isDownloading = false;
    }

    private static final void lambda$2$lambda$1(AbstractChatGameInviteHolder r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.base.logger.m.l("AbstractChatGameInviteHolder", "join click %s", new Object[]{r5.getData()});
        GameDownloadingView r1 = r5.gameDownloadView;
        if (r1 != null) goto L5;
    L12:
        com.yy.im.module.room.refactor.a r2 = r5.getEventCallback();
        if (r2 == null) goto L15;
        r2.o(r6, r5.getData());
    L15:
        r5.isDownloading = true;
        return;
    L5:
        if (r1.isDownloading() == false) goto L12;
        GameDownloadingView r7 = r5.gameDownloadView;
        if (r7 == null) goto L11;
        if (r7 == null) goto L17;
        r7.pause();
        return;
    L17:
        return;
    L11:
        com.yy.appbase.ui.toast.h.g(com.yy.base.utils.x0.k(R.string.no_download_tips), 0);
    }

    private final void reportShowEvent(final ImMessageDBBean r2) {
        com.yy.base.taskexecutor.u.q(new g(r2));
    }

    private static final void reportShowEvent$lambda$3(ImMessageDBBean r4) {
        Intrinsics.checkNotNullParameter(r4, "$messageDBBean");
        GameMsgBean r0 = (GameMsgBean) com.yy.base.utils.json.a.j(r4.getReserve3().toString(), GameMsgBean.class);     // Catch: Exception -> L5
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "8").p("gid", r0.getGameId()).p("act_uid", String.valueOf(r4.getUid())));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("AbstractChatGameInviteHolder", e);
    }

    public static /* synthetic */ void s(AbstractChatGameInviteHolder r0, View r1) {
        lambda$2$lambda$1(r0, r1);
    }

    public static /* synthetic */ void t(AbstractChatGameInviteHolder r0, GameDownloadInfo.DownloadState r1) {
        lambda$2$lambda$0(r0, r1);
    }

    public static /* synthetic */ void u(ImMessageDBBean r0) {
        reportShowEvent$lambda$3(r0);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        ImMessageDBBean r1 = r5.a;
        Intrinsics.checkNotNullExpressionValue(r1, "data.message");
        reportShowEvent(r1);
        com.yy.base.imageloader.g.R(this.inviteIcon, r5.a.getImageUrl(), R.drawable.icon_default_photo);
        YYTextView r2 = this.inviteText;
        if (r2 == null) goto L21;
        r2.setText(r5.a.getContent());
    L21:
        String r6 = com.yy.base.utils.json.a.f(r5.a.getReserve3()).optString("gameId");     // Catch: JSONException -> L18
        GameDownloadingView r3 = this.gameDownloadView;     // Catch: JSONException -> L18
        if (r3 == null) goto L9;
        String r4 = r3.getGid();     // Catch: JSONException -> L18
    L11:
        if (TextUtils.equals(r6, r4) == true) goto L13;
        this.isDownloading = false;     // Catch: JSONException -> L18
    L13:
        GameInfo r7 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6);     // Catch: JSONException -> L18
        GameDownloadingView r8 = this.gameDownloadView;     // Catch: JSONException -> L18
        if (r8 == null) goto L16;
        r8.setGameInfo(r7);     // Catch: JSONException -> L18
    L16:
        com.yy.base.logger.m.l("AbstractChatGameInviteHolder", "updateItem gid: %s, isDownloading: %b", new Object[]{r6, Boolean.valueOf(this.isDownloading)});     // Catch: JSONException -> L18
        return;
    L9:
        r4 = null;
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("AbstractChatGameInviteHolder", e);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
