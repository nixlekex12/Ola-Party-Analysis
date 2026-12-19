package com.yy.hiyo.im.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import com.live.party.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends PopupWindow implements d, View.OnClickListener {

    @NotNull
    private final d.b a;

    public a(@NotNull Context r3, @NotNull d.a r4, @NotNull d.b r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "config");
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r5;
        View r6 = LayoutInflater.from(r3).inflate(R.layout.im_long_click_pop_menu, null, false);
        setContentView(r6);
        setWidth(-2);
        setHeight(-2);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        if (r4.h == false) goto L6;
        View r7 = r6.findViewById(R.id.ll_reply);
        r7.setOnClickListener(this);
        r7.setVisibility(0);
    L6:
        if (r4.b == false) goto L9;
        View r8 = r6.findViewById(R.id.ll_copy);
        r8.setOnClickListener(this);
        r8.setVisibility(0);
    L9:
        if (r4.d == false) goto L12;
        View r9 = r6.findViewById(R.id.ll_sticker);
        r9.setOnClickListener(this);
        r9.setVisibility(0);
    L12:
        if (r4.f == false) goto L15;
        View r10 = r6.findViewById(R.id.ll_revoke);
        r10.setOnClickListener(this);
        r10.setVisibility(0);
    L15:
        if (r4.a == false) goto L18;
        View r11 = r6.findViewById(R.id.ll_mention);
        r11.setOnClickListener(this);
        r11.setVisibility(0);
    L18:
        if (r4.g == false) goto L21;
        View r12 = r6.findViewById(R.id.ll_translate);
        r12.setOnClickListener(this);
        r12.setVisibility(0);
    L21:
        if (r4.e == false) goto L24;
        View r13 = r6.findViewById(R.id.ll_delete);
        r13.setOnClickListener(this);
        r13.setVisibility(0);
    L24:
        if (r4.c == false) goto L27;
        View r14 = r6.findViewById(R.id.ll_report);
        r14.setOnClickListener(this);
        r14.setVisibility(0);
        return;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.getId());
    L6:
        if (r4 == null) goto L12;
        if (r4.intValue() != R.id.ll_reply) goto L12;
        this.a.g();
    L53:
        dismiss();
        return;
    L12:
        if (r4 == null) goto L18;
        if (r4.intValue() != R.id.ll_copy) goto L18;
        this.a.d();
    L18:
        if (r4 == null) goto L24;
        if (r4.intValue() != R.id.ll_revoke) goto L24;
        this.a.f();
    L24:
        if (r4 == null) goto L30;
        if (r4.intValue() != R.id.ll_report) goto L30;
        this.a.w0();
    L30:
        if (r4 == null) goto L36;
        if (r4.intValue() != R.id.ll_mention) goto L36;
        this.a.c();
    L36:
        if (r4 == null) goto L42;
        if (r4.intValue() != R.id.ll_translate) goto L42;
        this.a.e();
    L42:
        if (r4 == null) goto L48;
        if (r4.intValue() != R.id.ll_delete) goto L48;
        this.a.a();
    L48:
        if (r4 == null) goto L53;
        if (r4.intValue() != R.id.ll_sticker) goto L53;
        this.a.b();
        goto L53
    L4:
        r4 = null;
        goto L6
    }
}
