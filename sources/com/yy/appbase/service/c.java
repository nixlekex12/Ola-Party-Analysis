package com.yy.appbase.service;

import androidx.annotation.NonNull;
import com.hgrouter.HgRouter;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public class c implements c0 {
    public c() {
    }

    @Override // com.hgrouter.service.a
    public <T extends com.hgrouter.service.b> T U(@NonNull Class<T> r1) {
        return (T) HgRouter.g(r1);
    }

    @Override // com.yy.appbase.service.c0
    public <T extends com.hgrouter.service.b> void a(@NonNull Class<T> r1, @NonNull c0.a<T> r2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override // com.yy.appbase.service.c0
    public boolean b(Class<? extends com.hgrouter.service.b> r2) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override // com.yy.appbase.service.c0
    public /* synthetic */ void c(kotlin.reflect.c r1, Function0 r2) {
        b0.a(this, r1, r2);
    }

    @Override // com.yy.appbase.service.c0
    public <T extends com.hgrouter.service.b> void d(@NonNull Class<T> r1, @NonNull com.yy.base.callback.a<T> r2) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
