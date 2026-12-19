package com.yy.hiyo.bbs.bussiness.discovery;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class JoinActionView extends YYLinearLayout {
    private final boolean a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private Function0<Unit> c;

    public JoinActionView(@NotNull Context r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        this.a = r8;
        this.b = kotlin.k.a(LazyThreadSafetyMode.NONE, new JoinActionView$textView$2(this));
        View.inflate(r7, R.layout.view_bbs_join_action, this);
        YYTextView r9 = getTextView();
        if (r8 == false) goto L5;
        int r10 = R.string.tips_bbs_live;
    L6:
        r9.setText(x0.k(r10));
        com.yy.weight.extensions.k.k(this, 0, new AnonymousClass1(this), 1, null);
        return;
    L5:
        r10 = R.string.tips_bbs_join;
        goto L6
    }

    private final YYTextView getTextView() {
        return (YYTextView) this.b.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnActionClick() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setOnActionClick(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }
}
