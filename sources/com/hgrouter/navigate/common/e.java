package com.hgrouter.navigate.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class e extends com.hgrouter.navigate.core.f {
    public static final e b = null;

    static {
        b = new e();
    }

    public e() {
    }

    @Override // com.hgrouter.navigate.core.f
    protected void d(@NonNull com.hgrouter.navigate.core.h r1, @NonNull com.hgrouter.navigate.core.e r2) {
        r2.onComplete(404);
    }

    @Override // com.hgrouter.navigate.core.f
    public boolean e(@NonNull com.hgrouter.navigate.core.h r1) {
        return true;
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "NotFoundHandler";
    }
}
