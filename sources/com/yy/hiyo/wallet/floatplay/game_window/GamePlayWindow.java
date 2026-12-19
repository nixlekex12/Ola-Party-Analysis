package com.yy.hiyo.wallet.floatplay.game_window;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GamePlayWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    private final com.yy.hiyo.wallet.base.floatplay.a a;
    private boolean b;

    @Nullable
    private j c;

    public GamePlayWindow(@Nullable Context r2, @NotNull com.yy.hiyo.wallet.base.floatplay.a r3, @Nullable g0 r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        super(r2, r4, "GamePlayWindow");
        this.a = r3;
        setTransparent(true);
        setSingleTop(false);
        getBaseLayer().setBackgroundColor(x0.b(R.color.color_black_30));
        this.mWindowInfo.J(false);
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeShow() {
        super.beforeShow();
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        j r0 = this.c;
        if (r0 == null) goto L6;
        r0.onHidden();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        j r0 = this.c;
        if (r0 == null) goto L6;
        r0.onShown();
        return;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r2) {
        if (this.b == false) goto L6;
        return false;
    L6:
        return super.onTouchEvent(r2);
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    public final void setMini(boolean r2) {
        this.b = r2;
        if (r2 == false) goto L5;
        ViewGroup r3 = getBaseLayer();
        int r0 = 0;
    L6:
        r3.setBackgroundColor(r0);
        return;
    L5:
        r3 = getBaseLayer();
        r0 = x0.b(R.color.color_black_30);
        goto L6
    }

    public final void setWindowListener(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.c = r2;
    }

    public final void uc(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        getBaseLayer().removeAllViews();
        getBaseLayer().addView(r2);
    }
}
