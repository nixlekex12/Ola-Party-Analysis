package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class k extends l {

    @NotNull
    private final c a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.databinding.k b;

    @NotNull
    private final YYFrameLayout c;

    @NotNull
    private final List<ScheduleTimeItem> d;

    @NotNull
    private me.drakeet.multitype.f f;

    @NotNull
    private final List<ScheduleTimeItem> g;

    @Nullable
    private TimeOption h;

    @Nullable
    private d i;
    private boolean j;

    public static final class a implements b {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.b
        public void a(@NotNull ScheduleTimeItem r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            SelectState r0 = r5.getState();
            SelectState r1 = SelectState.SELECTED;
            if (r0 != r1) goto L6;
            k.g0(this.a).remove(r5);
            r5.setValue("kvo_state", SelectState.NONE);
            return;
        L6:
            if (r5.getState() != SelectState.NONE) goto L10;
            k.g0(this.a).add(r5);
            r5.setValue("kvo_state", r1);
            return;
        }
    }

    public k(@Nullable Context r6, @NotNull c r7) {
        Intrinsics.checkNotNullParameter(r7, "listener");
        super(r6);
        this.a = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r3 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.radio.lunmic.databinding.k r9 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.k.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…torPanelBinding::inflate)");
        this.b = r9;
        YYFrameLayout r0 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.c = r0;
        ArrayList r1 = new ArrayList();
        this.d = r1;
        this.f = new me.drakeet.multitype.f(r1);
        this.g = new ArrayList();
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        setContent(r0);
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r2;
        r4.width = -1;
        int r5 = CommonExtensionsKt.d(437).intValue();
        int r10 = (a1.f().e() * 2) / 3;
        if (r5 <= r10) goto L10;
        r5 = r10;
    L10:
        r4.height = r5;
        r4.addRule(12);
        r0.setLayoutParams(r4);
        r0.setOnClickListener(new f());
        r9.f.setOnClickListener(new g(this));
        r9.h.setOnClickListener(new h(this));
        r9.g.setOnClickListener(new i(this));
        r9.b.setOnClickListener(new j(this));
        r9.j.setLayoutManager(new GridLayoutManager(r6, 2));
        r9.j.setAdapter(this.f);
        r9.j.addItemDecoration(new com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time.a());
        this.f.w(ScheduleTimeItem.class, ScheduleTimeVH.g.a(new a(this)));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r9 = com.yy.hiyo.channel.plugins.radio.lunmic.databinding.k.c(r11, null, false);
        goto L7
    }

    public static /* synthetic */ void U(k r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void V(k r0, View r1) {
        f0(r0, r1);
    }

    public static /* synthetic */ void W(k r0, View r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void X(k r0, View r1) {
        c0(r0, r1);
    }

    public static /* synthetic */ void Y(View r0) {
        Z(r0);
    }

    private static final void Z(View r0) {
    }

    private static final void b0(k r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.hide(true);
    }

    private static final void c0(k r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d r3 = r1.i;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.d() == true) goto L8;
        r3 = null;
    L8:
        if (r3 == null) goto L12;
        r1.a.a(r3);
        return;
    }

    private static final void d0(k r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        d r3 = r1.i;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.c() == true) goto L8;
        r3 = null;
    L8:
        if (r3 == null) goto L12;
        r1.a.b(r3);
        return;
    }

    private static final void f0(k r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d r4 = r2.i;
        if (r4 == null) goto L6;
        c r0 = r2.a;
        TimeOption r1 = r2.h;
        Intrinsics.e(r1);
        r0.c(r1, r4, r2.g);
        return;
    }

    public static final /* synthetic */ List g0(k r0) {
        return r0.g;
    }

    private final void i0() {
        if (this.d.isEmpty() == false) goto L5;
        return;
    L5:
        this.f.y(this.d);
        this.f.notifyDataSetChanged();
        this.b.j.scrollToPosition(22);
    }

    @Nullable
    public final d getScheduleTimeInfo() {
        return this.i;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h0() {
        hide(true);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        this.j = true;
        i0();
    }

    public final void setOption(@NotNull TimeOption r2) {
        Intrinsics.checkNotNullParameter(r2, "option");
        this.h = r2;
        if (r2 != TimeOption.SELECT) goto L7;
        YYTextView r3 = this.b.b;
        int r0 = R.string.short_select_anchor;
    L5:
        r3.setText(x0.k(r0));
        return;
    L7:
        if (r2 != TimeOption.EDITOR) goto L10;
        r3 = this.b.b;
        r0 = R.string.short_edit_anchor;
        goto L5
    }

    public final void setTimeData(@NotNull d r11) {
        Intrinsics.checkNotNullParameter(r11, "info");
        this.i = r11;
        this.b.d.setText(r11.g());
        if (r11.d() == false) goto L5;
        this.b.h.setAlpha(1.0f);
    L7:
        if (r11.c() == false) goto L9;
        this.b.g.setAlpha(1.0f);
    L10:
        this.d.clear();
        List<ScheduleTimeItem> r0 = this.g;
        if ((!r0.isEmpty()) == true) goto L14;
        r0 = null;
    L14:
        if (r0 == null) goto L16;
        r11.a(r0);
    L16:
        List<ScheduleTimeItem> r12 = r11.f();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r12.iterator();
    L17:
        boolean r5 = false;
        if (r2.hasNext() == false) goto L24;
        Object r4 = r2.next();
        if (((ScheduleTimeItem) r4).getState() != SelectState.SELECTED) goto L22;
        r5 = true;
    L22:
        if (r5 == false) goto L17;
        r1.add(r4);
        goto L17
    L24:
        Iterator r3 = r1.iterator();
    L26:
        if (r3.hasNext() == false) goto L42;
        ScheduleTimeItem r6 = (ScheduleTimeItem) r3.next();
        Iterator<T> r7 = this.g.iterator();
    L29:
        if (r7.hasNext() == false) goto L38;
        Object r8 = r7.next();
        ScheduleTimeItem r9 = (ScheduleTimeItem) r8;
        if (r9.getIndex() == r6.getIndex()) goto L33;
    L35:
        boolean r10 = false;
    L36:
        if (r10 == false) goto L29;
    L40:
        if (((ScheduleTimeItem) r8) != null) goto L26;
        this.g.add(r6);
        goto L26
    L33:
        if (Intrinsics.c(r9.getTimeSection(), r6.getTimeSection()) == false) goto L35;
        r10 = true;
        goto L36
    L38:
        r8 = null;
        goto L40
    L42:
        this.d.addAll(r12);
        if (this.j == false) goto L61;
        i0();
        return;
    L61:
        return;
    L9:
        this.b.g.setAlpha(0.3f);
        goto L10
    L5:
        this.b.h.setAlpha(0.3f);
        goto L7
    }
}
