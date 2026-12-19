package com.yy.weight.textview;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class MarqueeTextView extends YYTextView {
    private boolean a;
    private boolean b;

    class a implements View.OnLongClickListener {
        final /* synthetic */ MarqueeTextView a;

        a(MarqueeTextView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View r1) {
            return true;
        }
    }

    public MarqueeTextView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = true;
        this.b = true;
        setMarquee(true);
        setOnLongClickListener(new a(this));
    }

    public void b() {
        this.b = false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.a == false) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        if (r1 == false) goto L5;
        super.onFocusChanged(r1, r2, r3);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent r2) {
        if (this.b == true) goto L5;
        return false;
    L5:
        return super.onTouchEvent(r2);
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean r1) {
        if (r1 == false) goto L5;
        super.onWindowFocusChanged(r1);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    public boolean performLongClick() {
        return super.performLongClick();
    L4:
        th = move-exception;
        m.e(this, th);
        return false;
    }

    public void setMarquee(boolean r1) {
        this.a = r1;
        setFocusable(r1);
        setFocusableInTouchMode(r1);
        setHorizontallyScrolling(r1);
    }
}
