package com.yy.hiyo.channel.plugins.radio.sticker;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.channel.plugins.radio.databinding.p;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.omega.api.stickies.ErrCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    public static final a n = null;

    @Nullable
    private com.yy.hiyo.pk.base.ui.dialog.c d;
    private float f;
    private float g;

    @NotNull
    private com.yy.hiyo.channel.plugins.radio.sticker.callback.d h;

    @NotNull
    private String i;
    private int j;

    @NotNull
    private com.yy.hiyo.channel.plugins.radio.sticker.base.a k;
    private boolean l;

    @NotNull
    private final p m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.radio.sticker.callback.a {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.a
        public void a(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r3) {
            Intrinsics.checkNotNullParameter(r3, "sticker");
            d.s3(this.a).c.setText(r3.b());
            d.u3(this.a, r3.b());
            this.a.getInfo().g(r3.b());
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.a
        public void onError(int r2) {
            if (r2 != ErrCode.TABOO_TEXT.getValue()) goto L6;
            ToastUtils.l(this.a.getContext(), R.string.toast_save_sticker_failed);
            return;
        }
    }

    public static final class c implements com.yy.hiyo.pk.base.ui.dialog.a {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.pk.base.ui.dialog.a
        public void a(@NotNull String r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.MessageBody.MSG);
            com.yy.hiyo.pk.base.ui.dialog.c r3 = d.t3(this.a);
            if (r3 == null) goto L5;
            r3.dismiss();
        L5:
            this.a.z3(r1);
        }
    }

    static {
        n = new a(null);
    }

    public d(@NotNull Context r5, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r6, boolean r7, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.callback.d r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "stickerInfo");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r5);
        this.i = "";
        this.j = w0.d(6.0f);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        p r10 = p.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…ckerViewBinding::inflate)");
        this.m = r10;
        setInfo(r6);
        this.l = r7;
        this.h = r8;
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r11 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = p.c(r11, this, true);
        goto L7
    }

    private final void C3() {
        if (this.d != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        this.d = new com.yy.hiyo.pk.base.ui.dialog.c(r1, new c(this));
        this.i = this.k.b();
    L5:
        com.yy.hiyo.pk.base.ui.dialog.c r0 = this.d;
        if (r0 == null) goto L8;
        r0.I(131072, this.i);
    L8:
        com.yy.hiyo.pk.base.ui.dialog.c r2 = this.d;
        if (r2 == null) goto L12;
        r2.show();
        return;
    }

    private final void D3() {
        if (this.l == false) goto L5;
        double r3 = ((double) a1.f().m()) * 0.417d;
    L6:
        int r0 = (int) r3;
        setLayoutParams(new ConstraintLayout.LayoutParams(r0, r0 / 3));
        if (this.l == false) goto L9;
        float r1 = 1.0f;
    L10:
        this.m.c.setAutoSizeTextTypeUniformWithConfiguration((int) (9 * r1), (int) (12 * r1), 1, 1);
        return;
    L9:
        r1 = 0.8f;
        goto L10
    L5:
        r3 = (((double) a1.f().m()) * 0.417d) * 0.8d;
        goto L6
    }

    private final void H3() {
        if (this.k.c() != 1) goto L5;
        g.R(this.m.b, this.k.f(), R.drawable.icon_sticker_inner);
    L6:
        ViewGroup.LayoutParams r0 = this.m.c.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
        int r2 = this.k.a();
        if (r2 == 0) goto L11;
        if (r2 != 1) goto L13;
        float r3 = 0.786f;
    L12:
        r1.z = r3;
    L13:
        setText(this.k.b());
        setPos(this.k.d());
        return;
    L11:
        r3 = 0.5f;
        goto L12
    L5:
        g.Q(this.m.b, this.k.f());
        goto L6
    }

    private final void J3() {
        String r0 = String.valueOf(w0.k((int) getTranslationX())) + "_" + String.valueOf(w0.k((int) getTranslationY()));
        Intrinsics.checkNotNullExpressionValue(r0, "StringBuilder(xDp.toStri…Dp.toString()).toString()");
        this.k.h(r0);
    }

    public static /* synthetic */ void r3(d r0, View r1) {
        y3(r0, r1);
    }

    public static final /* synthetic */ p s3(d r0) {
        return r0.m;
    }

    private final void setPos(String r10) {
        if (TextUtils.isEmpty(r10) == false) goto L6;
        List r0 = h.J0("25_150", new String[]{"_"}, false, 0, 6, null);
    L9:
        this.k.h(r10);
        setTranslationX(w0.d(p1.U((String) r0.get(0))));
        setTranslationY(w0.d(p1.U((String) r0.get(1))));
        return;
    L6:
        if (h.U(r10, "_", false, 2, null) == false) goto L8;
        r0 = h.J0(r10, new String[]{"_"}, false, 0, 6, null);
        goto L9
    L8:
        r0 = h.J0(r10, new String[]{"-"}, false, 0, 6, null);
        goto L9
    }

    public static final /* synthetic */ com.yy.hiyo.pk.base.ui.dialog.c t3(d r0) {
        return r0.d;
    }

    public static final /* synthetic */ void u3(d r0, String r1) {
        r0.i = r1;
    }

    private final void w3() {
        D3();
        this.m.c.setOnClickListener(new com.yy.hiyo.channel.plugins.radio.sticker.c(this));
    }

    private static final void y3(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.h.E() == false) goto L6;
        r0.C3();
        f.a.H0(r0.k.c());
        return;
    }

    public final void B3() {
        setPos("25_150");
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r3) {
        getParent().getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(r3);
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.radio.sticker.base.a getInfo() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent r7) {
        if (r7 == null) goto L4;
        Integer r0 = Integer.valueOf(r7.getAction());
    L5:
        if (r0 == null) goto L11;
        if (r0.intValue() != 0) goto L11;
        this.f = r7.getX();
        this.g = r7.getY();
    L21:
        return super.onInterceptTouchEvent(r7);
    L11:
        if (r0 == null) goto L21;
        if (r0.intValue() != 2) goto L21;
        if (((int) Math.sqrt(Math.pow(r7.getX() - this.f, 2.0d) + Math.pow(r7.getY() - this.g, 2.0d))) <= this.j) goto L18;
        return true;
    L18:
        return false;
    L4:
        r0 = null;
        goto L5
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r7) {
        if (this.h.E() == false) goto L48;
        int[] r0 = this.h.getLimit();
        if (r7 == null) goto L7;
        Integer r2 = Integer.valueOf(r7.getAction());
    L8:
        if (r2 != null) goto L11;
    L13:
        boolean r4 = false;
        if (r2 != null) goto L17;
    L35:
        if (r2 == null) goto L41;
        if (r2.intValue() != 1) goto L41;
    L39:
        r4 = true;
    L46:
        if (r4 == false) goto L48;
        J3();
        this.h.g1(this.k);
        f.a.D(this.k.c());
    L41:
        if (r2 == null) goto L46;
        if (r2.intValue() != 3) goto L46;
    L17:
        if (r2.intValue() != 2) goto L35;
        float r3 = getX() + (r7.getX() - this.f);
        float r5 = getY() + (r7.getY() - this.g);
        if (e0.f() == false) goto L26;
        if ((getHeight() + r5) < r0[1]) goto L31;
        if (r3 > r0[0]) goto L31;
    L29:
        r4 = true;
    L31:
        if (this.l == true) goto L33;
        if (r4 == false) goto L33;
    L34:
        this.h.Z2(this.k);
    L33:
        setTranslationX(r3);
        setTranslationY(r5);
        J3();
        goto L34
    L26:
        if ((getHeight() + r5) < r0[1]) goto L31;
        if ((getWidth() + r3) < r0[0]) goto L31;
    L11:
        if (r2.intValue() != 0) goto L13;
        this.f = r7.getX();
        this.g = r7.getY();
        goto L48
    L7:
        r2 = null;
    L48:
        return true;
    }

    public final void setInfo(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.k = r2;
        H3();
    }

    public final void setText(@Nullable String r2) {
        YYTextView r0 = this.m.c;
        if (r2 != null) goto L6;
        r2 = "";
    L6:
        r0.setText(r2);
    }

    public final void v3(boolean r1) {
        this.l = r1;
        D3();
    }

    public final void z3(@Nullable String r10) {
        int r1 = this.k.c();
        String r2 = this.k.f();
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        com.yy.hiyo.channel.plugins.radio.sticker.base.a r8 = new com.yy.hiyo.channel.plugins.radio.sticker.base.a(r1, r2, r10, this.k.d(), this.k.a(), this.k.e());
        this.h.k0(r8, new b(this));
    }
}
