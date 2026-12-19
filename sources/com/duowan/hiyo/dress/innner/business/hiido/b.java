package com.duowan.hiyo.dress.innner.business.hiido;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final void f(String r3, Map<String, String> r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e(r3).q(r4));
    }

    public final void a(long r2, long r4) {
        f("renew_switch_off_comfirm_no", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4))}));
    }

    public final void b(long r2, long r4) {
        f("renew_switch_off_comfirm_yes", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4))}));
    }

    public final void c() {
        f("rule_click", null);
    }

    public final void d(long r2, long r4) {
        f("renew_switch_off", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4))}));
    }

    public final void e(long r2, long r4) {
        f("renew_switch_on", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4))}));
    }

    public final void g() {
        f("renew_charge_page_show", null);
    }

    public final void h(long r2, long r4) {
        f("renew_switch_off_comfirm_show", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4))}));
    }

    public final void i() {
        f("rule_pop_show", null);
    }
}
