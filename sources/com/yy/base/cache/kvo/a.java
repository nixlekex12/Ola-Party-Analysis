package com.yy.base.cache.kvo;

import androidx.annotation.NonNull;
import com.yy.base.cache.g;
import com.yy.base.cache.h;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes5.dex */
public class a<T extends e> extends com.yy.base.cache.e<T> {
    public a(@NonNull g.a<T> r1) {
        super(r1);
    }

    @Override // com.yy.base.cache.e
    protected /* bridge */ /* synthetic */ boolean j(h r1, Object r2) {
        return x(r1, (e) r2);
    }

    protected boolean x(h r2, T r3) {
        if (r3.hasConnections() == false) goto L5;
    L7:
        return false;
    L5:
        if (super.j(r2, r3) == false) goto L7;
        return true;
    }
}
