package com.duowan.hiyo.dress.innner.business.hiido;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    private final com.duowan.hiyo.dress.base.bean.e d() {
        return ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN();
    }

    private final void l(String r3, Map<String, String> r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e(r3).q(r4));
    }

    public final void a() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("clear_up_click", j0.k(r1));
    }

    public final void b(long r5) {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[3];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        r1[2] = o.a("facial_tab_type", String.valueOf(r5));
        l("five_organ_click", j0.k(r1));
    }

    public final void c(long r5) {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[3];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        r1[2] = o.a("facial_tab_type", String.valueOf(r5));
        l("front_face_click", j0.k(r1));
    }

    public final void e() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("new_face_click", j0.k(r1));
    }

    public final void f() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("new_face_expose", j0.k(r1));
    }

    public final void g() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("next_step_click", j0.k(r1));
    }

    public final void h() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("pinch_back_click", j0.k(r1));
    }

    public final void i() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("pinch_back_expose", j0.k(r1));
    }

    public final void j(int r5) {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[3];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        r1[2] = o.a("btn_type", String.valueOf(r5));
        l("pinch_back_option_click", j0.k(r1));
    }

    public final void k() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("pinch_face_click", j0.k(r1));
    }

    public final void m(long r5) {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[3];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        r1[2] = o.a("facial_tab_type", String.valueOf(r5));
        l("side_face_click", j0.k(r1));
    }

    public final void n(@NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "bsList");
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[4];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        r1[2] = o.a("facial_feature_id", r5);
        r1[3] = o.a("save_source", String.valueOf(r6));
        l("temporary_save_click", j0.k(r1));
    }

    public final void o() {
        com.duowan.hiyo.dress.base.bean.e r0 = d();
        Pair[] r1 = new Pair[2];
        String r2 = r0.a();
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1[0] = o.a("room_id", r2);
        r1[1] = o.a("game_id", r0.b());
        l("up_step_click", j0.k(r1));
    }
}
