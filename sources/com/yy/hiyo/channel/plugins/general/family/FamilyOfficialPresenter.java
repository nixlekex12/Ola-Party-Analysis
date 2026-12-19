package com.yy.hiyo.channel.plugins.general.family;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.general.databinding.i;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyOfficialPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e {
    public FamilyOfficialPresenter() {
    }

    public static /* synthetic */ void jf(i r0, FamilyOfficialPresenter r1, View r2) {
        nf(r0, r1, r2);
    }

    private final void kf(final Function1<? super String, Unit> r3) {
        ((n) ServiceManagerProxy.getService(n.class)).Jv(new FamilyOfficialPresenter$getBannerRedPoint$1(r3));
    }

    private final void lf(String r2) {
        ((n) ServiceManagerProxy.getService(n.class)).A6(r2);
    }

    private final void mf(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().e("official_click").d("60080002").p("highlight", String.valueOf(r3)).p("room_id", e());
        Intrinsics.checkNotNullExpressionValue(r4, "obtain()\n            .fu…put(\"room_id\", channelId)");
        com.yy.appbase.extensions.e.b(r4);
    }

    private static final void nf(i r5, FamilyOfficialPresenter r6, View r7) {
        Intrinsics.checkNotNullParameter(r5, "$binding");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Object r1 = r7.getTag(R.id.yy_common_data);
        if ((r1 instanceof String) == true) goto L5;
    L10:
        r6.mf(0);
    L11:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(UriProvider.N(r6.e()));
        return;
    L5:
        if (((CharSequence) r1).length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L10;
        r5.b.setImageResource(R.drawable.ic_family_fire);
        r7.setTag(R.id.yy_common_data, null);
        r6.lf((String) r1);
        r6.mf(1);
        goto L11
    L7:
        r2 = false;
        goto L8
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
        final i r0 = i.c(r4, r3, false);     // Catch: Exception -> L7
    L9:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(\n        …ng::inflate\n            )");
        YYLinearLayout r5 = r0.b();
        GradientDrawable r6 = new GradientDrawable();
        r6.setCornerRadius(w0.d(15));
        r6.setColor(com.yy.base.utils.i.e("#F8F8C6"));
        r6.setStroke(w0.d(1), -1);
        r5.setBackground(r6);
        r0.b.setImageResource(R.drawable.ic_family_fire);
        YYLinearLayout r9 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r9, "binding.root");
        r8.c(r9);
        r0.b().setOnClickListener(new b(r0, this));
        kf(new FamilyOfficialPresenter$setContainer$3(r0));
        return;
    L7:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r10 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r0 = i.c(r10, r3, false);
        goto L9
    }
}
