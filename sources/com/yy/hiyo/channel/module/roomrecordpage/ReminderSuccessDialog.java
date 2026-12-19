package com.yy.hiyo.channel.module.roomrecordpage;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r0;
import com.yy.base.utils.x0;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ReminderSuccessDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private UserInfoKS a;
    private boolean b;

    public ReminderSuccessDialog(@NotNull UserInfoKS r2) {
        Intrinsics.checkNotNullParameter(r2, "mUserInfo");
        this.a = r2;
        this.b = true;
    }

    public static /* synthetic */ void a(boolean r0, ReminderSuccessDialog r1, Dialog r2, View r3) {
        c(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(boolean r0, ReminderSuccessDialog r1, Dialog r2, View r3) {
        d(r0, r1, r2, r3);
    }

    private static final void c(boolean r2, ReminderSuccessDialog r3, Dialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$dialog");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notify_anchor_toast_close");
        if (r2 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("notify_state", r7).p("other_uid", String.valueOf(r3.a.uid)));
        r4.dismiss();
        return;
    L5:
        r7 = "2";
        goto L6
    }

    private static final void d(boolean r2, ReminderSuccessDialog r3, Dialog r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$dialog");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notify_anchor_toast_click");
        if (r2 == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("notify_state", r0).p("other_uid", String.valueOf(r3.a.uid)));
        if (r2 == true) goto L10;
        r0.b(r4.getContext());
        r4.dismiss();
        return;
    L10:
        r4.dismiss();
        return;
    L5:
        r0 = "2";
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.R0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r9) {
        Intrinsics.checkNotNullParameter(r9, "dialog");
        r9.setCancelable(this.b);
        r9.setCanceledOnTouchOutside(this.b);
        final Window r0 = r9.getWindow();
        if (r0 == null) goto L21;
        r0.setContentView(R.layout.layout_invitation_code_dialog);
        r0.setBackgroundDrawable(new ColorDrawable(0));
        r0.setLayout(-1, -1);
        YYTextView r1 = (YYTextView) r0.findViewById(R.id.okBtn);
        final boolean r3 = r0.a(com.yy.base.g.b);
        if (r3 == true) goto L7;
        r1.setText(x0.k(R.string.reminder_notify_open_access));
        YYTextView r4 = (YYTextView) r0.findViewById(R.id.noOkBtn);
        Intrinsics.checkNotNullExpressionValue(r4, "noOkBtn");
        com.yy.weight.extensions.k.Y(r4);
        r4.setOnClickListener(new f(r3, this, r9));
    L7:
        r1.setOnClickListener(new g(r3, this, r9));
        UserInfoKS r10 = this.a;
        com.yy.base.imageloader.g.R((ImageView) r0.findViewById(R.id.ivAvatar), this.a.avatar, R.drawable.icon_avatar_default_female);
        ChainSpan r2 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        if (r10.nick.length() <= 20) goto L10;
        StringBuilder r5 = new StringBuilder();
        String r11 = r10.nick;
        Intrinsics.checkNotNullExpressionValue(r11, "nick");
        String r12 = r11.substring(0, 20);
        Intrinsics.checkNotNullExpressionValue(r12, "this as java.lang.String…ing(startIndex, endIndex)");
        r5.append(r12);
        r5.append(8230);
        String r13 = r5.toString();
    L11:
        TextAppearanceSpan r6 = com.yy.weight.span.f.d().c(Color.parseColor("#FFC102")).b();
        Intrinsics.checkNotNullExpressionValue(r6, "of()\n                   …                 .build()");
        IChainSpan r14 = r2.w(r13, new Object[]{r6}).d();
        StringBuilder r7 = new StringBuilder();
        r7.append(' ');
        if (r3 == false) goto L14;
        int r8 = R.string.reminder_success_text;
    L15:
        r7.append(x0.k(r8));
        r14.append(r7.toString()).a(new ReminderSuccessDialog$init$1$3$1(r0)).build();
        com.yy.yylite.commonbase.hiido.a r15 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notify_anchor_toast_show");
        if (r3 == false) goto L18;
        String r16 = "1";
    L19:
        com.yy.yylite.commonbase.hiido.i.O(r15.p("notify_state", r16).p("other_uid", String.valueOf(this.a.uid)));
        return;
    L18:
        r16 = "2";
        goto L19
    L14:
        r8 = R.string.reminder_success_access_text;
        goto L15
    L10:
        r13 = r10.nick;
        Intrinsics.checkNotNullExpressionValue(r13, "nick");
        goto L11
    }
}
