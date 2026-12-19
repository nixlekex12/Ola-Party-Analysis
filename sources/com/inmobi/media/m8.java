package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class m8 {
    public final byte a;

    @Nullable
    public final l5 b;
    public final String c;

    @NotNull
    public final WeakHashMap<Context, f5> d;

    @NotNull
    public final WeakHashMap<Context, ef> e;

    @NotNull
    public final Map<View, df> f;

    @NotNull
    public final a g;

    @NotNull
    public final c h;

    @NotNull
    public final b i;

    public static final class a implements f5.b {
        public a() {
        }

        @Override // com.inmobi.media.f5.b
        public void a(@Nullable View r2, @Nullable Object r3) {
            if ((r3 instanceof i8) == false) goto L5;
            i8 r4 = (i8) r3;
        L6:
            if (r4 == null) goto L10;
            r4.c(r2);
            return;
        L10:
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class b implements ef.a {

        @NotNull
        public final Rect a;

        public b() {
            this.a = new Rect();
        }

        @Override // com.inmobi.media.ef.a
        public boolean a(@NotNull View r1, @NotNull View r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "rootView");
            Intrinsics.checkNotNullParameter(r2, "adView");
            return true;
        }

        @Override // com.inmobi.media.ef.a
        public boolean a(@Nullable View r7, @Nullable View r8, int r9, @Nullable Object r10) {
            if ((r10 instanceof i8) == true) goto L6;
            return false;
        L6:
            if (((i8) r10).s == false) goto L9;
            return false;
        L9:
            if ((r8 instanceof v9) == false) goto L15;
            g9 r11 = ((v9) r8).getMediaPlayer();
            if (r11 == null) goto L15;
            if (3 == r11.a) goto L15;
            return false;
        L15:
            if (r8 != null) goto L17;
            return false;
        L17:
            if (r8.isShown() == false) goto L33;
            if (r7 != null) goto L20;
            ViewParent r12 = null;
        L21:
            if (r12 != null) goto L24;
            return false;
        L24:
            if (r8.getGlobalVisibleRect(this.a) == true) goto L26;
            return false;
        L26:
            long r2 = ((long) this.a.height()) * ((long) this.a.width());
            long r4 = ((long) r7.getWidth()) * ((long) r7.getHeight());
            if (r4 > 0) goto L29;
            return false;
        L29:
            if ((((long) 100) * r2) < (((long) r9) * r4)) goto L35;
            return true;
        L35:
            return false;
        L20:
            r12 = r7.getParent();
            goto L21
        L33:
            return false;
        }
    }

    public static final class c implements ef.c {
        public final /* synthetic */ m8 a;

        public c(m8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.ef.c
        public void a(@NotNull List<? extends View> r4, @NotNull List<? extends View> r5) {
            Intrinsics.checkNotNullParameter(r4, "visibleViews");
            Intrinsics.checkNotNullParameter(r5, "invisibleViews");
            Iterator<? extends View> r6 = r4.iterator();
        L4:
            if (r6.hasNext() == false) goto L9;
            View r0 = r6.next();
            df r1 = this.a.f.get(r0);
            if (r1 == null) goto L4;
            r1.a(r0, true);
            goto L4
        L9:
            Iterator<? extends View> r7 = r5.iterator();
        L11:
            if (r7.hasNext() == false) goto L16;
            View r8 = r7.next();
            df r2 = this.a.f.get(r8);
            if (r2 == null) goto L11;
            r2.a(r8, false);
            goto L11
        }
    }

    public m8(byte r1, @Nullable l5 r2) {
        this.a = r1;
        this.b = r2;
        this.c = m8.class.getSimpleName();
        this.d = new WeakHashMap();
        this.e = new WeakHashMap();
        this.f = new LinkedHashMap();
        this.g = new a();
        this.h = new c(this);
        this.i = new b();
    }

    public final void a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        l5 r0 = this.b;
        if (r0 == null) goto L6;
        String r1 = this.c;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "Activity destroyed, removing impression tracker");
    L6:
        b(r4);
    }

    public final void a(@NotNull Context r6, @NotNull View r7, @NotNull i8 r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "view");
        Intrinsics.checkNotNullParameter(r8, "token");
        ef r0 = this.e.get(r6);
        if (r0 == null) goto L28;
        if (r8 == null) goto L16;
        View r1 = null;
        Iterator<Map.Entry<View, ef.d>> r2 = r0.a.entrySet().iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        Map.Entry<View, ef.d> r3 = r2.next();
        if (Intrinsics.c(r3.getValue().d, r8) == false) goto L8;
        r1 = r3.getKey();
    L12:
        if (r1 == null) goto L16;
        r0.a(r1);
    L16:
        if ((!r0.a.isEmpty()) == true) goto L28;
        l5 r9 = this.b;
        if (r9 == null) goto L21;
        String r4 = this.c;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r9.c(r4, "Impression tracker is free, removing it");
    L21:
        ef r10 = this.e.remove(r6);
        if (r10 == null) goto L26;
        r10.b();
    L26:
        if ((r6 instanceof Activity) == false) goto L28;
        this.e.isEmpty();
    L28:
        this.f.remove(r7);
    }

    public final void a(@NotNull Context r7, @NotNull View r8, @NotNull i8 r9, @NotNull AdConfig.ViewabilityConfig r10) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "view");
        Intrinsics.checkNotNullParameter(r9, "token");
        Intrinsics.checkNotNullParameter(r10, "viewabilityConfig");
        f5 r0 = this.d.get(r7);
        if (r0 != null) goto L10;
        if ((r7 instanceof Activity) == false) goto L7;
        r0 = new f5(r10, new p3(this.i, (Activity) r7, (byte) 1, this.b), this.g);
    L8:
        this.d.put(r7, r0);
        goto L10
    L7:
        r0 = new f5(r10, new fb(this.i, r10, (byte) 1, this.b), this.g);
    L10:
        if (this.a != 0) goto L13;
        int r11 = r10.getVideoImpressionMinPercentageViewed();
        int r12 = r10.getVideoImpressionMinTimeViewed();
    L12:
        r0.a(r8, r9, r11, r12);
        return;
    L13:
        r11 = r10.getImpressionMinPercentageViewed();
        r12 = r10.getImpressionMinTimeViewed();
        goto L12
    }

    public final void a(@NotNull Context r6, @NotNull View r7, @NotNull i8 r8, @NotNull df r9, @NotNull AdConfig.ViewabilityConfig r10) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "view");
        Intrinsics.checkNotNullParameter(r8, "token");
        Intrinsics.checkNotNullParameter(r9, "listener");
        Intrinsics.checkNotNullParameter(r10, "config");
        ef r0 = this.e.get(r6);
        if (r0 == null) goto L5;
    L9:
        this.f.put(r7, r9);
        if (this.a != 0) goto L13;
        int r11 = r10.getVideoMinPercentagePlay();
    L12:
        r0.a(r7, r8, r11);
        return;
    L13:
        r11 = r10.getDisplayMinPercentageAnimate();
        goto L12
    L5:
        if ((r6 instanceof Activity) == false) goto L7;
        r0 = new p3(this.i, (Activity) r6, (byte) 1, this.b);
    L8:
        r0.j = this.h;
        this.e.put(r6, r0);
        goto L9
    L7:
        r0 = new fb(this.i, r10, (byte) 1, this.b);
        goto L8
    }

    public final void a(@NotNull Context r6, @NotNull i8 r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "token");
        f5 r1 = this.d.get(r6);
        if (r1 == null) goto L24;
        Intrinsics.checkNotNullParameter(r7, "token");
        View r0 = null;
        Iterator<Map.Entry<View, f5.c>> r2 = r1.a.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        Map.Entry<View, f5.c> r3 = r2.next();
        if (Intrinsics.c(r3.getValue().a, r7) == false) goto L6;
        r0 = r3.getKey();
    L10:
        if (r0 == null) goto L14;
        r1.a(r0);
    L14:
        if ((!r1.a.isEmpty()) == true) goto L25;
        l5 r8 = this.b;
        if (r8 == null) goto L19;
        String r4 = this.c;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r8.c(r4, "Impression tracker is free, removing it");
    L19:
        b(r6);
        return;
    L25:
        return;
    }

    public final void b(Context r2) {
        f5 r0 = this.d.remove(r2);
        if (r0 == null) goto L7;
        r0.a();
    L7:
        if ((r2 instanceof Activity) == false) goto L10;
        this.d.isEmpty();
        return;
    }
}
