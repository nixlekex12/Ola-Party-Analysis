package com.yy.hiyo.bbs.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.i8;
import com.yy.appbase.unifyconfig.config.j8;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.databinding.f1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class NoDataViewWithPostBtn extends YYConstraintLayout {

    @NotNull
    private final f1 d;
    private int f;

    public NoDataViewWithPostBtn(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        f1 r6 = f1.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…hPostBtnBinding::inflate)");
        this.d = r6;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.NO_POST_BTN_CONFIG);
        if ((r0 instanceof i8) == false) goto L10;
        i8 r2 = (i8) r0;
    L11:
        YYTextView r3 = r6.f;
        if (r2 == null) goto L18;
        j8 r7 = r2.a();
        if (r7 == null) goto L18;
        String r8 = r7.b();
        if (r8 == null) goto L18;
    L19:
        r3.setText(r8);
        r6.c.setOnClickListener(new l());
        setOnClickListener(new m());
        return;
    L18:
        r8 = x0.k(R.string.btn_no_data_post_btn_default);
        goto L19
    L10:
        r2 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r6 = f1.b(r9, this);
        goto L7
    }

    public NoDataViewWithPostBtn(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f1 r7 = f1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…hPostBtnBinding::inflate)");
        this.d = r7;
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.NO_POST_BTN_CONFIG);
        if ((r8 instanceof i8) == false) goto L10;
        i8 r9 = (i8) r8;
    L11:
        YYTextView r0 = r7.f;
        if (r9 == null) goto L18;
        j8 r10 = r9.a();
        if (r10 == null) goto L18;
        String r11 = r10.b();
        if (r11 == null) goto L18;
    L19:
        r0.setText(r11);
        r7.c.setOnClickListener(new l());
        setOnClickListener(new m());
        return;
    L18:
        r11 = x0.k(R.string.btn_no_data_post_btn_default);
        goto L19
    L10:
        r9 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r12 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r7 = f1.b(r12, this);
        goto L7
    }

    public NoDataViewWithPostBtn(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f1 r7 = f1.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…hPostBtnBinding::inflate)");
        this.d = r7;
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.NO_POST_BTN_CONFIG);
        if ((r8 instanceof i8) == false) goto L10;
        i8 r9 = (i8) r8;
    L11:
        YYTextView r10 = r7.f;
        if (r9 == null) goto L18;
        j8 r11 = r9.a();
        if (r11 == null) goto L18;
        String r12 = r11.b();
        if (r12 == null) goto L18;
    L19:
        r10.setText(r12);
        r7.c.setOnClickListener(new l());
        setOnClickListener(new m());
        return;
    L18:
        r12 = x0.k(R.string.btn_no_data_post_btn_default);
        goto L19
    L10:
        r9 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r13 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r7 = f1.b(r13, this);
        goto L7
    }

    public static /* synthetic */ void r3(View r0) {
        t3(r0);
    }

    public static /* synthetic */ void s3(View r0) {
        u3(r0);
    }

    private static final void t3(View r3) {
        v.r().b(com.yy.appbase.a.v, 10);
        com.yy.hiyo.bbs.base.a.v(com.yy.hiyo.bbs.base.a.a, "11", null, 2, null);
    }

    private static final void u3(View r0) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setPostAttachType(int r4) {
        this.f = r4;
        if (r4 != 10) goto L5;
        this.d.c.setVisibility(8);
        this.d.d.setVisibility(0);
        return;
    L5:
        this.d.c.setVisibility(0);
        this.d.d.setVisibility(8);
    }
}
