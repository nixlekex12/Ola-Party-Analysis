package com.yy.hiyo.bbs.base.bean;

import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends r0 {

    @NotNull
    private final List<Long> d;
    private final int e;
    private final boolean f;

    @JvmOverloads
    public j0(@NotNull String r11, @NotNull String r12, @NotNull String r13, @NotNull List<Long> r14, int r15) {
        Intrinsics.checkNotNullParameter(r11, "cid");
        Intrinsics.checkNotNullParameter(r12, "channelName");
        Intrinsics.checkNotNullParameter(r13, "pluginId");
        Intrinsics.checkNotNullParameter(r14, "memberList");
        this(r11, r12, r13, r14, r15, false, 32, null);
    }

    @JvmOverloads
    public j0(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull List<Long> r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "channelName");
        Intrinsics.checkNotNullParameter(r4, "pluginId");
        Intrinsics.checkNotNullParameter(r5, "memberList");
        super(r2, r3, r4, null);
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ j0(String r8, String r9, String r10, List r11, int r12, boolean r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 32) == 0) goto L5;
        boolean r6 = false;
    L6:
        this(r8, r9, r10, r11, r12, r6);
        return;
    L5:
        r6 = r13;
        goto L6
    }

    @NotNull
    public final List<Long> d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public final boolean f() {
        return this.f;
    }
}
