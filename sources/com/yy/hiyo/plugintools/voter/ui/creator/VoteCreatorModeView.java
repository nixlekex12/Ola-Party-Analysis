package com.yy.hiyo.plugintools.voter.ui.creator;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.plugintools.databinding.x;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class VoteCreatorModeView extends YYConstraintLayout {

    @NotNull
    private final x d;
    private boolean f;

    @JvmOverloads
    public VoteCreatorModeView(@NotNull Context r9, @NotNull final Function1<? super Boolean, Unit> r10, @NotNull final a r11, @Nullable AttributeSet r12) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "callback");
        Intrinsics.checkNotNullParameter(r11, "panelCallback");
        super(r9, r12);
        Context r13 = getContext();
        Intrinsics.checkNotNullExpressionValue(r13, "context");
        LayoutInflater r14 = LayoutInflater.from(r13);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");     // Catch: Exception -> L5
        x r15 = x.b(r14, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r15, "bindingInflate(this, Lay…ntroModeBinding::inflate)");
        this.d = r15;
        setBackgroundResource(R.drawable.bg_1e2027_10_top);
        setClickable(true);
        com.yy.weight.extensions.k.k(r15.b, 0, new AnonymousClass1(this), 1, null);
        r15.g.setOnClickListener(new f(this, r11));
        r15.i.setOnClickListener(new g(this, r11));
        com.yy.weight.extensions.k.k(r15.d, 0, new AnonymousClass4(r10, this, r11), 1, null);
        y3(true);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r13, e);
        LayoutInflater r16 = LayoutInflater.from(r13);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r15 = x.b(r16, this);
        goto L7
    }

    public /* synthetic */ VoteCreatorModeView(Context r1, Function1 r2, a r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void r3(VoteCreatorModeView r0, a r1, View r2) {
        u3(r0, r1, r2);
    }

    public static /* synthetic */ void s3(VoteCreatorModeView r0, a r1, View r2) {
        t3(r0, r1, r2);
    }

    private static final void t3(VoteCreatorModeView r0, a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$panelCallback");
        r0.y3(true);
        com.yy.hiyo.plugintools.voter.c.a.o(r1.c());
    }

    private static final void u3(VoteCreatorModeView r0, a r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$panelCallback");
        r0.y3(false);
        com.yy.hiyo.plugintools.voter.c.a.l(r1.c());
    }

    public static final /* synthetic */ x v3(VoteCreatorModeView r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean w3(VoteCreatorModeView r0) {
        return r0.f;
    }

    private final void y3(boolean r4) {
        YYImageView r2 = this.d.f;
        if (r4 == false) goto L5;
        r2.setImageResource(R.drawable.button_selected);
        this.d.h.setImageResource(R.drawable.icon_vote_un_select);
    L6:
        this.f = r4;
        return;
    L5:
        r2.setImageResource(R.drawable.icon_vote_un_select);
        this.d.h.setImageResource(R.drawable.button_selected);
        goto L6
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
