package com.inmobi.media;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.OrientationEventListener;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class h5 extends OrientationEventListener {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] d = null;

    @NotNull
    public final Activity a;

    @NotNull
    public final HashSet<ya> b;

    @NotNull
    public final kotlin.properties.c c;

    public static final class a extends kotlin.properties.b<va> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ h5 b;

        public a(Object r1, Object r2, h5 r3) {
            this.a = r1;
            this.b = r3;
            super(r2);
        }

        @Override // kotlin.properties.b
        public void afterChange(@NotNull kotlin.reflect.l<?> r2, va r3, va r4) {
            Intrinsics.checkNotNullParameter(r2, "property");
            va r5 = r4;
            if (wa.a(r3) == wa.a(r5)) goto L9;
            Iterator<T> r6 = this.b.b.iterator();
        L7:
            if (r6.hasNext() == false) goto L11;
            ((ya) r6.next()).a(r5);
            goto L7
        L11:
            return;
        }
    }

    static {
        d = new kotlin.reflect.l[]{kotlin.jvm.internal.z.e(new MutablePropertyReference1Impl(h5.class, "currentOrientation", "getCurrentOrientation()Lcom/inmobi/ads/rendering/orientation/Orientation;", 0))};
    }

    public h5(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        super(r2);
        this.a = r2;
        this.b = new HashSet();
        kotlin.properties.a r3 = kotlin.properties.a.a;
        va r4 = wa.a(w3.a.h());
        this.c = new a(r4, r4, this);
    }

    public final void a() {
        int r0 = this.a.getResources().getConfiguration().orientation;
        w3 r1 = w3.a;
        byte r2 = r1.h();
        int r3 = 2;
        boolean r5 = true;
        if (r2 == 1) goto L6;
        if (r2 == 2) goto L6;
        boolean r6 = false;
    L8:
        if (r6 == false) goto L11;
    L19:
        r3 = 1;
    L20:
        if (r0 == r3) goto L23;
        r5 = false;
    L23:
        if (r5 == false) goto L26;
        va r4 = wa.a(r1.h());
        this.c.setValue(this, d[0], r4);
        return;
    L26:
        return;
    L11:
        if (r2 != 3) goto L14;
    L15:
        boolean r7 = true;
    L17:
        if (r7 == false) goto L19;
    L14:
        if (r2 == 4) goto L15;
        r7 = false;
    L6:
        r6 = true;
        goto L8
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public final void a(@NotNull xa r2) {
        Intrinsics.checkNotNullParameter(r2, "orientationProperties");
        if (r2.a == true) goto L12;
        String r3 = r2.b;     // Catch: IllegalStateException -> L14
        if (Intrinsics.c(r3, "landscape") == false) goto L10;
        Activity r4 = this.a;     // Catch: IllegalStateException -> L14
        int r0 = 6;
    L8:
        r4.setRequestedOrientation(r0);     // Catch: IllegalStateException -> L14
        return;
    L10:
        if (Intrinsics.c(r3, "portrait") == false) goto L12;
        r4 = this.a;     // Catch: IllegalStateException -> L14
        r0 = 7;
    L12:
        b();     // Catch: IllegalStateException -> L14
        return;
    }

    public final void a(@NotNull ya r2) {
        Intrinsics.checkNotNullParameter(r2, "orientationListener");
        this.b.add(r2);
        if (this.b.isEmpty() == false) goto L5;
        disable();
        return;
    L5:
        enable();
    }

    public final void b() {
        this.a.setRequestedOrientation(13);
    }

    public final void b(@NotNull ya r2) {
        Intrinsics.checkNotNullParameter(r2, "orientationListener");
        this.b.remove(r2);
        if (this.b.isEmpty() == false) goto L5;
        disable();
        return;
    L5:
        enable();
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int r1) {
        a();
    }
}
