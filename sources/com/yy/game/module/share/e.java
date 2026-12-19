package com.yy.game.module.share;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    private final Context a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final List<com.yy.hiyo.share.base.a> g;

    @NotNull
    private final Function0<Unit> h;

    @NotNull
    private final Function1<com.yy.hiyo.share.base.a, Unit> i;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull List<? extends com.yy.hiyo.share.base.a> r8, @NotNull Function0<Unit> r9, @NotNull Function1<? super com.yy.hiyo.share.base.a, Unit> r10) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "contentIcon");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r5, "link");
        Intrinsics.checkNotNullParameter(r6, "gameIcon");
        Intrinsics.checkNotNullParameter(r7, "gameName");
        Intrinsics.checkNotNullParameter(r8, "channels");
        Intrinsics.checkNotNullParameter(r9, "onCloseClick");
        Intrinsics.checkNotNullParameter(r10, "onChannelClick");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
    }

    @NotNull
    public final d a() {
        return new d(this);
    }

    @NotNull
    public final List<com.yy.hiyo.share.base.a> b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final Context e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    @NotNull
    public final String f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.f;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    @NotNull
    public final Function1<com.yy.hiyo.share.base.a, Unit> i() {
        return this.i;
    }

    @NotNull
    public final Function0<Unit> j() {
        return this.h;
    }

    @NotNull
    public String toString() {
        return "CoopGameShareDialogBuilder(context=" + this.a + ", contentIcon=" + this.b + ", content=" + this.c + ", link=" + this.d + ", gameIcon=" + this.e + ", gameName=" + this.f + ", channels=" + this.g + ", onCloseClick=" + this.h + ", onChannelClick=" + this.i + ')';
    }
}
