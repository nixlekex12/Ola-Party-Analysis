package com.yy.hiyo.wallet.base.privilege.bean;

import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privilege.ChangeDirection;
import net.ihago.money.api.privilege.ChangeType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends com.yy.hiyo.wallet.base.revenue.privilege.a {
    private int b;
    private int c;

    @NotNull
    private List<String> d;
    private boolean e;

    @NotNull
    private String f;
    private long g;

    public b() {
        this(0, 0, 0, null, false, null, 0, 127, null);
    }

    public b(long r2, int r4, int r5, @NotNull List<String> r6, boolean r7, @NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r6, "colors");
        Intrinsics.checkNotNullParameter(r8, "cid");
        super((int) r2);
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
    }

    public /* synthetic */ b(long r11, int r13, int r14, List r15, boolean r16, String r17, long r18, int r20, DefaultConstructorMarker r21) {
        long r1 = 0;
        if ((r20 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r20 & 2) == 0) goto L9;
        int r0 = ChangeType.CHANGE_TYPE_NONE.getValue();
    L11:
        if ((r20 & 4) == 0) goto L13;
        int r5 = ChangeDirection.CHANGE_DIRECTION_NONE.getValue();
    L15:
        if ((r20 & 8) == 0) goto L17;
        List r6 = r.m();
    L19:
        if ((r20 & 16) == 0) goto L21;
        boolean r7 = false;
    L23:
        if ((r20 & 32) == 0) goto L25;
        String r8 = "";
    L27:
        if ((r20 & 64) != 0) goto L30;
        r1 = r18;
    L30:
        this(r3, r0, r5, r6, r7, r8, r1);
        return;
    L25:
        r8 = r17;
        goto L27
    L21:
        r7 = r16;
        goto L23
    L17:
        r6 = r15;
        goto L19
    L13:
        r5 = r14;
        goto L15
    L9:
        r0 = r13;
        goto L11
    L5:
        r3 = r11;
        goto L7
    }

    @NotNull
    public final List<String> b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    public final long d() {
        return this.g;
    }

    public final int e() {
        return this.b;
    }

    public final boolean f() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return "id " + a() + ", type " + this.b + " direction " + this.c + " expireTime " + this.g + " isRoll " + this.e;
    }
}
