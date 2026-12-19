package com.yy.hiyo.channel.component.topdyna;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.databinding.x4;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends YYFrameLayout {

    @NotNull
    private final x4 a;

    @Nullable
    private ActivityAction b;

    public c(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r2 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        x4 r7 = x4.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…aActViewBinding::inflate)");
        this.a = r7;
        setOnClickListener(new b(this));
        YYFrameLayout r8 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r8, "binding.root");
        k.E(r8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = x4.c(r9, this, true);
        goto L7
    }

    public static /* synthetic */ void gc(c r0, View r1) {
        hc(r0, r1);
    }

    private static final void hc(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        i0 r2 = (i0) ServiceManagerProxy.getService(i0.class);
        ActivityAction r3 = r0.b;
        if (r3 == null) goto L5;
        String r4 = r3.linkUrl;
    L6:
        r2.nO(r4);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.C3();
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void jc(@Nullable ActivityActionList r4) {
        String r0 = null;
        if (r4 == null) goto L7;
        List<ActivityAction> r5 = r4.list;
        if (r5 == null) goto L7;
        ActivityAction r6 = (ActivityAction) r.j0(r5);
    L8:
        this.b = r6;
        if (r6 != null) goto L11;
        YYFrameLayout r7 = this.a.b();
        Intrinsics.checkNotNullExpressionValue(r7, "binding.root");
        k.E(r7);
        return;
    L11:
        YYFrameLayout r8 = this.a.b();
        Intrinsics.checkNotNullExpressionValue(r8, "binding.root");
        if (r8.getVisibility() != 0) goto L14;
        boolean r9 = true;
    L15:
        if (r9 == true) goto L17;
        com.yy.hiyo.channel.cbase.channelhiido.a.a.D3();
    L17:
        YYFrameLayout r10 = this.a.b();
        Intrinsics.checkNotNullExpressionValue(r10, "binding.root");
        k.Y(r10);
        RecycleImageView r11 = this.a.b;
        ActivityAction r1 = this.b;
        if (r1 == null) goto L20;
        r0 = r1.iconUrl;
    L20:
        float r2 = 30;
        g.C(r11, r0, w0.d(r2), w0.d(r2));
        return;
    L14:
        r9 = false;
    L7:
        r6 = null;
        goto L8
    }
}
