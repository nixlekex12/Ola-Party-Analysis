package com.yy.hiyo.gamelist.home.ui.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class i {

    @NotNull
    public static final b d = null;

    @Nullable
    private static WeakReference<i> e;

    @Nullable
    private final c a;

    @NotNull
    private final TextView b;
    private PopupWindow c;

    public static final class a {

        @NotNull
        private final Context a;

        @Nullable
        private View b;

        @Nullable
        private c c;

        @Nullable
        private TextView d;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            this.a = r2;
        }

        public static /* synthetic */ void a(View r0) {
            d(r0);
        }

        private final TextView c(Context r3, String r4) {
            YYTextView r0 = new YYTextView(r3);
            r0.setGravity(17);
            r0.setTextSize(2, 12.0f);
            r0.setTypeface(Typeface.DEFAULT_BOLD);
            r0.setTextColor(x0.b(R.color.black));
            r0.setText(r4);
            int r5 = w0.d(5.0f);
            r0.setPadding(r5, r5, r5, r5);
            r0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            r0.setOnClickListener(new h());
            return r0;
        }

        private static final void d(View r0) {
            i.d.b();
        }

        @NotNull
        public final i b() {
            Context r1 = this.a;
            View r2 = this.b;
            if (r2 == null) goto L11;
            c r3 = this.c;
            TextView r4 = this.d;
            if (r4 == null) goto L9;
            return new i(r1, r2, r3, r4, null);
        L9:
            throw new Exception("item is null");
        L11:
            throw new Exception("anchorView is null");
        }

        @NotNull
        public final a e(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "anchorView");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a f(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            this.d = c(this.a, r2);
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void a(b r0, i r1) {
            r0.c(r1);
        }

        private final void c(i r2) {
            if (r2 != null) goto L4;
            WeakReference r3 = null;
        L5:
            i.d(r3);
            return;
        L4:
            r3 = new WeakReference(r2);
            goto L5
        }

        public final void b() {
            WeakReference r0 = i.c();
            if (r0 == null) goto L8;
            i r1 = (i) r0.get();
            if (r1 == null) goto L9;
            r1.e();
            return;
        L9:
            return;
        }
    }

    public interface c {
        void a(@NotNull String r1);
    }

    static {
        d = new b(null);
    }

    private i(Context r1, View r2, c r3, TextView r4) {
        this.a = r3;
        this.b = r4;
        YYLinearLayout r5 = new YYLinearLayout(r1);
        r5.setOrientation(0);
        h(r1, r5);
        f(r1, r2, r5);
        b.a(d, this);
    }

    public /* synthetic */ i(Context r1, View r2, c r3, TextView r4, DefaultConstructorMarker r5) {
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void a(i r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void b(i r0, View r1, int r2, Ref$IntRef r3, int r4) {
        g(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ WeakReference c() {
        return e;
    }

    public static final /* synthetic */ void d(WeakReference r0) {
        e = r0;
    }

    private final void f(Context r11, final View r12, View r13) {
        PopupWindow r14 = new PopupWindow(-2, -2);
        this.c = r14;
        r14.setContentView(r13);
        PopupWindow r15 = this.c;
        PopupWindow r0 = null;
        if (r15 != null) goto L5;
        Intrinsics.x("popupWindow");
        r15 = null;
    L5:
        r15.setFocusable(true);
        PopupWindow r16 = this.c;
        if (r16 != null) goto L8;
        Intrinsics.x("popupWindow");
        r16 = null;
    L8:
        r16.setOutsideTouchable(true);
        PopupWindow r17 = this.c;
        if (r17 != null) goto L11;
        Intrinsics.x("popupWindow");
        r17 = null;
    L11:
        r17.setTouchable(true);
        PopupWindow r18 = this.c;
        if (r18 != null) goto L14;
        Intrinsics.x("popupWindow");
    L15:
        r0.setBackgroundDrawable(new BitmapDrawable());
        r13.measure(0, 0);
        int r1 = w0.i();
        Rect r2 = new Rect();
        if (r12.getGlobalVisibleRect(r2) == true) goto L19;
        e();
        return;
    L19:
        final Ref$IntRef r8 = new Ref$IntRef();
        int r3 = r2.left;
        if (r3 <= (r1 / 2)) goto L25;
        int r4 = r1 - r2.right;
        r8.element = r4;
        if (r4 >= 0) goto L24;
        r8.element = 6;
    L24:
        boolean r5 = false;
        final int r7 = 8388661;
    L26:
        final int r9 = r2.bottom - w0.d(6);
        int r6 = r8.element - w0.d(12);
        r8.element = r6;
        if (r6 >= 0) goto L29;
        r8.element = 0;
    L29:
        if (r5 != true) goto L31;
        int r19 = R.drawable.bg_bubble_up_arrow_left;
    L32:
        r13.setBackgroundResource(r19);
        r12.post(new g(this, r12, r7, r8, r9));
        return;
    L31:
        r19 = R.drawable.bg_bubble_up_arrow_right;
        goto L32
    L25:
        r8.element = r3;
        r5 = true;
        r7 = 8388659;
        goto L26
    L14:
        r0 = r18;
        goto L15
    }

    private static final void g(i r1, View r2, int r3, Ref$IntRef r4, int r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$anchorView");
        Intrinsics.checkNotNullParameter(r4, "$tx");
        PopupWindow r6 = r1.c;
        if (r6 != null) goto L5;
        Intrinsics.x("popupWindow");
        r6 = null;
    L5:
        r6.showAtLocation(r2, r3, r4.element, r5);
    }

    private final void h(Context r1, ViewGroup r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.addView(this.b);
        this.b.setOnClickListener(new f(this));
    }

    private static final void i(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.e();
        c r2 = r0.a;
        if (r2 == null) goto L6;
        r2.a(r0.b.getText().toString());
        return;
    }

    public final void e() {
        PopupWindow r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("popupWindow");
        r0 = null;
    L5:
        r0.dismiss();
        b.a(d, null);
    }
}
