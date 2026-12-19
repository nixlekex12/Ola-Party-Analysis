package com.yy.hiyo.im.session.utils;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void k(a r0, String r1, Map r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.j(r1, r2);
    }

    public final void a() {
        k(this, "message_top_click", null, 2, null);
    }

    public final void b() {
        k(this, "message_top_show", null, 2, null);
    }

    public final void c() {
        k(this, "message_top_more_click", null, 2, null);
    }

    public final void d() {
        k(this, "message_top_more_show", null, 2, null);
    }

    public final void e(int r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "gid");
        j("message_top_recommend_click", j0.k(new Pair[]{o.a("room_type", String.valueOf(r5)), o.a("recommend_column_num", String.valueOf(r4 + 1)), o.a("room_id", r6), o.a("gid", r7)}));
    }

    public final void f(int r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "gid");
        j("message_top_recommend_show", j0.k(new Pair[]{o.a("room_type", String.valueOf(r5)), o.a("recommend_column_num", String.valueOf(r4 + 1)), o.a("room_id", r6), o.a("gid", r7)}));
    }

    public final void g(boolean r3, int r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        j("message_top_im_click", j0.k(new Pair[]{o.a("first_screen_room", String.valueOf(r3)), o.a("recommend_column_num", String.valueOf(r4 + 1)), o.a("imroom_column_num", String.valueOf(r5)), o.a("room_id", r6)}));
    }

    public final void h(boolean r3, int r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        j("message_top_im_show", j0.k(new Pair[]{o.a("first_screen_room", String.valueOf(r3)), o.a("recommend_column_num", String.valueOf(r4 + 1)), o.a("imroom_column_num", String.valueOf(r5)), o.a("room_id", r6)}));
    }

    public final void i(@NotNull String r2, @NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        Intrinsics.checkNotNullParameter(r3, "eventId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(r3).e(r2).q(r4));
    }

    public final void j(@NotNull String r2, @Nullable Map<String, String> r3) {
        Intrinsics.checkNotNullParameter(r2, "functionId");
        i(r2, "20023781", r3);
    }
}
