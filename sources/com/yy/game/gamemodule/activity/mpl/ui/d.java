package com.yy.game.gamemodule.activity.mpl.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.framework.bean.MplInvalidType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final MplInvalidType a;

    @NotNull
    private final View b;

    @NotNull
    private final YYButton c;

    @NotNull
    private final YYImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[MplInvalidType.values().length];
            r0[MplInvalidType.POWER_LOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[MplInvalidType.MONEY_LOW.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public d(@NotNull Context r4, @NotNull MplInvalidType r5, @NotNull final com.yy.game.gamemodule.activity.mpl.ui.a r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "type");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super(r4, R.style.dialog_mpl_invalid_mpl);
        this.a = r5;
        View r7 = View.inflate(r4, R.layout.dialog_mpl_invalid, null);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(context, R.layou…dialog_mpl_invalid, null)");
        this.b = r7;
        setContentView(r7, new ViewGroup.LayoutParams(w0.d(315.0f), -2));
        View r8 = r7.findViewById(R.id.btn_short_buy);
        Intrinsics.checkNotNullExpressionValue(r8, "rootView.findViewById(R.id.btn_short_buy)");
        YYButton r9 = (YYButton) r8;
        this.c = r9;
        View r0 = r7.findViewById(R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(r0, "rootView.findViewById(R.id.iv_close)");
        YYImageView r1 = (YYImageView) r0;
        this.d = r1;
        View r2 = r7.findViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.findViewById(R.id.tv_title)");
        this.f = (YYTextView) r2;
        View r10 = r7.findViewById(R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(r10, "rootView.findViewById(R.id.tv_content)");
        this.g = (YYTextView) r10;
        r9.setOnClickListener(new b(r6, this));
        r1.setOnClickListener(new c(r6, this));
        s(this);
    }

    public static /* synthetic */ void p(com.yy.game.gamemodule.activity.mpl.ui.a r0, d r1, View r2) {
        z(r0, r1, r2);
    }

    public static /* synthetic */ void r(com.yy.game.gamemodule.activity.mpl.ui.a r0, d r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void s(d r3) {
        MplInvalidType r0 = r3.a;
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        YYTextView r2 = r3.f;
        int r4 = R.string.title_dialog_mpl_power_low;
    L9:
        r2.setText(x0.k(r4));
        r3.g.setText("                ");
        return;
    L5:
        if (r1 == 2) goto L7;
        r3.f.setText(x0.k(R.string.title_dialog_mpl_invalid));
        r3.g.setText(x0.k(R.string.desc_dialog_mpl_invalid));
        return;
    L7:
        r2 = r3.f;
        r4 = R.string.title_dialog_mpl_money_low;
        goto L9
    }

    private static final void v(com.yy.game.gamemodule.activity.mpl.ui.a r0, d r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.onDismiss();
        r1.dismiss();
    }

    private static final void z(com.yy.game.gamemodule.activity.mpl.ui.a r0, d r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r0.onDismiss();
        r1.dismiss();
    }
}
