package com.yy.hiyo.channel.plugins.party3d.banner;

import android.content.Context;
import android.view.LayoutInflater;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.plugins.party3d.databinding.i;
import com.yy.hiyo.channel.plugins.party3d.upgrade.Party3dFurnitureBannerView;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout {

    @NotNull
    private final i d;

    public a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        i r6 = i.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…ontainerBinding::inflate)");
        this.d = r6;
        k.E(this);
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = i.b(r7, this);
        goto L7
    }

    @NotNull
    public final Party3dFurnitureBannerView getFurnitureBanner() {
        Party3dFurnitureBannerView r0 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.furnitureBanner");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
