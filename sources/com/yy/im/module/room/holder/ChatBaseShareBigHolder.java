package com.yy.im.module.room.holder;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class ChatBaseShareBigHolder extends ChatBaseHolder {

    @Nullable
    private com.yy.im.model.a chatMessageData;

    @NotNull
    private final kotlin.j gdvDownload$delegate;

    @NotNull
    private final kotlin.j rcivCover$delegate;

    @NotNull
    private final kotlin.j tvBtnPlay$delegate;

    @NotNull
    private final kotlin.j tvDescription$delegate;

    @NotNull
    private final kotlin.j tvTag$delegate;

    @NotNull
    private final kotlin.j tvTime$delegate;

    @NotNull
    private final kotlin.j tvTitle$delegate;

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

    public ChatBaseShareBigHolder(@NotNull final View r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.tvTitle$delegate = kotlin.k.b(new ChatBaseShareBigHolder$tvTitle$2(r2));
        this.tvBtnPlay$delegate = kotlin.k.b(new ChatBaseShareBigHolder$tvBtnPlay$2(r2));
        this.rcivCover$delegate = kotlin.k.b(new ChatBaseShareBigHolder$rcivCover$2(r2));
        this.tvDescription$delegate = kotlin.k.b(new ChatBaseShareBigHolder$tvDescription$2(r2));
        this.tvTime$delegate = kotlin.k.b(new ChatBaseShareBigHolder$tvTime$2(r2));
        this.gdvDownload$delegate = kotlin.k.b(new ChatBaseShareBigHolder$gdvDownload$2(r2));
        this.tvTag$delegate = kotlin.k.b(new ChatBaseShareBigHolder$tvTag$2(r2));
        GameDownloadingView r4 = getGdvDownload();
        r4.setMarkBackground(-1291845632);
        int r5 = com.yy.base.utils.w0.d(150.0f);
        r4.setType(2);
        r4.setProgressBarWidth(r5);
        r4.setDefaultProgressBarWidth(r5);
        r4.setDefaultLightWidth(r5);
        r4.setDownloadStateListener(new s(this));
        r4.setProgressShow(true);
    }

    private final String getBtnText() {
        com.yy.im.model.a r0 = this.chatMessageData;
        String r1 = null;
        if (r0 == null) goto L7;
        ImMessageDBBean r2 = r0.a;
        if (r2 == null) goto L7;
        String r3 = r2.getReserve2();
    L9:
        if (TextUtils.isEmpty(r3) == true) goto L16;
        com.yy.im.model.a r4 = this.chatMessageData;
        if (r4 == null) goto L15;
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L15;
        r1 = r5.getReserve2();
    L15:
        Intrinsics.e(r1);
        return r1;
    L16:
        String r6 = com.yy.base.utils.x0.k(R.string.btn_join_game);
        Intrinsics.checkNotNullExpressionValue(r6, "{\n            ResourceUt….btn_join_game)\n        }");
        return r6;
    L7:
        r3 = null;
        goto L9
    }

    private final GameDownloadingView getGdvDownload() {
        return (GameDownloadingView) this.gdvDownload$delegate.getValue();
    }

    private final RoundConerImageView getRcivCover() {
        return (RoundConerImageView) this.rcivCover$delegate.getValue();
    }

    private final YYTextView getTvBtnPlay() {
        return (YYTextView) this.tvBtnPlay$delegate.getValue();
    }

    private final YYTextView getTvDescription() {
        return (YYTextView) this.tvDescription$delegate.getValue();
    }

    private final YYTextView getTvTag() {
        return (YYTextView) this.tvTag$delegate.getValue();
    }

    private final YYTextView getTvTime() {
        return (YYTextView) this.tvTime$delegate.getValue();
    }

    private final YYTextView getTvTitle() {
        return (YYTextView) this.tvTitle$delegate.getValue();
    }

    private static final void lambda$1$lambda$0(ChatBaseShareBigHolder r1, GameDownloadInfo.DownloadState r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setPlayBtn(r2);
    }

    private final void reportClickEvent(String r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_click").p("share_content_id", r4).p("share_content_type", "3"));
    }

    public static /* synthetic */ void s(ChatBaseShareBigHolder r0, GameDownloadInfo.DownloadState r1) {
        lambda$1$lambda$0(r0, r1);
    }

    private static final void setData$lambda$4(ChatBaseShareBigHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        String r0 = null;
        if (r4 == null) goto L13;
        com.yy.appbase.service.i0 r5 = (com.yy.appbase.service.i0) r4.U(com.yy.appbase.service.i0.class);
        if (r5 == null) goto L13;
        com.yy.im.model.a r1 = r2.chatMessageData;
        if (r1 == null) goto L11;
        ImMessageDBBean r6 = r1.a;
        if (r6 == null) goto L11;
        String r7 = r6.getJumpUrl();
    L12:
        r5.nO(r7);
    L11:
        r7 = null;
    L13:
        com.yy.im.model.a r8 = r2.chatMessageData;
        if (r8 == null) goto L18;
        ImMessageDBBean r9 = r8.a;
        if (r9 == null) goto L18;
        r0 = r9.getGameId();
    L18:
        if (r0 != null) goto L20;
        r0 = "";
    L20:
        r2.reportClickEvent(r0);
    }

    private final void setPlayBtn(GameDownloadInfo.DownloadState r2) {
        switch(a.a[r2.ordinal()]) {
            case 1: goto L6;
            case 2: goto L6;
            case 3: goto L6;
            case 4: goto L5;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L9;
        };
    L5:
        getTvBtnPlay().setEnabled(false);
        YYTextView r3 = getTvBtnPlay();
        String r0 = com.yy.base.utils.x0.k(R.string.short_tip_im_loading);
    L7:
        r3.setText(r0);
        return;
    L6:
        getTvBtnPlay().setEnabled(true);
        r3 = getTvBtnPlay();
        r0 = getBtnText();
        goto L7
    }

    public static /* synthetic */ void t(ChatBaseShareBigHolder r0, View r1) {
        setData$lambda$4(r0, r1);
    }

    @Override // com.yy.im.module.room.holder.ChatBaseHolder, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder, com.yy.base.memoryrecycle.views.g.a
    public /* bridge */ /* synthetic */ void onStartAnimation(com.yy.base.memoryrecycle.views.g r1, Animation r2) {
        com.yy.base.memoryrecycle.views.f.a(this, r1, r2);
    }

    public void setData(@NotNull com.yy.im.model.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.chatMessageData = r4;
        setFormatTimeInfo(getTvTime(), r4);
        ImMessageDBBean r5 = r4.a;
        if (r5 == null) goto L17;
        getTvTitle().setText(r5.getReserve1());
        com.yy.base.imageloader.g.R(getRcivCover(), r5.getImageUrl(), R.drawable.icon_default_photo);
        getTvDescription().setText(r5.getContent());
        if (r5.isSameCity() == false) goto L7;
        YYTextView r0 = getTvBtnPlay();
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L13;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L13;
        GameInfo r6 = r3.getGameInfoByGid(r5.getGameId());
    L14:
        if (r6 == null) goto L16;
        getGdvDownload().setGameInfo(r6);
        GameDownloadInfo.DownloadState r7 = r6.downloadInfo.getState();
        Intrinsics.checkNotNullExpressionValue(r7, "this.downloadInfo.state");
        setPlayBtn(r7);
        getTvTag().setText(r6.getGname());
    L16:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("share_content_id", r5.getGameId()).p("share_content_type", "3"));
    L13:
        r6 = null;
        goto L14
    L7:
        r0 = getTvBtnPlay();
        r1 = 8;
    L17:
        this.itemView.setOnClickListener(new r(this));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        setData((com.yy.im.model.a) r1);
    }
}
