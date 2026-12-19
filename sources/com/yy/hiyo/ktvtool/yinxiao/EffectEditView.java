package com.yy.hiyo.ktvtool.yinxiao;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.SwitchButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IndexedValue;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class EffectEditView extends YYLinearLayout {

    @NotNull
    public static final d f = null;

    @NotNull
    private static final g g = null;

    @NotNull
    private static final g h = null;

    @NotNull
    private static final g i = null;

    @NotNull
    private final ArrayList<f> a;

    @Nullable
    private h b;

    @Nullable
    private Number[] c;
    private boolean d;

    public static final class a implements g {
        a() {
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.g
        @NotNull
        public String a(@NotNull Number r5) {
            Intrinsics.checkNotNullParameter(r5, "value");
            d0 r0 = d0.a;
            StringBuilder r1 = new StringBuilder();
            if (r5.floatValue() <= 0.0f) goto L5;
            String r2 = "+";
        L6:
            r1.append(r2);
            r1.append(" %.1f");
            String r6 = String.format(r1.toString(), Arrays.copyOf(new Object[]{Float.valueOf(r5.floatValue())}, 1));
            Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
            return r6;
        L5:
            r2 = "";
            goto L6
        }
    }

    public static final class b implements g {
        b() {
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.g
        @NotNull
        public String a(@NotNull Number r5) {
            Intrinsics.checkNotNullParameter(r5, "value");
            d0 r0 = d0.a;
            StringBuilder r1 = new StringBuilder();
            if (r5.floatValue() <= 0.0f) goto L5;
            String r2 = "+";
        L6:
            r1.append(r2);
            r1.append(" %.2f");
            String r6 = String.format(r1.toString(), Arrays.copyOf(new Object[]{Float.valueOf(r5.floatValue())}, 1));
            Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
            return r6;
        L5:
            r2 = "";
            goto L6
        }
    }

    public static final class c implements g {
        c() {
        }

        @Override // com.yy.hiyo.ktvtool.yinxiao.EffectEditView.g
        @NotNull
        public String a(@NotNull Number r3) {
            Intrinsics.checkNotNullParameter(r3, "value");
            StringBuilder r0 = new StringBuilder();
            if (r3.intValue() <= 0) goto L5;
            String r1 = "+";
        L6:
            r0.append(r1);
            r0.append(' ');
            r0.append(r3.intValue());
            return r0.toString();
        L5:
            r1 = "";
            goto L6
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final g a() {
            return EffectEditView.u();
        }

        @NotNull
        public final g b() {
            return EffectEditView.z();
        }

        @NotNull
        public final g c() {
            return EffectEditView.A();
        }
    }

    public static final class e implements View.OnTouchListener {

        @NotNull
        private final Function0<Boolean> a;
        private long b;

        @NotNull
        private final Handler c;

        @NotNull
        private final Runnable d;

        public e(@NotNull Function0<Boolean> r3) {
            Intrinsics.checkNotNullParameter(r3, "operate");
            this.a = r3;
            this.b = 200;
            this.c = new Handler(Looper.getMainLooper());
            this.d = new com.yy.hiyo.ktvtool.yinxiao.b(this);
        }

        public static /* synthetic */ void a(e r0) {
            b(r0);
        }

        private static final void b(e r5) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            r5.a.invoke();
            long r0 = r5.b;
            if (r0 <= 40) goto L5;
            r5.b = r0 - ((long) 20);
        L5:
            r5.c();
        }

        private final void c() {
            this.c.postDelayed(this.d, this.b);
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@NotNull View r5, @NotNull MotionEvent r6) {
            Intrinsics.checkNotNullParameter(r5, "v");
            Intrinsics.checkNotNullParameter(r6, "event");
            if (r6.getAction() != 0) goto L6;
            this.b = 200;
            c();
        L10:
            return true;
        L6:
            if (r6.getAction() != 3) goto L8;
        L9:
            this.c.removeCallbacks(this.d);
            this.a.invoke();
            this.b = 200;
            goto L10
        L8:
            if (r6.getAction() != 1) goto L10;
            goto L9
        }
    }

    public static final class f {

        @NotNull
        private final Number a;

        @NotNull
        private final Number b;
        private final int c;

        @NotNull
        private final String d;
        private final boolean e;

        @NotNull
        private Number f;

        @NotNull
        private final g g;

        public f(@NotNull Number r2, @NotNull Number r3, int r4, @NotNull String r5, boolean r6, @NotNull Number r7, @NotNull g r8) {
            Intrinsics.checkNotNullParameter(r2, "maxVal");
            Intrinsics.checkNotNullParameter(r3, "minVal");
            Intrinsics.checkNotNullParameter(r5, "name");
            Intrinsics.checkNotNullParameter(r7, "value");
            Intrinsics.checkNotNullParameter(r8, "translator");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        public /* synthetic */ f(Number r11, Number r12, int r13, String r14, boolean r15, Number r16, g r17, int r18, DefaultConstructorMarker r19) {
            if ((r18 & 4) == 0) goto L5;
            int r5 = 1;
        L7:
            if ((r18 & 16) == 0) goto L9;
            boolean r7 = true;
        L11:
            if ((r18 & 32) == 0) goto L13;
            Number r8 = 0;
        L15:
            if ((r18 & 64) == 0) goto L23;
            if (r5 != 1) goto L18;
            g r0 = EffectEditView.f.c();
        L22:
            g r9 = r0;
        L24:
            this(r11, r12, r5, r14, r7, r8, r9);
            return;
        L18:
            if (r5 == 10) goto L20;
            r0 = EffectEditView.f.b();
            goto L22
        L20:
            r0 = EffectEditView.f.a();
            goto L22
        L23:
            r9 = r17;
            goto L24
        L13:
            r8 = r16;
            goto L15
        L9:
            r7 = r15;
            goto L11
        L5:
            r5 = r13;
            goto L7
        }

        public final boolean a() {
            return this.e;
        }

        @NotNull
        public final Number b() {
            return this.a;
        }

        @NotNull
        public final Number c() {
            return this.b;
        }

        @NotNull
        public final String d() {
            return this.d;
        }

        public final int e() {
            return this.c;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof f) == true) goto L8;
            return false;
        L8:
            f r6 = (f) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L21;
            return false;
        L21:
            if (this.e == r6.e) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r6.f) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.g, r6.g) == true) goto L29;
            return false;
        L29:
            return true;
        }

        @NotNull
        public final g f() {
            return this.g;
        }

        @NotNull
        public final Number g() {
            return this.f;
        }

        public final void h(@NotNull Number r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.f = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v6, types: [int] */
        public int hashCode() {
            int r0 = ((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31;
            boolean r1 = this.e;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return ((((r0 + r2) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
        }

        @NotNull
        public String toString() {
            return "EffectCellConfig: " + this.d + '(' + this.b + ',' + this.a + ") -> " + this.f;
        }
    }

    public interface g {
        @NotNull
        String a(@NotNull Number r1);
    }

    public interface h {
        void a(boolean r1, @NotNull Number[] r2);
    }

    public static final class i implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ f a;
        final /* synthetic */ EffectEditView b;
        final /* synthetic */ View c;
        final /* synthetic */ TextView d;

        i(f r1, EffectEditView r2, View r3, TextView r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(@Nullable SeekBar r3, int r4, boolean r5) {
            float r6 = (r4 / this.a.e()) + this.a.c().floatValue();
            EffectEditView r7 = this.b;
            View r8 = this.c;
            Intrinsics.checkNotNullExpressionValue(r8, "cellView");
            int r9 = EffectEditView.s(r7, r8) - 1;
            if (r9 >= 0) goto L5;
            return;
        L5:
            this.d.setText(this.a.f().a(Float.valueOf(r6)));
            Number[] r10 = this.b.getMValues();
            Intrinsics.e(r10);
            r10[r9] = Float.valueOf(r6);
            this.a.h(Float.valueOf(r6));
            m.l("EffectEditView", "Cell Value Changed " + this.a, new Object[0]);
            h r11 = this.b.getMListener();
            if (r11 == null) goto L9;
            boolean r12 = this.b.getMIsEnable();
            Number[] r13 = this.b.getMValues();
            Intrinsics.e(r13);
            r11.a(r12, r13);
            return;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(@Nullable SeekBar r1) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(@Nullable SeekBar r1) {
        }
    }

    static {
        f = new d(null);
        g = new b();
        h = new a();
        i = new c();
    }

    public EffectEditView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.a = new ArrayList();
        this.d = true;
    }

    public static final /* synthetic */ g A() {
        return i;
    }

    private static final void D(EffectEditView r4, SwitchButton r5, boolean r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.d = r6;
        h r8 = r4.b;
        if (r8 == null) goto L8;
        Number[] r0 = r4.c;
        if (r0 != null) goto L7;
        r0 = new Number[0];
    L7:
        r8.a(r6, r0);
    L8:
        int r9 = r4.getChildCount();
        int r1 = 1;
    L9:
        if (r1 >= r9) goto L17;
        if (r4.d == true) goto L13;
    L15:
        boolean r2 = false;
    L16:
        r4.getChildAt(r1).findViewById(R.id.cellSeekbar).setEnabled(r2);
        r4.getChildAt(r1).findViewById(R.id.btnSeekbarDown).setEnabled(r2);
        r4.getChildAt(r1).findViewById(R.id.btnSeekbarUp).setEnabled(r2);
        r1 = r1 + 1;
        goto L9
    L13:
        if (r4.a.get(r1 - 1).a() == false) goto L15;
        r2 = true;
        goto L16
    }

    private final int E(View r4) {
        int r0 = getChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (Intrinsics.c(r4, getChildAt(r1)) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return -1;
    }

    private final void F(f r8) {
        boolean r1 = false;
        m.l("EffectEditView", "AddCell " + r8, new Object[0]);
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.effect_cell_view_channel, this, false);
        ((TextView) r0.findViewById(R.id.cellName)).setText(r8.d());
        TextView r2 = (TextView) r0.findViewById(R.id.cellValue);
        r2.setText(r8.f().a(r8.g()));
        final SeekBar r3 = (SeekBar) r0.findViewById(R.id.cellSeekbar);
        r3.setMax((int) ((r8.b().floatValue() - r8.c().floatValue()) * r8.e()));
        r3.setProgress((int) ((r8.g().floatValue() - r8.c().floatValue()) * r8.e()));
        if (this.d == true) goto L5;
    L7:
        boolean r4 = false;
    L8:
        r3.setEnabled(r4);
        r3.setOnSeekBarChangeListener(new i(r8, this, r0, r2));
        TextView r5 = (TextView) r0.findViewById(R.id.btnSeekbarDown);
        if (this.d == true) goto L11;
    L13:
        boolean r6 = false;
    L14:
        r5.setEnabled(r6);
        r5.setOnTouchListener(new e(new EffectEditView$performAddCell$2(r3)));
        TextView r7 = (TextView) r0.findViewById(R.id.btnSeekbarUp);
        if (this.d == true) goto L17;
    L19:
        r7.setEnabled(r1);
        r7.setOnTouchListener(new e(new EffectEditView$performAddCell$3(r3)));
        addView(r0, new ViewGroup.LayoutParams(-1, -2));
        return;
    L17:
        if (r8.a() == false) goto L19;
        r1 = true;
        goto L19
    L11:
        if (r8.a() == false) goto L13;
        r6 = true;
        goto L14
    L5:
        if (r8.a() == false) goto L7;
        r4 = true;
        goto L8
    }

    public static /* synthetic */ void r(EffectEditView r0, SwitchButton r1, boolean r2, boolean r3) {
        D(r0, r1, r2, r3);
    }

    public static final /* synthetic */ int s(EffectEditView r0, View r1) {
        return r0.E(r1);
    }

    public static final /* synthetic */ g u() {
        return h;
    }

    public static final /* synthetic */ g z() {
        return g;
    }

    public final void B(@NotNull List<f> r5) {
        Intrinsics.checkNotNullParameter(r5, "cells");
        this.a.clear();
        this.a.addAll(r5);
        int r6 = r5.size();
        Number[] r0 = new Number[r6];
        int r2 = 0;
    L3:
        if (r2 >= r6) goto L5;
        r0[r2] = 0;
        r2 = r2 + 1;
        goto L3
    L5:
        this.c = r0;
        Iterator r7 = r.a1(this.a).iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        IndexedValue r1 = (IndexedValue) r7.next();
        Number[] r3 = this.c;
        Intrinsics.e(r3);
        r3[r1.a()] = ((f) r1.b()).g();
        F((f) r1.b());
        goto L7
    }

    public final void C(@NotNull String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "name");
        YYLinearLayout r0 = new YYLinearLayout(getContext());
        YYTextView r1 = new YYTextView(getContext());
        SwitchButton r2 = new SwitchButton(getContext());
        r0.setGravity(16);
        r1.setTextSize(22.0f);
        r1.setTextColor(Color.parseColor("#000000"));
        r1.setText(r5);
        r2.setChecked(r6);
        this.d = r6;
        r2.setOnCheckedChangeListener(new com.yy.hiyo.ktvtool.yinxiao.a(this));
        r0.addView(r1);
        r0.addView(r2);
        addView(r0, new ViewGroup.LayoutParams(-2, -2));
    }

    public final boolean getMIsEnable() {
        return this.d;
    }

    @Nullable
    public final h getMListener() {
        return this.b;
    }

    @Nullable
    public final Number[] getMValues() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMIsEnable(boolean r1) {
        this.d = r1;
    }

    public final void setMListener(@Nullable h r1) {
        this.b = r1;
    }

    public final void setMValues(@Nullable Number[] r1) {
        this.c = r1;
    }
}
