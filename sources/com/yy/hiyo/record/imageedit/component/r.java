package com.yy.hiyo.record.imageedit.component;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.lifecycle.t;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.framework.core.v;
import com.yy.hiyo.record.common.filter.FilterPresenter;
import com.yy.hiyo.record.imageedit.presenter.ImageExportPresenter;
import com.yy.hiyo.record.imageedit.presenter.NewImageEditPresenter;
import com.yy.weight.viewpager.YYViewPager;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class r extends com.yy.hiyo.record.imageedit.component.a implements com.yy.hiyo.record.imageedit.view.d.c, com.yy.appbase.common.e<com.yy.hiyo.record.imageedit.model.a> {

    @NotNull
    public static final a l = null;

    @Nullable
    private YYTextView g;

    @Nullable
    private YYViewPager h;

    @Nullable
    private com.yy.hiyo.record.imageedit.view.d i;

    @Nullable
    private CheckBox j;
    private double k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r5) {
            com.yy.hiyo.record.imageedit.view.d r0 = this.a.t();
            if (r0 == null) goto L5;
            r0.q(r5);
        L5:
            int r1 = 0;
            com.yy.base.logger.m.l("ViewPagerComponent", "onPageSelected=== " + r5, new Object[0]);
            com.yy.hiyo.record.imageedit.view.d r2 = this.a.t();
            if (r2 == null) goto L8;
            r1 = r2.getCount();
        L8:
            if (r1 <= 0) goto L15;
            YYTextView r3 = this.a.u();
            if (r3 == null) goto L13;
            StringBuilder r4 = new StringBuilder();
            r4.append(r5 + 1);
            r4.append('/');
            com.yy.hiyo.record.imageedit.view.d r6 = this.a.t();
            Intrinsics.e(r6);
            r4.append(r6.getCount());
            r3.setText(r4.toString());
        L13:
            r.q(this.a, r5);
            return;
        }
    }

    static {
        l = new a(null);
    }

    public r() {
        this.k = 1.25d;
    }

    private static final void A(FilterPresenter r4, r r5, Integer r6) {
        Intrinsics.checkNotNullParameter(r4, "$filterPresenter");
        Intrinsics.checkNotNullParameter(r5, "this$0");
        com.yy.hiyo.record.data.h r7 = r4.bf().f();
        if ((r7 instanceof com.yy.hiyo.record.data.f) == false) goto L6;
        com.yy.hiyo.record.imageedit.view.d r0 = r5.i;
        Intrinsics.e(r0);
        String r1 = ((com.yy.hiyo.record.data.f) r7).c();
        Integer r2 = r4.df().f();
        Intrinsics.e(r2);
        float r3 = r2.floatValue() / 100.0f;
        YYViewPager r8 = r5.h;
        Intrinsics.e(r8);
        r0.T(r1, r3, r8.getCurrentItem());
        NewImageEditPresenter r9 = r5.f();
        Intrinsics.e(r9);
        YYViewPager r10 = r5.h;
        Intrinsics.e(r10);
        int r11 = r10.getCurrentItem();
        CheckBox r12 = r5.j;
        Intrinsics.e(r12);
        boolean r13 = r12.isChecked();
        Integer r14 = r4.df().f();
        Intrinsics.e(r14);
        r9.hf(r11, r7, r13, r14.intValue());
        return;
    }

    private static final void C(r r1, Ref$IntRef r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$targetIndex");
        com.yy.hiyo.record.imageedit.view.d r0 = r1.i;
        Intrinsics.e(r0);
        r0.L(r2.element);
        com.yy.hiyo.record.imageedit.view.d r3 = r1.i;
        Intrinsics.e(r3);
        r3.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void D(Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r2, "$oldCropPath");
        T r3 = r2.element;     // Catch: Exception -> L5
        Intrinsics.e(r3);     // Catch: Exception -> L5
        w1.C(new File((String) r3));     // Catch: Exception -> L5
        return;
    L5:
        com.yy.base.logger.m.w("ViewPagerComponent", "DELETE FILE FAIL", new Object[0]);
    }

    private final void E(int r5) {
        NewImageEditPresenter r0 = f();
        Intrinsics.e(r0);
        List<com.yy.hiyo.record.imageedit.model.b> r1 = r0.af().f();
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.size() <= r5) goto L11;
        com.yy.hiyo.record.imageedit.model.b r2 = r1.get(r5);
        com.yy.hiyo.record.data.h r3 = r2.e();
        if (r3 == null) goto L12;
        com.yy.hiyo.mvp.base.h r4 = e();
        Intrinsics.e(r4);
        ((FilterPresenter) r4.getPresenter(FilterPresenter.class)).qf(r3);
        com.yy.hiyo.record.imageedit.view.d r6 = this.i;
        Intrinsics.e(r6);
        r6.J(r3, r2.h() / 100.0f, r5);
        return;
    L12:
        return;
    }

    public static /* synthetic */ void k(r r0, List r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void l(Ref$ObjectRef r0) {
        D(r0);
    }

    public static /* synthetic */ void m(r r0, CompoundButton r1, boolean r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void n(r r0, Ref$IntRef r1) {
        C(r0, r1);
    }

    public static /* synthetic */ void o(r r0, FilterPresenter r1, com.yy.hiyo.record.data.h r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void p(FilterPresenter r0, r r1, Integer r2) {
        A(r0, r1, r2);
    }

    public static final /* synthetic */ void q(r r0, int r1) {
        r0.E(r1);
    }

    private final void s() {
        com.yy.hiyo.mvp.base.h r0 = e();
        Intrinsics.e(r0);
        FilterPresenter r1 = (FilterPresenter) r0.getPresenter(FilterPresenter.class);
        com.yy.hiyo.record.data.h r2 = r1.bf().f();
        if (r2 == null) goto L10;
        com.yy.hiyo.record.imageedit.view.d r3 = this.i;
        if (r3 == null) goto L7;
        int r4 = r3.getCount();
    L8:
        if (r4 <= 0) goto L10;
        NewImageEditPresenter r5 = f();
        Intrinsics.e(r5);
        YYViewPager r6 = this.h;
        Intrinsics.e(r6);
        int r7 = r6.getCurrentItem();
        CheckBox r8 = this.j;
        Intrinsics.e(r8);
        boolean r9 = r8.isChecked();
        Integer r10 = r1.df().f();
        Intrinsics.e(r10);
        r5.hf(r7, r2, r9, r10.intValue());
        goto L10
    L7:
        r4 = 0;
    L10:
        StringBuilder r11 = new StringBuilder();
        r11.append("freshSaveDataFilterInfo == ");
        CheckBox r12 = this.j;
        Intrinsics.e(r12);
        r11.append(r12.isChecked());
        com.yy.base.logger.m.l("ViewPagerComponent", r11.toString(), new Object[0]);
    }

    private static final void v(r r3, CompoundButton r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L10;
        r3.s();
        com.yy.hiyo.videorecord.utils.a r6 = com.yy.hiyo.videorecord.utils.a.a;
        Pair[] r7 = new Pair[2];
        r7[0] = kotlin.o.a("function_id", "apply_to_all_click");
        if (r5 == false) goto L7;
        String r8 = "1";
    L8:
        r7[1] = kotlin.o.a("apply_status", r8);
        r6.c(j0.k(r7));
        return;
    L7:
        r8 = "2";
        goto L8
    }

    private final boolean w() {
        if (com.yy.base.g.a() != 1) goto L7;
        return false;
    L7:
        return true;
    }

    private final void x() {
        NewImageEditPresenter r0 = f();
        Intrinsics.e(r0);
        com.yy.appbase.safelivedata.a<List<com.yy.hiyo.record.imageedit.model.b>> r1 = r0.af();
        com.yy.hiyo.mvp.base.h r2 = e();
        Intrinsics.e(r2);
        r1.j(r2, new m(this));
        com.yy.hiyo.mvp.base.h r3 = e();
        Intrinsics.e(r3);
        final FilterPresenter r4 = (FilterPresenter) r3.getPresenter(FilterPresenter.class);
        t<com.yy.hiyo.record.data.h> r5 = r4.bf();
        com.yy.hiyo.mvp.base.h r6 = e();
        Intrinsics.e(r6);
        r5.j(r6, new n(this, r4));
        t<Integer> r7 = r4.df();
        com.yy.hiyo.mvp.base.h r8 = e();
        Intrinsics.e(r8);
        r7.j(r8, new o(r4, this));
    }

    private static final void y(r r3, List r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (com.yy.base.utils.r.f(r4) == true) goto L16;
        com.yy.hiyo.record.imageedit.view.d r0 = r3.i;
        Intrinsics.e(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r0.K(r4);
        com.yy.hiyo.record.imageedit.view.d r1 = r3.i;
        Intrinsics.e(r1);
        r1.notifyDataSetChanged();
        YYTextView r2 = r3.g;
        if (r2 == null) goto L8;
        r2.setText("1/" + r4.size());
    L8:
        CheckBox r5 = r3.j;
        Intrinsics.e(r5);
        if (r4.size() > 1) goto L11;
    L13:
        int r6 = 8;
    L14:
        r5.setVisibility(r6);
        return;
    L11:
        if (r3.w() == false) goto L13;
        r6 = 0;
        goto L14
    }

    private static final void z(r r4, FilterPresenter r5, com.yy.hiyo.record.data.h r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$filterPresenter");
        if ((r6 instanceof com.yy.hiyo.record.data.b) == false) goto L6;
        com.yy.hiyo.record.imageedit.view.d r7 = r4.i;
        Intrinsics.e(r7);
        YYViewPager r0 = r4.h;
        Intrinsics.e(r0);
        r7.I(r0.getCurrentItem());
        NewImageEditPresenter r8 = r4.f();
        Intrinsics.e(r8);
        YYViewPager r1 = r4.h;
        Intrinsics.e(r1);
        int r2 = r1.getCurrentItem();
        CheckBox r9 = r4.j;
        Intrinsics.e(r9);
        r8.hf(r2, r6, r9.isChecked(), 0);
        return;
    L6:
        if ((r6 instanceof com.yy.hiyo.record.data.f) == false) goto L10;
        com.yy.hiyo.videorecord.utils.a.a.f("filter_click");
        com.yy.hiyo.record.imageedit.view.d r3 = r4.i;
        Intrinsics.e(r3);
        String r10 = ((com.yy.hiyo.record.data.f) r6).c();
        Integer r11 = r5.df().f();
        Intrinsics.e(r11);
        float r12 = r11.floatValue() / 100.0f;
        YYViewPager r13 = r4.h;
        Intrinsics.e(r13);
        r3.l(r10, r12, r13.getCurrentItem());
        NewImageEditPresenter r14 = r4.f();
        Intrinsics.e(r14);
        YYViewPager r15 = r4.h;
        Intrinsics.e(r15);
        int r16 = r15.getCurrentItem();
        CheckBox r17 = r4.j;
        Intrinsics.e(r17);
        boolean r18 = r17.isChecked();
        Integer r19 = r5.df().f();
        Intrinsics.e(r19);
        r14.hf(r16, r6, r18, r19.intValue());
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void B(@Nullable com.yy.hiyo.record.imageedit.model.a r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        if (r12.b() == null) goto L33;
        com.yy.base.logger.m.l("ViewPagerComponent", "CLIPSIZE " + r12.a(), new Object[0]);
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = -1;
        NewImageEditPresenter r2 = f();
        Intrinsics.e(r2);
        List<com.yy.hiyo.record.imageedit.model.b> r3 = r2.af().f();
        Intrinsics.e(r3);
        Iterator<T> r4 = r3.iterator();
        T r5 = 0;
        com.yy.hiyo.record.imageedit.model.b r6 = null;
        int r7 = 0;
    L7:
        if (r4.hasNext() == false) goto L15;
        Object r8 = r4.next();
        int r9 = r7 + 1;
        if (r7 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        com.yy.hiyo.record.imageedit.model.b r10 = (com.yy.hiyo.record.imageedit.model.b) r8;
        com.yy.base.image.compress.a r11 = r10.f();
        Intrinsics.e(r11);
        String r13 = r11.b;
        com.yy.base.image.compress.a r14 = r12.b();
        Intrinsics.e(r14);
        if (Intrinsics.c(r13, r14.b) == false) goto L14;
        r0.element = r7;
        r6 = r10;
    L14:
        r7 = r9;
        goto L7
    L15:
        if (r6 != null) goto L17;
        return;
    L17:
        if (r0.element < 0) goto L35;
        final Ref$ObjectRef r15 = new Ref$ObjectRef();
        if (r12.a() == null) goto L24;
        com.yy.hiyo.record.imageedit.model.b.C2270b r16 = r6.b();
        if (r16 == null) goto L23;
        r5 = r16.b;
    L23:
        r15.element = r5;
        r6.j(r12.a());
    L24:
        u.W(new p(this, r0));
        if (com.yy.base.utils.r.e((CharSequence) r15.element) == true) goto L27;
        u.q(new q(r15));
    L27:
        com.yy.base.logger.m.l("ViewPagerComponent", "refresh VIEWPAGER", new Object[0]);
        return;
    L35:
        return;
    }

    @Override // com.yy.hiyo.record.imageedit.view.d.c
    public void a(int r3, @NotNull com.yy.hiyo.record.imageedit.model.b r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.hiyo.videorecord.utils.a.a.f("size_edit_click");
        HashMap r5 = new HashMap();
        r5.put("SOURCE", r4.f());
        r5.put("CLIPINFO", r4.b());
        r5.put("CALLBACK", this);
        r5.put("MAXRATIO", Double.valueOf(this.k));
        v.r().e(com.yy.appbase.a.S, r5);
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    @NotNull
    public String c() {
        return "ViewPagerComponent";
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void g() {
        ViewGroup r0 = d();
        Intrinsics.e(r0);
        this.g = (YYTextView) r0.findViewById(R.id.simple_title_center_text);
        ViewGroup r1 = d();
        Intrinsics.e(r1);
        this.h = (YYViewPager) r1.findViewById(R.id.viewPager);
        ViewGroup r2 = d();
        Intrinsics.e(r2);
        this.j = (CheckBox) r2.findViewById(R.id.check_all);
        com.yy.hiyo.record.imageedit.view.d r3 = new com.yy.hiyo.record.imageedit.view.d();
        Context r4 = b();
        Intrinsics.e(r4);
        r3.N(r4);
        com.yy.hiyo.mvp.base.h r5 = e();
        Intrinsics.e(r5);
        r3.M((ImageExportPresenter) r5.getPresenter(ImageExportPresenter.class));
        r3.O(this);
        Context r6 = b();
        Intrinsics.e(r6);
        r3.B(r6);
        this.i = r3;
        YYViewPager r7 = this.h;
        Intrinsics.e(r7);
        r7.setOffscreenPageLimit(1);
        YYViewPager r8 = this.h;
        Intrinsics.e(r8);
        r8.setAdapter(this.i);
        YYViewPager r9 = this.h;
        Intrinsics.e(r9);
        r9.addOnPageChangeListener(new b(this));
        CheckBox r10 = this.j;
        Intrinsics.e(r10);
        r10.setOnCheckedChangeListener(new l(this));
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void h() {
    }

    @Override // com.yy.hiyo.record.imageedit.component.a
    public void j() {
        super.j();
        com.yy.hiyo.record.imageedit.view.d r0 = this.i;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    @Override // com.yy.appbase.common.e
    public /* bridge */ /* synthetic */ void onResult(com.yy.hiyo.record.imageedit.model.a r1) {
        B(r1);
    }

    public final void r(int r7, double r8) {
        this.k = r8;
        int r0 = w0.i();
        int r1 = w0.f();
        Context r2 = b();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        int r3 = SystemUtils.m((Activity) r2);
        if (r7 > 1) goto L5;
    L7:
        float r9 = 180.0f;
    L8:
        int r10 = kotlin.ranges.l.f(((r1 - w0.d(r9)) - w0.d(48.0f)) - r3, kotlin.math.a.a(((double) r0) * 1.25d));
        YYViewPager r4 = this.h;
        Intrinsics.e(r4);
        ViewGroup.LayoutParams r5 = r4.getLayoutParams();
        r5.height = r10;
        YYViewPager r6 = this.h;
        Intrinsics.e(r6);
        r6.setLayoutParams(r5);
        com.yy.hiyo.record.imageedit.view.d r11 = this.i;
        if (r11 == null) goto L11;
        r11.R(r0);
        r11.Q(r10);
        r11.S((((double) r11.y()) * 1.0d) / ((double) r11.z()));
        r11.P(r8);
    L11:
        x();
        return;
    L5:
        if (w() == false) goto L7;
        r9 = 200.0f;
        goto L8
    }

    @Nullable
    public final com.yy.hiyo.record.imageedit.view.d t() {
        return this.i;
    }

    @Nullable
    public final YYTextView u() {
        return this.g;
    }
}
