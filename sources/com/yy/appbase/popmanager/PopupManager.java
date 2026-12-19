package com.yy.appbase.popmanager;

import android.util.SparseArray;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public abstract class PopupManager {
    private final long a;

    @NotNull
    private final List<WeakReference<com.yy.appbase.popmanager.b>> b;

    @NotNull
    private final List<WeakReference<com.yy.appbase.popmanager.b>> c;

    @NotNull
    private final LinkedHashMap<Integer, Integer> d;
    private int e;

    @NotNull
    private final b f;

    @NotNull
    private SparseArray<Boolean> g;

    @SourceDebugExtension
    public final class a implements Runnable {
        private final int a;
        final /* synthetic */ PopupManager b;

        public a(PopupManager r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupManager.c(this.b).put(Integer.valueOf(this.a), Integer.valueOf(e.a.c()));
            Iterator r0 = PopupManager.d(this.b).iterator();
            Object r3 = null;
            Object r5 = null;
            boolean r4 = false;
        L4:
            if (r0.hasNext() == false) goto L15;
            Object r6 = r0.next();
            com.yy.appbase.popmanager.b r7 = (com.yy.appbase.popmanager.b) ((WeakReference) r6).get();
            if (r7 != null) goto L8;
        L10:
            boolean r8 = false;
        L11:
            if (r8 == false) goto L4;
            if (r4 == true) goto L18;
            r5 = r6;
            r4 = true;
        L18:
            WeakReference r9 = (WeakReference) r3;
            if (r9 == null) goto L28;
            PopupManager.b(this.b).add(r9);
            return;
        L28:
            return;
        L8:
            if (r7.getKey() != this.a) goto L10;
            r8 = true;
            goto L11
        L15:
            if (r4 == false) goto L18;
            r3 = r5;
            goto L18
        }
    }

    public static final class b implements Runnable {
        final /* synthetic */ PopupManager a;

        b(PopupManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupManager.e(this.a);
        }
    }

    public PopupManager() {
        this.a = 300;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.e = -1;
        b r2 = new b(this);
        this.f = r2;
        this.g = new SparseArray();
        u.X(r2, 300);
    }

    public static final /* synthetic */ int a(PopupManager r0) {
        return r0.e;
    }

    public static final /* synthetic */ List b(PopupManager r0) {
        return r0.b;
    }

    public static final /* synthetic */ LinkedHashMap c(PopupManager r0) {
        return r0.d;
    }

    public static final /* synthetic */ List d(PopupManager r0) {
        return r0.c;
    }

    public static final /* synthetic */ void e(PopupManager r0) {
        r0.l();
    }

    private final void h(final com.yy.appbase.popmanager.b r3) {
        r.H(this.b, new PopupManager$moveTaskToWaitFromShow$1(r3));
        this.c.add(new WeakReference(r3));
    }

    private final void i() {
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        com.yy.appbase.popmanager.b r1 = (com.yy.appbase.popmanager.b) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L4;
        if (r1.a() == false) goto L4;
        this.d.put(Integer.valueOf(r1.getKey()), Integer.valueOf(e.a.a()));
        goto L4
    }

    private final void l() {
        if (this.b.isEmpty() == false) goto L21;
        Iterator<WeakReference<com.yy.appbase.popmanager.b>> r0 = this.c.iterator();
    L6:
        if (r0.hasNext() == false) goto L21;
        com.yy.appbase.popmanager.b r1 = r0.next().get();
        if (r1 == null) goto L6;
        Integer r2 = this.d.get(Integer.valueOf(r1.getKey()));
        e.a r3 = e.a;
        int r4 = r3.a();
        if (r2 != null) goto L13;
    L14:
        Integer r5 = this.d.get(Integer.valueOf(r1.getKey()));
        int r6 = r3.c();
        if (r5 == null) goto L6;
        if (r5.intValue() != r6) goto L6;
    L19:
        r0.remove();
        this.b.add(new WeakReference(r1));
        goto L6
    L13:
        if (r2.intValue() == r4) goto L19;
    L21:
        if (this.b.isEmpty() == false) goto L23;
        return;
    L23:
        int r7 = this.g.size();
        boolean r8 = false;
        int r9 = 0;
        boolean r10 = true;
    L24:
        if (r9 >= r7) goto L29;
        Boolean r11 = this.g.valueAt(r9);
        Intrinsics.checkNotNullExpressionValue(r11, "mCurrentComponentShowStatusMap.valueAt(index)");
        if (r11.booleanValue() == false) goto L28;
        r10 = false;
    L28:
        r9 = r9 + 1;
        goto L24
    L29:
        if (r10 == true) goto L32;
        i();
        return;
    L32:
        Iterator<T> r12 = this.b.iterator();
    L34:
        if (r12.hasNext() == false) goto L38;
        com.yy.appbase.popmanager.b r13 = (com.yy.appbase.popmanager.b) ((WeakReference) r12.next()).get();
        if (r13 == null) goto L34;
    L39:
        if (r13 == null) goto L105;
        int r14 = r13.getKey();
        this.e = r14;
        if (this.d.containsKey(Integer.valueOf(r14)) == false) goto L79;
        Integer r15 = this.d.get(Integer.valueOf(this.e));
        e.a r16 = e.a;
        int r17 = r16.a();
        if (r15 == null) goto L49;
        if (r15.intValue() == r17) goto L79;
    L49:
        if (g().a(r13.getKey()) == false) goto L51;
        this.d.put(Integer.valueOf(this.e), Integer.valueOf(r16.e()));
    L51:
        Integer r18 = this.d.get(Integer.valueOf(this.e));
        int r19 = r16.e();
        if (r18 != null) goto L55;
    L57:
        int r20 = r16.b();
        if (r18 != null) goto L61;
    L63:
        if (r8 == false) goto L65;
        r.H(this.b, new PopupManager$showPopup$3$1(this));
        this.d.remove(Integer.valueOf(this.e));
        return;
    L65:
        int r21 = r16.d();
        if (r18 != null) goto L69;
    L70:
        int r22 = r16.c();
        if (r18 != null) goto L74;
        return;
    L74:
        if (r18.intValue() == r22) goto L76;
        return;
    L76:
        if (m(r13) == false) goto L78;
        i();
        LinkedHashMap<Integer, Integer> r23 = this.d;
        Integer r24 = Integer.valueOf(this.e);
        int r25 = r16.d();
    L86:
        r23.put(r24, Integer.valueOf(r25));
        r13.onShow();
        return;
    L78:
        LinkedHashMap<Integer, Integer> r26 = this.d;
        Integer r27 = Integer.valueOf(this.e);
        int r28 = r16.a();
    L84:
        r26.put(r27, Integer.valueOf(r28));
    L87:
        h(r13);
        return;
    L69:
        if (r18.intValue() != r21) goto L70;
        return;
    L61:
        if (r18.intValue() != r20) goto L63;
    L56:
        r8 = true;
        goto L63
    L55:
        if (r18.intValue() != r19) goto L57;
    L79:
        LinkedHashMap<Integer, Integer> r29 = this.d;
        Integer r30 = Integer.valueOf(this.e);
        e.a r31 = e.a;
        r29.put(r30, Integer.valueOf(r31.a()));
        if (m(r13) == false) goto L87;
        if (r13.d() <= 0) goto L85;
        u.X(new a(this, r13.getKey()), r13.d());
        r26 = this.d;
        r27 = Integer.valueOf(this.e);
        r28 = r31.b();
        goto L84
    L85:
        i();
        r23 = this.d;
        r24 = Integer.valueOf(this.e);
        r25 = r31.d();
        goto L86
    L105:
        return;
    L38:
        r13 = null;
        goto L39
    }

    private final boolean m(com.yy.appbase.popmanager.b r2) {
        if (r2.b() == true) goto L5;
    L7:
        return false;
    L5:
        if (g().b(r2.c()) == false) goto L7;
        return true;
    }

    @NotNull
    public final SparseArray<Boolean> f() {
        return this.g;
    }

    @NotNull
    public abstract d g();

    public final void j(int r3) {
        this.g.put(r3, Boolean.FALSE);
    }

    public final void k(int r3) {
        this.g.put(r3, Boolean.TRUE);
    }
}
