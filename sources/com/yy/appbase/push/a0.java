package com.yy.appbase.push;

import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends z {

    @NotNull
    public static final a0 a = null;

    static {
        a = new a0();
    }

    private a0() {
        super(null);
    }

    @Override // com.yy.appbase.push.z
    @RequiresApi
    public int a() {
        if (com.yy.base.env.l.z0 == false) goto L6;
        return 2;
    L6:
        return 4;
    }

    @Override // com.yy.appbase.push.z
    public int b() {
        if (com.yy.base.env.l.z0 == false) goto L6;
        return -1;
    L6:
        return 2;
    }
}
