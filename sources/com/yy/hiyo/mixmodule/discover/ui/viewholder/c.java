package com.yy.hiyo.mixmodule.discover.ui.viewholder;

import android.view.View;

/* JADX INFO: loaded from: classes8.dex */
public class c extends b {

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            com.yy.location.f.f(com.yy.base.g.b);
        }
    }

    public c(View r2) {
        super(r2);
        r2.setOnClickListener(new a(this));
    }
}
