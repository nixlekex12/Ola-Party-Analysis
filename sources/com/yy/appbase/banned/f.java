package com.yy.appbase.banned;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class f extends ClickableSpan {
    private final int a;

    @NotNull
    private final Function0<Unit> b;

    public f(int r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "widget");
        this.b.invoke();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint r2) {
        Intrinsics.checkNotNullParameter(r2, "ds");
        r2.setColor(this.a);
        r2.setUnderlineText(true);
    }
}
