package com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe;

import android.view.View;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d implements com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.a {

    @NotNull
    public static final a e = null;

    @Nullable
    private KTVSwipeContainer a;

    @NotNull
    private List<View> b;

    @Nullable
    private e c;

    @Nullable
    private f d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public d() {
        this.b = new ArrayList();
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.a
    public void a(boolean r4) {
        m.l("KTVScreenSwipeHelper", "updateScreenState isClose = " + r4, new Object[0]);
        e r0 = this.c;
        if (r0 == null) goto L6;
        r0.a(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.a
    public void b(int r1) {
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.a
    public void c() {
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.a
    public void d(int r5) {
        boolean r1 = false;
        m.l("KTVScreenSwipeHelper", "updateExtLayerVisibility visibility = " + r5, new Object[0]);
        f r0 = this.d;
        if (r0 == null) goto L8;
        if (r5 != 0) goto L6;
        r1 = true;
    L6:
        r0.a(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.teamup.screenlive.land.swipe.a
    public void e(int r4) {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((View) r0.next()).setTranslationX(r4);
        goto L4
    }

    public void f(@Nullable View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.b.contains(r2) == true) goto L8;
        this.b.add(r2);
        k();
        return;
    }

    public void g(@NotNull List<View> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        f((View) r3.next());
        goto L4
    }

    public void h(@NotNull KTVSwipeContainer r4) {
        Intrinsics.checkNotNullParameter(r4, "swipeContainer");
        m.l("KTVScreenSwipeHelper", "initSwipeView", new Object[0]);
        this.a = r4;
        r4.setCallBack(this);
    }

    public boolean i() {
        KTVSwipeContainer r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.z3();
    }

    public void j(boolean r2, boolean r3) {
        KTVSwipeContainer r0 = this.a;
        if (r0 == null) goto L6;
        r0.N3(r2, r3);
        return;
    }

    public void k() {
        j(i(), false);
    }
}
