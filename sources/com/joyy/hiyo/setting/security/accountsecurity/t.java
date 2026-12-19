package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.http.BaseRes;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends BaseRes {

    @SerializedName("limit_by_secs")
    private final long d;

    public t() {
        this(0, 1, null);
    }

    public t(long r1) {
        this.d = r1;
    }

    public /* synthetic */ t(long r1, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    public final long d() {
        return this.d;
    }
}
