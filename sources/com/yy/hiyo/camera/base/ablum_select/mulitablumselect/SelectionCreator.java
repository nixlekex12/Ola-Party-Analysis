package com.yy.hiyo.camera.base.ablum_select.mulitablumselect;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class SelectionCreator {
    private final b a;
    private final com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a b;

    @RequiresApi
    @Retention(RetentionPolicy.SOURCE)
    @interface ScreenOrientation {
    }

    SelectionCreator(b r1, @NonNull Set<MimeType> r2, boolean r3) {
        this.a = r1;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r4 = com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a.a();
        this.b = r4;
        r4.a = r2;
        r4.b = r3;
        r4.d = -1;
    }

    public SelectionCreator a(com.yy.hiyo.camera.base.ablum_select.mulitablumselect.engine.a r2) {
        this.b.n = r2;
        return this;
    }

    public SelectionCreator b(int r2) {
        this.b.r = r2;
        return this;
    }

    public SelectionCreator c(int r3) {
        if (r3 < 1) goto L13;
        com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.entity.a r0 = this.b;
        if (r0.g > 0) goto L11;
        if (r0.h > 0) goto L11;
        r0.f = r3;
        return this;
    L11:
        throw new IllegalStateException("already set maxImageSelectable and maxVideoSelectable");
    L13:
        throw new IllegalArgumentException("maxSelectable must be greater than or equal to one");
    }

    public SelectionCreator d(boolean r2) {
        this.b.p = r2;
        return this;
    }

    public SelectionCreator e(boolean r2) {
        this.b.c = r2;
        return this;
    }

    public SelectionCreator f(boolean r2) {
        this.b.s = r2;
        return this;
    }

    public SelectionCreator g(int r2) {
        if (r2 < 1) goto L7;
        this.b.k = r2;
        return this;
    L7:
        throw new IllegalArgumentException("spanCount cannot be less than 1");
    }
}
