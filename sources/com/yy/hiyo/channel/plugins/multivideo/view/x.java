package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.hiyo.voice.base.bean.MicStatusBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class x extends YYFrameLayout {

    @NotNull
    public static final a j = null;
    private static final int k = 0;

    @NotNull
    private final Map<Long, Integer> a;

    @NotNull
    private final Map<Long, p> b;

    @NotNull
    private final Map<Long, p> c;

    @NotNull
    private final Map<Long, p> d;

    @NotNull
    private final Map<Long, p> f;

    @Nullable
    private q g;
    private boolean h;
    private boolean i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
        k = w0.j(com.yy.base.g.b);
    }

    public x(@Nullable Context r1) {
        super(r1);
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }

    private final void gc(com.yy.hiyo.voice.base.bean.i r8) {
        if (this.d.containsKey(Long.valueOf(r8.d())) == true) goto L5;
    L7:
        y.a r1 = y.a;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        p r0 = r1.a(0, r3, r8.d(), this.g);
    L8:
        r0.e(this.i);
        View r2 = r0.getView();
        if (r2.getParent() != null) goto L11;
    L19:
        addView(r0.getView());
        this.d.put(Long.valueOf(r8.d()), r0);
        this.f.put(Long.valueOf(r8.d()), r0);
        if ((r0.getView().getLayoutParams() instanceof FrameLayout.LayoutParams) == false) goto L31;
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(r8.e(), r8.a());
        boolean r5 = false;
        r4.setMargins(r8.f(), r8.g(), 0, 0);
        r0.getView().setLayoutParams(r4);
        if (this.a.containsKey(Long.valueOf(r8.d())) == false) goto L27;
        Integer r6 = this.a.get(Long.valueOf(r8.d()));
        if (r6 == null) goto L27;
        r0.d(r6.intValue());
    L27:
        if (r8.b() != 3) goto L29;
        r5 = true;
    L29:
        r0.a(r5);
    L31:
        if (this.h == true) goto L33;
    L35:
        r0.f();
        return;
    L33:
        if (r8.d() == com.yy.appbase.account.b.n()) goto L35;
        r0.c();
        return;
    L11:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r7 = r2.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r7).removeView(r2);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    L5:
        if (this.d.get(Long.valueOf(r8.d())) == null) goto L7;
        p r9 = this.d.get(Long.valueOf(r8.d()));
        Intrinsics.e(r9);
        r0 = r9;
        goto L8
    }

    private final void hc(com.yy.hiyo.voice.base.bean.i r8) {
        if (this.b.containsKey(Long.valueOf(r8.d())) == true) goto L5;
    L7:
        y.a r1 = y.a;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        p r0 = r1.a(1, r3, r8.d(), this.g);
    L8:
        View r2 = r0.getView();
        if (r2.getParent() != null) goto L11;
    L19:
        addView(r0.getView());
        this.b.put(Long.valueOf(r8.d()), r0);
        this.c.put(Long.valueOf(r8.d()), r0);
        if ((r0.getView().getLayoutParams() instanceof FrameLayout.LayoutParams) == false) goto L33;
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(r8.e(), r8.e());
        if (com.yy.base.utils.e0.i() == false) goto L24;
        r4.setMargins(0, r8.g(), r8.f(), 0);
    L25:
        r0.getView().setLayoutParams(r4);
        if (this.a.containsKey(Long.valueOf(r8.d())) == false) goto L34;
        Integer r9 = this.a.get(Long.valueOf(r8.d()));
        if (r9 == null) goto L35;
        r0.d(r9.intValue());
        return;
    L35:
        return;
    L34:
        return;
    L24:
        r4.setMargins(r8.f(), r8.g(), 0, 0);
        goto L25
    L33:
        return;
    L11:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r5 = r2.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r5).removeView(r2);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    L5:
        if (this.b.get(Long.valueOf(r8.d())) == null) goto L7;
        p r6 = this.b.get(Long.valueOf(r8.d()));
        Intrinsics.e(r6);
        r0 = r6;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc() {
        this.h = false;
        Iterator<Map.Entry<Long, p>> r0 = this.f.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().f();
        goto L4
    }

    public final void lc(@Nullable q r1) {
        this.g = r1;
    }

    public final void mc(boolean r5) {
        this.i = r5;
        Iterator<Map.Entry<Long, p>> r0 = this.f.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Map.Entry<Long, p> r1 = r0.next();
        r1.getValue().getView().setClickable(!r5);
        r1.getValue().e(r5);
        goto L4
    }

    public final void pc() {
        this.h = true;
        Iterator<Map.Entry<Long, p>> r0 = this.f.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<Long, p> r1 = r0.next();
        if (r1.getKey().longValue() == com.yy.appbase.account.b.n()) goto L4;
        r1.getValue().c();
        goto L4
    }

    public final void qc(@NotNull ArrayList<com.yy.hiyo.voice.base.bean.i> r4, @NotNull ArrayList<com.yy.hiyo.voice.base.bean.i> r5) {
        Intrinsics.checkNotNullParameter(r4, "videoLayoutParams");
        Intrinsics.checkNotNullParameter(r5, "mic");
        com.yy.base.logger.m.l("MicViewContainer", "updateAllMicView videoLayoutParams.size:" + r4 + "  mic.size:" + r5.size(), new Object[0]);
        removeAllViews();
        this.f.clear();
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        gc((com.yy.hiyo.voice.base.bean.i) r6.next());
        goto L4
    L6:
        this.d.clear();
        this.d.putAll(this.f);
        this.c.clear();
        Iterator<T> r7 = r5.iterator();
    L8:
        if (r7.hasNext() == false) goto L10;
        hc((com.yy.hiyo.voice.base.bean.i) r7.next());
        goto L8
    L10:
        this.b.clear();
        this.b.putAll(this.c);
    }

    public final void uc(@NotNull ArrayList<MicStatusBean> r5) {
        Intrinsics.checkNotNullParameter(r5, "micStatus");
        com.yy.base.logger.m.l("MicViewContainer", "updateMultiMicStatus micStatus.size:" + r5.size(), new Object[0]);
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L11;
        MicStatusBean r0 = (MicStatusBean) r6.next();
        Map<Long, Integer> r1 = this.a;
        Long r2 = r0.getUid();
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        r1.put(r2, Integer.valueOf(r0.getStatus()));
        p r3 = this.c.get(r0.getUid());
        if (r3 == null) goto L8;
        r3.d(r0.getStatus());
    L8:
        p r4 = this.f.get(r0.getUid());
        if (r4 == null) goto L4;
        r4.d(r0.getStatus());
        goto L4
    }

    public final void wc(@NotNull Map<Long, Integer> r5) {
        Intrinsics.checkNotNullParameter(r5, "newVolumeDate");
        Iterator<Map.Entry<Long, Integer>> r6 = r5.entrySet().iterator();
    L4:
        if (r6.hasNext() == false) goto L15;
        Map.Entry<Long, Integer> r0 = r6.next();
        boolean r2 = true;
        if (r0.getValue().intValue() == 1) goto L9;
        r2 = false;
    L9:
        p r1 = this.c.get(r0.getKey());
        if (r1 == null) goto L12;
        r1.b(r2);
    L12:
        p r3 = this.f.get(r0.getKey());
        if (r3 == null) goto L4;
        r3.b(r2);
        goto L4
    }
}
