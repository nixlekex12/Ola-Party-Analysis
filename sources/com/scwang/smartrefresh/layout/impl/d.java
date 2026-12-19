package com.scwang.smartrefresh.layout.impl;

import android.graphics.PointF;
import android.view.View;
import com.scwang.smartrefresh.layout.api.j;

/* JADX INFO: loaded from: classes4.dex */
public class d implements j {
    public PointF a;
    public j b;
    public boolean c;

    public d() {
        this.c = true;
    }

    @Override // com.scwang.smartrefresh.layout.api.j
    public boolean a(View r3) {
        j r0 = this.b;
        if (r0 == null) goto L7;
        return r0.a(r3);
    L7:
        return com.scwang.smartrefresh.layout.util.d.a(r3, this.a, this.c);
    }

    @Override // com.scwang.smartrefresh.layout.api.j
    public boolean b(View r2) {
        j r0 = this.b;
        if (r0 == null) goto L7;
        return r0.b(r2);
    L7:
        return com.scwang.smartrefresh.layout.util.d.b(r2, this.a);
    }
}
