package com.yy.base.event.kvo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.core.i;

/* JADX INFO: loaded from: classes5.dex */
public class b extends com.yy.base.event.core.d {
    public b(i r1, com.yy.base.event.core.a r2, boolean r3) {
        super(r1, r2, r3);
    }

    public static b l(e r1, String r2) {
        return m(r1, r2, false);
    }

    public static b m(e r2, String r3, boolean r4) {
        b r1 = new b(new i(r2), r2.declaredKvoField(r3).c, r4);
        r1.q(r2);
        return r1;
    }

    @NonNull
    public <T> T n(@NonNull T r2) {
        T r0 = (T) o();
        if (r0 != null) goto L6;
        return r2;
    L6:
        return r0;
    }

    @Nullable
    public <T> T o() {
        return (T) g("kvo_new_value");
    }

    @Nullable
    public <T> T p() {
        return (T) g("kvo_old_value");
    }

    public void q(e r2) {
        j("kvo_from", r2);
    }

    public void r(Object r2) {
        j("kvo_new_value", r2);
    }

    public void s(Object r2) {
        j("kvo_old_value", r2);
    }

    @NonNull
    public <T extends e> T t() {
        return (T) g("kvo_from");
    }
}
