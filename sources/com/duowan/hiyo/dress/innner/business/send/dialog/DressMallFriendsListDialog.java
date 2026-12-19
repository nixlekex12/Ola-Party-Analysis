package com.duowan.hiyo.dress.innner.business.send.dialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.databinding.x0;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMallFriendsListDialog extends com.yy.framework.core.ui.dialog.frame.b<x0> {

    @Nullable
    private f n;

    @NotNull
    private final List<com.yy.hiyo.relation.base.friend.data.a> o;

    @Nullable
    private Function1<? super UserInfoKS, Unit> p;

    @Nullable
    private View.OnClickListener q;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<DressMallFriendsListDialog, x0> {

        @NotNull
        private final Context l;

        @Nullable
        private Function1<? super UserInfoKS, Unit> m;

        @Nullable
        private View.OnClickListener n;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ DressMallFriendsListDialog a() {
            return l();
        }

        @NotNull
        public DressMallFriendsListDialog l() {
            DressMallFriendsListDialog r0 = new DressMallFriendsListDialog();
            f(-1);
            j(R.style.normal_yydialog);
            d(80);
            x0 r1 = x0.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …, false\n                )");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull DressMallFriendsListDialog r2, @NotNull x0 r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.D(this.m);
            r2.B(this.n);
            DressMallFriendsListDialog.x(r2);
        }

        @NotNull
        public final a n(@NotNull Function1<? super UserInfoKS, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }
    }

    public DressMallFriendsListDialog() {
        super(g.z1);
        this.o = new ArrayList();
    }

    private final boolean A(List<com.yy.hiyo.relation.base.friend.data.a> r8) {
        if (this.o.size() == r8.size()) goto L5;
        return false;
    L5:
        Iterator<T> r9 = r8.iterator();
        int r0 = 0;
    L7:
        if (r9.hasNext() == false) goto L15;
        Object r1 = r9.next();
        int r3 = r0 + 1;
        if (r0 >= 0) goto L12;
        r.v();
    L12:
        if (((com.yy.hiyo.relation.base.friend.data.a) r1).a().uid != this.o.get(r0).a().uid) goto L13;
        r0 = r3;
        goto L7
    L13:
        return false;
    L15:
        return true;
    }

    public static final /* synthetic */ Function1 w(DressMallFriendsListDialog r0) {
        return r0.p;
    }

    public static final /* synthetic */ void x(DressMallFriendsListDialog r0) {
        r0.z();
    }

    private final void y() {
        x0 r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.o.isEmpty() == false) goto L7;
        YYRecyclerView r1 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r1, "rvFriendsList");
        k.E(r1);
        YYConstraintLayout r2 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r2, "elFriendsEmpty");
        k.Y(r2);
        return;
    L7:
        YYRecyclerView r3 = r0.c;
        Intrinsics.checkNotNullExpressionValue(r3, "rvFriendsList");
        k.Y(r3);
        YYConstraintLayout r4 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r4, "elFriendsEmpty");
        k.E(r4);
    }

    private final void z() {
        x0 r0 = h();
        if (r0 == null) goto L9;
        YYRecyclerView r1 = r0.c;
        if (r1 == null) goto L10;
        f r2 = new f();
        this.n = r2;
        Intrinsics.e(r2);
        com.duowan.hiyo.dress.innner.business.history.e.a(r2, com.yy.hiyo.relation.base.friend.data.a.class, new DressMallFriendsListDialog$initListView$1$1(this));
        r2.y(this.o);
        r1.setAdapter(r2);
        return;
    L10:
        return;
    }

    public final void B(@Nullable View.OnClickListener r1) {
        this.q = r1;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void C(@NotNull List<com.yy.hiyo.relation.base.friend.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "friends");
        if (A(r2) == true) goto L5;
        this.o.clear();
        this.o.addAll(r2);
        f r3 = this.n;
        if (r3 == null) goto L11;
        r3.notifyDataSetChanged();
    L11:
        y();
        return;
    L5:
        if (r2.isEmpty() == false) goto L13;
        y();
        return;
    }

    public final void D(@Nullable Function1<? super UserInfoKS, Unit> r1) {
        this.p = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        super.init(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        r2.setCanceledOnTouchOutside(true);
        r2.setCancelable(true);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
