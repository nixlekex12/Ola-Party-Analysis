package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import androidx.lifecycle.LiveData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    @NotNull
    public static final a g = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final int c;

    @NotNull
    private final String d;

    @NotNull
    private final LiveData<Boolean> e;
    private boolean f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public k(@NotNull String r2, @NotNull String r3, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r5, "labelId");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = new com.yy.appbase.safelivedata.a();
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final LiveData<Boolean> c() {
        return this.e;
    }

    public final boolean d() {
        return this.f;
    }

    public final int e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k) == true) goto L8;
        return false;
    L8:
        k r6 = (k) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @NotNull
    public final String f() {
        return this.b;
    }

    public final void g(boolean r1) {
        this.f = r1;
    }

    @NotNull
    public final String h() {
        String r0 = this.a;
        switch(r0.hashCode()) {
            case -1014052168: goto L25;
            case 71725: goto L22;
            case 77184: goto L18;
            case 836439427: goto L14;
            case 1084428304: goto L10;
            case 1746537160: goto L6;
            default: goto L28;
        };
    L28:
        return "";
    L6:
        if (r0.equals("CREATED") == false) goto L28;
        return "4";
    L10:
        if (r0.equals("FOLLOWED") == false) goto L28;
        return "3";
    L14:
        if (r0.equals("RECENT_USE") == false) goto L28;
        return "5";
    L18:
        if (r0.equals("NEW") == false) goto L28;
        return "2";
    L22:
        if (r0.equals("HOT") == false) goto L28;
        return "1";
    L25:
        if (r0.equals("EXT_TYPE") == false) goto L28;
        return "6";
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "TabInfo(id=" + this.a + ", text=" + this.b + ", tabType=" + this.c + ", labelId=" + this.d + ')';
    }
}
