package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.game.base.GameMsgBean;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.im.ui.widget.ImTimeTextView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
@SourceDebugExtension
public abstract class AbstractChatGameInviteNewHolder extends ChatBaseHolder {

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @Nullable
    private final GameDownloadingView gdvDownload;

    @Nullable
    private final RoundConerImageView rcivCover;

    @Nullable
    private final YYTextView tvBtnPlay;

    @Nullable
    private final YYTextView tvDescription;

    @Nullable
    private final YYTextView tvTag;

    @Nullable
    private final YYTextView tvTitle;

    @Nullable
    private final ImTimeTextView tv_time;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            r0[GameDownloadInfo.DownloadState.download_finish.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L23:
            r0[GameDownloadInfo.DownloadState.download_fail.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L35:
            r0[GameDownloadInfo.DownloadState.download_not.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[GameDownloadInfo.DownloadState.download_complete.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L27:
            r0[GameDownloadInfo.DownloadState.download_pause.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L21:
            r0[GameDownloadInfo.DownloadState.download_start.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L29:
            r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L31:
            r0[GameDownloadInfo.DownloadState.download_wait.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L11:
            a = r0;
        }
    }

    public AbstractChatGameInviteNewHolder(@NotNull View r2, @NotNull com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "adapter");
        super(r2, r3);
        GameDownloadingView r4 = (GameDownloadingView) r2.findViewById(R.id.gdvDownload);
        this.gdvDownload = r4;
        this.tvTitle = (YYTextView) r2.findViewById(R.id.tvTitle);
        this.tvDescription = (YYTextView) r2.findViewById(R.id.tvDescription);
        this.tvBtnPlay = (YYTextView) r2.findViewById(R.id.tvBtnPlay);
        this.rcivCover = (RoundConerImageView) r2.findViewById(R.id.rcivCover);
        this.tvTag = (YYTextView) r2.findViewById(R.id.tvTag);
        this.tv_time = (ImTimeTextView) r2.findViewById(R.id.tv_time);
        if (r4 == null) goto L6;
        r4.setMarkBackground(-1291845632);
        int r5 = com.yy.base.utils.w0.d(150.0f);
        r4.setType(2);
        r4.setProgressBarWidth(r5);
        r4.setDefaultProgressBarWidth(r5);
        r4.setDefaultLightWidth(r5);
        r4.setDownloadStateListener(new i(this));
        r4.setProgressShow(true);
        return;
    }

    private final String getBtnText() {
        com.yy.im.model.a r0 = this.chatMessageData;
        if (r0 == null) goto L7;
        ImMessageDBBean r1 = r0.a;
        if (r1 == null) goto L7;
        String r2 = r1.getReserve3();
    L9:
        if (r2 != null) goto L11;
        r2 = "";
    L11:
        String r3 = com.yy.base.utils.json.a.f(r2).optString("inviteBtnText", "");
        if (TextUtils.isEmpty(r3) == true) goto L14;
        String r4 = "{\n            btnText\n        }";
    L15:
        Intrinsics.checkNotNullExpressionValue(r3, r4);
        return r3;
    L14:
        r3 = com.yy.base.utils.x0.k(R.string.btn_join_game);
        r4 = "{\n            ResourceUt….btn_join_game)\n        }";
    L7:
        r2 = null;
        goto L9
    }

    private final void handleContentClick(View r8, com.yy.im.model.a r9) {
        GameDownloadingView r0 = this.gdvDownload;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L11:
        com.yy.im.module.room.refactor.a r2 = getEventCallback();
        if (r2 == null) goto L14;
        r2.o(r8, r9);
    L14:
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_image_invite_click");
        com.yy.im.model.a r11 = this.chatMessageData;
        Long r3 = null;
        if (r11 == null) goto L19;
        ImMessageDBBean r12 = r11.a;
        if (r12 == null) goto L19;
        String r13 = r12.getGameId();
    L20:
        com.yy.yylite.commonbase.hiido.a r14 = r10.p("gid", r13);
        com.yy.im.model.a r15 = this.chatMessageData;
        if (r15 == null) goto L25;
        ImMessageDBBean r16 = r15.a;
        if (r16 == null) goto L25;
        r3 = Long.valueOf(r16.getUid());
    L25:
        Intrinsics.e(r3);
        boolean r17 = SystemUtils.r(r3.longValue());
        String r4 = "1";
        if (r17 == false) goto L28;
        String r18 = "1";
    L29:
        com.yy.yylite.commonbase.hiido.a r19 = r14.p("is_ai", r18);
        com.yy.im.model.a r20 = this.chatMessageData;
        if (r20 == null) goto L36;
        ImMessageDBBean r21 = r20.a;
        if (r21 == null) goto L36;
        if (r21.getUid() != com.yy.appbase.account.b.n()) goto L36;
        r1 = true;
    L36:
        if (r1 == true) goto L39;
        r4 = "2";
    L39:
        com.yy.yylite.commonbase.hiido.i.O(r19.p("is_self", r4).p("invite_type", "2"));
        return;
    L28:
        r18 = "2";
    L19:
        r13 = null;
        goto L20
    L5:
        if (r0.isDownloading() == false) goto L11;
        GameDownloadingView r22 = this.gdvDownload;
        if (r22 == null) goto L10;
        r22.pause();
        goto L14
    L10:
        com.yy.appbase.ui.toast.h.g(com.yy.base.utils.x0.k(R.string.no_download_tips), 0);
        goto L14
    }

    private static final void lambda$1$lambda$0(AbstractChatGameInviteNewHolder r1, GameDownloadInfo.DownloadState r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setPlayBtn(r2);
    }

    private final void reportInviteShow(ImMessageDBBean r9) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_image_invite_show").p("gid", r9.getGameId());
        String r2 = "1";
        if (SystemUtils.r(r9.getUid()) == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r3 = r0.p("is_ai", r1);
        if (r9.getUid() == com.yy.appbase.account.b.n()) goto L10;
        r2 = "2";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r3.p("is_self", r2).p("invite_type", "2"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    private final void reportShowEvent(final ImMessageDBBean r2) {
        com.yy.base.taskexecutor.u.q(new h(r2));
    }

    private static final void reportShowEvent$lambda$7(ImMessageDBBean r4) {
        Intrinsics.checkNotNullParameter(r4, "$messageDBBean");
        GameMsgBean r0 = (GameMsgBean) com.yy.base.utils.json.a.j(r4.getReserve3().toString(), GameMsgBean.class);     // Catch: Exception -> L5
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028013").p("function_id", "8").p("gid", r0.getGameId()).p("act_uid", String.valueOf(r4.getUid())));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("AbstractChatGameInviteHolder", e);
    }

    public static /* synthetic */ void s(ImMessageDBBean r0) {
        reportShowEvent$lambda$7(r0);
    }

    private static final void setData$lambda$5$lambda$4$lambda$2(AbstractChatGameInviteNewHolder r1, com.yy.im.model.a r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.handleContentClick(r3, r2);
    }

    private final void setPlayBtn(GameDownloadInfo.DownloadState r2) {
        switch(a.a[r2.ordinal()]) {
            case 1: goto L13;
            case 2: goto L13;
            case 3: goto L13;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L23;
        };
    L5:
        YYTextView r3 = this.tvBtnPlay;
        if (r3 == null) goto L9;
        r3.setEnabled(false);
    L9:
        YYTextView r4 = this.tvBtnPlay;
        if (r4 == null) goto L24;
        String r0 = com.yy.base.utils.x0.k(R.string.short_tip_im_loading);
    L21:
        r4.setText(r0);
        return;
    L24:
        return;
    L13:
        YYTextView r5 = this.tvBtnPlay;
        if (r5 == null) goto L17;
        r5.setEnabled(true);
    L17:
        r4 = this.tvBtnPlay;
        if (r4 == null) goto L25;
        r0 = getBtnText();
        goto L21
    L25:
        return;
    }

    public static /* synthetic */ void t(AbstractChatGameInviteNewHolder r0, com.yy.im.model.a r1, View r2) {
        setData$lambda$5$lambda$4$lambda$2(r0, r1, r2);
    }

    public static /* synthetic */ void u(AbstractChatGameInviteNewHolder r0, GameDownloadInfo.DownloadState r1) {
        lambda$1$lambda$0(r0, r1);
    }

    @Nullable
    public final GameDownloadingView getGdvDownload() {
        return this.gdvDownload;
    }

    @Nullable
    public final RoundConerImageView getRcivCover() {
        return this.rcivCover;
    }

    @Nullable
    public final YYTextView getTvBtnPlay() {
        return this.tvBtnPlay;
    }

    @Nullable
    public final YYTextView getTvDescription() {
        return this.tvDescription;
    }

    @Nullable
    public final YYTextView getTvTag() {
        return this.tvTag;
    }

    @Nullable
    public final YYTextView getTvTitle() {
        return this.tvTitle;
    }

    @Nullable
    public final ImTimeTextView getTv_time() {
        return this.tv_time;
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull final com.yy.im.model.a r9) {
        String r0 = "";
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        super.setData(r9);
        this.chatMessageData = r9;
        ImMessageDBBean r1 = r9.a;
        if (r1 == null) goto L37;
        this.itemView.setOnClickListener(new j(this, r9));
        setFormatTimeInfo(this.tv_time, r9);
        JSONObject r3 = com.yy.base.utils.json.a.f(r1.getReserve3());     // Catch: Exception -> L34
        String r4 = r3.optString("gameId", "");     // Catch: Exception -> L34
        YYTextView r5 = this.tvTitle;     // Catch: Exception -> L34
        if (r5 == null) goto L9;
        r5.setText(r3.optString("inviteTitle", ""));     // Catch: Exception -> L34
    L9:
        YYTextView r6 = this.tvDescription;     // Catch: Exception -> L34
        if (r6 == null) goto L13;
        r6.setText(r3.optString("inviteContent", ""));     // Catch: Exception -> L34
    L13:
        com.yy.base.imageloader.g.R(this.rcivCover, r3.optString("inviteImage", ""), R.drawable.icon_default_photo);     // Catch: Exception -> L34
        boolean r7 = r3.optBoolean("showButton", true);     // Catch: Exception -> L34
        YYTextView r8 = this.tvBtnPlay;     // Catch: Exception -> L34
        if (r8 == null) goto L20;
        if (r7 == false) goto L18;
        int r10 = 0;
    L19:
        r8.setVisibility(r10);     // Catch: Exception -> L34
        goto L20
    L18:
        r10 = 8;
    L20:
        GameInfo r11 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4);     // Catch: Exception -> L34
        YYTextView r12 = this.tvTag;     // Catch: Exception -> L34
        if (r12 == null) goto L28;
        if (r11 == null) goto L27;
        String r13 = r11.getGname();     // Catch: Exception -> L34
        if (r13 == null) goto L27;
        r0 = r13;
    L27:
        r12.setText(r0);     // Catch: Exception -> L34
    L28:
        if (r11 == null) goto L36;
        GameDownloadingView r2 = this.gdvDownload;     // Catch: Exception -> L34
        if (r2 == null) goto L32;
        r2.setGameInfo(r11);     // Catch: Exception -> L34
    L32:
        GameDownloadInfo.DownloadState r14 = r11.downloadInfo.getState();     // Catch: Exception -> L34
        Intrinsics.checkNotNullExpressionValue(r14, "it.downloadInfo.state");     // Catch: Exception -> L34
        setPlayBtn(r14);     // Catch: Exception -> L34
        Unit r15 = Unit.a;     // Catch: Exception -> L34
    L36:
        reportInviteShow(r1);
    L34:
        e = move-exception;
        com.yy.base.logger.m.d("AbstractChatGameInviteHolder", "parse json error: " + e, new Object[0]);
        Unit r16 = Unit.a;
    L37:
        ImMessageDBBean r17 = r9.a;
        if (r17 == null) goto L43;
        reportShowEvent(r17);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
