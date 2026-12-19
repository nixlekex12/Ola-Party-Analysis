package com.hago.android.discover.modules.match.top.question;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class LineSpacingTextView extends YYTextView {
    public LineSpacingTextView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() + 50);
    }
}
