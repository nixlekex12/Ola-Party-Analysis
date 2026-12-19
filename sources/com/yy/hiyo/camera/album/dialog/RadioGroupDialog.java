package com.yy.hiyo.camera.album.dialog;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class RadioGroupDialog {

    @NotNull
    private final Activity a;

    @NotNull
    private final ArrayList<com.yy.hiyo.camera.album.models.c> b;
    private final int c;
    private final int d;

    @Nullable
    private final Function0<Unit> e;

    @NotNull
    private final Function1<Object, Unit> f;

    @NotNull
    private final com.yy.hiyo.camera.databinding.k g;

    @NotNull
    private final androidx.appcompat.app.b h;
    private boolean i;
    private int j;

    public RadioGroupDialog(@NotNull Activity r9, @NotNull ArrayList<com.yy.hiyo.camera.album.models.c> r10, int r11, int r12, boolean r13, @Nullable Function0<Unit> r14, @NotNull Function1<Object, Unit> r15) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "items");
        Intrinsics.checkNotNullParameter(r15, "callback");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        this.d = r12;
        this.e = r14;
        this.f = r15;
        LayoutInflater r16 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.k r17 = com.yy.hiyo.camera.databinding.k.c(r16);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r17, "bindingInflate(activity,…dioGroupBinding::inflate)");
        this.g = r17;
        this.j = -1;
        RadioGroup r18 = r17.b;
        int r19 = this.b.size();
        final int r110 = 0;
    L8:
        boolean r111 = true;
        if (r110 >= r19) goto L18;
        View r0 = this.a.getLayoutInflater().inflate(R.layout.radio_button, null);
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton r1 = (RadioButton) r0;
        r1.setText(this.b.get(r110).b());
        if (this.b.get(r110).a() == this.c) goto L14;
        r111 = false;
    L14:
        r1.setChecked(r111);
        r1.setId(r110);
        r1.setOnClickListener(new s(this, r110));
        if (this.b.get(r110).a() != this.c) goto L17;
        this.j = r110;
    L17:
        r18.addView(r1, new RadioGroup.LayoutParams(-1, -2));
        r110 = r110 + 1;
        goto L8
    L18:
        androidx.appcompat.app.b.a r20 = new androidx.appcompat.app.b.a(this.a).setOnCancelListener(new t(this));
        if (this.j == (-1)) goto L22;
        if (r13 == false) goto L22;
        r20.setPositiveButton(R.string.ok, new u(this));
    L22:
        androidx.appcompat.app.b r21 = r20.create();
        Intrinsics.checkNotNullExpressionValue(r21, "builder.create()");
        Activity r2 = this.a;
        YYScrollView r3 = this.g.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        ActivityKt.V(r2, r3, r21, this.d, null, null, 24, null);
        this.h = r21;
        if (this.j == (-1)) goto L25;
        final YYScrollView r22 = this.g.b();
        Intrinsics.checkNotNullExpressionValue(r22, "_init_$lambda$6");
        com.yy.hiyo.camera.album.extensions.e0.g(r22, new RadioGroupDialog$4$1(r22, this));
    L25:
        this.i = true;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r23 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        r17 = com.yy.hiyo.camera.databinding.k.c(r23);
        goto L7
    }

    public /* synthetic */ RadioGroupDialog(Activity r10, ArrayList r11, int r12, int r13, boolean r14, Function0 r15, Function1 r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 4) == 0) goto L5;
        int r4 = -1;
    L7:
        if ((r17 & 8) == 0) goto L9;
        int r5 = 0;
    L11:
        if ((r17 & 16) == 0) goto L13;
        boolean r6 = false;
    L15:
        if ((r17 & 32) == 0) goto L17;
        Function0 r7 = null;
    L18:
        this(r10, r11, r4, r5, r6, r7, r16);
        return;
    L17:
        r7 = r15;
        goto L18
    L13:
        r6 = r14;
        goto L15
    L9:
        r5 = r13;
        goto L11
    L5:
        r4 = r12;
        goto L7
    }

    public static /* synthetic */ void a(RadioGroupDialog r0, int r1, View r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void b(RadioGroupDialog r0, DialogInterface r1, int r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void c(RadioGroupDialog r0, DialogInterface r1) {
        d(r0, r1);
    }

    private static final void d(RadioGroupDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.e;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private static final void e(RadioGroupDialog r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h(r0.j);
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.k f(RadioGroupDialog r0) {
        return r0.g;
    }

    public static final /* synthetic */ int g(RadioGroupDialog r0) {
        return r0.j;
    }

    private final void h(int r3) {
        if (this.i == false) goto L6;
        this.f.invoke(this.b.get(r3).c());
        this.h.dismiss();
        return;
    }

    private static final void i(RadioGroupDialog r0, int r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h(r1);
    }
}
