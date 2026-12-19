package com.tencent.tcr.sdk.api.view;

import androidx.annotation.NonNull;
import com.tencent.tcr.sdk.api.Mouse;
import com.tencent.tcr.sdk.api.TcrSession;

/* JADX INFO: loaded from: classes4.dex */
public class PcClickListener implements PcTouchListener.OnClickListener {
    private Mouse.KeyType mMouseKeyType;

    @NonNull
    private final TcrSession mTcrSession;

    public PcClickListener(@NonNull TcrSession r2) {
        this.mMouseKeyType = Mouse.KeyType.LEFT;
        this.mTcrSession = r2;
    }

    private void mouseClick(boolean r3) {
        this.mTcrSession.getMouse().onMouseKey(this.mMouseKeyType, r3);
    }

    @Override // com.tencent.tcr.sdk.api.view.PcTouchListener.OnClickListener
    public void onClickDown() {
        mouseClick(true);
    }

    @Override // com.tencent.tcr.sdk.api.view.PcTouchListener.OnClickListener
    public void onClickUp() {
        mouseClick(false);
    }

    public void setMouseKey(Mouse.KeyType r1) {
        this.mMouseKeyType = r1;
    }
}
