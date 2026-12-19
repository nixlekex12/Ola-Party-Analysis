package com.yy.weight.edit;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
public class UdbEditText extends YYEditText {
    View f;
    int g;

    class a implements View.OnClickListener {
        final /* synthetic */ UdbEditText a;

        a(UdbEditText r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.setText("");
            this.a.requestFocus();
        }
    }

    public UdbEditText(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.g = Integer.MIN_VALUE;
    }

    public UdbEditText(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.g = Integer.MIN_VALUE;
    }

    private void g() {
        View r0 = this.f;
        if (r0 == null) goto L5;
    L7:
        if (r0 == null) goto L9;
    L14:
        View r1 = this.f;
        if (r1 != null) goto L17;
        return;
    L17:
        if (isFocused() == true) goto L19;
    L21:
        int r2 = 4;
    L22:
        r1.setVisibility(r2);
        return;
    L19:
        if (getText().toString().length() <= 0) goto L21;
        r2 = 0;
        goto L22
    L9:
        if (this.g == Integer.MIN_VALUE) goto L14;
        View r3 = getRootView().findViewById(this.g);
        this.f = r3;
        if (r3 == null) goto L13;
        r3.setOnClickListener(new a(this));
        goto L14
    L13:
        this.g = Integer.MIN_VALUE;
        goto L14
    L5:
        if (this.g != Integer.MIN_VALUE) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYEditText, android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        super.onFocusChanged(r1, r2, r3);
        g();
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence r3, int r4, int r5, int r6) {
        View r0 = this.f;
        if (r0 != null) goto L5;
    L9:
        super.onTextChanged(r3, r4, r5, r6);
        return;
    L5:
        if (getText().toString().length() <= 0) goto L7;
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        goto L9
    L7:
        r1 = 4;
        goto L8
    }
}
