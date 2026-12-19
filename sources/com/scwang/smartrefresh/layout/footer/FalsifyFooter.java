package com.scwang.smartrefresh.layout.footer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.e;
import com.scwang.smartrefresh.layout.api.h;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.b;

/* JADX INFO: loaded from: classes4.dex */
public class FalsifyFooter extends b implements e {
    private h c;

    public FalsifyFooter(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public FalsifyFooter(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.scwang.smartrefresh.layout.api.e
    public boolean a(boolean r1) {
        return false;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void b(@NonNull h r1, int r2, int r3) {
        this.c = r1;
        r1.b().d(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r12) {
        super.dispatchDraw(r12);
        if (isInEditMode() == false) goto L6;
        int r0 = com.scwang.smartrefresh.layout.util.b.b(5.0f);
        Paint r6 = new Paint();
        r6.setStyle(Paint.Style.STROKE);
        r6.setColor(-858993460);
        r6.setStrokeWidth(com.scwang.smartrefresh.layout.util.b.b(1.0f));
        float r4 = r0;
        r6.setPathEffect(new DashPathEffect(new float[]{r4, r4, r4, r4}, 1.0f));
        r12.drawRect(r4, r4, getWidth() - r0, getBottom() - r0, r6);
        TextView r1 = new TextView(getContext());
        r1.setText(getResources().getString(R.string.srl_component_falsify, new Object[]{getClass().getSimpleName(), Float.valueOf(com.scwang.smartrefresh.layout.util.b.c(getHeight()))}));
        r1.setTextColor(-858993460);
        r1.setGravity(17);
        r1.measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
        r1.layout(0, 0, getWidth(), getHeight());
        r1.draw(r12);
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void j(@NonNull i r1, int r2, int r3) {
        h r4 = this.c;
        if (r4 == null) goto L6;
        r4.d(RefreshState.None);
        this.c.d(RefreshState.LoadFinish);
        return;
    }
}
