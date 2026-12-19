package com.yy.hiyo.channel.component.familygroup.familycall;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class FamilyCallPanel extends com.yy.appbase.ui.panel.a {
    static final /* synthetic */ kotlin.reflect.l<Object>[] s = null;

    @NotNull
    private final FragmentActivity a;
    private final int b;
    private final int c;
    private View d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final kotlin.j i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;

    @NotNull
    private String m;

    @Nullable
    private l n;

    @NotNull
    private final kotlin.properties.c o;

    @Nullable
    private j p;

    @Nullable
    private FamilyCallInputDialog q;

    @Nullable
    private k r;

    public static final class a implements k {
        final /* synthetic */ FamilyCallPanel a;

        a(FamilyCallPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.familycall.k
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "input");
            if (kotlin.text.h.C(r2) == false) goto L5;
            r2 = x0.k(R.string.tips_family_call_panel_enter_room);
        L5:
            FamilyCallPanel.c0(this.a).setText(r2);
            FamilyCallPanel.f0(this.a);
        }
    }

    @SourceDebugExtension
    public static final class b extends kotlin.properties.b<Boolean> {
        final /* synthetic */ FamilyCallPanel c;

        public b(Object r1, FamilyCallPanel r2) {
            this.c = r2;
            super(r1);
        }

        @Override // kotlin.properties.b
        protected void afterChange(@NotNull kotlin.reflect.l<?> r2, Boolean r3, Boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "property");
            boolean r5 = r4.booleanValue();
            r3.booleanValue();
            YYTextView r6 = FamilyCallPanel.X(this.c);
            boolean r7 = true;
            if (r5 == true) goto L5;
        L9:
            r7 = false;
        L10:
            r6.setEnabled(r7);
            return;
        L5:
            if ((!kotlin.text.h.C(FamilyCallPanel.Z(this.c))) == false) goto L9;
            if (FamilyCallPanel.b0(this.c) == null) goto L9;
            goto L9
        }
    }

    static {
        s = new kotlin.reflect.l[]{z.e(new MutablePropertyReference1Impl(FamilyCallPanel.class, "callBtnStatus", "getCallBtnStatus()Z", 0))};
    }

    public FamilyCallPanel(@NotNull FragmentActivity r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        super(r2);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        LazyThreadSafetyMode r5 = LazyThreadSafetyMode.NONE;
        this.f = kotlin.k.a(r5, new FamilyCallPanel$inputView$2(this));
        this.g = kotlin.k.a(r5, new FamilyCallPanel$inputIcon$2(this));
        this.h = kotlin.k.a(r5, new FamilyCallPanel$emptyView$2(this));
        this.i = kotlin.k.a(r5, new FamilyCallPanel$roomHistoryListView$2(this));
        this.j = kotlin.k.a(r5, FamilyCallPanel$roomHistoryAdapter$2.INSTANCE);
        this.k = kotlin.k.a(r5, new FamilyCallPanel$callBtn$2(this));
        this.l = kotlin.k.a(r5, new FamilyCallPanel$searchBtn$2(this));
        this.m = "";
        kotlin.properties.a r6 = kotlin.properties.a.a;
        this.o = new b(Boolean.FALSE, this);
        g0();
        h0();
    }

    public static /* synthetic */ void U(FamilyCallPanel r0, View r1) {
        k0(r0, r1);
    }

    public static /* synthetic */ void V(FamilyCallPanel r0, View r1) {
        i0(r0, r1);
    }

    public static /* synthetic */ void W(FamilyCallPanel r0, View r1) {
        j0(r0, r1);
    }

    public static final /* synthetic */ YYTextView X(FamilyCallPanel r0) {
        return r0.getCallBtn();
    }

    public static final /* synthetic */ View Y(FamilyCallPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ String Z(FamilyCallPanel r0) {
        return r0.m;
    }

    public static final /* synthetic */ l b0(FamilyCallPanel r0) {
        return r0.n;
    }

    public static final /* synthetic */ YYTextView c0(FamilyCallPanel r0) {
        return r0.getInputView();
    }

    public static final /* synthetic */ c d0(FamilyCallPanel r0) {
        return r0.getRoomHistoryAdapter();
    }

    public static final /* synthetic */ void f0(FamilyCallPanel r0) {
        r0.o0();
    }

    private final void g0() {
        View r2 = null;
        View r0 = View.inflate(this.a, R.layout.layout_family_call_panel, null);
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(ctx, R.layout.la…_family_call_panel, null)");
        this.d = r0;
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, w0.d(380.0f));
        r1.addRule(12);
        View r3 = this.d;
        if (r3 != null) goto L5;
        Intrinsics.x("contentView");
    L6:
        setContent(r2, r1);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        if (this.b != 1) goto L9;
        YYTextView r4 = getSearchBtn();
        Intrinsics.checkNotNullExpressionValue(r4, "searchBtn");
        com.yy.weight.extensions.k.Y(r4);
    L10:
        o0();
        getRoomHistoryListView().setAdapter(getRoomHistoryAdapter());
        return;
    L9:
        YYTextView r5 = getSearchBtn();
        Intrinsics.checkNotNullExpressionValue(r5, "searchBtn");
        com.yy.weight.extensions.k.J(r5);
        goto L10
    L5:
        r2 = r3;
        goto L6
    }

    private final YYTextView getCallBtn() {
        return (YYTextView) this.k.getValue();
    }

    private final boolean getCallBtnStatus() {
        return ((Boolean) this.o.getValue(this, s[0])).booleanValue();
    }

    private final RecycleImageView getEmptyView() {
        return (RecycleImageView) this.h.getValue();
    }

    private final RecycleImageView getInputIcon() {
        return (RecycleImageView) this.g.getValue();
    }

    private final YYTextView getInputView() {
        return (YYTextView) this.f.getValue();
    }

    private final c getRoomHistoryAdapter() {
        return (c) this.j.getValue();
    }

    private final RecyclerView getRoomHistoryListView() {
        return (RecyclerView) this.i.getValue();
    }

    private final YYTextView getSearchBtn() {
        return (YYTextView) this.l.getValue();
    }

    private final void h0() {
        getInputIcon().setOnClickListener(new g(this));
        getCallBtn().setOnClickListener(new h(this));
        getSearchBtn().setOnClickListener(new i(this));
        getRoomHistoryAdapter().v(new FamilyCallPanel$initListener$4(this));
        this.r = new a(this);
    }

    private static final void i0(FamilyCallPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.m0();
    }

    private static final void j0(FamilyCallPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l r3 = r1.n;
        if (r3 == null) goto L8;
        r1.hide(true);
        j r0 = r1.p;
        if (r0 == null) goto L9;
        r0.Ue(r1.m, r3);
        return;
    L9:
        return;
    }

    private static final void k0(FamilyCallPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        j r2 = r0.p;
        if (r2 == null) goto L6;
        r2.n8();
        return;
    }

    private final void m0() {
        n0();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "content_input_click");
        if (this.c != 0) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("entry_type", r1));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    private final void n0() {
        this.a.getWindow().setSoftInputMode(48);
        FamilyCallInputDialog r0 = new FamilyCallInputDialog(this.a);
        r0.T(this.r);
        this.q = r0;
        r0.U();
    }

    private final void o0() {
        this.m = getInputView().getText().toString();
        setCallBtnStatus(true);
    }

    private final void setCallBtnStatus(boolean r4) {
        this.o.setValue(this, s[0], Boolean.valueOf(r4));
    }

    @NotNull
    public final FragmentActivity getCtx() {
        return this.a;
    }

    public final int getPluginMode() {
        return this.b;
    }

    public final int getSource() {
        return this.c;
    }

    @Nullable
    public final j getUiCallback() {
        return this.p;
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.panel.a, com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        this.r = null;
        this.q = null;
    }

    public final void p0(@NotNull List<l> r7) {
        Intrinsics.checkNotNullParameter(r7, "roomHistoryList");
        if (r7.isEmpty() == false) goto L10;
        RecycleImageView r8 = getEmptyView();
        if (r8 == null) goto L7;
        com.yy.weight.extensions.k.Y(r8);
    L7:
        RecyclerView r9 = getRoomHistoryListView();
        if (r9 == null) goto L41;
        com.yy.weight.extensions.k.E(r9);
        return;
    L41:
        return;
    L10:
        RecycleImageView r0 = getEmptyView();
        if (r0 == null) goto L13;
        com.yy.weight.extensions.k.E(r0);
    L13:
        RecyclerView r1 = getRoomHistoryListView();
        if (r1 == null) goto L16;
        com.yy.weight.extensions.k.Y(r1);
    L16:
        getRoomHistoryAdapter().u(r7);
        Iterator<T> r10 = r7.iterator();
    L18:
        if (r10.hasNext() == false) goto L30;
        Object r2 = r10.next();
        l r4 = (l) r2;
        if (r4.a() == false) goto L22;
    L27:
        boolean r5 = true;
    L28:
        if (r5 == false) goto L18;
    L31:
        l r3 = (l) r2;
        if (r3 == null) goto L34;
        this.n = r3;
        setCallBtnStatus(true);
        return;
    L34:
        this.n = null;
        setCallBtnStatus(false);
        return;
    L22:
        if (r4.f() == true) goto L27;
        if (r4.d() == true) goto L27;
        r5 = false;
        goto L28
    L30:
        r2 = null;
        goto L31
    }

    public final void setUiCallback(@Nullable j r1) {
        this.p = r1;
    }
}
