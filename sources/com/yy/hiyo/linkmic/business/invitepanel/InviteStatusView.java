package com.yy.hiyo.linkmic.business.invitepanel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class InviteStatusView extends YYConstraintLayout {

    @NotNull
    private String d;

    @NotNull
    private final com.yy.hiyo.linkmic.databinding.d f;

    public InviteStatusView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5);
        this.d = "2";
        LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.linkmic.databinding.d r6 = com.yy.hiyo.linkmic.databinding.d.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …stStatusBinding::inflate)");
        this.f = r6;
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r7 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.linkmic.databinding.d.c(r7, this, true);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hide() {
        com.yy.weight.extensions.k.E(this);
    }

    public final void setTabType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "type");
        this.d = r2;
    }

    public final void show() {
        String r0 = this.d;
        if (Intrinsics.c(r0, "2") == false) goto L5;
        com.yy.weight.extensions.k.Y(this);
        YYLinearLayout r1 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.imgStatus");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.noWaitingTv");
        com.yy.weight.extensions.k.E(r2);
        return;
    L5:
        boolean r3 = Intrinsics.c(r0, "3");
        com.yy.weight.extensions.k.Y(this);
        if (r3 == false) goto L8;
        YYLinearLayout r4 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.imgStatus");
        com.yy.weight.extensions.k.E(r4);
        YYTextView r5 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.noWaitingTv");
        com.yy.weight.extensions.k.Y(r5);
        YYTextView r6 = this.f.c;
        int r7 = R.string.tips_waiting_no_data;
    L9:
        r6.setText(x0.k(r7));
        return;
    L8:
        YYLinearLayout r8 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.imgStatus");
        com.yy.weight.extensions.k.Y(r8);
        YYTextView r9 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.noWaitingTv");
        com.yy.weight.extensions.k.E(r9);
        r6 = this.f.d;
        r7 = R.string.tips_no_waiting_data;
        goto L9
    }
}
