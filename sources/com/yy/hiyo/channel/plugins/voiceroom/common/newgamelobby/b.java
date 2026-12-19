package com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby;

import android.content.Context;
import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.yy.framework.core.k implements a {

    @Nullable
    private LobbyGameWindow a;

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO(com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a r4) {
        if (this.a != null) goto L6;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        LobbyGameWindow r0 = new LobbyGameWindow(r1, this, r4);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        Object r5 = r4.obj;
        if ((r5 instanceof com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a) == false) goto L13;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.GameLobbyContract.Presenter");
        tO((com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.matchlist.a) r5);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r4.what != com.yy.appbase.a.d.Z0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.newgamelobby.a
    public void onBack() {
        LobbyGameWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
