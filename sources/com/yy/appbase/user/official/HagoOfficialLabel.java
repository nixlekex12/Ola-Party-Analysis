package com.yy.appbase.user.official;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.user.d;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HagoOfficialLabel extends RecycleImageView {
    public HagoOfficialLabel(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public HagoOfficialLabel(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setImageResource(R.drawable.icon_hago_offificial_new);
        setOnClickListener(new a(this));
    }

    public static /* synthetic */ void n(HagoOfficialLabel r0, View r1) {
        o(r0, r1);
    }

    private static final void o(HagoOfficialLabel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.p();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void p() {
        d.b(this);
    }
}
