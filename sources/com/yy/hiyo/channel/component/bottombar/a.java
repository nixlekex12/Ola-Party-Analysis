package com.yy.hiyo.channel.component.bottombar;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.GameAction;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    @Nullable
    private f a;
    private BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1261a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[GameDownloadInfo.DownloadState.values().length];
            a = r0;
            r0[GameDownloadInfo.DownloadState.downloading.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[GameDownloadInfo.DownloadState.download_finish.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public a(BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r1) {
        this.b = r1;
    }

    private void c(String r4) {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 != null) goto L5;
        return;
    L5:
        GameInfo r1 = r0.getGameInfoByGid(r4);
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.getGameMode() == 6) goto L11;
        return;
    L11:
        IndieGamePlayContext.Builder r2 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_GAME_GROUP);
        if (r4.equals("diaoyu_dl") == false) goto L14;
        GameAction r5 = new GameAction(1);
    L15:
        IndieGamePlayContext r6 = r2.gameAction(r5).build();
        ChannelDetailInfo r3 = this.b.Ze();
        if (r3 == null) goto L20;
        ChannelInfo r7 = r3.baseInfo;
        if (r7 == null) goto L20;
        String r8 = r7.gid;
    L21:
        r6.addExtendValue("extend_channel_id", r8);
        com.yy.hiyo.game.service.f r9 = (com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class);
        if (r9 != null) goto L24;
        return;
    L24:
        r9.Yx(r1, r6);
        return;
    L20:
        r8 = "";
        goto L21
    L14:
        r5 = GameAction.getDEFAULT();
        goto L15
    }

    public void a(@Nullable f r1) {
        this.a = r1;
    }

    public void b(@Nullable String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        com.yy.base.logger.m.w("BottomEnterGamePresente", "gid is null or empty", new Object[0]);
        return;
    L6:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "launch_fishing_game_click").p("gameid", r4));
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 != null) goto L9;
        return;
    L9:
        GameInfo r1 = r0.getGameInfoByGid(r4);
        if (r1 != null) goto L13;
        return;
    L13:
        if (r1.downloadInfo.isDownloading() == false) goto L15;
        return;
    L15:
        IGameService r2 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        if (r2 != null) goto L19;
        return;
    L19:
        if (r2.ry(r1) == false) goto L21;
        c(r4);
        return;
    L21:
        com.yy.base.event.kvo.a.c(r1.downloadInfo, this);
        r2.Wf(r1, GameDownloadInfo.DownloadType.no_pause);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onDownloadGame(com.yy.base.event.kvo.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.a == null) goto L16;
        GameDownloadInfo r4 = (GameDownloadInfo) r3.t();
        int r0 = C1261a.a[r4.getState().ordinal()];
        if (r0 != 1) goto L9;
        this.a.G3(1.0f);
        return;
    L9:
        if (r0 != 2) goto L17;
        this.a.G3(0.0f);
        com.yy.base.event.kvo.a.e(r4, this);
        c(r4.gameId);
        return;
    L17:
        return;
    }

    @KvoMethodAnnotation(name = "progress", sourceClass = GameDownloadInfo.class, thread = 1)
    public void onUpdateProgress(com.yy.base.event.kvo.b r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (this.a == null) goto L13;
        GameDownloadInfo r6 = (GameDownloadInfo) r5.t();
        if (r6.getState() == GameDownloadInfo.DownloadState.downloading) goto L10;
        this.a.G3(0.0f);
        return;
    L10:
        this.a.G3(((r6.getProgress() * 1.0f) / r6.getTotalBytes()) * 100.0f);
        return;
    }
}
