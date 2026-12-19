package com.hgrouter.navigate.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class d implements com.hgrouter.navigate.core.g {
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @Override // com.hgrouter.navigate.core.g
    public void a(@NonNull com.hgrouter.navigate.core.h r2, @NonNull com.hgrouter.navigate.core.e r3) {
        if (com.hgrouter.navigate.components.g.e(r2, false) == false) goto L5;
        r3.z();
        return;
    L5:
        r3.onComplete(403);
    }
}
