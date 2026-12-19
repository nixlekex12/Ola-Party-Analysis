package com.yy.hiyo.channel.cbase.channelhiido;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_secondcancel_click", j0.k(r0));
    }

    public final void b(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = "1";
    L5:
        n("60131459", "Block_gift_animation_click", j0.e(o.a("IF_gamegoing", r4)));
        return;
    L4:
        r4 = "2";
        goto L5
    }

    public final void c(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Pair[] r0 = new Pair[2];
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        r0[0] = o.a("IF_gamegoing", r5);
        r0[1] = o.a("gam_module", r4);
        n("60131459", "matich_dezhou_cancel", j0.k(r0));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void d(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Pair[] r0 = new Pair[2];
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        r0[0] = o.a("IF_gamegoing", r5);
        r0[1] = o.a("gam_module", r4);
        n("60131459", "matich_dezhou_sure", j0.k(r0));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void e(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Pair[] r0 = new Pair[2];
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        r0[0] = o.a("IF_gamegoing", r5);
        r0[1] = o.a("gam_module", r4);
        n("60131459", "matich_dezhou_click", j0.k(r0));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void f(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_nocondition_closeclick", j0.k(r0));
    }

    public final void g(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        n("60131459", "gametab_noopencondition_closeclick", j0.k(new Pair[]{o.a("IF_VIP", String.valueOf(r2)), o.a("gam_module", r4)}));
    }

    public final void h(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_nocondition_VIPclick", j0.k(r0));
    }

    public final void i(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_secondconfrim_click", j0.k(r0));
    }

    public final void j(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        n("60131459", "gametab_noopencondition_VIPclick", j0.k(new Pair[]{o.a("IF_VIP", String.valueOf(r2)), o.a("gam_module", r4)}));
    }

    public final void k(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = "1";
    L5:
        n("60131459", "Block_gift_animation_close", j0.e(o.a("IF_gamegoing", r4)));
        return;
    L4:
        r4 = "2";
        goto L5
    }

    public final void l(boolean r3) {
        if (r3 == false) goto L4;
        String r4 = "1";
    L5:
        n("60131459", "Block_gift_animation_open", j0.e(o.a("IF_gamegoing", r4)));
        return;
    L4:
        r4 = "2";
        goto L5
    }

    public final void m(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_click", j0.k(r0));
    }

    public final void n(@NotNull String r2, @NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "eventId");
        Intrinsics.checkNotNullParameter(r3, "functionId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(r2).e(r3).q(r4));
    }

    public final void o(boolean r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gid");
        Pair[] r0 = new Pair[2];
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        r0[0] = o.a("IF_gamegoing", r5);
        r0[1] = o.a("gam_module", r4);
        n("60131459", "matich_dezhou_show", j0.k(r0));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void p(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_nocondition_show", j0.k(r0));
    }

    public final void q(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_noopencondition_show", j0.k(r0));
    }

    public final void r(long r2, @Nullable String r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("IF_VIP", String.valueOf(r2));
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        r0[1] = o.a("gam_module", r4);
        n("60131459", "gametab_secondconfrim_show", j0.k(r0));
    }
}
