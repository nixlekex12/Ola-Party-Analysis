package com.joyy.hiyo.setting.security;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.login.security.setting.BossConfig;
import com.yy.hiyo.login.security.setting.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class a {

    @Nullable
    private Boolean a;

    @Nullable
    private Boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public a(@Nullable Boolean r1, @Nullable Boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    public /* synthetic */ a(Boolean r2, Boolean r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        this(r2, r3);
    }

    public final boolean a() {
        BossConfig r0 = ((c) ServiceManagerProxy.getService(c.class)).M().getBossConfig();
        if (r0.isAccountSecurityVisible() == false) goto L7;
        if (Intrinsics.c(this.a, Boolean.TRUE) == true) goto L7;
    L10:
        boolean r1 = true;
    L13:
        return !r1;
    L7:
        if (r0.isSecurityPasswordEnable() == true) goto L9;
    L11:
        r1 = false;
        goto L13
    L9:
        if (Intrinsics.c(this.b, Boolean.TRUE) == true) goto L11;
        goto L10
    }

    public final void b(@Nullable Boolean r1) {
        this.a = r1;
    }

    public final void c(@Nullable Boolean r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        Boolean r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        Boolean r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "RightTipsVisible(hasBindPhone=" + this.a + ", hasSetSecurityPassword=" + this.b + ')';
    }
}
