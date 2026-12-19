package com.yy.hiyo.match_game;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class MatchGameController extends com.yy.framework.core.k implements e {

    @Nullable
    private MatchGameWindow mWindow;

    public MatchGameController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void openPage(String r9, List<MatchGameItemBean> r10, int r11) {
        if (r10.isEmpty() == false) goto L6;
        return;
    L6:
        if (r11 != 3) goto L8;
        String r4 = "";
    L18:
        if (this.mWindow != null) goto L20;
        Context r3 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r3, "mContext");
        this.mWindow = new MatchGameWindow(r3, r4, r10, this, r11);
    L20:
        this.mWindowMgr.r(this.mWindow, true);
        return;
    L8:
        if (r9 != null) goto L10;
    L13:
        boolean r0 = true;
    L14:
        if (r0 == false) goto L16;
        r9 = d1.p("key_last_match_game_id", "");
    L16:
        r4 = r9;
        goto L18
    L10:
        if (r9.length() == 0) goto L13;
        r0 = false;
        goto L14
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        if (r5.what != com.yy.appbase.a.n.a) goto L15;
        ArrayList r0 = r5.getData().getParcelableArrayList("match_game_ids");
        if (r0 == null) goto L16;
        String r1 = r5.getData().getString("match_gid");
        int r6 = r5.getData().getInt(RemoteMessageConst.FROM, -1);
        if (r6 == (-1)) goto L9;
    L13:
        openPage(r1, r0, r6);
        return;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L13;
        throw new RuntimeException("没有添加KEY_FROM");
    L16:
        return;
    }

    @Override // com.yy.hiyo.match_game.e
    public void onBack() {
        MatchGameWindow r0 = this.mWindow;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.mWindow = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.mWindow = null;
    }
}
