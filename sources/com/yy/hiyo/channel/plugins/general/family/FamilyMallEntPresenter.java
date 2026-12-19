package com.yy.hiyo.channel.plugins.general.family;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyMallEntPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {

    @NotNull
    public static final a j = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.databinding.a h;

    @NotNull
    private Function1<? super Boolean, Unit> i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ FamilyMallEntPresenter a;

        b(FamilyMallEntPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).isDestroy() == false) goto L5;
            return;
        L5:
            com.yy.hiyo.channel.plugins.general.databinding.a r4 = FamilyMallEntPresenter.kf(this.a);
            if (r4 == null) goto L8;
            YYConstraintLayout r5 = r4.b();
        L9:
            if (r5 != null) goto L12;
            return;
        L12:
            if (r2.m() == false) goto L14;
            int r6 = 0;
        L15:
            r5.setVisibility(r6);
            return;
        L14:
            r6 = 8;
            goto L15
        L8:
            r5 = null;
            goto L9
        }
    }

    static {
        j = new a(null);
    }

    public FamilyMallEntPresenter() {
        this.i = new FamilyMallEntPresenter$mFamilyRedPointListener$1(this);
    }

    public static /* synthetic */ void jf(FamilyMallEntPresenter r0, View r1) {
        nf(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.general.databinding.a kf(FamilyMallEntPresenter r0) {
        return r0.h;
    }

    private final void lf(View r3) {
        if (d1.g("flag_show_family_mall_red_dot_in_group", true) == false) goto L5;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        ((n) ServiceManagerProxy.getService(n.class)).qd(this.i);
        return;
    L5:
        r0 = 8;
        goto L6
    }

    private final void mf(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mall_click").p("highlight", String.valueOf(r4 ? 1 : 0));
        Intrinsics.checkNotNullExpressionValue(r5, "obtain()\n            .ev….toString()\n            )");
        com.yy.appbase.extensions.e.b(r5);
    }

    private static final void nf(FamilyMallEntPresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.R());
        boolean r0 = false;
        d1.u("flag_show_family_mall_red_dot_in_group", false);
        ((n) ServiceManagerProxy.getService(n.class)).XF();
        com.yy.hiyo.channel.plugins.general.databinding.a r4 = r2.h;
        Intrinsics.e(r4);
        View r5 = r4.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding!!.mallRedDot");
        if (r5.getVisibility() != 0) goto L5;
        r0 = true;
    L5:
        r2.mf(r0);
        com.yy.hiyo.channel.plugins.general.databinding.a r6 = r2.h;
        Intrinsics.e(r6);
        View r7 = r6.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding!!.mallRedDot");
        r7.setVisibility(8);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "container");
        if ((r7 instanceof YYPlaceHolderView) == false) goto L13;
        YYPlaceHolderView r8 = (YYPlaceHolderView) r7;
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        ViewParent r2 = r8.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r3 = (ViewGroup) r2;
        LayoutInflater r4 = LayoutInflater.from(r1);     // Catch: Exception -> L7
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L7
        com.yy.hiyo.channel.plugins.general.databinding.a r0 = com.yy.hiyo.channel.plugins.general.databinding.a.c(r4, r3, false);     // Catch: Exception -> L7
    L9:
        this.h = r0;
        Intrinsics.e(r0);
        YYConstraintLayout r5 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r5, "binding!!.root");
        r8.c(r5);
        com.yy.hiyo.channel.plugins.general.databinding.a r9 = this.h;
        Intrinsics.e(r9);
        r9.b().setOnClickListener(new com.yy.hiyo.channel.plugins.general.family.a(this));
        com.yy.hiyo.channel.plugins.general.databinding.a r10 = this.h;
        Intrinsics.e(r10);
        View r11 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding!!.mallRedDot");
        lf(r11);
        ((n) ServiceManagerProxy.getService(n.class)).H0(e(), new b(this));
        return;
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r6 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.general.databinding.a.c(r6, r3, false);
        goto L9
    }
}
