package com.duowan.hiyo.soloshow.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.duowan.hiyo.soloshow.base.e;
import com.duowan.hiyo.soloshow.databinding.d;
import com.duowan.hiyo.soloshow.report.SoloShowReport;
import com.live.party.R;
import com.yy.appbase.extensions.f;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.room.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.framework.extension.c;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloShowSettingWindow extends DefaultWindow implements b {

    @NotNull
    public static final a n = null;

    @NotNull
    private final com.duowan.hiyo.soloshow.setting.a a;

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    @NotNull
    private final d d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final UserInfoKS g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;

    @Nullable
    private h m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        n = new a(null);
    }

    public SoloShowSettingWindow(@NotNull Context r4, @NotNull com.duowan.hiyo.soloshow.setting.a r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "controller");
        Intrinsics.checkNotNullParameter(r6, "source");
        super(r4, r5, "SoloShowSettingWindow");
        this.a = r5;
        this.b = r6;
        this.c = k.b(SoloShowSettingWindow$dressPageService$2.INSTANCE);
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        d r9 = d.c(r1, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…ngWindowBinding::inflate)");
        this.d = r9;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        UserInfoKS r10 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r10, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        this.g = r10;
        initView();
        Mc();
        return;
    L5:
        e = move-exception;
        c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = d.c(r11, r7, true);
        goto L7
    }

    public static final /* synthetic */ UserInfoKS Ac(SoloShowSettingWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ void Bc(SoloShowSettingWindow r0) {
        r0.Oc();
    }

    public static final /* synthetic */ void Cc(SoloShowSettingWindow r0) {
        r0.Sc();
    }

    public static final /* synthetic */ void Ec(SoloShowSettingWindow r0) {
        r0.Tc();
    }

    public static final /* synthetic */ void Fc(SoloShowSettingWindow r0) {
        r0.Uc();
    }

    public static final /* synthetic */ void Ic(SoloShowSettingWindow r0) {
        r0.Vc();
    }

    public static final /* synthetic */ void Jc(SoloShowSettingWindow r0) {
        r0.Yc();
    }

    private final h Kc() {
        if (this.m != null) goto L5;
        this.m = new h(getContext());
    L5:
        h r0 = this.m;
        Intrinsics.e(r0);
        return r0;
    }

    private final void Mc() {
        this.f.d(this.g);
    }

    private final void Nc() {
        z.i().l(y.a(a0.v0));
    }

    private final void Oc() {
        final Map r0 = j0.m(new Pair[]{o.a("game_id", ((e) ServiceManagerProxy.getService(e.class)).kO())});
        if (this.h == true) goto L5;
        r0.put("cancel_type", "1");
    L5:
        ArrayList r5 = new ArrayList();
        r5.add(Long.valueOf(com.yy.appbase.account.b.n()));
        com.duowan.hiyo.dress.base.b.a.a(getDressPageService(), "", r5, false, new SoloShowSettingWindow$setSyncAvatar$1(this, r0), 4, null);
    }

    private final void Sc() {
        if (this.l == true) goto L5;
        String r0 = "1";
    L6:
        SoloShowReport.a.n(this.b, "3", r0);
        ((g0) ServiceManagerProxy.getService(g0.class)).hv(this.g, !this.l, null);
        return;
    L5:
        r0 = "2";
        goto L6
    }

    private final void Tc() {
        if (this.j == true) goto L5;
        String r0 = "1";
    L6:
        SoloShowReport.a.n(this.b, "1", r0);
        ((g0) ServiceManagerProxy.getService(g0.class)).tG(this.g, !this.j, null);
        return;
    L5:
        r0 = "2";
        goto L6
    }

    private final void Uc() {
        if (this.k == true) goto L5;
        String r0 = "1";
    L6:
        SoloShowReport.a.n(this.b, "2", r0);
        ((g0) ServiceManagerProxy.getService(g0.class)).mL(this.g, !this.k, null);
        return;
    L5:
        r0 = "2";
        goto L6
    }

    private final void Vc() {
        ArrayList r2 = new ArrayList();
        r2.add(Long.valueOf(com.yy.appbase.account.b.n()));
        com.duowan.hiyo.dress.base.b.a.a(getDressPageService(), "", r2, false, new SoloShowSettingWindow$setSyncSoloShow$1(this), 4, null);
    }

    private final void Yc() {
        SoloShowReport.a.k(this.b);
        com.duowan.hiyo.soloshow.setting.descrip.b r0 = new com.duowan.hiyo.soloshow.setting.descrip.b(1);
        Kc().x(r0);
    }

    private final void ad() {
        boolean r0 = f.f(this.g);
        this.h = r0;
        RecycleImageView r1 = this.d.j;
        if (r0 == false) goto L5;
        int r2 = R.drawable.icon_solo_show_on;
    L6:
        r1.setImageResource(r2);
        return;
    L5:
        r2 = R.drawable.icon_solo_show_off;
        goto L6
    }

    private final void bd() {
    }

    private final void cd() {
    }

    private final void dd() {
        boolean r0 = f.g(this.g);
        this.l = r0;
        RecycleImageView r1 = this.d.m;
        if (r0 == false) goto L5;
        int r2 = R.drawable.icon_solo_show_on;
    L6:
        r1.setImageResource(r2);
        return;
    L5:
        r2 = R.drawable.icon_solo_show_off;
        goto L6
    }

    private final void ed() {
        boolean r0 = f.h(this.g);
        this.j = r0;
        RecycleImageView r1 = this.d.q;
        if (r0 == false) goto L5;
        int r2 = R.drawable.icon_solo_show_on;
    L6:
        r1.setImageResource(r2);
        return;
    L5:
        r2 = R.drawable.icon_solo_show_off;
        goto L6
    }

    private final void gd() {
        boolean r0 = f.i(this.g);
        this.k = r0;
        RecycleImageView r1 = this.d.t;
        if (r0 == false) goto L5;
        int r2 = R.drawable.icon_solo_show_on;
    L6:
        r1.setImageResource(r2);
        return;
    L5:
        r2 = R.drawable.icon_solo_show_off;
        goto L6
    }

    private final com.duowan.hiyo.dress.base.b getDressPageService() {
        return (com.duowan.hiyo.dress.base.b) this.c.getValue();
    }

    private final void hd() {
        boolean r0 = f.j(this.g);
        this.i = r0;
        RecycleImageView r1 = this.d.f;
        if (r0 == false) goto L5;
        int r2 = R.drawable.icon_solo_show_on;
    L6:
        r1.setImageResource(r2);
        YYConstraintLayout r3 = this.d.i;
        int r4 = 0;
        if (this.i == false) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        YYConstraintLayout r6 = this.d.p;
        if (this.i == false) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        YYConstraintLayout r8 = this.d.s;
        if (this.i == false) goto L17;
        int r9 = 0;
    L18:
        r8.setVisibility(r9);
        YYConstraintLayout r10 = this.d.l;
        if (this.i == true) goto L22;
        r4 = 8;
    L22:
        r10.setVisibility(r4);
        return;
    L17:
        r9 = 8;
        goto L18
    L13:
        r7 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r2 = R.drawable.icon_solo_show_off;
        goto L6
    }

    private final void initView() {
        com.yy.weight.extensions.k.k(this.d.b, 0, new AnonymousClass1(this), 1, null);
        com.yy.weight.extensions.k.k(this.d.f, 0, new AnonymousClass2(this), 1, null);
        com.yy.weight.extensions.k.k(this.d.j, 0, new AnonymousClass3(this), 1, null);
        com.yy.weight.extensions.k.k(this.d.q, 0, new AnonymousClass4(this), 1, null);
        com.yy.weight.extensions.k.k(this.d.t, 0, new AnonymousClass5(this), 1, null);
        com.yy.weight.extensions.k.k(this.d.m, 0, new AnonymousClass6(this), 1, null);
        com.yy.weight.extensions.k.k(this.d.o, 0, new AnonymousClass7(this), 1, null);
    }

    @KvoMethodAnnotation(name = "flatBit", sourceClass = UserInfoKS.class, thread = 1)
    private final void onSync3DAvatarStatusChanged(com.yy.base.event.kvo.b r4) {
        Object r5 = r4.n(0L);
        Intrinsics.checkNotNullExpressionValue(r5, "eventIntent.caseNewValue(0L)");
        m.l("SoloShowSettingWindow", "flag bit changed: " + ((Number) r5).longValue(), new Object[0]);
        hd();
        ad();
        ed();
        gd();
        dd();
        bd();
        cd();
        Nc();
    }

    public static final /* synthetic */ com.duowan.hiyo.soloshow.setting.a uc(SoloShowSettingWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ boolean wc(SoloShowSettingWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean xc(SoloShowSettingWindow r0) {
        return r0.i;
    }

    @NotNull
    public final String getSource() {
        return this.b;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
