package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class ContentLoadingProgressBar extends ProgressBar {
    long a;
    boolean b;
    boolean c;
    boolean d;
    private final Runnable f;
    private final Runnable g;

    public ContentLoadingProgressBar(@NonNull Context r2, @Nullable AttributeSet r3) {
        super(r2, r3, 0);
        this.a = -1;
        this.f = new f(this);
        this.g = new g(this);
    }

    public static /* synthetic */ void a(ContentLoadingProgressBar r0) {
        r0.c();
    }

    public static /* synthetic */ void b(ContentLoadingProgressBar r0) {
        r0.d();
    }

    private /* synthetic */ void c() {
        this.b = false;
        this.a = -1;
        setVisibility(8);
    }

    private /* synthetic */ void d() {
        this.c = false;
        if (this.d == true) goto L6;
        this.a = System.currentTimeMillis();
        setVisibility(0);
        return;
    }

    private void e() {
        removeCallbacks(this.f);
        removeCallbacks(this.g);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }
}
