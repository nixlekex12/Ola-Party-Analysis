package com.yy.appbase.permission.checker;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements j {
    private static final j a = null;
    private static final j b = null;

    static {
        a = new s();
        b = new v();
    }

    public h() {
    }

    @Override // com.yy.appbase.permission.checker.j
    public boolean a(@NonNull Context r2, @NonNull String... r3) {
        if (b.a(r2, r3) == true) goto L5;
    L7:
        return false;
    L5:
        if (a.a(r2, r3) == false) goto L7;
        return true;
    }
}
