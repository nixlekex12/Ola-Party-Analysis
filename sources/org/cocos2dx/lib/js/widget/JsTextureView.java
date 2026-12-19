package org.cocos2dx.lib.js.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import org.cocos2dx.lib.common.widget.YYRuntimeTextureView;
import org.cocos2dx.lib.js.Cocos2dxEditBox;
import org.cocos2dx.lib.js.Cocos2dxHelper;
import org.cocos2dx.lib.js.Cocos2dxHelperData;

/* JADX INFO: loaded from: classes12.dex */
public class JsTextureView extends YYRuntimeTextureView {
    private int mLauncherId;

    public JsTextureView(Context r1) {
        super(r1);
    }

    public JsTextureView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public JsTextureView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private boolean isStopHandleTouchAndKeyEvents() {
        Cocos2dxHelperData r0 = Cocos2dxHelper.getCocos2dxHelperData(this.mLauncherId);
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.mStopHandleTouchAndKeyEvents;
    }

    @Override // org.cocos2dx.lib.common.widget.YYRuntimeTextureView, android.view.View
    public boolean onTouchEvent(MotionEvent r4) {
        int r0 = r4.getAction() & 255;
        if (r0 == 0) goto L12;
        if (r0 != 5) goto L15;
        if (isStopHandleTouchAndKeyEvents() == false) goto L12;
    L9:
        Cocos2dxEditBox.complete(this.mLauncherId);
        return true;
    L15:
        return super.onTouchEvent(r4);
    L12:
        if (isStopHandleTouchAndKeyEvents() == false) goto L15;
        goto L9
    }

    public void setLauncherId(int r1) {
        this.mLauncherId = r1;
    }
}
