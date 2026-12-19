package com.yy.hiyo.channel.plugins.party3d.topbar;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.component.topbar.virtual.i;
import com.yy.hiyo.mvp.base.f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends i {
    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.component.topbar.virtual.i, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.component.topbar.virtual.i, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.virtual.i, com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
