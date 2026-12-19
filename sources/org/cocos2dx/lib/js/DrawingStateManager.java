package org.cocos2dx.lib.js;

import java.util.Stack;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class DrawingStateManager {
    private Stack<DrawingState> mDrawingStateStack;

    public DrawingStateManager() {
        Stack<DrawingState> r0 = new Stack();
        this.mDrawingStateStack = r0;
        r0.push(new DrawingState());
    }

    public DrawingState getCurrentDrawingState() {
        return this.mDrawingStateStack.peek();
    }

    public void reset() {
        this.mDrawingStateStack.clear();
        this.mDrawingStateStack.push(new DrawingState());
    }

    public boolean restore() {
        if (this.mDrawingStateStack.size() <= 1) goto L6;
        this.mDrawingStateStack.pop();
        return true;
    L6:
        Log.w("DrawingStateManager", "mDrawingStateStack size isn't greater than 1, size: " + this.mDrawingStateStack.size());
        return false;
    }

    public void save() {
        Stack<DrawingState> r0 = this.mDrawingStateStack;
        r0.push(new DrawingState(r0.peek()));
    }
}
