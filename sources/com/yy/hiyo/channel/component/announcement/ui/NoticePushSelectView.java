package com.yy.hiyo.channel.component.announcement.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.SelectStatus;
import com.yy.hiyo.channel.databinding.y3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class NoticePushSelectView extends YYConstraintLayout {

    @NotNull
    public static final a h = null;

    @NotNull
    private final y3 d;

    @NotNull
    private final t<SelectStatus> f;

    @NotNull
    private final u<SelectStatus> g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SelectStatus.values().length];
            r0[SelectStatus.SELETED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[SelectStatus.UNSELECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    static {
        h = new a(null);
    }

    public NoticePushSelectView(@Nullable Context r4) {
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        y3 r6 = y3.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Lay…lectViewBinding::inflate)");
        this.d = r6;
        this.f = new t();
        this.g = new j(this);
        r6.d.setText(x0.k(R.string.short_tips_channel_notice_push_desc));
        r6.b.setOnClickListener(new k(this));
        setVisibility(8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = y3.b(r7, this);
        goto L7
    }

    public NoticePushSelectView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        y3 r7 = y3.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lectViewBinding::inflate)");
        this.d = r7;
        this.f = new t();
        this.g = new j(this);
        r7.d.setText(x0.k(R.string.short_tips_channel_notice_push_desc));
        r7.b.setOnClickListener(new k(this));
        setVisibility(8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = y3.b(r8, this);
        goto L7
    }

    public NoticePushSelectView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        y3 r7 = y3.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…lectViewBinding::inflate)");
        this.d = r7;
        this.f = new t();
        this.g = new j(this);
        r7.d.setText(x0.k(R.string.short_tips_channel_notice_push_desc));
        r7.b.setOnClickListener(new k(this));
        setVisibility(8);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = y3.b(r8, this);
        goto L7
    }

    public static /* synthetic */ void r3(NoticePushSelectView r0, View r1) {
        t3(r0, r1);
    }

    public static /* synthetic */ void s3(NoticePushSelectView r0, SelectStatus r1) {
        z3(r0, r1);
    }

    private static final void t3(NoticePushSelectView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        SelectStatus r3 = r1.f.f();
        if (r3 != null) goto L5;
        int r4 = -1;
    L7:
        if (r4 != 1) goto L9;
        t<SelectStatus> r5 = r1.f;
        SelectStatus r6 = SelectStatus.UNSELECT;
    L13:
        r5.q(r6);
        return;
    L9:
        if (r4 != 2) goto L15;
        r5 = r1.f;
        r6 = SelectStatus.SELETED;
        goto L13
    L15:
        return;
    L5:
        r4 = b.a[r3.ordinal()];
        goto L7
    }

    public static final /* synthetic */ y3 u3(NoticePushSelectView r0) {
        return r0.d;
    }

    public static final /* synthetic */ t v3(NoticePushSelectView r0) {
        return r0.f;
    }

    private static final void z3(NoticePushSelectView r1, SelectStatus r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        int r3 = -1;
    L7:
        if (r3 == 1) goto L12;
        YYImageView r4 = r1.d.b;
        if (r3 == 2) goto L11;
        int r5 = R.drawable.ic_checkbox_disable;
    L13:
        r4.setImageResource(r5);
        return;
    L11:
        r5 = R.drawable.ic_checkbox_unselected;
        goto L13
    L12:
        r4 = r1.d.b;
        r5 = R.drawable.ic_checkbox_selected;
        goto L13
    L5:
        r3 = b.a[r2.ordinal()];
        goto L7
    }

    @NotNull
    public final SelectStatus getCurrSelectStatus() {
        SelectStatus r0 = this.f.f();
        if (r0 != null) goto L5;
        r0 = SelectStatus.DISABLE;
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "selectStatus.value ?: SelectStatus.DISABLE");
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f.k(this.g);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.o(this.g);
    }

    public final void w3(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("NoticePushSelectView", "initData, cid=" + r4, new Object[0]);
        com.yy.hiyo.channel.component.announcement.data.a.a.a(r4, new NoticePushSelectView$initData$1(this));
    }

    public final void y3() {
        this.f.q(SelectStatus.DISABLE);
        setVisibility(8);
    }
}
