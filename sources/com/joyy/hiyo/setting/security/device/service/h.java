package com.joyy.hiyo.setting.security.device.service;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    @SerializedName("offset")
    private final int a;

    @SerializedName("limit")
    private final int b;

    public h(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ h(int r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = 100;
    L8:
        this(r1, r2);
    }
}
