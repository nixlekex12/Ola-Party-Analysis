package com.yy.appbase.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.e;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.internal.b;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.x2c.X2CUtils;

/* JADX INFO: loaded from: classes5.dex */
public class CommonFooter extends b implements e {
    ProgressBar c;
    YYTextView d;
    private boolean f;
    private View g;

    public CommonFooter(Context r2) {
        this(r2, null);
    }

    public CommonFooter(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CommonFooter(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        View r4 = X2CUtils.inflate(r1, R.layout.layout_common_footer, this);
        this.g = r4;
        d(r4);
        m();
    }

    private void d(View r2) {
        this.c = (ProgressBar) r2.findViewById(R.id.pb_loading);
        this.d = (YYTextView) r2.findViewById(R.id.tv_no_more_data);
    }

    private void l() {
        this.g.setVisibility(0);
    }

    private void m() {
        this.g.setVisibility(8);
    }

    @Override // com.scwang.smartrefresh.layout.api.e
    public boolean a(boolean r3) {
        this.f = r3;
        if (r3 == false) goto L5;
        this.d.setVisibility(0);
        this.c.setVisibility(8);
    L6:
        m();
        return true;
    L5:
        this.d.setVisibility(8);
        this.c.setVisibility(0);
        goto L6
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void g(@NonNull i r2, int r3, int r4) {
        if (this.f == true) goto L6;
        l();
        super.g(r2, r3, r4);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r2, boolean r3) {
        if (this.f == true) goto L5;
        int r4 = super.h(r2, r3);
        m();
        return r4;
    L5:
        return 0;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
    }

    public void setNoMoreText(@StringRes int r2) {
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(x0.k(r2));
        return;
    }

    public void setNoMoreText(String r2) {
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
        return;
    }

    public void setNoMoreTextColor(int r2) {
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setTextColor(x0.b(r2));
        return;
    }

    public void setNoMoreTextSize(int r2) {
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setTextSize(r2);
        return;
    }
}
