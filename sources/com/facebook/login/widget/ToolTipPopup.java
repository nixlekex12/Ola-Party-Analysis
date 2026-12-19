package com.facebook.login.widget;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.live.party.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ToolTipPopup {

    @NotNull
    public static final a i = null;

    @NotNull
    private final String a;

    @NotNull
    private final WeakReference<View> b;

    @NotNull
    private final Context c;

    @Nullable
    private b d;

    @Nullable
    private PopupWindow e;

    @NotNull
    private Style f;
    private long g;

    @NotNull
    private final ViewTreeObserver.OnScrollChangedListener h;

    @Metadata
    public static final enum Style extends Enum<Style> {
        private static final /* synthetic */ Style[] $VALUES = null;
        public static final Style BLACK = null;
        public static final Style BLUE = null;

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{BLUE, BLACK};
        }

        static {
            BLUE = new Style("BLUE", 0);
            BLACK = new Style("BLACK", 1);
            $VALUES = $values();
        }

        private Style(String r1, int r2) {
            super(r1, r2);
        }

        public static Style valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Style) Enum.valueOf(Style.class, r1);
        }

        public static Style[] values() {
            Style[] r0 = $VALUES;
            return (Style[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private final class b extends FrameLayout {

        @NotNull
        private final ImageView a;

        @NotNull
        private final ImageView b;

        @NotNull
        private final View c;

        @NotNull
        private final ImageView d;
        final /* synthetic */ ToolTipPopup f;

        public b(@NotNull ToolTipPopup r2, Context r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "context");
            this.f = r2;
            super(r3);
            LayoutInflater.from(r3).inflate(R.layout.com_facebook_tooltip_bubble, this);
            View r4 = findViewById(R.id.com_facebook_tooltip_bubble_view_top_pointer);
            if (r4 == null) goto L15;
            this.a = (ImageView) r4;
            View r5 = findViewById(R.id.com_facebook_tooltip_bubble_view_bottom_pointer);
            if (r5 == null) goto L13;
            this.b = (ImageView) r5;
            View r6 = findViewById(R.id.com_facebook_body_frame);
            Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.com_facebook_body_frame)");
            this.c = r6;
            View r7 = findViewById(R.id.com_facebook_button_xout);
            if (r7 == null) goto L11;
            this.d = (ImageView) r7;
            return;
        L11:
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        L13:
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        L15:
            throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
        }

        @NotNull
        public final View a() {
            return this.c;
        }

        @NotNull
        public final ImageView b() {
            return this.b;
        }

        @NotNull
        public final ImageView c() {
            return this.a;
        }

        @NotNull
        public final ImageView d() {
            return this.d;
        }

        public final void e() {
            this.a.setVisibility(4);
            this.b.setVisibility(0);
        }

        public final void f() {
            this.a.setVisibility(0);
            this.b.setVisibility(4);
        }
    }

    static {
        i = new a(null);
    }

    public ToolTipPopup(@NotNull String r2, @NotNull View r3) {
        Intrinsics.checkNotNullParameter(r2, "text");
        Intrinsics.checkNotNullParameter(r3, "anchor");
        this.a = r2;
        this.b = new WeakReference(r3);
        Context r4 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "anchor.context");
        this.c = r4;
        this.f = Style.BLUE;
        this.g = 6000;
        this.h = new h(this);
    }

    public static /* synthetic */ void a(ToolTipPopup r0) {
        f(r0);
    }

    public static /* synthetic */ void b(ToolTipPopup r0) {
        j(r0);
    }

    public static /* synthetic */ void c(ToolTipPopup r0, View r1) {
        k(r0, r1);
    }

    private final void e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        l();     // Catch: Throwable -> L13
        View r0 = this.b.get();     // Catch: Throwable -> L13
        if (r0 == null) goto L18;
        ViewTreeObserver r1 = r0.getViewTreeObserver();     // Catch: Throwable -> L13
        if (r1 == null) goto L19;
        r1.addOnScrollChangedListener(this.h);     // Catch: Throwable -> L13
        return;
    L19:
        return;
    L18:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private static final void f(ToolTipPopup r3) {
        if (com.facebook.internal.instrument.crashshield.a.d(ToolTipPopup.class) == false) goto L26;
        return;
    L26:
        Intrinsics.checkNotNullParameter(r3, "this$0");     // Catch: Throwable -> L23
        if (r3.b.get() == null) goto L27;
        PopupWindow r1 = r3.e;     // Catch: Throwable -> L23
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.isShowing() == true) goto L13;
        return;
    L13:
        if (r1.isAboveAnchor() == false) goto L18;
        b r4 = r3.d;     // Catch: Throwable -> L23
        if (r4 == null) goto L30;
        r4.e();     // Catch: Throwable -> L23
        return;
    L30:
        return;
    L18:
        b r5 = r3.d;     // Catch: Throwable -> L23
        if (r5 == null) goto L32;
        r5.f();     // Catch: Throwable -> L23
        return;
    L32:
        return;
    L27:
        return;
    L23:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ToolTipPopup.class);
    }

    private static final void j(ToolTipPopup r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(ToolTipPopup.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "this$0");     // Catch: Throwable -> L7
        r2.d();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ToolTipPopup.class);
    }

    private static final void k(ToolTipPopup r1, View r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(ToolTipPopup.class) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r1, "this$0");     // Catch: Throwable -> L7
        r1.d();     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, ToolTipPopup.class);
    }

    private final void l() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L16;
        return;
    L16:
        View r0 = this.b.get();     // Catch: Throwable -> L13
        if (r0 == null) goto L18;
        ViewTreeObserver r1 = r0.getViewTreeObserver();     // Catch: Throwable -> L13
        if (r1 == null) goto L19;
        r1.removeOnScrollChangedListener(this.h);     // Catch: Throwable -> L13
        return;
    L19:
        return;
    L18:
        return;
    L13:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    private final void m() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L24;
        return;
    L24:
        PopupWindow r0 = this.e;     // Catch: Throwable -> L21
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.isShowing() == true) goto L11;
        return;
    L11:
        if (r0.isAboveAnchor() == false) goto L16;
        b r1 = this.d;     // Catch: Throwable -> L21
        if (r1 == null) goto L27;
        r1.e();     // Catch: Throwable -> L21
        return;
    L27:
        return;
    L16:
        b r2 = this.d;     // Catch: Throwable -> L21
        if (r2 == null) goto L29;
        r2.f();     // Catch: Throwable -> L21
        return;
    L29:
        return;
    L21:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L13;
        return;
    L13:
        l();     // Catch: Throwable -> L10
        PopupWindow r0 = this.e;     // Catch: Throwable -> L10
        if (r0 == null) goto L15;
        r0.dismiss();     // Catch: Throwable -> L10
        return;
    L15:
        return;
    L10:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void g(long r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        this.g = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void h(@NotNull Style r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return;
    L10:
        Intrinsics.checkNotNullParameter(r2, "style");     // Catch: Throwable -> L7
        this.f = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
    }

    public final void i() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L23;
        return;
    L23:
    L20:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return;
    L6:
        if (this.b.get() == null) goto L19;
        b r0 = new b(this, this.c);     // Catch: Throwable -> L20
        this.d = r0;     // Catch: Throwable -> L20
        View r1 = r0.findViewById(R.id.com_facebook_tooltip_bubble_view_text_body);     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        ((TextView) r1).setText(this.a);     // Catch: Throwable -> L20
        if (this.f != Style.BLUE) goto L12;
        r0.a().setBackgroundResource(R.drawable.com_facebook_tooltip_blue_background);     // Catch: Throwable -> L20
        r0.b().setImageResource(R.drawable.com_facebook_tooltip_blue_bottomnub);     // Catch: Throwable -> L20
        r0.c().setImageResource(R.drawable.com_facebook_tooltip_blue_topnub);     // Catch: Throwable -> L20
        r0.d().setImageResource(R.drawable.com_facebook_tooltip_blue_xout);     // Catch: Throwable -> L20
    L13:
        View r2 = ((Activity) this.c).getWindow().getDecorView();     // Catch: Throwable -> L20
        Intrinsics.checkNotNullExpressionValue(r2, "window.decorView");     // Catch: Throwable -> L20
        int r3 = r2.getWidth();     // Catch: Throwable -> L20
        int r4 = r2.getHeight();     // Catch: Throwable -> L20
        e();     // Catch: Throwable -> L20
        r0.measure(View.MeasureSpec.makeMeasureSpec(r3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(r4, Integer.MIN_VALUE));     // Catch: Throwable -> L20
        PopupWindow r5 = new PopupWindow(r0, r0.getMeasuredWidth(), r0.getMeasuredHeight());     // Catch: Throwable -> L20
        this.e = r5;     // Catch: Throwable -> L20
        r5.showAsDropDown(this.b.get());     // Catch: Throwable -> L20
        m();     // Catch: Throwable -> L20
        if (this.g <= 0) goto L16;
        r0.postDelayed(new i(this), this.g);     // Catch: Throwable -> L20
    L16:
        r5.setTouchable(true);     // Catch: Throwable -> L20
        r0.setOnClickListener(new j(this));     // Catch: Throwable -> L20
        return;
    L12:
        r0.a().setBackgroundResource(R.drawable.com_facebook_tooltip_black_background);     // Catch: Throwable -> L20
        r0.b().setImageResource(R.drawable.com_facebook_tooltip_black_bottomnub);     // Catch: Throwable -> L20
        r0.c().setImageResource(R.drawable.com_facebook_tooltip_black_topnub);     // Catch: Throwable -> L20
        r0.d().setImageResource(R.drawable.com_facebook_tooltip_black_xout);     // Catch: Throwable -> L20
        goto L13
    L18:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");     // Catch: Throwable -> L20
    }
}
