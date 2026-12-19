package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    private final d d;
    private int f;

    @NotNull
    private ArrayList<Integer> g;

    @NotNull
    private String h;

    @NotNull
    private c i;

    public a(@Nullable Context r4, @NotNull c r5) {
        Intrinsics.checkNotNullParameter(r5, "mCallback");
        super(r4);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        d r7 = d.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Cha…ingPanelBinding::inflate)");
        this.d = r7;
        this.f = R.id.ll_one;
        this.g = new ArrayList(3);
        this.h = "";
        this.i = r5;
        r3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = d.b(r8, this);
        goto L7
    }

    private final void r3() {
        this.g.add(Integer.valueOf(R.id.tv_one));
        this.g.add(Integer.valueOf(R.id.tv_two));
        this.g.add(Integer.valueOf(R.id.tv_three));
        this.d.c.setOnClickListener(this);
        this.d.f.setOnClickListener(this);
        this.d.d.setOnClickListener(this);
        this.d.g.setOnClickListener(this);
        setOnClickListener(this);
        this.d.b.setOnClickListener(this);
    }

    private final void s3(Integer r6) {
        YYLinearLayout r0 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.llOne");
        YYTextView r1 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tvOne");
        YYTextView r2 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvStreakOne");
        if (r6 != null) goto L6;
    L8:
        WinStreakState r3 = WinStreakState.PRESS;
    L9:
        u3(r0, r1, r2, r3);
        YYLinearLayout r4 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.llTwo");
        YYTextView r5 = this.d.m;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.tvTwo");
        YYTextView r7 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvStreakTwo");
        if (r6 != null) goto L13;
    L15:
        WinStreakState r8 = WinStreakState.PRESS;
    L16:
        u3(r4, r5, r7, r8);
        YYLinearLayout r9 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.llThree");
        YYTextView r10 = this.d.l;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvThree");
        YYTextView r11 = this.d.j;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvStreakThree");
        if (r6 != null) goto L20;
    L22:
        WinStreakState r12 = WinStreakState.PRESS;
    L23:
        u3(r9, r10, r11, r12);
        if (r6 == null) goto L27;
        this.f = r6.intValue();
        return;
    L27:
        return;
    L20:
        if (r6.intValue() != R.id.ll_three) goto L22;
        r12 = WinStreakState.NORMAL;
        goto L23
    L13:
        if (r6.intValue() != R.id.ll_two) goto L15;
        r8 = WinStreakState.NORMAL;
        goto L16
    L6:
        if (r6.intValue() != R.id.ll_one) goto L8;
        r3 = WinStreakState.NORMAL;
        goto L9
    }

    private final void u3(YYLinearLayout r2, YYTextView r3, YYTextView r4, WinStreakState r5) {
        if (r5 != WinStreakState.NORMAL) goto L5;
        this.h = String.valueOf(r3.getText());
    L5:
        r2.setBackgroundResource(r5.getBgRes());
        r3.setTextColor(x0.b(r5.getBgColor()));
        r4.setTextColor(x0.b(r5.getBgColor()));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r7) {
        Integer r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.getId());
    L7:
        if (r1 == null) goto L13;
        if (r1.intValue() != R.id.ok_btn) goto L13;
        this.i.q8(this.h);
        return;
    L13:
        if (r1 != null) goto L16;
    L18:
        boolean r3 = false;
        if (r1 == null) goto L25;
        if (r1.intValue() != R.id.ll_one) goto L25;
    L23:
        boolean r2 = true;
    L31:
        if (r2 == false) goto L34;
    L32:
        r3 = true;
    L39:
        if (r3 == false) goto L46;
        if (r7 == null) goto L42;
        r0 = Integer.valueOf(r7.getId());
    L42:
        s3(r0);
        return;
    L46:
        return;
    L34:
        if (r1 == null) goto L39;
        if (r1.intValue() != R.id.ll_three) goto L39;
    L25:
        if (r1 != null) goto L28;
    L30:
        r2 = false;
        goto L31
    L28:
        if (r1.intValue() != R.id.ll_two) goto L30;
    L16:
        if (r1.intValue() != R.id.img_challenge_question) goto L18;
        this.i.p5();
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void t3(@NotNull List<Integer> r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "list");
        this.h = String.valueOf(r8);
        int r0 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L30;
        if (r2 >= this.g.size()) goto L35;
        if (r7.get(r2).intValue() != r8) goto L29;
        Integer r3 = this.g.get(r2);
        if (r3 == null) goto L17;
        if (r3.intValue() != R.id.tv_one) goto L17;
        int r4 = R.id.ll_one;
    L15:
        this.f = r4;
    L28:
        s3(Integer.valueOf(this.f));
    L17:
        if (r3 == null) goto L23;
        if (r3.intValue() != R.id.tv_two) goto L23;
        r4 = R.id.ll_two;
    L23:
        if (r3 == null) goto L28;
        if (r3.intValue() != R.id.tv_three) goto L28;
        r4 = R.id.ll_three;
    L29:
        Integer r5 = this.g.get(r2);
        Intrinsics.checkNotNullExpressionValue(r5, "viewList[i]");
        YYTextView r6 = (YYTextView) findViewById(r5.intValue());
        r6.setText(String.valueOf(r7.get(r2).intValue()));
        r6.setVisibility(0);
        r2 = r2 + 1;
        goto L3
    L35:
        return;
    }
}
