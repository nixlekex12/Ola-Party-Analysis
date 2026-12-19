package com.hiyo.netlibbase.stat;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c extends b {

    @NotNull
    private final String a;
    private final int b;
    private final boolean c;
    private final boolean d;

    public c() {
        this(null, 0, false, false, 15, null);
    }

    public c(@NotNull String r2, int r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ c(String r2, int r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = "BizTag";
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = -1;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = false;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = false;
    L14:
        this(r2, r3, r4, r5);
    }

    public final int a() {
        return this.b;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.c;
    }

    @NotNull
    public String d() {
        return this.a;
    }
}
