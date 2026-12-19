package com.yy.hiyo.channel.plugins.radio.lunmic.schedule;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.data.o;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.TimeOption;
import com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.k;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnchorScheduleWindow extends DefaultWindow {

    @NotNull
    private final String a;

    @Nullable
    private final i b;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.b c;

    @NotNull
    private final j d;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.data.a f;
    private boolean g;

    @NotNull
    private final List<o> h;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page.c i;

    @NotNull
    private final com.yy.appbase.ui.adapter.c j;

    @Nullable
    private k k;
    private int l;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.lunmic.data.d m;
    private boolean n;

    @NotNull
    private final j o;

    @NotNull
    private final j p;

    public static final class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ AnchorScheduleWindow a;

        a(AnchorScheduleWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            AnchorScheduleWindow.Mc(this.a, r2);
            AnchorScheduleWindow r3 = this.a;
            AnchorScheduleWindow.Nc(r3, AnchorScheduleWindow.Fc(r3));
            AnchorScheduleWindow.Tc(this.a);
        }
    }

    public static final class b implements com.yy.appbase.callback.e {
        final /* synthetic */ AnchorScheduleWindow a;
        final /* synthetic */ Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(AnchorScheduleWindow r1, Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, ? extends List<AnchorScheduleInfo>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page.b r4 = new com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page.b(r2.getContext(), AnchorScheduleWindow.Ic(this.a));
            r4.setData(this.b.getValue());
            return r4;
        }
    }

    public static final class c extends l.f {
        final /* synthetic */ AnchorScheduleWindow a;
        final /* synthetic */ Drawable b;

        c(AnchorScheduleWindow r1, Drawable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable l r1, boolean r2) {
            super.N8(r1, r2);
            AnchorScheduleWindow.Oc(this.a, null);
            e0 r3 = this.a.getPanelLayer();
            if (r3 == null) goto L7;
            r3.setBackground(this.b);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void Yd(@Nullable l r1, boolean r2) {
            super.Yd(r1, r2);
        }
    }

    public AnchorScheduleWindow(@Nullable Context r5, @NotNull String r6, @Nullable i r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        super(r5, r7, "AnchorSchedule");
        this.a = r6;
        this.b = r7;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = false;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        com.yy.hiyo.channel.plugins.radio.lunmic.databinding.b r11 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.b.c(r2, r8, r3);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…ScheduleBinding::inflate)");
        this.c = r11;
        this.d = kotlin.k.b(new AnchorScheduleWindow$mBinder$2(this));
        ArrayList r12 = new ArrayList();
        this.h = r12;
        this.i = new com.yy.hiyo.channel.plugins.radio.lunmic.schedule.page.c(r12);
        com.yy.appbase.ui.adapter.c r13 = new com.yy.appbase.ui.adapter.c();
        this.j = r13;
        this.n = true;
        this.o = kotlin.k.b(new AnchorScheduleWindow$itemClickListener$2(this));
        this.p = kotlin.k.b(new AnchorScheduleWindow$timePanelListener$2(this));
        setBackgroundColor(-1);
        r11.d.setLeftTitle(x0.k(R.string.short_title_anchor_schedule));
        r11.d.setNavOnClickListener(new f(this));
        r11.d.D3(R.drawable.icon_schedule_add, new g(this));
        r11.f.setAdapter(r13);
        AdaptiveSlidingTabLayout r14 = r11.b;
        YYViewPager r15 = r11.f;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.viewPager");
        r14.setupViewPager(r15);
        r11.f.addOnPageChangeListener(new a(this));
        com.yy.hiyo.channel.plugins.radio.lunmic.service.c r16 = (com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class);
        getMBinder().d(r16.W2(this.a));
        r16.LI().d(this.a);
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r17 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        if (r8 == null) goto L13;
        r10 = true;
    L13:
        r11 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.b.c(r17, r8, r10);
        goto L14
    }

    private static final void Ac(AnchorScheduleWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ad(r2, TimeOption.SELECT, null, 2, null);
        i r4 = r2.b;
        if (r4 == null) goto L6;
        r4.v0();
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.databinding.b Bc(AnchorScheduleWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ i Cc(AnchorScheduleWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ String Ec(AnchorScheduleWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.data.d Fc(AnchorScheduleWindow r0) {
        return r0.getCurScheduleDay();
    }

    public static final /* synthetic */ AnchorScheduleWindow$itemClickListener$2.a Ic(AnchorScheduleWindow r0) {
        return r0.getItemClickListener();
    }

    public static final /* synthetic */ int Jc(AnchorScheduleWindow r0) {
        return r0.l;
    }

    public static final /* synthetic */ k Kc(AnchorScheduleWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ void Mc(AnchorScheduleWindow r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Nc(AnchorScheduleWindow r0, com.yy.hiyo.channel.plugins.radio.lunmic.data.d r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void Oc(AnchorScheduleWindow r0, k r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void Sc(AnchorScheduleWindow r0, TimeOption r1, AnchorScheduleInfo r2) {
        r0.Yc(r1, r2);
    }

    public static final /* synthetic */ void Tc(AnchorScheduleWindow r0) {
        r0.bd();
    }

    private final void Uc() {
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r0 = this.f;
        if (r0 == null) goto L16;
        boolean r1 = true;
        if (r0 == null) goto L11;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r2 = r0.a();
        if (r2 == null) goto L11;
        if (r2.isEmpty() != true) goto L11;
    L12:
        if (r1 == true) goto L16;
        this.i.d();
        this.j.d(this.h);
        this.j.notifyDataSetChanged();
        this.c.b.setTabAdapter(this.i);
        this.c.b.setCurrentTab(getCurIndex());
        return;
    L11:
        r1 = false;
    L16:
        Vc();
    }

    private final void Vc() {
    }

    private final void Yc(TimeOption r9, AnchorScheduleInfo r10) {
        com.yy.hiyo.channel.plugins.radio.lunmic.data.d r1 = getCurScheduleDay();
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r0 = null;
        Integer r2 = null;
        r2 = null;
        if (r1 != null) goto L11;
        Object[] r11 = new Object[2];
        r11[0] = Integer.valueOf(this.l);
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r12 = this.f;
        if (r12 == null) goto L9;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r13 = r12.a();
        if (r13 == null) goto L9;
        r2 = Integer.valueOf(r13.size());
    L9:
        r11[1] = r2;
        m.d("AnchorScheduleWindow", "showTimePanel selectPage: %d, data size: %d", r11);
        return;
    L11:
        e0 r4 = getPanelLayer();
        if (r4 == null) goto L14;
        Drawable r5 = r4.getBackground();
    L16:
        if (this.k != null) goto L20;
        k r6 = new k(getContext(), getTimePanelListener());
        this.k = r6;
        r6.setListener(new c(this, r5));
        k r7 = this.k;
        if (r7 == null) goto L20;
        r7.setOption(r9);
    L20:
        e0 r14 = getPanelLayer();
        if (r14 == null) goto L23;
        r14.setBackgroundColor(x0.b(R.color.color_4d000000));
    L23:
        e0 r15 = getPanelLayer();
        if (r15 == null) goto L26;
        r15.xc(this.k, true);
    L26:
        k r16 = this.k;
        if (r16 == null) goto L46;
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r8 = this.f;
        if (r8 == null) goto L31;
        r0 = r8.a();
    L31:
        Intrinsics.e(r0);
        List<AnchorScheduleInfo> r3 = r0.get(r1);
        Intrinsics.e(r3);
        List<AnchorScheduleInfo> r17 = r3;
        int r18 = this.l;
        if (r18 <= 0) goto L34;
        boolean r19 = true;
    L35:
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r20 = this.f;
        if (r20 == null) goto L40;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r21 = r20.a();
        if (r21 == null) goto L40;
        int r22 = r21.size();
    L41:
        if (r18 >= r22) goto L43;
        boolean r23 = true;
    L44:
        r16.setTimeData(new com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.d(r1, r17, r10, r19, r23));
        return;
    L43:
        r23 = false;
    L40:
        r22 = 0;
        goto L41
    L34:
        r19 = false;
        goto L35
    L46:
        return;
    L14:
        r5 = null;
        goto L16
    }

    static /* synthetic */ void ad(AnchorScheduleWindow r0, TimeOption r1, AnchorScheduleInfo r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.Yc(r1, r2);
    }

    private final void bd() {
        k r0 = this.k;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != null) goto L7;
    L9:
        boolean r1 = false;
    L10:
        if (r1 == true) goto L47;
        com.yy.hiyo.channel.plugins.radio.lunmic.data.d r4 = getCurScheduleDay();
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r2 = null;
        Integer r3 = null;
        r3 = null;
        if (r4 != null) goto L21;
        Object[] r5 = new Object[2];
        r5[0] = Integer.valueOf(this.l);
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r6 = this.f;
        if (r6 == null) goto L19;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r7 = r6.a();
        if (r7 == null) goto L19;
        r3 = Integer.valueOf(r7.size());
    L19:
        r5[1] = r3;
        m.d("AnchorScheduleWindow", "updateTimePanel selectPage: %d, data size: %d", r5);
        return;
    L21:
        k r9 = this.k;
        if (r9 == null) goto L46;
        com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.d r8 = r9.getScheduleTimeInfo();
        if (r8 == null) goto L26;
        AnchorScheduleInfo r10 = r8.e();
    L27:
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r11 = this.f;
        if (r11 == null) goto L30;
        r2 = r11.a();
    L30:
        Intrinsics.e(r2);
        List<AnchorScheduleInfo> r12 = r2.get(r4);
        Intrinsics.e(r12);
        List<AnchorScheduleInfo> r13 = r12;
        int r14 = this.l;
        if (r14 <= 0) goto L33;
        boolean r15 = true;
    L34:
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r16 = this.f;
        if (r16 == null) goto L39;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r17 = r16.a();
        if (r17 == null) goto L39;
        int r18 = r17.size();
    L40:
        if (r14 >= r18) goto L42;
        boolean r19 = true;
    L43:
        r9.setTimeData(new com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.d(r4, r13, r10, r15, r19));
        return;
    L42:
        r19 = false;
    L39:
        r18 = 0;
        goto L40
    L33:
        r15 = false;
        goto L34
    L26:
        r10 = null;
        goto L27
    L46:
        return;
    L47:
        return;
    L7:
        if (r0.isShowing() == true) goto L9;
        r1 = true;
        goto L10
    }

    private final int getCurIndex() {
        if (this.m != null) goto L5;
        return 0;
    L5:
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r0 = this.f;
        if (r0 == null) goto L16;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r1 = r0.a();
        if (r1 == null) goto L16;
        Iterator<Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>>> r2 = r1.entrySet().iterator();
        int r3 = 0;
    L11:
        if (r2.hasNext() == false) goto L16;
        if (Intrinsics.c(r2.next().getKey(), this.m) == true) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return r3;
    L16:
        return 0;
    }

    private final com.yy.hiyo.channel.plugins.radio.lunmic.data.d getCurScheduleDay() {
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r0 = this.f;
        if (r0 == null) goto L14;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r1 = r0.a();
        if (r1 == null) goto L18;
        Iterator<Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>>> r2 = r1.entrySet().iterator();
        int r3 = 0;
    L8:
        if (r2.hasNext() == false) goto L19;
        Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r4 = r2.next();
        if (r3 == this.l) goto L12;
        r3 = r3 + 1;
        goto L8
    L12:
        return r4.getKey();
    L19:
        return null;
    L18:
        return null;
    L14:
        return null;
    }

    private final AnchorScheduleWindow$itemClickListener$2.a getItemClickListener() {
        return (AnchorScheduleWindow$itemClickListener$2.a) this.o.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getMBinder() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final AnchorScheduleWindow$timePanelListener$2.a getTimePanelListener() {
        return (AnchorScheduleWindow$timePanelListener$2.a) this.p.getValue();
    }

    private final void setScheduleData(com.yy.hiyo.channel.plugins.radio.lunmic.data.a r5) {
        this.f = r5;
        Map<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r6 = r5.a();
        ArrayList r0 = new ArrayList(r6.size());
        Iterator<Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        Map.Entry<com.yy.hiyo.channel.plugins.radio.lunmic.data.d, List<AnchorScheduleInfo>> r1 = r7.next();
        r0.add(new o.a().c(r1.getKey().a()).d(new b(this, r1)).a());
        goto L4
    L6:
        this.h.clear();
        this.h.addAll(r0);
        if (this.g == false) goto L9;
        this.n = false;
        Uc();
        return;
    L9:
        this.n = true;
    }

    public static /* synthetic */ void uc(AnchorScheduleWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(AnchorScheduleWindow r0, View r1) {
        xc(r0, r1);
    }

    private static final void xc(AnchorScheduleWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        i r2 = r0.b;
        if (r2 == null) goto L6;
        r2.clickBack();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.g = false;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (this.n == false) goto L5;
        Uc();
    L5:
        this.n = false;
        this.g = true;
    }

    @KvoMethodAnnotation(name = "kvo_anchorScheduleData", sourceClass = LoopMicModuleData.class)
    public final void updateScheduleData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.hiyo.channel.plugins.radio.lunmic.data.a r3 = (com.yy.hiyo.channel.plugins.radio.lunmic.data.a) r2.o();
        if (r3 == null) goto L6;
        setScheduleData(r3);
        return;
    }
}
