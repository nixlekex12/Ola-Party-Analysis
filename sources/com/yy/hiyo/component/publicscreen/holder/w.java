package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.view.View;
import com.live.party.R;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.BillboardTipMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeEllipsizeTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends e<BillboardTipMsg> {

    @Nullable
    private final YYThemeEllipsizeTextView s;

    public static final class a extends ClickableSpan {
        final /* synthetic */ w a;

        a(w r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r5) {
            Intrinsics.checkNotNullParameter(r5, "widget");
            if (this.a.getAdapterPosition() != (-1)) goto L5;
            return;
        L5:
            BillboardTipMsg r6 = (BillboardTipMsg) this.a.E();
            if (r6 == null) goto L11;
            com.yy.hiyo.component.publicscreen.callback.e r0 = this.a.d;
            if (r0 == null) goto L12;
            Message r1 = Message.obtain();
            r1.what = com.yy.hiyo.channel.base.bean.a.T;
            r1.obj = Long.valueOf(r6.getFrom());
            r0.b(r1);
            return;
        L12:
            return;
        }
    }

    public w(@NotNull View r7) {
        Intrinsics.checkNotNullParameter(r7, "itemView");
        super(r7, false);
        YYThemeEllipsizeTextView r8 = (YYThemeEllipsizeTextView) r7.findViewById(R.id.billboardMsg);
        this.s = r8;
        SpannableString r1 = new SpannableString("..." + com.yy.base.utils.x0.k(R.string.tips_billboard_view_more));
        r1.setSpan(new a(this), 3, r1.length(), 33);
        if (r8 == null) goto L6;
        r8.j(r1, 0);
        r8.setMovementMethod(com.yy.appbase.ui.utils.c.a());
        r8.setMaxLines(8);
        return;
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        i0((BillboardTipMsg) r1, r2);
    }

    public void i0(@Nullable BillboardTipMsg r1, int r2) {
        super.A(r1, r2);
        if (r1 == null) goto L8;
        YYThemeEllipsizeTextView r3 = this.s;
        if (r3 == null) goto L14;
        r3.setText(r1.getBillboardMsg());
        return;
    L14:
        return;
    L8:
        YYThemeEllipsizeTextView r4 = this.s;
        if (r4 == null) goto L15;
        r4.setText("");
        return;
    }
}
