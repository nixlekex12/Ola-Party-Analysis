package com.yy.hiyo.channel.module.recommend.v5;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.module.recommend.databinding.k2;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyTopBar extends YYConstraintLayout {

    @NotNull
    private final k2 d;

    @Nullable
    private Function0<Unit> f;

    @Nullable
    private Function0<Unit> g;

    @JvmOverloads
    public PartyTopBar(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public PartyTopBar(@NotNull final Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        k2 r8 = k2.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, PartyTopBarBinding::inflate)");
        this.d = r8;
        r8.b.setOnClickListener(new h(this));
        r8.g.setOnClickListener(new i(this));
        YYImageView r9 = r8.d;
        if (r9 == null) goto L13;
        r9.setOnClickListener(new j(r3));
        return;
    L13:
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = k2.b(r10, this);
        goto L7
    }

    public /* synthetic */ PartyTopBar(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void r3(Context r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(PartyTopBar r0, View r1) {
        v3(r0, r1);
    }

    public static /* synthetic */ void t3(PartyTopBar r0, View r1) {
        u3(r0, r1);
    }

    private static final void u3(PartyTopBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.f;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void v3(PartyTopBar r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.g;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void w3(Context r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        if ((r0 instanceof Activity) == false) goto L5;
        Activity r2 = (Activity) r0;
    L6:
        if (r2 == null) goto L9;
        r2.onBackPressed();
        return;
    L9:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public final k2 getBinding() {
        return this.d;
    }

    @Nullable
    public final Function0<Unit> getOnHistoryAction() {
        return this.f;
    }

    @Nullable
    public final Function0<Unit> getOnSearchAction() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnHistoryAction(@Nullable Function0<Unit> r1) {
        this.f = r1;
    }

    public final void setOnSearchAction(@Nullable Function0<Unit> r1) {
        this.g = r1;
    }
}
