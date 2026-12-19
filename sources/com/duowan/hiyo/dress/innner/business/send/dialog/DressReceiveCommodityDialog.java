package com.duowan.hiyo.dress.innner.business.send.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import biz.UserInfo;
import com.duowan.hiyo.dress.base.bean.h;
import com.duowan.hiyo.dress.databinding.b1;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.dialog.frame.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressReceiveCommodityDialog extends com.yy.framework.core.ui.dialog.frame.b<b1> {

    @Nullable
    private f n;

    @NotNull
    private final List<h> o;

    @Nullable
    private View.OnClickListener p;

    @Nullable
    private DialogInterface.OnDismissListener q;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<DressReceiveCommodityDialog, b1> {

        @NotNull
        private final Context l;

        @Nullable
        private View.OnClickListener m;

        @Nullable
        private DialogInterface.OnDismissListener n;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ DressReceiveCommodityDialog a() {
            return l();
        }

        @NotNull
        public DressReceiveCommodityDialog l() {
            DressReceiveCommodityDialog r0 = new DressReceiveCommodityDialog();
            f(-1);
            j(R.style.normal_yydialog);
            d(17);
            b1 r1 = b1.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull DressReceiveCommodityDialog r2, @NotNull b1 r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.C(this.m);
            DressReceiveCommodityDialog.y(r2, this.n);
            DressReceiveCommodityDialog.x(r2);
        }

        @NotNull
        public final a n(@NotNull DialogInterface.OnDismissListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.n = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }
    }

    public DressReceiveCommodityDialog() {
        super(g.A1);
        this.o = new ArrayList();
    }

    private final void A() {
        b1 r0 = h();
        if (r0 == null) goto L9;
        YYRecyclerView r1 = r0.c;
        if (r1 == null) goto L10;
        f r2 = new f();
        this.n = r2;
        Intrinsics.e(r2);
        com.duowan.hiyo.dress.innner.business.history.e.a(r2, h.class, DressReceiveCommodityDialog$initListView$1$1.INSTANCE);
        r2.y(this.o);
        r1.setAdapter(r2);
        return;
    L10:
        return;
    }

    public static /* synthetic */ void w(DressReceiveCommodityDialog r0, Dialog r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ void x(DressReceiveCommodityDialog r0) {
        r0.A();
    }

    public static final /* synthetic */ void y(DressReceiveCommodityDialog r0, DialogInterface.OnDismissListener r1) {
        r0.q = r1;
    }

    private static final void z(DressReceiveCommodityDialog r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r4 = r1.p;
        if (r4 == null) goto L5;
        r4.onClick(r3);
    L5:
        r2.dismiss();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void B(@NotNull UserInfo r5, @NotNull List<h> r6) {
        Intrinsics.checkNotNullParameter(r5, "user");
        Intrinsics.checkNotNullParameter(r6, "list");
        b1 r0 = h();
        if (r0 != null) goto L5;
    L15:
        this.o.clear();
        this.o.addAll(r6);
        f r7 = this.n;
        if (r7 == null) goto L19;
        r7.notifyDataSetChanged();
        return;
    L19:
        return;
    L5:
        if (TextUtils.isEmpty(r5.avatar3d) == true) goto L7;
        String r1 = r5.avatar3d;
    L8:
        com.yy.base.imageloader.g.C(r0.b, r1, 70, 70);
        r0.h.setText(r5.nick);
        if (r6.size() < 3) goto L15;
        YYRecyclerView r8 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r8, "it.rvReceiveCommodityList");
        ViewGroup.LayoutParams r2 = r8.getLayoutParams();
        if (r2 == null) goto L14;
        r2.height = w0.d(220.0f);
        r8.setLayoutParams(r2);
        goto L15
    L14:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    L7:
        r1 = r5.avatar;
        goto L8
    }

    public final void C(@Nullable View.OnClickListener r1) {
        this.p = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r4) {
        super.init(r4);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.setCanceledOnTouchOutside(true);
        r4.setCancelable(true);
        b1 r0 = h();
        if (r0 == null) goto L8;
        r0.f.setOnClickListener(new c(this, r4));
        r0.c.addItemDecoration(new b());
    L8:
        r4.setOnDismissListener(this.q);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
