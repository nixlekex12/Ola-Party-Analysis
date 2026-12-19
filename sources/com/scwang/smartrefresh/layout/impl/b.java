package com.scwang.smartrefresh.layout.impl;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import com.scwang.smartrefresh.layout.api.e;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public class b extends com.scwang.smartrefresh.layout.internal.b implements e {
    public b(View r1) {
        super(r1);
    }

    @Override // com.scwang.smartrefresh.layout.api.e
    public boolean a(boolean r3) {
        KeyEvent.Callback r0 = this.a;
        if ((r0 instanceof e) == true) goto L5;
    L7:
        return false;
    L5:
        if (((e) r0).a(r3) == false) goto L7;
        return true;
    }
}
