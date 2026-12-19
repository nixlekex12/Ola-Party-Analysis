package com.yy.hiyo.component.publicscreen.theme;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    @Nullable
    private String a;

    public g() {
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    public final void b(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "ctx");
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.theme_key});
        Intrinsics.checkNotNullExpressionValue(r6, "ctx.obtainStyledAttribut…t, R.styleable.ThemeView)");
        this.a = r6.getString(0);
        r6.recycle();
    }
}
