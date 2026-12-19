package com.yy.hiyo.channel.creator.sceneselect;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends r {

    @NotNull
    private final String b;

    @Nullable
    private Party3DSceneSelectWindow c;

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = "SceneSelectController";
    }

    private final void hideWindow() {
        String r0 = this.b;
        StringBuilder r1 = new StringBuilder();
        r1.append("hideWindow mWindow is null: ");
        if (this.c != null) goto L5;
        boolean r2 = true;
    L6:
        r1.append(r2);
        com.yy.base.logger.m.l(r0, r1.toString(), new Object[0]);
        Party3DSceneSelectWindow r3 = this.c;
        if (r3 == null) goto L10;
        this.mWindowMgr.p(true, r3);
        this.c = null;
        return;
    L10:
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r4);
        if (r4.what != com.yy.hiyo.channel.creator.b.a.a()) goto L9;
        Party3DSceneSelectWindow r0 = this.c;
        if (r0 == null) goto L7;
        this.mWindowMgr.p(false, r0);
    L7:
        h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        Party3DSceneSelectWindow r2 = new Party3DSceneSelectWindow(r1, (String) r4.obj, this);
        this.c = r2;
        this.mWindowMgr.r(r2, true);
        return;
    }

    public final void onBack() {
        hideWindow();
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        Party3DSceneSelectWindow r0 = this.c;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0.Oc();
    L6:
        return false;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.c, r2) == false) goto L6;
        this.c = null;
        return;
    }
}
