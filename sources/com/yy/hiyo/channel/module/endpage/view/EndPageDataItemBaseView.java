package com.yy.hiyo.channel.module.endpage.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.CallSuper;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EndPageDataItemBaseView extends YYLinearLayout {

    @NotNull
    private CharSequence a;

    @JvmOverloads
    public EndPageDataItemBaseView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public EndPageDataItemBaseView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        this.a = "";
    }

    public /* synthetic */ EndPageDataItemBaseView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    @NotNull
    public final CharSequence getNumber() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @CallSuper
    public void r(@NotNull CharSequence r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "number");
        Intrinsics.checkNotNullParameter(r3, "type");
        this.a = r2;
    }

    public abstract void setGrowthData(@NotNull String r1);
}
