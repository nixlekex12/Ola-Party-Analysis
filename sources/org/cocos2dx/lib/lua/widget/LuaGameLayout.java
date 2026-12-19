package org.cocos2dx.lib.lua.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes12.dex */
public class LuaGameLayout extends FrameLayout {
    private LuaEditBox mEditBox;

    public LuaGameLayout(Context r2) {
        this(r2, null);
    }

    public LuaGameLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public LuaGameLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private void init() {
        this.mEditBox = new LuaEditBox(getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        r0.leftMargin = 0;
        r0.bottomMargin = 0;
        r0.width = 10;
        r0.height = 10;
        r0.gravity = 83;
        addView(this.mEditBox, r0);
    }

    public LuaEditBox getEditBox() {
        return this.mEditBox;
    }
}
