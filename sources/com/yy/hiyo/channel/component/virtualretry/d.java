package com.yy.hiyo.channel.component.virtualretry;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.databinding.f4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    private final f4 d;

    public d(@NotNull Context r4, @NotNull final a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f4 r7 = f4.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…yParty3dBinding::inflate)");
        this.d = r7;
        r7.g.setOnClickListener(new c(r5));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f4.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(a r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(a r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.a();
    }

    @NotNull
    public final f4 getBinding$channel_components_release() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void t3(@NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "status");
        int r0 = r4.hashCode();
        if (r0 == (-1211129254)) goto L18;
        if (r0 == 3202370) goto L14;
        if (r0 == 336650556) goto L10;
        return;
    L10:
        if (r4.equals("loading") == false) goto L29;
        setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.c.setVisibility(8);
        return;
    L29:
        return;
    L14:
        if (r4.equals("hide") == false) goto L30;
        setVisibility(8);
        return;
    L30:
        return;
    L18:
        if (r4.equals("downloading") == false) goto L31;
        setVisibility(0);
        this.d.d.setVisibility(0);
        this.d.c.setVisibility(0);
        if (TextUtils.isEmpty(r5) == false) goto L23;
        this.d.c.setImageResource(R.drawable.bg_3d_party);
        return;
    L23:
        g.s0(this.d.c, r5).w(true).y(o.i(), o.h()).m();
        return;
    }
}
