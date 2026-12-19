package com.hgrouter.navigate.common;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.hgrouter.navigate.core.d {
    private final f e;
    private final i f;
    private final com.hgrouter.navigate.regex.a g;

    public a(Context r2) {
        this(r2, null, null);
    }

    public a(Context r2, @Nullable String r3, @Nullable String r4) {
        super(r2);
        f r5 = q();
        this.e = r5;
        i r6 = s(r3, r4);
        this.f = r6;
        com.hgrouter.navigate.regex.a r7 = r();
        this.g = r7;
        k(r5, 300);
        k(r6, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        k(r7, 100);
        k(new h(), -100);
        o(com.hgrouter.navigate.components.e.a);
    }

    @Override // com.hgrouter.navigate.core.d
    public void l() {
        this.e.m();
        this.f.h();
        this.g.j();
    }

    @NonNull
    protected f q() {
        return new f();
    }

    @NonNull
    protected com.hgrouter.navigate.regex.a r() {
        return new com.hgrouter.navigate.regex.a();
    }

    @NonNull
    protected i s(@Nullable String r2, @Nullable String r3) {
        return new i(r2, r3);
    }

    public f t() {
        return this.e;
    }
}
