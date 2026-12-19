package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBigCardMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.RoundConerImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareBigViewHolder extends e<ShareBigCardMsg> {

    @NotNull
    private final kotlin.j s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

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

    public ShareBigViewHolder(@NotNull final View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, r3);
        this.s = kotlin.k.b(new ShareBigViewHolder$tvTitle$2(r2));
        this.t = kotlin.k.b(new ShareBigViewHolder$tvBtnPlay$2(r2));
        this.u = kotlin.k.b(new ShareBigViewHolder$rcivCover$2(r2));
        this.v = kotlin.k.b(new ShareBigViewHolder$tvDescription$2(r2));
        this.w = kotlin.k.b(new ShareBigViewHolder$gdvDownload$2(r2));
        this.x = kotlin.k.b(new ShareBigViewHolder$tvTag$2(r2));
        r2.setOnClickListener(new d6(this));
        GameDownloadingView r4 = getGdvDownload();
        r4.setMarkBackground(-1291845632);
        int r5 = com.yy.base.utils.w0.d(150.0f);
        r4.setType(2);
        r4.setProgressBarWidth(r5);
        r4.setDefaultProgressBarWidth(r5);
        r4.setDefaultLightWidth(r5);
        r4.setDownloadStateListener(new e6(this));
        r4.setProgressShow(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getBtnText() {
        ShareBigCardMsg r0 = (ShareBigCardMsg) E();
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getButtonText();
    L7:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        ShareBigCardMsg r3 = (ShareBigCardMsg) E();
        if (r3 == null) goto L11;
        r1 = r3.getButtonText();
    L11:
        Intrinsics.e(r1);
        return r1;
    L12:
        String r4 = com.yy.base.utils.x0.k(R.string.btn_join_game);
        Intrinsics.checkNotNullExpressionValue(r4, "{\n            ResourceUt….btn_join_game)\n        }");
        return r4;
    L5:
        r2 = null;
        goto L7
    }

    private final GameDownloadingView getGdvDownload() {
        return (GameDownloadingView) this.w.getValue();
    }

    private final RoundConerImageView getRcivCover() {
        return (RoundConerImageView) this.u.getValue();
    }

    private final YYTextView getTvBtnPlay() {
        return (YYTextView) this.t.getValue();
    }

    private final YYTextView getTvDescription() {
        return (YYTextView) this.v.getValue();
    }

    private final YYTextView getTvTag() {
        return (YYTextView) this.x.getValue();
    }

    private final YYTextView getTvTitle() {
        return (YYTextView) this.s.getValue();
    }

    public static /* synthetic */ void i0(ShareBigViewHolder r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void j0(ShareBigViewHolder r0, GameDownloadInfo.DownloadState r1) {
        m0(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void k0(ShareBigViewHolder r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        ShareBigCardMsg r9 = (ShareBigCardMsg) r7.E();
        if (r9 == null) goto L14;
        r7.l0(r9);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("share_content_id", r9.getId()).p("share_content_type", "3"));
        com.yy.yylite.commonbase.hiido.a r10 = com.yy.yylite.commonbase.hiido.a.o().d("20042069").p("function_id", "im_image_invite_click").p("gid", r9.getId());
        String r1 = "1";
        if (SystemUtils.r(r9.getFrom()) == false) goto L7;
        String r0 = "1";
    L8:
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("is_ai", r0);
        if (r9.getFrom() == com.yy.appbase.account.b.n()) goto L12;
        r1 = "2";
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r11.p("is_self", r1).p("invite_type", "2"));
        return;
    L7:
        r0 = "2";
        goto L8
    }

    private final void l0(ShareBigCardMsg r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.O;
        r0.obj = r3;
        com.yy.hiyo.component.publicscreen.callback.e r4 = this.d;
        if (r4 == null) goto L6;
        r4.b(r0);
        return;
    }

    private static final void m0(ShareBigViewHolder r1, GameDownloadInfo.DownloadState r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.setPlayBtn(r2);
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

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        n0((ShareBigCardMsg) r1);
    }

    public void n0(@Nullable ShareBigCardMsg r5) {
        super.P(r5);
        if (r5 == null) goto L20;
        getTvTitle().setText(r5.getTitle());
        com.yy.base.imageloader.g.R(getRcivCover(), r5.getImgUrl(), R.drawable.icon_default_photo);
        getTvDescription().setText(r5.getContent());
        if (r5.getShowBtn() == false) goto L7;
        YYTextView r0 = getTvBtnPlay();
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L13;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L13;
        GameInfo r4 = r3.getGameInfoByGid(r5.getId());
    L15:
        if (r4 == null) goto L17;
        getGdvDownload().setGameInfo(r4);
        GameDownloadInfo.DownloadState r6 = r4.downloadInfo.getState();
        Intrinsics.checkNotNullExpressionValue(r6, "this.downloadInfo.state");
        setPlayBtn(r6);
        getTvTag().setText(r4.getGname());
        YYTextView r7 = getTvTag();
        Intrinsics.checkNotNullExpressionValue(r7, "tvTag");
        com.yy.weight.extensions.k.Y(r7);
    L18:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "hago_share_link_show").p("hago_share_content_id", r5.getId()).p("hago_share_content_type", "3"));
        return;
    L17:
        YYTextView r8 = getTvTag();
        Intrinsics.checkNotNullExpressionValue(r8, "tvTag");
        com.yy.weight.extensions.k.E(r8);
    L13:
        r4 = null;
        goto L15
    L7:
        r0 = getTvBtnPlay();
        r1 = 8;
        goto L8
    }
}
