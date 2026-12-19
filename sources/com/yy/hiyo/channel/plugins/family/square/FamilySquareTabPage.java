package com.yy.hiyo.channel.plugins.family.square;

import android.content.Context;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.component.common.dialog.JoinPanel;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.s;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilySquareTabPage extends CommonStatusLayout {

    @NotNull
    public static final b h = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.family.databinding.l a;

    @Nullable
    private DefaultWindow b;

    @Nullable
    private FamilySquareTab c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;

    @Nullable
    private JoinPanel g;

    public static final class a implements com.yy.appbase.common.event.c {
        final /* synthetic */ FamilySquareTabPage a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.family.square.FamilySquareTabPage$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1575a implements com.yy.appbase.common.event.b {
            final /* synthetic */ FamilySquareTabPage a;

            C1575a(FamilySquareTabPage r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.event.b
            public void ne(@NotNull com.yy.appbase.common.event.a r3, @Nullable Map<String, ? extends Object> r4) {
                Intrinsics.checkNotNullParameter(r3, "event");
                if ((r3 instanceof l) == false) goto L9;
                l r5 = (l) r3;
                if (r5.b() == false) goto L7;
                m.l("FamilySquareTabPageTAG", "applyJoin " + r5.a().a().cid, new Object[0]);
                FamilySquareTabPage.mc(this.a, r5.a());
                com.yy.hiyo.channel.plugins.family.base.g.a.h((int) r5.a().e());
                return;
            L7:
                String r0 = r5.a().a().cid;
                Intrinsics.checkNotNullExpressionValue(r0, "event.family.cInfo.cid");
                s r6 = new s(r0);
                r6.f("2");
                ((n) ServiceManagerProxy.getService(n.class)).Gp(r6);
                com.yy.hiyo.channel.plugins.family.base.g.a.g((int) r5.a().e());
                return;
            }
        }

        a(FamilySquareTabPage r1) {
            this.a = r1;
        }

        @NotNull
        public C1575a a() {
            return new C1575a(this.a);
        }

        @Override // com.yy.appbase.common.event.c
        public /* bridge */ /* synthetic */ com.yy.appbase.common.event.b getEventHandler() {
            return a();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FamilySquareTab.State.values().length];
            r0[FamilySquareTab.State.IDLE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[FamilySquareTab.State.ERROR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[FamilySquareTab.State.REFRESHING.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    static {
        h = new b(null);
    }

    public FamilySquareTabPage(@NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        LayoutInflater r1 = LayoutInflater.from(r2);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.family.databinding.l r0 = com.yy.hiyo.channel.plugins.family.databinding.l.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…eTabPageBinding::inflate)");
        this.a = r0;
        me.drakeet.multitype.f r3 = new me.drakeet.multitype.f();
        this.d = r3;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        r0.c.L(true);
        r0.c.K(true);
        r0.c.T(new e(this));
        r0.c.R(new f(this));
        r3.w(com.yy.hiyo.channel.plugins.family.base.c.class, FamilySquareItemHolder.h.a(new a(this)));
        r0.b.setLayoutManager(new LinearLayoutManager(r7, 1, false));
        r0.b.setAdapter(r3);
        FamilySquareTab r8 = this.c;
        if (r8 == null) goto L15;
        List<com.yy.hiyo.channel.plugins.family.base.c> r9 = r8.getFamilies();
        if (r9 == null) goto L16;
        r3.y(r9);
        return;
    L16:
        return;
    L15:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.family.databinding.l.b(r4, this);
        goto L7
    }

    public static /* synthetic */ void gc(FamilySquareTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        jc(r0, r1);
    }

    public static /* synthetic */ void hc(FamilySquareTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        lc(r0, r1);
    }

    private static final void jc(FamilySquareTabPage r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        FamilySquareTab r3 = r1.c;
        if (r3 == null) goto L6;
        r3.requestFamilyList(true);
        return;
    }

    private static final void lc(FamilySquareTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        FamilySquareTab r4 = r2.c;
        if (r4 == null) goto L6;
        FamilySquareTab.requestFamilyList$default(r4, false, 1, null);
        return;
    }

    public static final /* synthetic */ void mc(FamilySquareTabPage r0, com.yy.hiyo.channel.plugins.family.base.c r1) {
        r0.qc(r1);
    }

    public static final /* synthetic */ void pc(FamilySquareTabPage r0, String r1) {
        r0.uc(r1);
    }

    private final void qc(final com.yy.hiyo.channel.plugins.family.base.c r4) {
        if (this.g != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.g = new JoinPanel(r1);
    L5:
        JoinPanel r0 = this.g;
        if (r0 == null) goto L9;
        r0.o(new FamilySquareTabPage$applyToJoin$1(this, r4));
    L9:
        JoinPanel r2 = this.g;
        if (r2 == null) goto L13;
        r2.p(r4.b());
        return;
    }

    private final void uc(String r7) {
        List<?> r0 = this.d.s();
        Intrinsics.checkNotNullExpressionValue(r0, "groupAdapter.items");
        Iterator<?> r1 = r0.iterator();
        boolean r2 = false;
        int r3 = 0;
    L4:
        if (r1.hasNext() == false) goto L14;
        Object r4 = r1.next();
        if ((r4 instanceof com.yy.hiyo.channel.plugins.family.base.c) == true) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == true) goto L15;
        r3 = r3 + 1;
    L15:
        Integer r8 = Integer.valueOf(r3);
        if (r8.intValue() < 0) goto L18;
        r2 = true;
    L18:
        if (r2 == true) goto L21;
        r8 = null;
    L21:
        if (r8 == null) goto L26;
        int r9 = r8.intValue();
        this.d.notifyItemChanged(r9);
        return;
    L26:
        return;
    L8:
        if (Intrinsics.c(((com.yy.hiyo.channel.plugins.family.base.c) r4).a().cid, r7) == false) goto L10;
        r5 = true;
        goto L11
    L14:
        r3 = -1;
        goto L15
    }

    @Nullable
    public final DefaultWindow getMWindow$family_release() {
        return this.b;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        StringBuilder r0 = new StringBuilder();
        FamilySquareTab r1 = this.c;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.getId());
    L6:
        r0.append(r2);
        r0.append(" onAttachedToWindow");
        m.l("FamilySquareTabPageTAG", r0.toString(), new Object[0]);
        FamilySquareTab r3 = this.c;
        if (r3 == null) goto L10;
        this.f.a();
        this.f.d(r3);
        return;
    L10:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_can_load_more", sourceClass = FamilySquareTab.class, thread = 1)
    public final void onCanLoadMoreChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        boolean r3 = ((FamilySquareTab) r2.t()).getCanLoadMore();
        this.a.c.K(r3);
    }

    @KvoMethodAnnotation(name = "kvo_family_list", sourceClass = FamilySquareTab.class, thread = 1)
    public final void onDataUpdate(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        StringBuilder r0 = new StringBuilder();
        FamilySquareTab r1 = this.c;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.getId());
    L6:
        r0.append(r2);
        r0.append(" onDataUpdate");
        m.l("FamilySquareTabPageTAG", r0.toString(), new Object[0]);
        List<com.yy.hiyo.channel.plugins.family.base.c> r5 = ((FamilySquareTab) r4.t()).getFamilies();
        if (r5 == null) goto L12;
        this.d.y(r5);
        this.d.notifyDataSetChanged();
        if (r5.isEmpty() == true) goto L12;
        hideAllStatus();
        return;
    L12:
        showNoData();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder r0 = new StringBuilder();
        FamilySquareTab r1 = this.c;
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.getId());
    L6:
        r0.append(r2);
        r0.append(" onDetachedFromWindow");
        m.l("FamilySquareTabPageTAG", r0.toString(), new Object[0]);
        this.f.a();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_request_state", sourceClass = FamilySquareTab.class, thread = 1)
    public final void onStateUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        FamilySquareTab.State r3 = ((FamilySquareTab) r2.t()).getState();
        int r4 = c.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        hideAllStatus();
        this.a.c.w();
        this.a.c.r();
        return;
    L5:
        if (r4 != 2) goto L11;
        showError();
        this.a.c.w();
        return;
    }

    public final void setData(@NotNull FamilySquareTab r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        m.l("FamilySquareTabPageTAG", "setData", new Object[0]);
        if (this.c == null) goto L5;
        this.f.a();
    L5:
        this.c = r5;
        if (r5.getFamilies().isEmpty() == false) goto L8;
        FamilySquareTab.requestFamilyList$default(r5, false, 1, null);
    L8:
        this.f.d(r5);
    }

    public final void setMWindow$family_release(@Nullable DefaultWindow r1) {
        this.b = r1;
    }
}
