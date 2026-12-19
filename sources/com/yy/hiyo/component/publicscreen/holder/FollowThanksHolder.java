package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowThanksMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FollowThanksHolder extends d<FollowThanksMsg> {

    @NotNull
    private static final a s = null;

    @NotNull
    private final com.yy.hiyo.component.publicscreen.databinding.i r;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        s = new a(null);
    }

    public FollowThanksHolder(@NotNull com.yy.hiyo.component.publicscreen.databinding.i r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b(), false);
        this.r = r3;
        r3.b.setOnClickListener(new w1(this));
    }

    public static /* synthetic */ void e0(FollowThanksHolder r0, View r1) {
        f0(r0, r1);
    }

    private static final void f0(FollowThanksHolder r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.d == null) goto L6;
        Message r4 = Message.obtain();
        r4.what = com.yy.hiyo.channel.base.bean.a.k;
        r4.obj = Long.valueOf(r2.E().getFollowUid());
        com.yy.hiyo.component.publicscreen.callback.e r5 = r2.d;
        Intrinsics.e(r5);
        r5.b(r4);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        g0((FollowThanksMsg) r1, r2);
    }

    public void g0(@Nullable final FollowThanksMsg r5, int r6) {
        super.A(r5, r6);
        if (r5 == null) goto L6;
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).O6(kotlin.collections.r.p(new Long[]{Long.valueOf(r5.getFollowUid()), Long.valueOf(com.yy.appbase.account.b.n())}), new FollowThanksHolder$bindView$1(r5, this));
        return;
    }

    @NotNull
    public final com.yy.hiyo.component.publicscreen.databinding.i h0() {
        return this.r;
    }
}
