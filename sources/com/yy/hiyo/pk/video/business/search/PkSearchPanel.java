package com.yy.hiyo.pk.video.business.search;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.pk.databinding.u;
import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.business.invite.PkInvitePresenter;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import com.yy.hiyo.pk.video.data.entity.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class PkSearchPanel extends l implements a {

    @Nullable
    private final b a;

    @Nullable
    private final Boolean b;

    @NotNull
    private final u c;

    @NotNull
    private final View d;

    @NotNull
    private final kotlin.j f;

    public PkSearchPanel(@NotNull Context r5, @Nullable b r6, @Nullable Boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.a = r6;
        this.b = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        u r9 = u.c(r2, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(null, Lay…rchPanelBinding::inflate)");
        this.c = r9;
        View r10 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        this.d = r10;
        this.f = k.b(PkSearchPanel$adapter$2.INSTANCE);
        setContent(r10);
        ViewGroup.LayoutParams r0 = r10.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.width = -1;
        r1.height = -1;
        r1.addRule(12);
        r10.setLayoutParams(r1);
        ViewGroup.LayoutParams r11 = r9.i.getLayoutParams();
        r11.height = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(r5);
        r9.i.setLayoutParams(r11);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r9 = u.c(r12, null, false);
        goto L7
    }

    public static /* synthetic */ boolean U(PkSearchPanel r0, TextView r1, int r2, KeyEvent r3) {
        return Z(r0, r1, r2, r3);
    }

    public static /* synthetic */ void V(PkSearchPanel r0, View r1) {
        Y(r0, r1);
    }

    public static /* synthetic */ void W(PkSearchPanel r0, com.scwang.smartrefresh.layout.api.i r1) {
        c0(r0, r1);
    }

    public static /* synthetic */ void X(PkSearchPanel r0, View r1) {
        b0(r0, r1);
    }

    private static final void Y(PkSearchPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        a0.b(r1.getContext(), r1.c.b);
        r1.hide(false);
        b r3 = r1.a;
        if (r3 == null) goto L10;
        VideoPkMvpContext r4 = r3.mvpContext();
        if (r4 == null) goto L11;
        PkInvitePresenter r5 = (PkInvitePresenter) r4.getPresenter(PkInvitePresenter.class);
        if (r5 == null) goto L12;
        r5.showInvitePanel();
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final boolean Z(PkSearchPanel r2, TextView r3, int r4, KeyEvent r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        boolean r6 = false;
        if (r4 != 3) goto L13;
        String r7 = r3.getText().toString();
        e.f.b(r7);
        if (r7.length() <= 0) goto L7;
        r6 = true;
    L7:
        if (r6 == false) goto L11;
        a0.b(r2.getContext(), r3);
        b r8 = r2.a;
        if (r8 == null) goto L12;
        r8.search(r7);
    L12:
        return true;
    L11:
        r2.getAdapter().s().clear();
        r2.getAdapter().notifyDataSetChanged();
        goto L12
    L13:
        return false;
    }

    private static final void b0(PkSearchPanel r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.b.setText("");
        a0.d(r1.getContext(), r1.c.b);
    }

    private static final void c0(PkSearchPanel r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        b r3 = r1.a;
        if (r3 == null) goto L6;
        r3.loadMore();
        return;
    }

    private final boolean d0(List<com.yy.hiyo.pk.video.data.entity.a> r6, com.yy.hiyo.pk.video.data.entity.a r7) {
        if (r6 == null) goto L14;
        Iterator<T> r8 = r6.iterator();
    L5:
        if (r8.hasNext() == false) goto L24;
        com.yy.hiyo.pk.video.data.entity.a r0 = (com.yy.hiyo.pk.video.data.entity.a) r8.next();
        if ((r0 instanceof PkUserData) == false) goto L5;
        if ((r7 instanceof PkUserData) == false) goto L5;
        if (((PkUserData) r0).getUid() != ((PkUserData) r7).getUid()) goto L5;
        return true;
    L24:
        return false;
    L14:
        return false;
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.f.getValue();
    }

    private final void initView() {
        this.c.d.setOnClickListener(new f(this));
        this.c.b.setImeActionLabel(getResources().getString(R.string.search), 3);
        this.c.b.setOnEditorActionListener(new g(this));
        this.c.f.setOnClickListener(new h(this));
        this.c.c.R(new i(this));
        this.c.g.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        getAdapter().w(PkUserData.class, e.f.a(this));
        getAdapter().w(p.class, com.yy.hiyo.pk.video.business.invite.vh.f.b.a());
        this.c.g.setAdapter(getAdapter());
    }

    @Override // com.yy.hiyo.pk.video.business.search.a
    public void b(@NotNull PkUserData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.hiyo.pk.video.business.search.a
    public void d(@Nullable PkUserData r2) {
        b r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r2);
        r0.invite(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        this.c.b.setText("");
        getAdapter().s().clear();
        getAdapter().notifyDataSetChanged();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        a0.g(getContext(), this.c.b);
    }

    public final void setConfig(@NotNull com.yy.hiyo.pk.video.data.entity.h r9) {
        Intrinsics.checkNotNullParameter(r9, "config");
        if (this.c.g.getVisibility() == 0) goto L6;
        this.c.g.setVisibility(0);
    L6:
        if (r9.h() == true) goto L19;
        this.c.h.hideAllStatus();
        ArrayList r0 = new ArrayList();
        if (com.yy.appbase.extension.a.a(this.b) == false) goto L10;
        r9.o(Boolean.TRUE);
    L16:
        getAdapter().y(r0);
        getAdapter().notifyDataSetChanged();
        if (r0.size() != 10) goto L50;
        this.c.c.K(true);
        return;
    L50:
        return;
    L10:
        List<PkUserData> r10 = r9.f();
        if (r10 == null) goto L16;
        if ((!r10.isEmpty()) == false) goto L15;
        r0.addAll(r10);
        goto L16
    L15:
        r0.add(new p(true));
        this.c.c.K(false);
        goto L16
    L19:
        this.c.c.r();
        List<PkUserData> r1 = r9.f();
        if (r1 == null) goto L52;
        List<PkUserData> r11 = r9.f();
        Intrinsics.e(r11);
        if ((!r11.isEmpty()) == false) goto L43;
        List<?> r12 = getAdapter().s();
        if (e0.n(r12) == true) goto L27;
        r12 = null;
    L27:
        if (r12 == null) goto L29;
        int r4 = r12.size();
    L30:
        if (r4 < 0) goto L42;
        if ((!r1.isEmpty()) == false) goto L42;
        Iterator<T> r5 = r1.iterator();
    L35:
        if (r5.hasNext() == false) goto L42;
        PkUserData r6 = (PkUserData) r5.next();
        if (d0(r12, r6) == true) goto L35;
        if (r12 == null) goto L40;
        r12.add(r6);
    L40:
        r4 = r4 + 1;
        getAdapter().notifyItemInserted(r4);
    L42:
        if (r1.size() < 10) goto L43;
        return;
    L29:
        r4 = -1;
    L43:
        this.c.c.K(false);
        this.c.c.Q(true);
        return;
    }
}
