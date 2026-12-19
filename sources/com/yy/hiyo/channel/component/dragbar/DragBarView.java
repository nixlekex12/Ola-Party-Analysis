package com.yy.hiyo.channel.component.dragbar;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.m5;
import com.yy.hiyo.mvp.base.f;
import com.yy.hiyo.mvp.base.g;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.RelativePos;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DragBarView extends YYFrameLayout implements g<PublicScreenDragBarPresenter> {

    @NotNull
    private final m5 a;

    @Nullable
    private com.yy.weight.bubble.g b;

    @JvmOverloads
    public DragBarView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public DragBarView(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        m5 r8 = m5.c(r7, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Vie…nDragBarBinding::inflate)");
        this.a = r8;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = m5.c(r9, this, true);
        goto L7
    }

    public /* synthetic */ DragBarView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void gc(DragBarView r0, Boolean r1) {
        jc(r0, r1);
    }

    private final void hc() {
        com.yy.weight.bubble.g r0 = this.b;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.b = null;
    }

    private static final void jc(DragBarView r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.appbase.extension.a.a(r2) == false) goto L5;
        YYView r3 = r1.a.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.dragBarView");
        r1.lc(r3);
        return;
    L5:
        r1.hc();
    }

    private final void lc(View r5) {
        if (this.b != null) goto L8;
        View r0 = View.inflate(getContext(), R.layout.dialog_publicscreen_tips, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.publicsreen_bubble_tv);
        r1.setText(x0.k(R.string.shor_tips_ktv_drag_tips));
        r1.setFillColor(Color.parseColor("#59cb31"));
        r1.setCornerRadius(w0.d(3.0f));
        this.b = new com.yy.weight.bubble.g(r0, r1);
        RelativePos r2 = new RelativePos(0, 1);
        com.yy.weight.bubble.g r3 = this.b;
        if (r3 == null) goto L9;
        r3.s(r5, r2, 0, w0.d(5.0f));
        return;
    L9:
        return;
    }

    @NotNull
    public final m5 getBinding() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setPresenter(@NotNull PublicScreenDragBarPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "presenter");
        r3.Af().j(r3.mo770getLifeCycleOwner(), new a(this));
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((PublicScreenDragBarPresenter) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
