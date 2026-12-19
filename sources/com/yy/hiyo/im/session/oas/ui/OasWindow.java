package com.yy.hiyo.im.session.oas.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.im.session.databinding.h1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class OasWindow extends DefaultWindow implements a {

    @NotNull
    private Context a;

    @NotNull
    private final com.yy.hiyo.im.session.oas.a b;

    @NotNull
    private final com.yy.hiyo.im.session.oas.d c;

    @NotNull
    private b d;

    @NotNull
    private final h1 f;

    @NotNull
    private final com.yy.appbase.ui.adapter.d g;
    private boolean h;
    private int i;
    private boolean j;

    @Nullable
    private List<com.yy.hiyo.im.session.oas.data.msg.a> k;

    @JvmOverloads
    public OasWindow(@NotNull Context r3, @NotNull com.yy.hiyo.im.session.oas.a r4, @NotNull com.yy.hiyo.im.session.oas.d r5, @NotNull b r6) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r4, "config");
        Intrinsics.checkNotNullParameter(r5, "factory");
        Intrinsics.checkNotNullParameter(r6, "mCallback");
        super(r3, r6, "OfficialAccount");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        h1 r10 = h1.c(r9, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(baseLayer…lAccountBinding::inflate)");
        this.f = r10;
        this.g = new com.yy.appbase.ui.adapter.d();
        Ac();
        Cc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = h1.c(r11, r7, true);
        goto L7
    }

    private final void Ac() {
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 1, false);
        r0.setOrientation(1);
        this.f.f.setLayoutManager(r0);
        this.f.f.setAdapter(this.g);
        this.f.d.setText(this.b.e());
        g.Q(this.f.c, this.b.d());
        this.f.b.setOnClickListener(new d(this));
    }

    private static final void Bc(OasWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.f();
    }

    private final void Cc() {
        Iterator<T> r0 = this.c.a().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        com.yy.hiyo.im.session.oas.b r1 = (com.yy.hiyo.im.session.oas.b) r0.next();
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.im.session.oas.DVMap<com.yy.hiyo.im.session.oas.data.msg.IMsgStyle, com.yy.hiyo.im.session.oas.ui.holder.AbsMsgStyleHolder<com.yy.hiyo.im.session.oas.data.msg.IMsgStyle>>");
        this.g.w(r1.b(), r1.c(this));
        goto L4
    }

    private final void Ec(int r6, boolean r7) {
        YYRecyclerView r0 = this.f.f;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.getChildLayoutPosition(r0.getChildAt(0));
        YYRecyclerView r2 = this.f.f;
        int r3 = r2.getChildLayoutPosition(r2.getChildAt(r2.getChildCount() - 1));
        if (r6 >= r1) goto L10;
        if (r7 == false) goto L9;
        this.f.f.smoothScrollToPosition(r6);
    L23:
        u.X(new c(this), 100);
        return;
    L9:
        this.f.f.scrollToPosition(r6);
        goto L23
    L10:
        if (r6 > r3) goto L19;
        int r8 = r6 - r1;
        if (r8 < 0) goto L23;
        if (r8 >= this.f.f.getChildCount()) goto L23;
        int r9 = this.f.f.getChildAt(r8).getTop();
        if (r7 == false) goto L18;
        this.f.f.smoothScrollBy(0, r9);
        goto L23
    L18:
        this.f.f.scrollBy(0, r9);
        goto L23
    L19:
        if (r7 == false) goto L21;
        this.f.f.smoothScrollToPosition(r6);
    L22:
        this.h = true;
        this.i = r6;
        goto L23
    L21:
        this.f.f.scrollToPosition(r6);
        goto L22
    }

    private static final void Fc(OasWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.h == false) goto L6;
        r2.h = false;
        r2.Ec(r2.i, false);
        return;
    }

    private final void Ic(boolean r2) {
        if (this.g.getItemCount() > 0) goto L5;
        return;
    L5:
        if (this.f.f == null) goto L10;
        Ec(this.g.getItemCount() - 1, r2);
        return;
    }

    public static /* synthetic */ void uc(OasWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void wc(OasWindow r0) {
        Fc(r0);
    }

    @Override // com.yy.hiyo.im.session.oas.ui.a
    public void Y3(@NotNull com.yy.hiyo.im.session.oas.data.msg.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.d.Sk(this.b, r3);
    }

    @NotNull
    public final com.yy.hiyo.im.session.oas.a getConfig() {
        return this.b;
    }

    @NotNull
    public final b getMCallback() {
        return this.d;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.f.h;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        this.j = true;
        List<com.yy.hiyo.im.session.oas.data.msg.a> r0 = this.k;
        if (r0 == null) goto L5;
        this.g.A(r0);
        Ic(false);
    L5:
        this.k = null;
    }

    @Override // com.yy.hiyo.im.session.oas.ui.a
    public void sa(@NotNull com.yy.hiyo.im.session.oas.data.msg.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        this.d.EI(this.b, r3);
    }

    public final void setData(@NotNull List<com.yy.hiyo.im.session.oas.data.msg.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (this.j == false) goto L5;
        this.g.A(r2);
        Ic(false);
        return;
    L5:
        this.k = r2;
    }

    public final void setMCallback(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    @Override // com.yy.hiyo.im.session.oas.ui.a
    public boolean v2(@NotNull com.yy.hiyo.im.session.oas.data.msg.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        return this.d.gd(this.b, r3);
    }

    public final void xc(@NotNull List<com.yy.hiyo.im.session.oas.data.msg.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        if (this.j == false) goto L5;
        this.g.z(r2);
        Ic(false);
        return;
    L5:
        List<com.yy.hiyo.im.session.oas.data.msg.a> r0 = this.k;
        if (r0 != null) goto L8;
        this.k = r2;
        return;
    L8:
        Intrinsics.e(r0);
        r0.addAll(r2);
    }
}
