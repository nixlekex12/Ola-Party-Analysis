package com.yy.hiyo.gamelist.home.videogame;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.network.g;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.gamelist.home.adapter.item.videogame.VideoGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.yylite.commonbase.hiido.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends k {

    @NotNull
    private static final C1932a d = null;

    @Nullable
    private VideoGameDownloadWindow a;
    private int b;
    private int c;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.videogame.a$a, reason: collision with other inner class name */
    private static final class C1932a {
        private C1932a() {
        }

        public /* synthetic */ C1932a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1932a(null);
    }

    public a(@Nullable m r1) {
        super(r1);
    }

    private final void vO(GameInfo r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.e.a;
        r0.obj = r4;
        Bundle r5 = new Bundle();
        r5.putInt(RemoteMessageConst.FROM, 0);
        r5.putString("first_ent_type", "12");
        r5.putString("second_ent_type", String.valueOf(this.b));
        r5.putString("third_ent_type", String.valueOf(this.c));
        r0.setData(r5);
        sendMessage(r0);
    }

    public final void exit() {
        this.mWindowMgr.p(true, this.a);
        this.a = null;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r8) {
        super.handleMessage(r8);
        VideoGameItemData r0 = null;
        if (r8 == null) goto L5;
        Integer r1 = Integer.valueOf(r8.what);
    L6:
        int r2 = com.yy.framework.core.d.VIDEO_GAME_DOWNLOAD;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() != r2) goto L24;
        Object r9 = r8.obj;
        if ((r9 instanceof VideoGameItemData) == false) goto L14;
        r0 = (VideoGameItemData) r9;
    L14:
        if (r0 != null) goto L16;
        return;
    L16:
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        VideoGameDownloadWindow r10 = new VideoGameDownloadWindow(r3, this, this, "VideoGameDownload", r0);
        this.a = r10;
        this.mWindowMgr.r(r10, true);
        this.b = p1.V(((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).k().currentSubTabId());
        AModuleData r11 = r0.moduleData;
        if (r11 == null) goto L19;
        int r12 = (int) r11.tabId;
    L20:
        this.c = r12;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "game_loading_pg_show").p("gid", r0.getGid()));
        if (g.N(this.mContext) == false) goto L25;
        tO(r0);
        return;
    L25:
        return;
    L19:
        r12 = 0;
        goto L20
    L24:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }

    public final void tO(@NotNull VideoGameItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L15;
        GameInfo r5 = r0.getGameInfoByGid(r4.getGid());
        if (r5 == null) goto L16;
        IGameService r1 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        boolean r2 = true;
        if (r1 != null) goto L9;
    L11:
        r2 = false;
    L12:
        if (r2 == false) goto L17;
        uO(r5);
        exit();
        return;
    L17:
        return;
    L9:
        if (r1.Jk(r5) != true) goto L11;
    L16:
        return;
    }

    public final void uO(@NotNull GameInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "gameInfo");
        exit();
        if (r5.getGameMode() != 8) goto L5;
        vO(r5);
        return;
    L5:
        LinkedHashMap r0 = new LinkedHashMap();
        Object r1 = v.r().m(l.W, r5.gid);
        if ((r1 instanceof String) == false) goto L8;
        r0.put("extend_game_action", r1);
    L8:
        r0.put("first_ent_type", 12);
        r0.put("second_ent_type", Integer.valueOf(this.b));
        r0.put("third_ent_type", Integer.valueOf(this.c));
        ((f) ServiceManagerProxy.getService(f.class)).Qs(r5, GameContextDef$JoinFrom.FROM_VIDEO_GAME_DOWNLOAD_PAGE, r0);
    }
}
