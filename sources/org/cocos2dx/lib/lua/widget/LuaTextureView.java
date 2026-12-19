package org.cocos2dx.lib.lua.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import org.cocos2dx.lib.common.widget.YYRuntimeTextureView;
import org.cocos2dx.lib.lua.common.ILuaEditBoxEventHandler;

/* JADX INFO: loaded from: classes12.dex */
public class LuaTextureView extends YYRuntimeTextureView implements ILuaEditBoxEventHandler {
    public LuaTextureView(Context r1) {
        super(r1);
    }

    public LuaTextureView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public LuaTextureView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventHandler
    public void setBottomMargin(int r2) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) getLayoutParams();
        r0.bottomMargin = r2;
        setLayoutParams(r0);
    }

    @Override // org.cocos2dx.lib.lua.common.ILuaEditBoxEventHandler
    public void setSoftKeyboardShown(boolean r1) {
        this.mSoftKeyboardShown = r1;
    }
}
