package com.yy.hiyo.channel.plugins.chat.theme;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String a;

    @Nullable
    private String b;
    private boolean c;

    public f(@NotNull String r2, @Nullable String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(boolean r1) {
        this.c = r1;
    }

    public final void e(@Nullable String r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r0 + r2) * 31;
        boolean r4 = this.c;
        ?? r5 = r4;
        if (r4 == false) goto L10;
        r5 = 1;
    L10:
        return r3 + r5;
    L5:
        r2 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ThemeMusic(url=" + this.a + ", localPath=" + this.b + ", isDeal=" + this.c + ')';
    }
}
