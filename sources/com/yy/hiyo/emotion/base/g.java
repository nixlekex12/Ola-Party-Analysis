package com.yy.hiyo.emotion.base;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.yy.base.logger.m;
import com.yy.base.utils.a0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    public static final a g = null;

    @NotNull
    private final c a;

    @Nullable
    private EditText b;

    @Nullable
    private com.yy.hiyo.emotion.base.c c;
    private boolean d;
    private boolean e;

    @Nullable
    private ArrayList<b> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void Gc();

        void H4(@NotNull View r1);

        void f3(@NotNull View r1);

        void r5();
    }

    public interface c {
        void m();
    }

    static {
        g = new a(null);
    }

    public g(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, "emoticonHandlerDelegate");
        this.a = r2;
    }

    public static /* synthetic */ boolean a(View.OnTouchListener r0, g r1, View r2, MotionEvent r3) {
        return e(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(g r0, boolean r1) {
        n(r0, r1);
    }

    private static final boolean e(View.OnTouchListener r1, g r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r1, "$listener");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.onTouch(r3, r4) == true) goto L19;
        ArrayList<b> r5 = r2.f;
        if (r5 == null) goto L12;
        Iterator<T> r6 = r5.iterator();
    L9:
        if (r6.hasNext() == false) goto L12;
        ((b) r6.next()).r5();
    L12:
        if (r2.d == true) goto L14;
    L16:
        return false;
    L14:
        if (r4.getAction() != 0) goto L16;
        r2.f();
        r2.m(true);
        goto L16
    L19:
        return true;
    }

    private final void h() {
        if (this.e == false) goto L5;
        return;
    L5:
        this.a.m();
        if (this.b == null) goto L14;
        if (this.c == null) goto L12;
        this.e = true;
        return;
    L12:
        throw new IllegalAccessException("should call setEmoticonView function");
    L14:
        throw new IllegalAccessException("should call attachEditText function");
    }

    private static final void n(g r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        EditText r0 = r3.b;
        if (r0 == null) goto L5;
        r0.requestFocus();
    L5:
        EditText r1 = r3.b;
        if (r1 == null) goto L8;
        Context r2 = r1.getContext();
    L9:
        boolean r5 = a0.d(r2, r3.b);
        if (r5 == true) goto L13;
        if (r4 == false) goto L13;
        r3.m(false);
        return;
    L13:
        m.l("EmoticonViewHandler", "showSoftKeyboard fail isFailRetry " + r4 + " result " + r5, new Object[0]);
        return;
    L8:
        r2 = null;
        goto L9
    }

    public final void c(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        if (this.f != null) goto L5;
        this.f = new ArrayList();
    L5:
        ArrayList<b> r0 = this.f;
        if (r0 == null) goto L9;
        r0.add(r2);
        return;
    }

    public final void d(@NotNull EditText r2, @NotNull final View.OnTouchListener r3) {
        Intrinsics.checkNotNullParameter(r2, "editText");
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.b = r2;
        if (r2 == null) goto L6;
        r2.setOnTouchListener(new e(r3, this));
        return;
    }

    public final void f() {
        if (this.d == false) goto L12;
        com.yy.hiyo.emotion.base.c r0 = this.c;
        if (r0 == null) goto L14;
        r0.setVisibility(8);
        this.d = false;
        ArrayList<b> r1 = this.f;
        if (r1 == null) goto L15;
        Iterator<T> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        ((b) r2.next()).H4(r0);
        goto L10
    L16:
        return;
    L15:
        return;
    L14:
        return;
    }

    public final void g() {
        EditText r0 = this.b;
        if (r0 == null) goto L6;
        a0.b(r0.getContext(), r0);
        return;
    }

    public final boolean i() {
        return this.d;
    }

    public final void j() {
        h();
        if (this.c != null) goto L5;
        return;
    L5:
        if (this.d == false) goto L8;
        f();
    L7:
        g();
        return;
    L8:
        ArrayList<b> r0 = this.f;
        if (r0 == null) goto L14;
        Iterator<T> r1 = r0.iterator();
    L12:
        if (r1.hasNext() == false) goto L14;
        ((b) r1.next()).Gc();
    L14:
        l();
        goto L7
    }

    public final void k(@NotNull com.yy.hiyo.emotion.base.c r2) {
        Intrinsics.checkNotNullParameter(r2, "emoticonView");
        this.c = r2;
    }

    public final void l() {
        h();
        if (this.d == true) goto L12;
        com.yy.hiyo.emotion.base.c r0 = this.c;
        if (r0 == null) goto L14;
        r0.setVisibility(0);
        this.d = true;
        ArrayList<b> r1 = this.f;
        if (r1 == null) goto L15;
        Iterator<T> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L16;
        ((b) r2.next()).f3(r0);
        goto L10
    L16:
        return;
    L15:
        return;
    L14:
        return;
    }

    public final void m(final boolean r5) {
        EditText r0 = this.b;
        if (r0 == null) goto L6;
        r0.postDelayed(new f(this, r5), 140);
        return;
    }
}
