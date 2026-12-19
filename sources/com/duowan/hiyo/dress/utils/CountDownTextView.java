package com.duowan.hiyo.dress.utils;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.s1;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class CountDownTextView extends YYTextView {

    @Nullable
    private c a;
    private long b;

    @Nullable
    private b c;
    private boolean d;

    public static final class a implements b {
        final /* synthetic */ CountDownTextView a;

        a(CountDownTextView r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.utils.b
        public void a(long r2) {
            b r0 = this.a.getCountdownListener();
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    @JvmOverloads
    public CountDownTextView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.d = true;
        k.H(this);
    }

    private final void b() {
        if (this.b > 0) goto L5;
        c r0 = this.a;
        if (r0 == null) goto L11;
        r0.stop();
    L11:
        this.a = null;
        if (this.d == false) goto L16;
        k.E(this);
        return;
    L16:
        return;
    L5:
        if (this.d == false) goto L7;
        k.Y(this);
    L7:
        d(this.b);
    }

    private final void d(long r5) {
        long r6 = r5 - (s1.l() / ((long) 1000));
        b r0 = this.c;
        if (r0 == null) goto L5;
        CountDownTimerSet r1 = CountDownTimerSet.a;
        Intrinsics.e(r0);
        c r7 = r1.h(r6, r0);
    L6:
        this.a = r7;
        return;
    L5:
        r7 = CountDownTimerSet.a.h(r6, new a(this));
        goto L6
    }

    private final void e() {
        c r0 = this.a;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        this.a = null;
    }

    public final boolean getAutoVisibility() {
        return this.d;
    }

    @Nullable
    public final b getCountdownListener() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        super.onWindowInvisible();
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.pause();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        super.onWindowRealVisible();
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public final void setAutoVisibility(boolean r1) {
        this.d = r1;
    }

    public final void setCountdownListener(@Nullable b r1) {
        this.c = r1;
    }

    public final void setExpireTime(long r4) {
        if (this.b == r4) goto L8;
        c r0 = this.a;
        if (r0 == null) goto L7;
        r0.stop();
    L7:
        this.a = null;
    L8:
        this.b = r4;
        b();
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L7;
        c r2 = this.a;
        if (r2 == null) goto L9;
        r2.a();
        return;
    L9:
        return;
    L7:
        e();
    }
}
