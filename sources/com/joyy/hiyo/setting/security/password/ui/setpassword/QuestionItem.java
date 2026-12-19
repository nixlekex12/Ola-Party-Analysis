package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.joyy.hiyo.setting.security.password.Question;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
final class QuestionItem extends YYFrameLayout {

    @NotNull
    private final com.joyy.hido.setting.databinding.u a;
    private boolean b;

    @JvmOverloads
    public QuestionItem(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.joyy.hido.setting.databinding.u r7 = com.joyy.hido.setting.databinding.u.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…ListItemBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.joyy.hido.setting.databinding.u.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ QuestionItem(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(QuestionItem r0, Function1 r1, Question r2, View r3) {
        lc(r0, r1, r2, r3);
    }

    private static final void lc(QuestionItem r0, Function1 r1, Question r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$onSelect");
        Intrinsics.checkNotNullParameter(r2, "$question");
        r0.mc(!r0.b);
        if (r0.b == false) goto L6;
        r1.invoke(r2);
        return;
    }

    public final boolean hc() {
        return this.b;
    }

    public final void jc(@NotNull final Question r3, @NotNull final Function1<? super Question, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "question");
        Intrinsics.checkNotNullParameter(r4, "onSelect");
        this.a.b.setText(r3.getQuestion());
        setOnClickListener(new p(this, r4, r3));
    }

    public final void mc(boolean r2) {
        this.b = r2;
        RecycleImageView r0 = this.a.c;
        if (r2 == false) goto L5;
        int r3 = R.drawable.ic_security_question_selected;
    L6:
        r0.setImageResource(r3);
        return;
    L5:
        r3 = R.drawable.ic_security_question_unselected;
        goto L6
    }
}
