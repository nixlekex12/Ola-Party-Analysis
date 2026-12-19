package com.yy.appbase.ui.widget.banner;

import android.content.Context;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes5.dex */
public class c extends Scroller {
    private int a;

    public c(Context r1) {
        super(r1);
        this.a = 800;
    }

    public void a(int r1) {
        this.a = r1;
    }

    @Override // android.widget.Scroller
    public void startScroll(int r7, int r8, int r9, int r10) {
        super.startScroll(r7, r8, r9, r10, this.a);
    }

    @Override // android.widget.Scroller
    public void startScroll(int r7, int r8, int r9, int r10, int r11) {
        super.startScroll(r7, r8, r9, r10, this.a);
    }
}
