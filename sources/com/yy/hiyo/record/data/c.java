package com.yy.hiyo.record.data;

import com.yy.appbase.http.BaseResponseBean;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends BaseResponseBean<List<? extends e>> {
    private final boolean a;

    public c() {
        this(false, 1, null);
    }

    public c(boolean r1) {
        this.a = r1;
    }

    public /* synthetic */ c(boolean r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        this(r1);
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof c) == true) goto L9;
        return false;
    L9:
        if (this.a == ((c) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        boolean r0 = this.a;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @Override // com.yy.appbase.http.BaseResponseBean
    @NotNull
    public String toString() {
        return "ExpressionRespData(isFromNet=" + this.a + ')';
    }
}
