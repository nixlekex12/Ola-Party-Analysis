package com.yy.hiyo.channel.component.announcement.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.weight.edit.FixEditTextView;

/* JADX INFO: loaded from: classes6.dex */
public class NoticeEditText extends YYEditText {
    private FixEditTextView.c f;

    public NoticeEditText(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public NoticeEditText(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r2) {
        super.onDraw(r2);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        m.e("NoticeEditText", e);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int r2) {
        if (r2 != 16908322) goto L10;
        FixEditTextView.c r3 = this.f;
        if (r3 == null) goto L11;
        r3.a();
        return true;
    L11:
        return true;
    L10:
        return super.onTextContextMenuItem(r2);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        return super.performLongClick();
    L4:
        e = move-exception;
        m.d("FixEdit", "Exception on long click, exception:", new Object[]{e.toString()});
        return false;
    }

    public void setTextPasteCallback(FixEditTextView.c r1) {
        this.f = r1;
    }
}
