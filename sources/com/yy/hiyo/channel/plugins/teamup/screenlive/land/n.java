package com.yy.hiyo.channel.plugins.teamup.screenlive.land;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class n {

    @NotNull
    public static final a b = null;

    @NotNull
    private final HashMap<String, b> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public final class b {

        @NotNull
        private final View a;

        @Nullable
        private final ViewGroup b;

        @Nullable
        private final ViewGroup.LayoutParams c;
        private final int d;
        final /* synthetic */ n e;

        public b(@NotNull n r2, @Nullable View r3, @Nullable ViewGroup r4, ViewGroup.LayoutParams r5, int r6) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.e = r2;
            this.a = r3;
            this.b = r4;
            this.c = r5;
            this.d = r6;
        }

        public final int a() {
            return this.d;
        }

        @Nullable
        public final ViewGroup.LayoutParams b() {
            return this.c;
        }

        @NotNull
        public final View c() {
            return this.a;
        }

        @Nullable
        public final ViewGroup d() {
            return this.b;
        }
    }

    static {
        b = new a(null);
    }

    public n() {
        this.a = new HashMap();
    }

    public final void a(@NotNull String r9, @Nullable View r10) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.TAG);
        this.a.remove(r9);
        if (r10 == null) goto L23;
        ViewParent r0 = r10.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L7;
        ViewGroup r1 = (ViewGroup) r0;
    L8:
        ViewGroup r4 = r1;
        if (r4 == null) goto L11;
        int r6 = r4.indexOfChild(r10);
    L12:
        ViewGroup.LayoutParams r5 = r10.getLayoutParams();
        this.a.put(r9, new b(this, r10, r4, r5, r6));
        if (r10.getParent() != null) goto L15;
        return;
    L15:
        if ((r10.getParent() instanceof ViewGroup) == false) goto L27;
        ViewParent r11 = r10.getParent();     // Catch: Exception -> L18
        Intrinsics.f(r11, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L18
        ((ViewGroup) r11).removeView(r10);     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L29;
        throw e;
    L29:
        return;
    L27:
        return;
    L11:
        r6 = 0;
        goto L12
    L7:
        r1 = null;
        goto L8
    }

    @Nullable
    public final View b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "playview");
        b r3 = this.a.get(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.c();
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "playview");
        this.a.remove(r2);
    }

    public final void d() {
        Iterator<Map.Entry<String, b>> r0 = this.a.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L28;
        b r1 = r0.next().getValue();
        View r2 = r1.c();
        if (r2.getParent() != null) goto L8;
    L16:
        int r3 = r1.a();
        ViewGroup r4 = r1.d();
        if (r4 == null) goto L19;
        int r5 = r4.getChildCount();
    L20:
        if (r3 > r5) goto L21;
        ViewGroup r6 = r1.d();
        if (r6 == null) goto L4;
        View r7 = r1.c();
        int r8 = r1.a();
    L27:
        r6.addView(r7, r8, r1.b());
        goto L4
    L21:
        r6 = r1.d();
        if (r6 == null) goto L4;
        r7 = r1.c();
        r8 = r1.d().getChildCount();
        goto L27
    L19:
        r5 = 0;
        goto L20
    L8:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r9 = r2.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r9, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r9).removeView(r2);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    }
}
