package com.yy.hiyo.bbs.bussiness.location.more;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.util.x;
import com.yy.architecture.LifecycleWindow;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.databinding.c1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LocationMoreWindow extends LifecycleWindow implements com.yy.appbase.common.event.b, b {

    @NotNull
    private final String c;

    @NotNull
    private final a d;

    @NotNull
    private final c1 f;

    @Nullable
    private me.drakeet.multitype.f g;

    @NotNull
    private final ArrayList<e0> h;
    private int i;
    private boolean j;

    public LocationMoreWindow(@NotNull final Context r4, @NotNull g0 r5, @NotNull com.yy.hiyo.mvp.base.h r6, @NotNull String r7, @NotNull a r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "city");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r5, "LocationMoreWindow");
        this.c = r7;
        this.d = r8;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        c1 r11 = c1.c(r10);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(LayoutLocationMoreBinding::inflate)");
        this.f = r11;
        ArrayList<e0> r12 = new ArrayList();
        this.h = r12;
        getBaseLayer().setBackgroundColor(x0.b(R.color.white));
        getBaseLayer().addView(r11.b());
        r11.f.setLayoutManager(new LinearLayoutManager(getContext()));
        me.drakeet.multitype.f r13 = new me.drakeet.multitype.f(r12);
        this.g = r13;
        r13.w(com.yy.hiyo.bbs.bussiness.tag.bean.q.class, q.i.a(this.d));
        r11.f.setAdapter(this.g);
        r11.h.setText(x.b(x0.l(R.string.short_tips_location_user, new Object[]{this.c}), 20));
        r11.d.setOnClickListener(new r(this, r4));
        r11.g.K(true);
        r11.g.L(true);
        r11.g.R(new s(this));
        r11.g.T(new t(this));
        r11.b.setOnClickListener(new u(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r14 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r11 = c1.c(r14);
        goto L7
    }

    public static /* synthetic */ void Ac(LocationMoreWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Fc(r0, r1);
    }

    public static /* synthetic */ void Bc(LocationMoreWindow r0, Context r1, View r2) {
        Cc(r0, r1, r2);
    }

    private static final void Cc(LocationMoreWindow r1, Context r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$context");
        n r4 = new n();
        r4.k(r1);
        r4.l(r1.i, r1.j);
        new com.yy.framework.core.ui.dialog.frame.h(r2).x(r4);
    }

    private static final void Ec(LocationMoreWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.d.HD();
    }

    private static final void Fc(LocationMoreWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.d.Vg();
    }

    private static final void Ic(LocationMoreWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.onBack();
    }

    public static /* synthetic */ void Nc(LocationMoreWindow r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        r0.Mc(r1);
    }

    public static /* synthetic */ void wc(LocationMoreWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void xc(LocationMoreWindow r0, View r1) {
        Ic(r0, r1);
    }

    public final void Jc(@NotNull List<? extends e0> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        this.f.g.r();
        this.f.c.hideAllStatus();
        this.h.addAll(r2);
        me.drakeet.multitype.f r4 = this.g;
        if (r4 == null) goto L5;
        r4.notifyDataSetChanged();
    L5:
        this.f.g.K(r3);
    }

    public final void Kc(@NotNull List<? extends e0> r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "dataList");
        this.f.g.w();
        this.f.c.hideAllStatus();
        this.h.clear();
        this.h.addAll(r1);
        me.drakeet.multitype.f r3 = this.g;
        if (r3 == null) goto L6;
        r3.notifyDataSetChanged();
        return;
    }

    public final void Mc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.f.c.showError();
    }

    public final void Oc(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "city");
        this.f.h.setText(x0.l(R.string.short_tips_location_user, new Object[]{r4}));
    }

    public final void Sc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "titleString");
        this.f.h.setText(r2);
    }

    @NotNull
    public final a getCallback() {
        return this.d;
    }

    @NotNull
    public final String getCity() {
        return this.c;
    }

    @Override // com.yy.appbase.common.event.b
    public void ne(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
    }

    @Override // com.yy.hiyo.bbs.bussiness.location.more.b
    public void q2(int r2, boolean r3) {
        this.i = r2;
        this.j = r3;
        this.d.q2(r2, r3);
    }

    public final void showLoading() {
        this.f.c.showLoading();
    }

    public final void showNoData() {
        this.h.clear();
        this.f.c.showNoData();
    }
}
