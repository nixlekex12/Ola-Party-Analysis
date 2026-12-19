package com.yy.hiyo.newchannellist.v5.listui.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.weight.image.RoundedImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class s extends m<r> {

    @NotNull
    private final com.yy.hiyo.newchannellist.databinding.r c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ s a;

        public a(s r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            r r0 = this.a.getData();
            List<String> r1 = this.a.getData().G();
            List r2 = kotlin.collections.r.X0(s.D(this.a));
            r2.removeAll(this.a.getData().G());
            Unit r3 = Unit.a;
            r0.N(kotlin.collections.r.A0(r1, r2));
            s r4 = this.a;
            s.E(r4, r4.getData().G());
        }
    }

    public s(@NotNull ViewGroup r7, @NotNull com.yy.hiyo.newchannellist.v5.listui.n r8, @NotNull com.yy.hiyo.newchannellist.databinding.r r9) {
        Intrinsics.checkNotNullParameter(r7, "parent");
        Intrinsics.checkNotNullParameter(r8, "callback");
        Intrinsics.checkNotNullParameter(r9, "binding");
        YYConstraintLayout r10 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        super(r10, r8);
        this.c = r9;
        YYTextView r11 = r9.h;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.title");
        ViewExtensionsKt.s(r11);
        YYTextView r0 = r9.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.btnMatch");
        ViewExtensionsKt.p(r0, 0.15f, 0.0f, 0.0f, 6, null);
        int r12 = (w0.i() * 30) / 360;
        Iterator r13 = kotlin.collections.r.p(new RoundedImageView[]{r9.f, r9.i, r9.g, r9.d}).iterator();
    L4:
        if (r13.hasNext() == false) goto L10;
        RoundedImageView r14 = (RoundedImageView) r13.next();
        Intrinsics.checkNotNullExpressionValue(r14, "it");
        ViewGroup.LayoutParams r1 = r14.getLayoutParams();
        if (r1 == null) goto L9;
        r1.width = r12;
        r1.height = r12;
        r14.setLayoutParams(r1);
        r14.setCornerRadius(r12 / 2.0f);
        goto L4
    L9:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public /* synthetic */ s(ViewGroup r1, com.yy.hiyo.newchannellist.v5.listui.n r2, com.yy.hiyo.newchannellist.databinding.r r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = com.yy.hiyo.newchannellist.databinding.r.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n        LayoutI…ext), parent, false\n    )");
    L5:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ List D(s r0) {
        return r0.F();
    }

    public static final /* synthetic */ void E(s r0, List r1) {
        r0.G(r1);
    }

    private final List<String> F() {
        List<UserInfoKS> r0 = ((g0) ServiceManagerProxy.getService(g0.class)).AC();
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoService>().randomTenUser");
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L11;
        Object r3 = r2.next();
        if (((UserInfoKS) r3).uid == com.yy.appbase.account.b.n()) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        r4 = false;
        goto L9
    L11:
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r1, 10));
        Iterator r6 = r1.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        r5.add(((UserInfoKS) r6.next()).avatar);
        goto L13
    L15:
        return r5;
    }

    private final void G(List<String> r4) {
        RoundedImageView r0 = this.c.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.twoIcon");
        ViewExtensionsKt.h(r0, (String) kotlin.collections.r.k0(r4, 0), 30, 30);
        RoundedImageView r1 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.threeIcon");
        ViewExtensionsKt.h(r1, (String) kotlin.collections.r.k0(r4, 1), 30, 30);
        RoundedImageView r2 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.fourIcon");
        ViewExtensionsKt.h(r2, (String) kotlin.collections.r.k0(r4, 2), 30, 30);
        if (r4.size() >= 3) goto L6;
        com.yy.base.taskexecutor.u.X(new a(this), 2000);
        return;
    }

    public void H(@NotNull r r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        RoundedImageView r0 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.cover");
        ViewExtensionsKt.h(r0, r5.K(), 167, 210);
        this.c.h.setText(r5.L());
        if (r5.M().length() <= 0) goto L5;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L9;
        RoundedImageView r2 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.oneIcon");
        ViewExtensionsKt.t(r2);
        RoundedImageView r3 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.oneIcon");
        ViewExtensionsKt.h(r3, r5.M(), 30, 30);
    L10:
        this.c.b.setTextColor(com.yy.base.utils.i.e(r5.I()));
        this.c.b.setText(r5.H());
        G(r5.G());
        return;
    L9:
        RoundedImageView r4 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.oneIcon");
        ViewExtensionsKt.q(r4);
        goto L10
    L5:
        r1 = false;
        goto L7
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.holder.m, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        H((r) r1);
    }
}
