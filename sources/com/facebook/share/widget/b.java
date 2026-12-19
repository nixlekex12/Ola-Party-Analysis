package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.i;
import com.facebook.k;
import com.facebook.share.model.ShareContent;
import com.facebook.w;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends k {
    private ShareContent k;
    private int l;
    private boolean m;
    private i n;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
            return;
        L10:
            b.m(this.a, r2);     // Catch: Throwable -> L7
            this.a.getDialog().o(this.a.getShareContent());     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            com.facebook.internal.instrument.crashshield.a.b(th, this);
        }
    }

    protected b(Context r8, AttributeSet r9, int r10, String r11, String r12) {
        super(r8, r9, r10, 0, r11, r12);
        if (isInEditMode() == false) goto L5;
        int r13 = 0;
    L6:
        this.l = r13;
        o(false);
        return;
    L5:
        r13 = getDefaultRequestCode();
        goto L6
    }

    static /* synthetic */ void m(b r0, View r1) {
        r0.b(r1);
    }

    private void o(boolean r1) {
        setEnabled(r1);
        this.m = false;
    }

    @Override // com.facebook.k
    protected void c(Context r1, AttributeSet r2, int r3, int r4) {
        super.c(r1, r2, r3, r4);
        setInternalOnClickListener(getShareOnClickListener());
    }

    protected i getCallbackManager() {
        return this.n;
    }

    protected abstract ShareDialog getDialog();

    @Override // com.facebook.k
    public int getRequestCode() {
        return this.l;
    }

    public ShareContent getShareContent() {
        return this.k;
    }

    protected View.OnClickListener getShareOnClickListener() {
        return new a(this);
    }

    protected boolean n() {
        return getDialog().b(getShareContent());
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean r1) {
        super.setEnabled(r1);
        this.m = true;
    }

    protected void setRequestCode(int r4) {
        if (w.F(r4) == true) goto L7;
        this.l = r4;
        return;
    L7:
        throw new IllegalArgumentException("Request code " + r4 + " cannot be within the range reserved by the Facebook SDK.");
    }

    public void setShareContent(ShareContent r1) {
        this.k = r1;
        if (this.m == true) goto L6;
        o(n());
        return;
    }
}
