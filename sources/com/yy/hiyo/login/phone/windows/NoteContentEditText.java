package com.yy.hiyo.login.phone.windows;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYEditText;

/* JADX INFO: loaded from: classes8.dex */
public class NoteContentEditText extends YYEditText {
    private a f;

    public interface a {
        void a(int r1, int r2);
    }

    public NoteContentEditText(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public NoteContentEditText(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int r2, int r3) {
        super.onSelectionChanged(r2, r3);
        a r0 = this.f;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    public void setSelectChanged(a r1) {
        this.f = r1;
    }
}
