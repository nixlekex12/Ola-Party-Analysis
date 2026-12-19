package com.yy.hiyo.module.performancemonitor.perfcollect.memorythread.show;

import android.content.Context;
import android.graphics.Color;
import android.view.ViewGroup;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes8.dex */
public class b extends YYLinearLayout {
    private YYTextView a;

    public b(Context r1) {
        super(r1);
        s(r1);
    }

    private YYTextView r(Context r3) {
        YYTextView r0 = new YYTextView(r3);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        r0.setSingleLine(true);
        r0.setTextSize(2, 12.0f);
        return r0;
    }

    private void s(Context r3) {
        setBackgroundColor(Color.parseColor("#80999999"));
        setOrientation(1);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        YYTextView r4 = r(r3);
        this.a = r4;
        addView(r4);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void u(a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (isAttachToWindow() == false) goto L9;
        this.a.setText("curThreadCount: " + r4.a + " dalvikNum:" + r4.b + ",task:" + u.K());
        return;
    }
}
