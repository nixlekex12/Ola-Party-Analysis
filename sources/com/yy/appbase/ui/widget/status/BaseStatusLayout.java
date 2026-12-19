package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.core.widget.NestedScrollView;
import com.live.party.R;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseStatusLayout extends YYFrameLayout {
    private NestedScrollView a;
    protected LinearLayout b;
    private YYImageView c;
    private YYTextView d;
    private YYLinearLayout f;

    public BaseStatusLayout(Context r1) {
        super(r1);
        createView(r1);
    }

    public BaseStatusLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public BaseStatusLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void createView(Context r2) {
        setClickable(true);
        LayoutInflater.from(r2).inflate(R.layout.layout_status, this);
        this.a = (NestedScrollView) findViewById(R.id.status_frame);
        this.b = (LinearLayout) findViewById(R.id.status_container);
        this.c = (YYImageView) findViewById(R.id.icon_status);
        this.d = (YYTextView) findViewById(R.id.text_status);
        this.f = (YYLinearLayout) findViewById(R.id.status_extend_frame);
        if (getStatusIcon() <= 0) goto L6;
        this.c.setBackgroundResource(getStatusIcon());
    L6:
        if (getStatusText() == null) goto L8;
        this.d.setText(getStatusText());
    L8:
        hc();
    }

    public void gc(View r2) {
        YYLinearLayout r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.removeAllViews();
        if (r2 == null) goto L8;
        this.f.addView(r2);
        YYLinearLayout r3 = this.f;
        int r1 = 0;
    L9:
        r3.setVisibility(r1);
        return;
    L8:
        r3 = this.f;
        r1 = 8;
        goto L9
    }

    @Override // android.view.View
    public View getRootView() {
        return this.a;
    }

    @DrawableRes
    protected abstract int getStatusIcon();

    protected abstract String getStatusText();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    protected void hc() {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (r0 == null) goto L6;
        r0.topMargin = (int) (((double) w0.g(g.b)) * 0.1d);
        this.b.setLayoutParams(r0);
        return;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener r2) {
        this.b.setOnClickListener(r2);
    }

    public void setStatusIcon(@DrawableRes int r2) {
        YYImageView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(r2);
        return;
    }

    public void setStatusText(String r3) {
        if (this.d != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        this.d.setVisibility(8);
        return;
    L8:
        this.d.setVisibility(0);
        this.d.setText(r3);
    }

    public void setStatusTextColor(int r2) {
        YYTextView r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setTextColor(x0.b(r2));
    }

    public void setStatusTextVisibility(boolean r2) {
        YYTextView r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        int r3 = 0;
    L8:
        r0.setVisibility(r3);
        return;
    L7:
        r3 = 8;
        goto L8
    }

    public void setStyleStatusText(Spanned r3) {
        if (this.d != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L8;
        this.d.setVisibility(8);
        return;
    L8:
        this.d.setVisibility(0);
        this.d.setText(r3);
    }
}
