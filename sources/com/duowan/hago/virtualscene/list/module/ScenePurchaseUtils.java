package com.duowan.hago.virtualscene.list.module;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.duowan.hago.virtualscene.list.module.view.f;
import com.duowan.hago.virtualscenelist.base.bean.ThemeInfo;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class ScenePurchaseUtils {

    @NotNull
    public static final ScenePurchaseUtils a = null;

    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ com.duowan.hago.virtualscenelist.base.bean.b a;
        final /* synthetic */ Function2<ThemeInfo, Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(com.duowan.hago.virtualscenelist.base.bean.b r1, Function2<? super ThemeInfo, ? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r1 != ECode.NO_ENOUGH_CRYSTL_ERROR.getValue()) goto L5;
            ScenePurchaseUtils.b(ScenePurchaseUtils.a, this.a.j().getTheme_id(), this.a.f());
        L5:
            ToastUtils.n(this.a.g(), x0.k(R.string.buy_fail));
            this.b.invoke(this.a.j(), Boolean.FALSE);
        }

        public void a(@Nullable String r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            ToastUtils.n(this.a.g(), x0.k(R.string.buy_success));
            this.a.j().setValid(true);
            this.a.j().setDeadline(((long) SystemUtils.b()) + this.a.j().getExpire_sec());
            this.b.invoke(this.a.j(), Boolean.TRUE);
        }
    }

    static {
        a = new ScenePurchaseUtils();
    }

    private ScenePurchaseUtils() {
    }

    public static final /* synthetic */ void a(ScenePurchaseUtils r0, com.duowan.hago.virtualscenelist.base.bean.b r1, Function2 r2) {
        r0.c(r1, r2);
    }

    public static final /* synthetic */ void b(ScenePurchaseUtils r0, String r1, String r2) {
        r0.f(r1, r2);
    }

    private final void c(com.duowan.hago.virtualscenelist.base.bean.b r4, Function2<? super ThemeInfo, ? super Boolean, Unit> r5) {
        ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).ie(r4.j().getTheme_id(), new a(r4, r5));
    }

    private final void e(final com.duowan.hago.virtualscenelist.base.bean.b r9) {
        f r0 = new f();
        String r1 = x0.k(R.string.purchase_scene);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.purchase_scene)");
        r0.l(r1);
        SpannableStringBuilder r2 = new SpannableStringBuilder(x0.l(R.string.purchas_scene_cost_content, new Object[]{Long.valueOf(r9.j().getCrystal_value())}));
        Context r3 = r9.g();
        Resources r5 = r9.g().getResources();
        Intrinsics.checkNotNullExpressionValue(r5, "options.context.resources");
        com.yy.weight.utils.f r4 = new com.yy.weight.utils.f(r3, r5);
        r4.u(com.yy.appbase.f.q);
        r4.l("{picture}", r2, R.drawable.icon_diamond_3d);
        SpannableStringBuilder r6 = new SpannableStringBuilder(x0.k(R.string.purchase_scene_exp_addition));
        StringBuilder r7 = new StringBuilder();
        r7.append('+');
        r7.append(r9.j().getExpAttached());
        r4.r("{exp}", r7.toString(), "#FFC102", r6);
        r0.j(r6);
        r0.h(r2);
        r0.i(String.valueOf(((com.duowan.hago.virtualscenelist.base.d) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.d.class)).qu().getBalance()));
        String r8 = x0.k(R.string.purchase_scene_btn_buy);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.purchase_scene_btn_buy)");
        r0.g(r8);
        r0.k(FontUtils.FontType.HagoNumber);
        r0.e(false);
        r0.f(new ScenePurchaseUtils$showBuyThemeDialog$1(r9));
        i.O(c.a.a("purchase_scene_show", r9.j().getTheme_id(), Integer.valueOf(r9.i())));
        h r10 = r9.h();
        if (r10 == null) goto L6;
        r10.x(r0);
        return;
    }

    private final void f(String r5, String r6) {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        r1.putString("gid", r5);
        r1.putString("gameId", r5);
        if (TextUtils.isEmpty(r6) == true) goto L12;
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L9;
        l r8 = (l) r7.U(l.class);
        if (r8 == null) goto L9;
        j r9 = r8.tm(r6);
    L10:
        if (r9 == null) goto L12;
        r1.putInt("plugin_type", r9.R2().yf().mode);
        r1.putBoolean("is_on_seat", r9.T2().W8());
    L9:
        r9 = null;
    L12:
        r1.putString("roomId", r6);
        r1.putInt("fromType", 1013);
        r1.putInt("recharge_dialog_act_type", 2);
        r1.putBoolean("crystal_tab", true);
        r1.putBoolean("hasActivity", false);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
    }

    public final void d(@NotNull com.duowan.hago.virtualscenelist.base.bean.b r4) {
        Intrinsics.checkNotNullParameter(r4, "options");
        if (g.N(r4.g()) == true) goto L8;
        ToastUtils.q(r4.g(), x0.k(R.string.network_error), 0);
        Function2<ThemeInfo, Boolean, Unit> r0 = r4.e();
        if (r0 == null) goto L10;
        r0.invoke(r4.j(), Boolean.FALSE);
        return;
    L10:
        return;
    L8:
        e(r4);
    }
}
