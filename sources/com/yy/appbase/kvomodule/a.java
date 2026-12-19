package com.yy.appbase.kvomodule;

import androidx.annotation.NonNull;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.yy.base.env.l;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> extends t<T> {
    public a() {
    }

    @Override // androidx.lifecycle.LiveData
    public void j(@NonNull n r4, @NonNull u<? super T> r5) {
        if (i() == false) goto L7;
        o(r5);
        if (l.E() == false) goto L7;
        m.d("AutoUnbindMutableLiveDa", "observe should unbind the observer:%s first!!!!", new Object[]{r5});
    L7:
        super.j(r4, r5);
    }

    @Override // androidx.lifecycle.LiveData
    public void k(@NonNull u<? super T> r4) {
        if (i() == false) goto L7;
        o(r4);
        if (l.E() == false) goto L7;
        m.d("AutoUnbindMutableLiveDa", "observeForever should unbind the observer:%s first!!!!", new Object[]{r4});
    L7:
        super.k(r4);
    }
}
