package com.yy.hiyo.login.phone.windows;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes8.dex */
public class b extends YYFrameLayout {
    private View a;
    private TextView b;
    private TextView c;

    public interface a {
        void a();
    }

    public b(Context r3) {
        super(r3);
        this.a = LayoutInflater.from(r3).inflate(R.layout.layout_feedback_top, this, true);
        jc();
    }

    public static /* synthetic */ void gc(a r0, View r1) {
        hc(r0, r1);
    }

    private static /* synthetic */ void hc(a r0, View r1) {
        r0.a();
    }

    private void jc() {
        FrameLayout.LayoutParams r0 = generateDefaultLayoutParams();
        ((ViewGroup.LayoutParams) r0).width = -1;
        ((ViewGroup.LayoutParams) r0).height = w0.d(50.0f);
        setLayoutParams(r0);
        setBackgroundColor(Color.parseColor("#ff4a6d"));
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void lc() {
        if (this.b == null) goto L6;
        this.c.setVisibility(0);
        this.b.setVisibility(0);
        this.b.setBackgroundResource(R.drawable.login_feedback_bg);
        this.b.setTextColor(x0.b(R.color.white));
        return;
    }

    public void setOnFeedbackClick(final a r3) {
        this.b = (TextView) this.a.findViewById(R.id.tv_login_feedback);
        TextView r0 = (TextView) findViewById(R.id.tv_login_send);
        this.c = r0;
        r0.setText(R.string.login_faq_find);
        this.b.setText(R.string.login_faq_help);
        this.b.setOnClickListener(new com.yy.hiyo.login.phone.windows.a(r3));
    }
}
