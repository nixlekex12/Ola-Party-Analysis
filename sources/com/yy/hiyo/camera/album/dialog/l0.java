package com.yy.hiyo.camera.album.dialog;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class l0 {

    @NotNull
    private final BaseSimpleActivity a;

    @NotNull
    private final Function1<String, Unit> b;

    @NotNull
    private final com.yy.hiyo.camera.databinding.k c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    @NotNull
    private androidx.appcompat.app.b h;

    @NotNull
    private RadioGroup i;
    private int j;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(@NotNull BaseSimpleActivity r12, @NotNull String r13, @NotNull Function1<? super String, Unit> r14) {
        Intrinsics.checkNotNullParameter(r12, "activity");
        Intrinsics.checkNotNullParameter(r13, "currPath");
        Intrinsics.checkNotNullParameter(r14, "callback");
        this.a = r12;
        this.b = r14;
        LayoutInflater r15 = LayoutInflater.from(r12);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r15, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.k r16 = com.yy.hiyo.camera.databinding.k.c(r15);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r16, "bindingInflate(activity,…dioGroupBinding::inflate)");
        this.c = r16;
        this.d = 1;
        this.e = 2;
        this.f = 3;
        this.g = 4;
        LayoutInflater r3 = LayoutInflater.from(this.a);
        Resources r4 = this.a.getResources();
        RadioGroup.LayoutParams r5 = new RadioGroup.LayoutParams(-1, -2);
        RadioGroup r6 = r16.b;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.dialogRadioGroup");
        this.i = r6;
        String r17 = com.yy.hiyo.camera.album.extensions.c0.d(r13, this.a);
        View r8 = r3.inflate(R.layout.radio_button, null);
        Intrinsics.f(r8, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton r9 = (RadioButton) r8;
        r9.setId(1);
        r9.setText(r4.getString(R.string.internal));
        Context r18 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r18, "context");
        r9.setChecked(Intrinsics.c(r17, ContextKt.v(r18)));
        r9.setOnClickListener(new h0(this));
        if (r9.isChecked() == false) goto L10;
        this.j = r9.getId();
    L10:
        this.i.addView(r9, r5);
        if (Context_storageKt.m(this.a) == false) goto L17;
        View r19 = r3.inflate(R.layout.radio_button, null);
        Intrinsics.f(r19, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton r110 = (RadioButton) r19;
        r110.setId(2);
        r110.setText(r4.getString(R.string.sd_card));
        Context r0 = r110.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        r110.setChecked(Intrinsics.c(r17, ContextKt.N(r0)));
        r110.setOnClickListener(new i0(this));
        if (r110.isChecked() == false) goto L15;
        this.j = r110.getId();
    L15:
        this.i.addView(r110, r5);
    L17:
        if (Context_storageKt.n(this.a) == false) goto L22;
        View r111 = r3.inflate(R.layout.radio_button, null);
        Intrinsics.f(r111, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton r112 = (RadioButton) r111;
        r112.setId(3);
        r112.setText(r4.getString(R.string.usb));
        Context r1 = r112.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        r112.setChecked(Intrinsics.c(r17, ContextKt.F(r1)));
        r112.setOnClickListener(new j0(this));
        if (r112.isChecked() == false) goto L21;
        this.j = r112.getId();
    L21:
        this.i.addView(r112, r5);
    L22:
        View r113 = r3.inflate(R.layout.radio_button, null);
        Intrinsics.f(r113, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton r114 = (RadioButton) r113;
        r114.setId(4);
        r114.setText(r4.getString(R.string.root));
        r114.setChecked(Intrinsics.c(r17, "/"));
        r114.setOnClickListener(new k0(this));
        if (r114.isChecked() == false) goto L25;
        this.j = r114.getId();
    L25:
        this.i.addView(r114, r5);
        androidx.appcompat.app.b r115 = new androidx.appcompat.app.b.a(this.a).create();
        Intrinsics.checkNotNullExpressionValue(r115, "Builder(activity)\n            .create()");
        BaseSimpleActivity r2 = this.a;
        YYScrollView r7 = r16.b();
        Intrinsics.checkNotNullExpressionValue(r7, "binding.root");
        ActivityKt.V(r2, r7, r115, R.string.select_storage, null, null, 24, null);
        this.h = r115;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r12, e);
        LayoutInflater r116 = LayoutInflater.from(r12);
        Intrinsics.checkNotNullExpressionValue(r116, "from(context)");
        r16 = com.yy.hiyo.camera.databinding.k.c(r116);
        goto L7
    }

    public static /* synthetic */ void a(l0 r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(l0 r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void c(l0 r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void d(l0 r0, View r1) {
        h(r0, r1);
    }

    private final void e() {
        this.h.dismiss();
        this.b.invoke(ContextKt.v(this.a));
    }

    private static final void f(l0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e();
    }

    private static final void g(l0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l();
    }

    private static final void h(l0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j();
    }

    private static final void i(l0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k();
    }

    private final void j() {
        if (ContextKt.l(this.a).m().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L22;
        String[] r1 = Context_storageKt.l(this.a);
        int r3 = r1.length;
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L19;
        String r6 = r1[r4];
        if (Intrinsics.c(kotlin.text.h.h1(r6, new char[]{'/'}), ContextKt.v(this.a)) == false) goto L13;
    L15:
        boolean r7 = false;
    L16:
        if (r7 == true) goto L20;
        r4 = r4 + 1;
    L20:
        if (r6 == null) goto L22;
        ContextKt.l(this.a).F(kotlin.text.h.h1(r6, new char[]{'/'}));
        goto L22
    L13:
        if (Intrinsics.c(kotlin.text.h.h1(r6, new char[]{'/'}), ContextKt.N(this.a)) == true) goto L15;
        r7 = true;
        goto L16
    L19:
        r6 = null;
    L22:
        this.h.dismiss();
        this.b.invoke(ContextKt.F(this.a));
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void k() {
        this.h.dismiss();
        this.b.invoke("/");
    }

    private final void l() {
        this.h.dismiss();
        this.b.invoke(ContextKt.N(this.a));
    }
}
