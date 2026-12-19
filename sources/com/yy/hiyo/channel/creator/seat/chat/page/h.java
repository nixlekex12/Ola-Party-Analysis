package com.yy.hiyo.channel.creator.seat.chat.page;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.creator.databinding.u;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h extends YYConstraintLayout implements d {

    @NotNull
    private final com.yy.hiyo.channel.creator.seat.chat.b d;

    @Nullable
    private final com.yy.hiyo.channel.creator.service.d f;
    private int g;

    @NotNull
    private final u h;

    public h(@NotNull Context r4, @NotNull com.yy.hiyo.channel.creator.seat.chat.b r5, @Nullable com.yy.hiyo.channel.creator.service.d r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "tab");
        super(r4);
        this.d = r5;
        this.f = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        u r9 = u.c(r8, this, true);     // Catch: Exception -> L5
    L7:
        this.h = r9;
        v3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = u.c(r10, this, true);
        goto L7
    }

    private final void B3() {
        androidx.constraintlayout.widget.b r6 = new androidx.constraintlayout.widget.b();
        r6.l(this.h.l);
        if (this.d.a().contains(2) == true) goto L9;
        if (this.d.a().contains(3) == true) goto L9;
        r6.o(this.h.f.getId(), 6, this.h.c.getId(), 6, w0.d(12.5f));
        r6.o(this.h.f.getId(), 7, this.h.d.getId(), 6, w0.d(12.5f));
        r6.I(this.h.f.getId(), "H,155:70");
        RecycleImageView r0 = this.h.i;
        Drawable r1 = x0.e(R.drawable.item_seat_big_eight_no_anchor);
    L7:
        r0.setBackground(r1);
    L21:
        r6.d(this.h.l);
        return;
    L9:
        if (this.d.a().contains(2) == true) goto L11;
    L15:
        r6.I(this.h.f.getId(), "H,155:70");
        this.h.i.setBackground(x0.e(R.drawable.item_seat_big_eight_no_anchor));
        if (this.d.a().contains(2) == true) goto L19;
        r6.I(this.h.g.getId(), "H,155:70");
        this.h.j.setBackground(x0.e(R.drawable.item_seat_big_twelve_no_anchor));
    L19:
        if (this.d.a().contains(3) == true) goto L21;
        r6.I(this.h.h.getId(), "H,155:70");
        r0 = this.h.k;
        int r2 = R.drawable.item_seat_big_ten_no_anchor;
    L14:
        r1 = x0.e(r2);
        goto L7
    L11:
        if (this.d.a().contains(3) == false) goto L15;
        r6.I(this.h.f.getId(), "H,102:70");
        r6.I(this.h.h.getId(), "H,102:70");
        r6.I(this.h.g.getId(), "H,102:70");
        this.h.i.setBackground(x0.e(R.drawable.item_seat_eight_no_anchor));
        this.h.k.setBackground(x0.e(R.drawable.item_seat_ten_no_anchor));
        r0 = this.h.j;
        r2 = R.drawable.item_seat_twelve_no_anchor;
        goto L14
    }

    private final void C3() {
        Drawable r0 = this.h.f.getDrawable();
        int r2 = 0;
        if (this.g != 1) goto L5;
        int r1 = 1;
    L6:
        r0.setLevel(r1);
        Drawable r3 = this.h.h.getDrawable();
        if (this.g != 2) goto L9;
        int r4 = 1;
    L10:
        r3.setLevel(r4);
        Drawable r5 = this.h.g.getDrawable();
        if (this.g != 3) goto L13;
        r2 = 1;
    L13:
        r5.setLevel(r2);
        return;
    L9:
        r4 = 0;
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    public static /* synthetic */ void r3(h r0, View r1) {
        z3(r0, r1);
    }

    public static /* synthetic */ void s3(h r0, View r1) {
        y3(r0, r1);
    }

    public static /* synthetic */ void t3(h r0, View r1) {
        w3(r0, r1);
    }

    private final void u3(int r2) {
        this.g = r2;
        C3();
        com.yy.hiyo.channel.creator.service.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.vd(r2);
        return;
    }

    private final void v3() {
        boolean r0 = this.d.a().contains(2);
        RecycleImageView r1 = this.h.h;
        int r2 = 0;
        if (r0 == false) goto L5;
        int r4 = 0;
    L6:
        r1.setVisibility(r4);
        RecycleImageView r3 = this.h.k;
        if (r0 == false) goto L9;
        int r5 = 0;
    L10:
        r3.setVisibility(r5);
        YYTextView r6 = this.h.m;
        if (r0 == false) goto L13;
        int r7 = 0;
    L14:
        r6.setVisibility(r7);
        boolean r8 = this.d.a().contains(3);
        RecycleImageView r9 = this.h.g;
        if (r8 == false) goto L17;
        int r10 = 0;
    L18:
        r9.setVisibility(r10);
        RecycleImageView r11 = this.h.j;
        if (r8 == false) goto L21;
        int r12 = 0;
    L22:
        r11.setVisibility(r12);
        YYTextView r13 = this.h.n;
        if (r8 == true) goto L26;
        r2 = 8;
    L26:
        r13.setVisibility(r2);
        this.h.f.setOnClickListener(new e(this));
        this.h.h.setOnClickListener(new f(this));
        this.h.g.setOnClickListener(new g(this));
        B3();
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

    private static final void w3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.u3(1);
    }

    private static final void y3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.u3(2);
    }

    private static final void z3(h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.u3(3);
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
        C3();
    }

    public final void setCurMode(int r1) {
        this.g = r1;
    }
}
