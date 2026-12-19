package com.yy.hiyo.bbs.bussiness.post.postdetail.widget;

import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1108a b = null;
    private static final float c = 0.0f;
    private static final float d = 0.0f;
    private float a;

    /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.post.postdetail.widget.a$a, reason: collision with other inner class name */
    public static final class C1108a {
        private C1108a() {
        }

        public /* synthetic */ C1108a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C1108a(null);
        c = (float) (Math.log(0.78d) / Math.log(0.9d));
        d = ViewConfiguration.getScrollFriction();
    }

    public a(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = ((r2.getResources().getDisplayMetrics().density * 160.0f) * 386.0878f) * 0.84f;
    }

    private final double a(int r3) {
        return Math.log((Math.abs(r3) * 0.35f) / (d * this.a));
    }

    private final double b(double r6) {
        float r0 = c;
        return ((((double) r0) - 1.0d) * Math.log(r6 / ((double) (d * this.a)))) / ((double) r0);
    }

    public final double c(int r9) {
        double r0 = a(r9);
        float r10 = c;
        return Math.exp(r0 * (((double) r10) / (((double) r10) - 1.0d))) * ((double) (d * this.a));
    }

    public final int d(double r3) {
        return Math.abs((int) (((Math.exp(b(r3)) * ((double) d)) * ((double) this.a)) / 0.3499999940395355d));
    }
}
