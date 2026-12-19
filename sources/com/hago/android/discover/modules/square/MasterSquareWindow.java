package com.hago.android.discover.modules.square;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.hago.android.discover.data.DiscoverCountryItem;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.data.DiscoverModuleType;
import com.hago.android.discover.databinding.e0;
import com.hago.android.discover.modules.square.country.CountryListPopWindow;
import com.hago.android.discover.modules.square.page.GameMasterPage;
import com.hago.android.discover.modules.square.page.KTVMasterPage;
import com.hago.android.discover.modules.square.page.PartyMasterPage;
import com.hago.android.discover.modules.square.page.e;
import com.hago.android.discover.q;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.weight.extensions.k;
import com.yy.weight.tablayout.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.o;
import kotlin.reflect.l;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class MasterSquareWindow extends DefaultWindow {
    static final /* synthetic */ l<Object>[] l = null;

    @NotNull
    private final g0 a;

    @NotNull
    private final DiscoverModuleType b;

    @NotNull
    private final e0 c;

    @NotNull
    private final DiscoverModuleData d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @NotNull
    private final ArrayList<e> g;

    @NotNull
    private final com.hago.android.discover.modules.square.a h;
    private int i;

    @NotNull
    private final kotlin.properties.c j;

    @Nullable
    private CountryListPopWindow k;

    public static final enum CountryListPopWindowStatus extends Enum<CountryListPopWindowStatus> {
        private static final /* synthetic */ CountryListPopWindowStatus[] $VALUES = null;
        public static final CountryListPopWindowStatus COLLAPSED = null;
        public static final CountryListPopWindowStatus EXPANDED = null;

        private static final /* synthetic */ CountryListPopWindowStatus[] $values() {
            return new CountryListPopWindowStatus[]{COLLAPSED, EXPANDED};
        }

        static {
            COLLAPSED = new CountryListPopWindowStatus("COLLAPSED", 0);
            EXPANDED = new CountryListPopWindowStatus("EXPANDED", 1);
            $VALUES = $values();
        }

        private CountryListPopWindowStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static CountryListPopWindowStatus valueOf(String r1) {
            return (CountryListPopWindowStatus) Enum.valueOf(CountryListPopWindowStatus.class, r1);
        }

        public static CountryListPopWindowStatus[] values() {
            return (CountryListPopWindowStatus[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[CountryListPopWindowStatus.values().length];
            r0[CountryListPopWindowStatus.COLLAPSED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[CountryListPopWindowStatus.EXPANDED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L6:
            a = r0;
            int[] r1 = new int[DiscoverModuleType.values().length];
            r1[DiscoverModuleType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L14
        L25:
            r1[DiscoverModuleType.PARTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L15
        L21:
            r1[DiscoverModuleType.KTV.ordinal()] = 3;     // Catch: NoSuchFieldError -> L16
        L10:
            b = r1;
        }
    }

    public static final class b implements com.yy.weight.tablayout.e {
        final /* synthetic */ MasterSquareWindow a;

        b(MasterSquareWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r2) {
            MasterSquareWindow.Bc(this.a, r2);
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r2) {
            MasterSquareWindow.Bc(this.a, r2);
        }
    }

    @SourceDebugExtension
    public static final class c extends kotlin.properties.b<CountryListPopWindowStatus> {
        final /* synthetic */ MasterSquareWindow c;

        public c(Object r1, MasterSquareWindow r2) {
            this.c = r2;
            super(r1);
        }

        @Override // kotlin.properties.b
        protected void afterChange(@NotNull l<?> r2, CountryListPopWindowStatus r3, CountryListPopWindowStatus r4) {
            Intrinsics.checkNotNullParameter(r2, "property");
            int r5 = a.a[r4.ordinal()];
            if (r5 != 1) goto L5;
            RecycleImageView r6 = MasterSquareWindow.Ac(this.c).b;
            int r7 = R.drawable.icon_discover_country_down;
        L9:
            r6.setImageResource(r7);
            return;
        L5:
            if (r5 != 2) goto L11;
            r6 = MasterSquareWindow.Ac(this.c).b;
            r7 = R.drawable.icon_discover_country_up;
            goto L9
        }
    }

    static {
        l = new l[]{z.e(new MutablePropertyReference1Impl(MasterSquareWindow.class, "countryListPopWindowStatus", "getCountryListPopWindowStatus()Lcom/hago/android/discover/modules/square/MasterSquareWindow$CountryListPopWindowStatus;", 0))};
    }

    public MasterSquareWindow(@NotNull Context r4, @NotNull g0 r5, @NotNull DiscoverModuleType r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callBacks");
        Intrinsics.checkNotNullParameter(r6, "willSelectTab");
        super(r4, r5, "MasterSquareWindow");
        this.a = r5;
        this.b = r6;
        LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        e0 r7 = e0.c(r1, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …erSquareBinding::inflate)");
        this.c = r7;
        this.d = ((q) ServiceManagerProxy.getService(q.class)).M();
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.g = new ArrayList(3);
        this.h = new com.hago.android.discover.modules.square.a();
        kotlin.properties.a r8 = kotlin.properties.a.a;
        this.j = new c(CountryListPopWindowStatus.COLLAPSED, this);
        Jc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r9 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = e0.c(r9, null, false);
        goto L7
    }

    public static final /* synthetic */ e0 Ac(MasterSquareWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ void Bc(MasterSquareWindow r0, int r1) {
        r0.Ic(r1);
    }

    public static final /* synthetic */ void Cc(MasterSquareWindow r0) {
        r0.Mc();
    }

    private final void Ec(List<? extends DiscoverModuleType> r7) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L18;
        DiscoverModuleType r1 = (DiscoverModuleType) r8.next();
        int r3 = a.b[r1.ordinal()];
        if (r3 != 1) goto L8;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        Object r2 = new GameMasterPage(r4);
    L15:
        Pair r5 = o.a(r1, r2);
    L16:
        if (r5 == null) goto L4;
        r0.add(r5);
        goto L4
    L8:
        if (r3 != 2) goto L10;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        r2 = new PartyMasterPage(r6);
        goto L15
    L10:
        if (r3 == 3) goto L12;
        r5 = null;
        goto L16
    L12:
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        r2 = new KTVMasterPage(r9);
        goto L15
    L18:
        this.g.clear();
        ArrayList<e> r10 = this.g;
        ArrayList r11 = new ArrayList(r.w(r0, 10));
        Iterator r12 = r0.iterator();
    L20:
        if (r12.hasNext() == false) goto L22;
        r11.add((e) ((Pair) r12.next()).getSecond());
        goto L20
    L22:
        r10.addAll(r11);
        this.h.b(this.g);
        this.c.f.r();
        Iterator r13 = r0.iterator();
        int r14 = 0;
    L24:
        if (r13.hasNext() == false) goto L32;
        if (((Pair) r13.next()).getFirst() != this.b) goto L28;
        boolean r15 = true;
    L29:
        if (r15 == true) goto L33;
        r14 = r14 + 1;
    L33:
        this.i = r14;
        if (r14 == (-1)) goto L36;
        this.c.f.setCurrentTab(r14);
    L36:
        int r16 = this.i;
        if (r16 <= 0) goto L48;
        this.c.f.D(r16);
        return;
    L48:
        return;
    L28:
        r15 = false;
        goto L29
    L32:
        r14 = -1;
        goto L33
    }

    private final void Fc(boolean r3) {
        if (this.i < this.g.size()) goto L5;
        return;
    L5:
        if (r3 == false) goto L7;
        this.g.get(this.i).onShow();
        return;
    L7:
        this.g.get(this.i).onHide();
    }

    private final void Ic(int r3) {
        com.hago.android.discover.o.a.n(this.g.get(r3).getType().ordinal());
    }

    private final void Jc() {
        getBaseLayer().addView(this.c.b());
        k.k(this.c.c, 0, new MasterSquareWindow$setupView$1(this), 1, null);
        k.k(this.c.d, 0, new MasterSquareWindow$setupView$2(this), 1, null);
        this.c.i.setOffscreenPageLimit(3);
        this.c.i.setAdapter(this.h);
        e0 r0 = this.c;
        r0.f.setViewPager(r0.i);
        this.c.f.setOnTabPositionChangedListener(new com.hago.android.discover.modules.square.c(this));
        this.c.f.setOnTabSelectListener(new b(this));
    }

    private static final void Kc(MasterSquareWindow r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.i == r3) goto L5;
        r2.Fc(false);
        r2.i = r3;
    L5:
        r2.Fc(true);
    }

    private final void Mc() {
        if (this.k != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        CountryListPopWindow r0 = new CountryListPopWindow(r1);
        this.k = r0;
        r0.setOnDismissListener(new com.hago.android.discover.modules.square.b(this));
    L5:
        CountryListPopWindow r2 = this.k;
        if (r2 == null) goto L8;
        r2.showAsDropDown(this.c.g);
    L8:
        setCountryListPopWindowStatus(CountryListPopWindowStatus.EXPANDED);
    }

    private static final void Nc(MasterSquareWindow r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.setCountryListPopWindowStatus(CountryListPopWindowStatus.COLLAPSED);
    }

    private final CountryListPopWindowStatus getCountryListPopWindowStatus() {
        return (CountryListPopWindowStatus) this.j.getValue(this, l[0]);
    }

    private final void setCountryListPopWindowStatus(CountryListPopWindowStatus r4) {
        this.j.setValue(this, l[0], r4);
    }

    public static /* synthetic */ void uc(MasterSquareWindow r0, int r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void wc(MasterSquareWindow r0) {
        Nc(r0);
    }

    public static final /* synthetic */ g0 xc(MasterSquareWindow r0) {
        return r0.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public /* bridge */ /* synthetic */ View getNeedOffsetView() {
        return getNeedOffsetView();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public YYLinearLayout getNeedOffsetView() {
        YYLinearLayout r0 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r0, "viewBinding.titleContainer");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        this.f.d(this.d);
        this.f.d(this.d.getSelectedCountry());
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        CountryListPopWindow r0 = this.k;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.k = null;
        this.f.a();
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        Fc(false);
    }

    @KvoMethodAnnotation(name = "module_lists", sourceClass = DiscoverModuleData.class)
    public final void onMasterTabsChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        Ec(r3);
        return;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    @KvoMethodAnnotation(name = "country_code", sourceClass = DiscoverCountryItem.class, thread = 1)
    public final void onSelectedCountryCodeChanged(@NotNull com.yy.base.event.kvo.b r7) {
        Intrinsics.checkNotNullParameter(r7, "eventIntent");
        if (r7.i() == false) goto L5;
        return;
    L5:
        Iterator<DiscoverModuleType> r8 = this.d.getModuleLists().iterator();
    L7:
        if (r8.hasNext() == false) goto L21;
        DiscoverModuleType r1 = r8.next();
        if (r1 != null) goto L11;
        int r2 = -1;
    L13:
        if (r2 != 1) goto L15;
        q.a.a((q) ServiceManagerProxy.getService(q.class), null, null, 3, null);
        goto L7
    L15:
        if (r2 != 2) goto L16;
        q.a.c((q) ServiceManagerProxy.getService(q.class), null, null, 3, null);
        goto L7
    L16:
        if (r2 != 3) goto L17;
        q.a.b((q) ServiceManagerProxy.getService(q.class), null, null, 3, null);
        goto L7
    L17:
        m.l("MasterSquareWindow", "error rank list type: " + r1, new Object[0]);
        goto L7
    L11:
        r2 = a.b[r1.ordinal()];
        goto L13
    }

    @KvoMethodAnnotation(name = "country_icon", sourceClass = DiscoverCountryItem.class, thread = 1)
    public final void onSelectedCountryIconChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        Object r5 = r4.n("");
        Intrinsics.checkNotNullExpressionValue(r5, "eventIntent.caseNewValue(\"\")");
        String r6 = (String) r5;
        if (h.C(r6) == false) goto L5;
        return;
    L5:
        g.D(this.c.d, r6, 25, 25, R.drawable.icon_default_photo);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        Fc(true);
    }
}
