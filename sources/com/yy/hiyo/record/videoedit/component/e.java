package com.yy.hiyo.record.videoedit.component;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.record.common.filter.FilterPresenter;
import com.yy.hiyo.record.videoedit.viewmodel.VideoEditPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e extends com.yy.hiyo.record.videoedit.component.a {

    @NotNull
    public static final a h = null;

    @Nullable
    private YYTextView f;

    @Nullable
    private com.yy.hiyo.record.videoedit.viewmodel.a g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new a(null);
    }

    public e() {
    }

    public static /* synthetic */ void h(FilterPresenter r0, e r1, Integer r2) {
        m(r0, r1, r2);
    }

    public static /* synthetic */ void i(e r0, FilterPresenter r1, com.yy.hiyo.record.data.h r2) {
        l(r0, r1, r2);
    }

    public static /* synthetic */ void j(e r0, View r1) {
        k(r0, r1);
    }

    private static final void k(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.record.videoedit.viewmodel.b r4 = r2.d();
        if (r4 == null) goto L9;
        DefaultWindow r5 = r4.getWindow();
        if (r5 == null) goto L10;
        com.yy.hiyo.mvp.base.h r0 = r2.c();
        Intrinsics.e(r0);
        FilterPresenter r1 = (FilterPresenter) r0.getPresenter(FilterPresenter.class);
        com.yy.hiyo.mvp.base.h r6 = r2.c();
        Intrinsics.e(r6);
        new com.yy.hiyo.record.common.filter.h(r6.getContext(), r1).x(r5);
        return;
    L10:
        return;
    }

    private static final void l(e r1, FilterPresenter r2, com.yy.hiyo.record.data.h r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$filterPresenter");
        if ((r3 instanceof com.yy.hiyo.record.data.b) == false) goto L6;
        com.yy.hiyo.record.videoedit.viewmodel.a r4 = r1.g;
        Intrinsics.e(r4);
        r4.Z();
        return;
    L6:
        if ((r3 instanceof com.yy.hiyo.record.data.f) == false) goto L10;
        com.yy.hiyo.record.videoedit.viewmodel.a r5 = r1.g;
        Intrinsics.e(r5);
        String r6 = ((com.yy.hiyo.record.data.f) r3).c();
        Integer r7 = r2.df().f();
        Intrinsics.e(r7);
        r5.N1(r6, r7.floatValue() / 100.0f);
        return;
    }

    private static final void m(FilterPresenter r1, e r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "$filterPresenter");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.record.data.h r4 = r1.bf().f();
        if ((r4 instanceof com.yy.hiyo.record.data.f) == false) goto L6;
        com.yy.hiyo.record.videoedit.viewmodel.a r5 = r2.g;
        Intrinsics.e(r5);
        r5.C1(((com.yy.hiyo.record.data.f) r4).c(), r3.intValue() / 100.0f);
        return;
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    @NotNull
    public String a() {
        return "MaskEntryComponent";
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    public void e() {
        ViewGroup r0 = b();
        Intrinsics.e(r0);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.mRecordFilterBtn);
        this.f = r1;
        if (r1 == null) goto L5;
        r1.setOnClickListener(new b(this));
    L5:
        com.yy.hiyo.mvp.base.h r2 = c();
        Intrinsics.e(r2);
        this.g = (com.yy.hiyo.record.videoedit.viewmodel.a) r2.getPresenter(VideoEditPresenter.class);
    }

    @Override // com.yy.hiyo.record.videoedit.component.a
    public void f() {
        com.yy.hiyo.mvp.base.h r0 = c();
        Intrinsics.e(r0);
        final FilterPresenter r1 = (FilterPresenter) r0.getPresenter(FilterPresenter.class);
        t<com.yy.hiyo.record.data.h> r2 = r1.bf();
        com.yy.hiyo.mvp.base.h r3 = c();
        Intrinsics.e(r3);
        r2.j(r3, new c(this, r1));
        t<Integer> r4 = r1.df();
        com.yy.hiyo.mvp.base.h r5 = c();
        Intrinsics.e(r5);
        r4.j(r5, new d(r1, this));
    }
}
