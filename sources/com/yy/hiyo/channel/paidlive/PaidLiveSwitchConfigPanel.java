package com.yy.hiyo.channel.paidlive;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.base.databinding.u;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PaidLiveSwitchConfigPanel extends YYLinearLayout implements com.yy.hiyo.channel.base.service.paidlive.a, com.yy.hiyo.channel.paidlive.b {

    @Nullable
    private com.yy.hiyo.channel.base.service.paidlive.a.InterfaceC1216a a;

    @NotNull
    private final List<com.yy.hiyo.channel.paidlive.a> b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @NotNull
    private final List<com.yy.hiyo.channel.paidlive.a> d;

    @NotNull
    private final me.drakeet.multitype.f f;

    @NotNull
    private final u g;

    @Nullable
    private i h;

    @Nullable
    private com.yy.framework.core.ui.l i;

    @NotNull
    private final kotlin.j j;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PaidLiveConfigType.values().length];
            r0[PaidLiveConfigType.Price.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[PaidLiveConfigType.Number.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements i.b {
        final /* synthetic */ PaidLiveSwitchConfigPanel a;

        b(PaidLiveSwitchConfigPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.paidlive.i.b
        public void a(int r11) {
            Iterator r0 = PaidLiveSwitchConfigPanel.H(this.a).iterator();
            int r2 = 0;
        L3:
            int r5 = -1;
            if (r0.hasNext() == false) goto L9;
            if (Intrinsics.c(((com.yy.hiyo.channel.paidlive.a) r0.next()).a(), "custom") == true) goto L10;
            r2 = r2 + 1;
        L10:
            PaidLiveSwitchConfigPanel r1 = this.a;
            if (r2 < 0) goto L32;
            Iterator r3 = PaidLiveSwitchConfigPanel.H(r1).iterator();
            int r6 = 0;
        L14:
            if (r3.hasNext() == false) goto L24;
            com.yy.hiyo.channel.paidlive.a r7 = (com.yy.hiyo.channel.paidlive.a) r3.next();
            if (r7.c() == true) goto L18;
        L20:
            boolean r8 = false;
        L21:
            if (r8 == true) goto L22;
            r6 = r6 + 1;
            goto L14
        L22:
            r5 = r6;
            goto L24
        L18:
            if (Intrinsics.c(r7.a(), "custom") == true) goto L20;
            r8 = true;
        L24:
            PaidLiveSwitchConfigPanel.H(r1).set(r2, new com.yy.hiyo.channel.paidlive.a(((com.yy.hiyo.channel.paidlive.a) PaidLiveSwitchConfigPanel.H(r1).get(r2)).a(), r11, ((com.yy.hiyo.channel.paidlive.a) PaidLiveSwitchConfigPanel.H(r1).get(r2)).d(), true));
            PaidLiveSwitchConfigPanel.F(r1).notifyItemChanged(r2);
            if (r5 < 0) goto L33;
            ((com.yy.hiyo.channel.paidlive.a) PaidLiveSwitchConfigPanel.H(r1).get(r5)).e(false);
            PaidLiveSwitchConfigPanel.F(r1).notifyItemChanged(r5);
            return;
        L33:
            return;
        L32:
            return;
        L9:
            r2 = -1;
            goto L10
        }
    }

    public static final class c extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ PaidLiveSwitchConfigPanel a;

        c(PaidLiveSwitchConfigPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r1) {
            super.o9(r1);
            i r2 = PaidLiveSwitchConfigPanel.E(this.a);
            if (r2 == null) goto L6;
            r2.dismiss();
            return;
        }
    }

    public PaidLiveSwitchConfigPanel(@NotNull Context r10) {
        Intrinsics.checkNotNullParameter(r10, "context");
        super(r10);
        ArrayList r3 = new ArrayList();
        this.b = r3;
        this.c = new me.drakeet.multitype.f(r3);
        ArrayList r4 = new ArrayList();
        this.d = r4;
        this.f = new me.drakeet.multitype.f(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        u r1 = u.c(r6, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "bindingInflate(this, Pan…chConfigBinding::inflate)");
        this.g = r1;
        this.j = kotlin.k.a(LazyThreadSafetyMode.NONE, PaidLiveSwitchConfigPanel$radioSP$2.INSTANCE);
        this.c.w(com.yy.hiyo.channel.paidlive.a.class, m.d.a(this));
        this.f.w(com.yy.hiyo.channel.paidlive.a.class, k.d.a(this));
        r1.k.setAdapter(this.c);
        r1.k.setLayoutManager(new LinearLayoutManager(r10, 0, false));
        float r7 = 10;
        float r8 = 15;
        r1.k.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(w0.d(r7), w0.d(r8), w0.d(r8)));
        r1.b.setAdapter(this.f);
        r1.b.setLayoutManager(new LinearLayoutManager(r10, 0, false));
        r1.b.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(w0.d(r7), w0.d(r8), w0.d(r8)));
        r1.f.setOnClickListener(new n(this));
        r1.j.setOnClickListener(new o());
        r1.k.setItemAnimator(null);
        r1.b.setItemAnimator(null);
        r1.b().setOnClickListener(new p());
        r1.n.setOnCheckedChangeListener(new q(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r1 = u.c(r9, this, true);
        goto L7
    }

    private static final void A(PaidLiveSwitchConfigPanel r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Iterator<T> r8 = r6.b.iterator();
    L3:
        Object r1 = null;
        if (r8.hasNext() == false) goto L8;
        Object r0 = r8.next();
        if (((com.yy.hiyo.channel.paidlive.a) r0).c() == false) goto L3;
    L9:
        com.yy.hiyo.channel.paidlive.a r2 = (com.yy.hiyo.channel.paidlive.a) r0;
        int r9 = -1;
        if (r2 == null) goto L12;
        int r3 = r2.b();
        boolean r4 = Intrinsics.c(r2.a(), "custom");
    L13:
        Iterator<T> r5 = r6.d.iterator();
    L15:
        if (r5.hasNext() == false) goto L19;
        Object r10 = r5.next();
        if (((com.yy.hiyo.channel.paidlive.a) r10).c() == false) goto L15;
        r1 = r10;
    L19:
        com.yy.hiyo.channel.paidlive.a r11 = (com.yy.hiyo.channel.paidlive.a) r1;
        if (r11 == null) goto L22;
        r9 = r11.b();
    L22:
        SharedPreferences.Editor r12 = r6.getRadioSP().edit();
        Intrinsics.checkNotNullExpressionValue(r12, "editor");
        if (r3 < 0) goto L25;
        r12.putInt("last_paid_live_price", r3);
        r12.putBoolean("is_last_paid_live_price_custom", r4);
    L25:
        if (r9 <= 0) goto L27;
        r12.putInt("last_paid_live_audience_num", r9);
    L27:
        r12.apply();
        com.yy.hiyo.channel.base.service.paidlive.a.InterfaceC1216a r13 = r6.a;
        if (r13 == null) goto L37;
        r13.b(r3, r9, r6.g.n.isChecked());
        return;
    L37:
        return;
    L12:
        r4 = false;
        r3 = -1;
        goto L13
    L8:
        r0 = null;
        goto L9
    }

    private static final void B(View r2) {
        String r3 = UriProvider.F0();
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = x0.b(R.color.transparent);
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        c0 r4 = ServiceManagerProxy.d();
        Intrinsics.e(r4);
        ((h0) r4.U(h0.class)).loadUrl(r0);
    }

    private static final void C(View r0) {
    }

    private static final void D(PaidLiveSwitchConfigPanel r0, CompoundButton r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.base.service.paidlive.a.InterfaceC1216a r3 = r0.a;
        if (r3 == null) goto L6;
        r3.a(r2);
        return;
    }

    public static final /* synthetic */ i E(PaidLiveSwitchConfigPanel r0) {
        return r0.h;
    }

    public static final /* synthetic */ me.drakeet.multitype.f F(PaidLiveSwitchConfigPanel r0) {
        return r0.c;
    }

    public static final /* synthetic */ List H(PaidLiveSwitchConfigPanel r0) {
        return r0.b;
    }

    private final SharedPreferences getRadioSP() {
        return (SharedPreferences) this.j.getValue();
    }

    public static /* synthetic */ void r(PaidLiveSwitchConfigPanel r0, CompoundButton r1, boolean r2) {
        D(r0, r1, r2);
    }

    public static /* synthetic */ void s(View r0) {
        C(r0);
    }

    public static /* synthetic */ void u(View r0) {
        B(r0);
    }

    public static /* synthetic */ void z(PaidLiveSwitchConfigPanel r0, View r1) {
        A(r0, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.paidlive.b
    public void l(@NotNull com.yy.hiyo.channel.paidlive.a r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.DATA);
        PaidLiveConfigType r0 = r9.d();
        int r1 = a.a[r0.ordinal()];
        if (r1 == 1) goto L22;
        if (r1 != 2) goto L72;
        Iterator<T> r2 = this.d.iterator();
        int r3 = 0;
    L9:
        if (r2.hasNext() == false) goto L73;
        Object r4 = r2.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L13;
        r.v();
    L13:
        com.yy.hiyo.channel.paidlive.a r6 = (com.yy.hiyo.channel.paidlive.a) r4;
        boolean r7 = Intrinsics.c(r6.a(), r9.a());
        if (r7 == r6.c()) goto L16;
        boolean r8 = true;
    L17:
        r6.e(r7);
        if (r8 == false) goto L20;
        this.f.notifyItemChanged(r3);
    L20:
        r3 = r5;
        goto L9
    L16:
        r8 = false;
        goto L17
    L73:
        return;
    L72:
        return;
    L22:
        if (Intrinsics.c(r9.a(), "custom") == true) goto L38;
        Iterator<T> r10 = this.b.iterator();
        int r11 = 0;
    L25:
        if (r10.hasNext() == false) goto L74;
        Object r12 = r10.next();
        int r13 = r11 + 1;
        if (r11 >= 0) goto L29;
        r.v();
    L29:
        com.yy.hiyo.channel.paidlive.a r14 = (com.yy.hiyo.channel.paidlive.a) r12;
        boolean r15 = Intrinsics.c(r14.a(), r9.a());
        if (r15 == r14.c()) goto L32;
        boolean r16 = true;
    L33:
        r14.e(r15);
        if (r16 == false) goto L36;
        this.c.notifyItemChanged(r11);
    L36:
        r11 = r13;
        goto L25
    L32:
        r16 = false;
        goto L33
    L74:
        return;
    L38:
        if (r9.b() < 0) goto L56;
        if (r9.c() == true) goto L56;
        Iterator<T> r17 = this.b.iterator();
        int r18 = 0;
    L43:
        if (r17.hasNext() == false) goto L75;
        Object r19 = r17.next();
        int r20 = r18 + 1;
        if (r18 >= 0) goto L47;
        r.v();
    L47:
        com.yy.hiyo.channel.paidlive.a r21 = (com.yy.hiyo.channel.paidlive.a) r19;
        boolean r22 = Intrinsics.c(r21.a(), r9.a());
        if (r22 == r21.c()) goto L50;
        boolean r23 = true;
    L51:
        r21.e(r22);
        if (r23 == false) goto L54;
        this.c.notifyItemChanged(r18);
    L54:
        r18 = r20;
        goto L43
    L50:
        r23 = false;
        goto L51
    L75:
        return;
    L56:
        if (this.h != null) goto L58;
        Context r24 = getContext();
        Intrinsics.checkNotNullExpressionValue(r24, "context");
        i r25 = new i(r24);
        this.h = r25;
        r25.E(new b(this));
    L58:
        i r26 = this.h;
        if (r26 == null) goto L71;
        r26.F(r9.b());
        return;
    }

    public void setAudienceTips(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.g.c.setText(r2);
    }

    public void setAudienceTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.g.d.setText(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.paidlive.a
    public void setButtonText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.g.f.setText(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.paidlive.a
    public void setCallback(@NotNull com.yy.hiyo.channel.base.service.paidlive.a.InterfaceC1216a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.base.service.paidlive.a
    public void setData(@NotNull b1 r15) {
        Intrinsics.checkNotNullParameter(r15, "paidLiveConfig");
        int r0 = getRadioSP().getInt("last_paid_live_price", -1);
        int r1 = getRadioSP().getInt("last_paid_live_audience_num", -1);
        boolean r2 = getRadioSP().getBoolean("is_last_paid_live_price_custom", false);
        this.b.clear();
        List<com.yy.hiyo.channel.paidlive.a> r3 = this.b;
        List<Long> r5 = r15.f();
        ArrayList r6 = new ArrayList(r.w(r5, 10));
        Iterator<T> r7 = r5.iterator();
    L3:
        boolean r9 = true;
        if (r7.hasNext() == false) goto L19;
        long r10 = ((Number) r7.next()).longValue();
        if (r10 < 0) goto L14;
        String r12 = String.valueOf(r10);
        int r11 = (int) r10;
        PaidLiveConfigType r13 = PaidLiveConfigType.Price;
        if (r2 == true) goto L11;
        if (r0 != r11) goto L11;
    L12:
        com.yy.hiyo.channel.paidlive.a r8 = new com.yy.hiyo.channel.paidlive.a(r12, r11, r13, r9);
    L18:
        r6.add(r8);
    L11:
        r9 = false;
        goto L12
    L14:
        if (r2 == false) goto L16;
        int r14 = r0;
    L17:
        r8 = new com.yy.hiyo.channel.paidlive.a("custom", r14, PaidLiveConfigType.Price, r2);
        goto L18
    L16:
        r14 = (int) r10;
        goto L17
    L19:
        r3.addAll(r6);
        Iterator<T> r4 = this.b.iterator();
    L20:
        Object r16 = null;
        if (r4.hasNext() == false) goto L25;
        Object r17 = r4.next();
        if (((com.yy.hiyo.channel.paidlive.a) r17).c() == false) goto L20;
    L26:
        if (r17 != null) goto L31;
        com.yy.hiyo.channel.paidlive.a r18 = (com.yy.hiyo.channel.paidlive.a) r.j0(this.b);
        if (r18 == null) goto L31;
        r18.e(true);
    L31:
        this.d.clear();
        List<com.yy.hiyo.channel.paidlive.a> r19 = this.d;
        List<Long> r20 = r15.g();
        ArrayList r21 = new ArrayList(r.w(r20, 10));
        Iterator<T> r22 = r20.iterator();
    L33:
        if (r22.hasNext() == false) goto L39;
        long r23 = ((Number) r22.next()).longValue();
        String r110 = String.valueOf(r23);
        int r24 = (int) r23;
        PaidLiveConfigType r25 = PaidLiveConfigType.Number;
        if (r1 != r24) goto L37;
        boolean r111 = true;
    L38:
        r21.add(new com.yy.hiyo.channel.paidlive.a(r110, r24, r25, r111));
        goto L33
    L37:
        r111 = false;
        goto L38
    L39:
        r19.addAll(r21);
        Iterator<T> r26 = this.d.iterator();
    L41:
        if (r26.hasNext() == false) goto L45;
        Object r27 = r26.next();
        if (((com.yy.hiyo.channel.paidlive.a) r27).c() == false) goto L41;
        r16 = r27;
    L45:
        if (r16 != null) goto L50;
        com.yy.hiyo.channel.paidlive.a r28 = (com.yy.hiyo.channel.paidlive.a) r.j0(this.d);
        if (r28 == null) goto L50;
        r28.e(true);
    L50:
        this.f.notifyDataSetChanged();
        this.c.notifyDataSetChanged();
        String r29 = x0.l(R.string.tips_paid_live_price_setting, new Object[]{p1.z((int) r15.e(), R.plurals.x_second_unit_plus)});
        Intrinsics.checkNotNullExpressionValue(r29, "getString(\n            R…cond_unit_plus)\n        )");
        setPriceTips(r29);
        this.g.n.setChecked(!r15.c());
        return;
    L25:
        r17 = null;
        goto L26
    }

    public void setPriceTips(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.g.l.setText(r2);
    }

    public void setPriceTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.g.m.setText(r2);
    }

    public void setSwitchTips(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.g.p.setText(r2);
    }

    @Override // com.yy.hiyo.channel.base.service.paidlive.a
    public void t(@NotNull DefaultWindow r3) {
        Intrinsics.checkNotNullParameter(r3, "window");
        i r0 = this.h;
        if (r0 == null) goto L6;
        r0.dismiss();
    L6:
        if (this.i == null) goto L12;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L10;
        r4.jc(this.i, true);
    L10:
        this.i = null;
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.paidlive.a
    public void x(@NotNull DefaultWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.i != null) goto L5;
        com.yy.framework.core.ui.l r1 = new com.yy.framework.core.ui.l(getContext());
        this.i = r1;
        Intrinsics.e(r1);
        com.yy.framework.core.ui.l r2 = this.i;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        com.yy.framework.core.ui.l r3 = this.i;
        Intrinsics.e(r3);
        com.yy.framework.core.ui.l r5 = this.i;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
        com.yy.framework.core.ui.l r6 = this.i;
        Intrinsics.e(r6);
        r6.setListener(new c(this));
    L5:
        com.yy.framework.core.ui.l r7 = this.i;
        Intrinsics.e(r7);
        r7.setContent(this, r0);
        r4.getPanelLayer().xc(this.i, true);
    }
}
