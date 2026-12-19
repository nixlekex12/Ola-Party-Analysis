package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class k4 extends ClickableSpan {
    private final int a;

    public k4(int r1) {
        this.a = r1;
    }

    public final void a() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "public_screen_fufill_cv_click"));
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "widget");
        com.yy.base.logger.m.l("CompletedUserInfoMsgHolder", "onClick", new Object[0]);
        Message r4 = new Message();
        r4.what = com.yy.hiyo.user.base.e.f;
        com.yy.framework.core.v.r().v(r4);
        a();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NotNull TextPaint r2) {
        Intrinsics.checkNotNullParameter(r2, "ds");
        r2.setColor(this.a);
        r2.setUnderlineText(false);
    }
}
