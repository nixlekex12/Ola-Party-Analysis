package com.yy.hiyo.channel.module.recommend.base.bean;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class v0 {

    @NotNull
    public static final a e = null;

    @NotNull
    private String a;

    @NotNull
    private String b;
    private int c;

    @Nullable
    private GameInfo d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public v0() {
        this.a = "";
        this.b = "";
    }

    @Nullable
    public final GameInfo a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public final boolean e() {
        GameInfo r0 = this.d;
        if (this.c != 0) goto L19;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.getGameMode() == 8) goto L8;
        return false;
    L8:
        if (r0.getGameType() != 3) goto L22;
        String r1 = r0.gid;
        if (r1 != null) goto L12;
    L15:
        boolean r2 = true;
    L16:
        if (r2 == true) goto L23;
        return true;
    L23:
        return false;
    L12:
        if (kotlin.text.h.C(r1) == true) goto L15;
        r2 = false;
        goto L16
    L22:
        return false;
    L19:
        return false;
    }

    public final void f(@Nullable GameInfo r1) {
        this.d = r1;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void i(int r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("QuickJoinItem(icon='");
        r0.append(this.a);
        r0.append("', name='");
        r0.append(this.b);
        r0.append("', type=");
        r0.append(this.c);
        r0.append(", gid='");
        GameInfo r1 = this.d;
        if (r1 == null) goto L5;
        String r2 = r1.gid;
    L6:
        r0.append(r2);
        r0.append("')");
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
