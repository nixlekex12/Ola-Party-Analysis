package com.yy.hiyo.gamelist.home.videogame;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.adapter.item.videogame.VideoGameItemData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class VideoGameDownloadWindow extends DefaultWindow {

    @NotNull
    private static final a d = null;

    @NotNull
    private final com.yy.hiyo.gamelist.home.videogame.a a;

    @NotNull
    private final VideoGameItemData b;

    @NotNull
    private final d c;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public VideoGameDownloadWindow(@NotNull Context r2, @NotNull com.yy.hiyo.gamelist.home.videogame.a r3, @Nullable g0 r4, @Nullable String r5, @NotNull VideoGameItemData r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mController");
        Intrinsics.checkNotNullParameter(r6, "videoGameData");
        super(r2, r4, r5);
        this.a = r3;
        this.b = r6;
        d r7 = new d(r2, this, r6);
        this.c = r7;
        getBaseLayer().addView(r7);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i r0 = (i) ServiceManagerProxy.getService(i.class);
        if (r0 == null) goto L10;
        GameInfo r1 = r0.getGameInfoByGid(this.b.getGid());
        if (r1 == null) goto L11;
        IGameService r2 = (IGameService) ServiceManagerProxy.getService(IGameService.class);
        if (r2 == null) goto L12;
        r2.JB(r1);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        if (r2 != 0) goto L5;
        this.c.z3();
        return;
    L5:
        if (r2 != 4) goto L7;
    L9:
        this.c.onHidden();
        return;
    L7:
        if (r2 == 8) goto L9;
    }

    public final void uc(@NotNull VideoGameItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a.tO(r2);
    }

    public final void wc() {
        this.a.exit();
    }

    public final void xc(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "gameInfo");
        this.a.uO(r2);
    }
}
