package com.yy.hiyo.login.phone.windows;

import android.app.Dialog;
import android.content.Context;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import com.live.party.R;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WhatsappNoticeDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final Context a;

    @NotNull
    private final String b;

    public WhatsappNoticeDialog(@NotNull Context r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mPhoneNumber");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        c(r0, r1);
    }

    private final void b(final Dialog r11, final com.yy.hiyo.login.databinding.d r12) {
        r12.b.setOnClickListener(new x(r11));
        int r13 = this.a.getResources().getColor(R.color.login_whatsapp_notice_content_color);
        int r0 = this.a.getResources().getDimensionPixelSize(R.dimen.login_whatsapp_notice_question_size);
        int r1 = this.a.getResources().getDimensionPixelSize(R.dimen.login_whatsapp_notice_answer_size);
        ChainSpan.b.c(ChainSpan.h, null, 1, null).w(this.a.getString(R.string.login_code_whatsapp_notice_part_one_question), new Object[]{new ForegroundColorSpan(r13), new AbsoluteSizeSpan(r0), new StyleSpan(1)}).c().w(this.a.getString(R.string.login_code_whatsapp_notice_part_one_answer), new Object[]{new ForegroundColorSpan(r13), new AbsoluteSizeSpan(r1)}).c().c().w(this.a.getString(R.string.login_code_whatsapp_notice_part_two_question), new Object[]{new ForegroundColorSpan(r13), new AbsoluteSizeSpan(r0), new StyleSpan(1)}).c().w(this.a.getString(R.string.login_code_whatsapp_notice_part_two_answer), new Object[]{new ForegroundColorSpan(r13), new AbsoluteSizeSpan(r1)}).c().c().w(this.a.getString(R.string.login_code_whatsapp_notice_part_three_question), new Object[]{new ForegroundColorSpan(r13), new AbsoluteSizeSpan(r0), new StyleSpan(1)}).c().w(this.a.getString(R.string.login_code_whatsapp_notice_part_three_answer), new Object[]{new ForegroundColorSpan(r13), new AbsoluteSizeSpan(r1)}).c().c().a(new WhatsappNoticeDialog$initView$2(r12)).build();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023769").p("function_id", "wa_detail_windows_show").p("phone_number", this.b));
    }

    private static final void c(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.m;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r3) {
        if (r3 == null) goto L5;
        com.yy.hiyo.login.databinding.d r0 = com.yy.hiyo.login.databinding.d.c(r3.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(dialog.layoutInflater)");
        r3.setContentView(r0.b());
        b(r3, r0);
        return;
    }
}
