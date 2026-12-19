package com.yy.hiyo.channel.creator.bean;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    public static final a h = null;

    @Nullable
    private GameInfo a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private boolean e;
    private int f;

    @NotNull
    private String g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(int r1) {
            return ChannelDefine.e(r1);
        }
    }

    static {
        h = new a(null);
    }

    public g(@NotNull String r3, int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r5, "name");
        this.b = 10;
        Intrinsics.checkNotNullExpressionValue(x0.k(R.string.room_type_chat), "getString(R.string.room_type_chat)");
        this.g = "";
        this.d = r3;
        this.b = r4;
        this.c = r5;
        this.f = r6;
    }

    public /* synthetic */ g(String r1, int r2, String r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = 0;
    L5:
        this(r1, r2, r3, r4);
    }

    public final int a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.g;
    }

    @Nullable
    public final GameInfo e() {
        return this.a;
    }

    public final int f() {
        return this.b;
    }

    public final boolean g() {
        return h.a(this.b);
    }

    public final boolean h() {
        return this.e;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void j(@Nullable GameInfo r1) {
        this.a = r1;
    }

    public final void k(int r1) {
        this.b = r1;
    }

    public final void l(boolean r1) {
        this.e = r1;
    }
}
