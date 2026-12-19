package com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.module.recommend.databinding.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b extends YYLinearLayout {

    @NotNull
    private final y a;

    @Nullable
    private a b;

    public interface a {
        void a();
    }

    public b(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y r6 = y.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Cha…DataViewBinding::inflate)");
        this.a = r6;
        setOrientation(1);
        setBackgroundColor(-1);
        r6.c.setOnClickListener(new com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.view.a(this));
        return;
    L5:
        e = move-exception;
        c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = y.b(r7, this);
        goto L7
    }

    public static /* synthetic */ void r(b r0, View r1) {
        s(r0, r1);
    }

    private static final void s(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.b;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    @Nullable
    public final a getViewClickListener() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setViewClickListener(@Nullable a r1) {
        this.b = r1;
    }
}
