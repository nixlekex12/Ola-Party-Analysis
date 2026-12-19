package com.yy.hiyo.channel.creator.seat.chat.page;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.creator.databinding.t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout implements d {

    @NotNull
    private final com.yy.hiyo.channel.creator.seat.chat.b d;

    @Nullable
    private final com.yy.hiyo.channel.creator.service.d f;
    private int g;

    @NotNull
    private final t h;

    public c(@NotNull Context r4, @NotNull com.yy.hiyo.channel.creator.seat.chat.b r5, @Nullable com.yy.hiyo.channel.creator.service.d r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "tab");
        super(r4);
        this.d = r5;
        this.f = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        t r9 = t.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        this.h = r9;
        u3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = t.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        w3(r0, r1);
    }

    public static /* synthetic */ void s3(c r0, View r1) {
        v3(r0, r1);
    }

    private final void t3(int r2) {
        this.g = r2;
        z3();
        com.yy.hiyo.channel.creator.service.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.vd(r2);
        return;
    }

    private final void u3() {
        boolean r0 = this.d.a().contains(4);
        RecycleImageView r1 = this.h.d;
        int r2 = 0;
        if (r0 == false) goto L5;
        int r4 = 0;
    L6:
        r1.setVisibility(r4);
        RecycleImageView r3 = this.h.d;
        if (r0 == false) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        YYTextView r6 = this.h.j;
        if (r0 == false) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        boolean r8 = this.d.a().contains(5);
        RecycleImageView r9 = this.h.f;
        if (r8 == false) goto L17;
        int r10 = 0;
    L18:
        r9.setVisibility(r10);
        RecycleImageView r11 = this.h.h;
        if (r8 == false) goto L21;
        int r12 = 0;
    L22:
        r11.setVisibility(r12);
        YYTextView r13 = this.h.k;
        if (r8 == true) goto L26;
        r2 = 8;
    L26:
        r13.setVisibility(r2);
        this.h.d.setOnClickListener(new a(this));
        this.h.f.setOnClickListener(new b(this));
        y3();
        return;
    L21:
        r12 = 8;
        goto L22
    L17:
        r10 = 8;
        goto L18
    L13:
        r7 = 8;
        goto L14
    L9:
        r5 = 8;
        goto L10
    L5:
        r4 = 8;
        goto L6
    }

    private static final void v3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t3(4);
    }

    private static final void w3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t3(5);
    }

    private final void y3() {
        androidx.constraintlayout.widget.b r6 = new androidx.constraintlayout.widget.b();
        r6.l(this.h.i);
        if (this.d.a().contains(4) == true) goto L7;
        int r4 = 6;
        r6.o(this.h.f.getId(), 6, this.h.b.getId(), 6, w0.d(12.5f));
        RecycleImageView r0 = this.h.f;
    L5:
        r6.o(r0.getId(), 7, this.h.c.getId(), r4, w0.d(12.5f));
        r6.d(this.h.i);
        return;
    L7:
        if (this.d.a().contains(5) == true) goto L10;
        r4 = 6;
        r6.o(this.h.d.getId(), 6, this.h.b.getId(), 6, w0.d(12.5f));
        r0 = this.h.d;
        goto L5
    }

    private final void z3() {
        Drawable r0 = this.h.d.getDrawable();
        int r2 = 1;
        if (this.g != 4) goto L5;
        int r1 = 1;
    L6:
        r0.setLevel(r1);
        Drawable r3 = this.h.f.getDrawable();
        if (this.g == 5) goto L10;
        r2 = 0;
    L10:
        r3.setLevel(r2);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    @Nullable
    public final com.yy.hiyo.channel.creator.service.d getCallback() {
        return this.f;
    }

    public final int getCurMode() {
        return this.g;
    }

    @NotNull
    public final com.yy.hiyo.channel.creator.seat.chat.b getTab() {
        return this.d;
    }

    @Override // com.yy.hiyo.channel.creator.seat.chat.page.d
    public int getType() {
        return this.d.b();
    }

    @Override // com.yy.hiyo.channel.creator.seat.chat.page.d
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.creator.seat.chat.page.d
    public void q2(int r1) {
        this.g = r1;
        z3();
    }

    public final void setCurMode(int r1) {
        this.g = r1;
    }
}
