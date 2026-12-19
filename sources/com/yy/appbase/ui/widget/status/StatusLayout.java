package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class StatusLayout extends YYRelativeLayout {
    private TextView a;
    private View b;
    private View c;

    public StatusLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public StatusLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private void S() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.layout_loading_more, null);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -2);
        r1.addRule(12);
        r0.setVisibility(8);
        addView(r0, getChildCount(), r1);
        this.a = (TextView) findViewById(R.id.loading_text);
        this.b = findViewById(R.id.loading_more);
        this.c = findViewById(R.id.loading_progress);
    }

    private void T() {
        addView((RelativeLayout) LayoutInflater.from(getContext()).inflate(R.layout.layout_status_container, null), getChildCount(), new RelativeLayout.LayoutParams(-1, -1));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        S();
        T();
    }
}
