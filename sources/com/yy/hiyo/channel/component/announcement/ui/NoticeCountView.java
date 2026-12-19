package com.yy.hiyo.channel.component.announcement.ui;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public class NoticeCountView extends YYTextView {
    private int a;

    public NoticeCountView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public NoticeCountView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private void setTextStringSpannable(int r7) {
        String r0 = r7 + "/" + this.a;
        SpannableString r1 = new SpannableString(r0);
        ForegroundColorSpan r2 = new ForegroundColorSpan(Color.parseColor("#3f3f3f"));
        if (r7 >= this.a) goto L5;
        r1.setSpan(r2, 0, r0.length(), 17);
    L6:
        setText(r1);
        return;
    L5:
        String r8 = String.valueOf(r7);
        r1.setSpan(r2, r8.length(), r0.length(), 17);
        r1.setSpan(new ForegroundColorSpan(Color.parseColor("#ff001f")), 0, r8.length(), 17);
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setCurEditCount(int r2) {
        int r0 = this.a;
        if (r2 <= r0) goto L5;
        r2 = r0;
    L5:
        if (r2 >= 0) goto L7;
        r2 = 0;
    L7:
        setTextStringSpannable(r2);
    }

    public void setMaxCount(int r1) {
        this.a = r1;
    }
}
