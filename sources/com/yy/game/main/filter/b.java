package com.yy.game.main.filter;

import com.yy.hiyo.game.base.FilterRunnable;
import com.yy.hiyo.game.base.gamemode.IGameFliterInterface;
import com.yy.hiyo.game.framework.utils.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> a;
    private CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> b;
    private CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> c;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.game.main.filter.b$b, reason: collision with other inner class name */
    private static class C0967b implements Comparator<WeakReference<IGameFliterInterface>> {
        private C0967b() {
        }

        /* synthetic */ C0967b(a r1) {
            this();
        }

        public int a(WeakReference<IGameFliterInterface> r6, WeakReference<IGameFliterInterface> r7) {
            if (r6 == null) goto L18;
            if (r7 == null) goto L18;
            IGameFliterInterface r8 = r6.get();
            IGameFliterInterface r9 = r7.get();
            if (r8 != null) goto L10;
            return 0;
        L10:
            if (r9 != null) goto L13;
            return 1;
        L13:
            if (r8.getFilterPriority() <= r9.getFilterPriority()) goto L16;
            return 1;
        L16:
            if (r8.getFilterPriority() != r9.getFilterPriority()) goto L18;
            return 0;
        L18:
            return -1;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(WeakReference<IGameFliterInterface> r1, WeakReference<IGameFliterInterface> r2) {
            return a(r1, r2);
        }
    }

    class c extends FilterRunnable {
        FilterRunnable a;
        private CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> b;
        final /* synthetic */ b c;

        public c(b r2, FilterRunnable r3, CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> r4) {
            this.c = r2;
            super(r3.gameInfo, r3.gameContext);
            CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> r5 = new CopyOnWriteArrayList();
            this.b = r5;
            this.a = r3;
            r5.addAll(r4);
        }

        void a(WeakReference<IGameFliterInterface> r2) {
            this.b.remove(r2);
        }

        @Override // java.lang.Runnable
        public void run() {
            c r0 = new c(this.c, this.a, this.b);
            Iterator<WeakReference<IGameFliterInterface>> r1 = this.b.iterator();
        L4:
            if (r1.hasNext() == false) goto L10;
            WeakReference<IGameFliterInterface> r2 = r1.next();
            IGameFliterInterface r3 = r2.get();
            if (r3 == null) goto L4;
            r0.a(r2);
            if (r3.filter(r0) == false) goto L4;
            return;
        L10:
            this.a.run();
        }
    }

    public b() {
        this.a = new CopyOnWriteArrayList();
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
    }

    private void b(CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> r1, IGameFliterInterface r2) {
        if (r1 == null) goto L6;
        if (r2 == null) goto L7;
        e.a(r1, r2);
        h(r1);
        return;
    L7:
        return;
    }

    private boolean d(int r1) {
        if ((r1 & 4) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean e(int r1) {
        if ((r1 & 8) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean f(int r1) {
        if ((r1 & 16) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static void h(CopyOnWriteArrayList<WeakReference<IGameFliterInterface>> r3) {
        ArrayList r0 = new ArrayList(r3);
        Collections.sort(r0, new C0967b(null));
        r3.clear();
        r3.addAll(r0);
    }

    public void a(int r2, IGameFliterInterface r3) {
        if (e(r2) == false) goto L6;
        b(this.b, r3);
    L6:
        if (d(r2) == false) goto L9;
        b(this.a, r3);
    L9:
        if (f(r2) == false) goto L12;
        b(this.c, r3);
        return;
    }

    public boolean c(int r4, FilterRunnable r5) {
        if (d(r4) == false) goto L6;
        CopyOnWriteArrayList r6 = new CopyOnWriteArrayList(this.a);
    L13:
        if (r6 != null) goto L15;
        return false;
    L15:
        c r1 = new c(this, r5, r6);
        Iterator r7 = r6.iterator();
    L17:
        if (r7.hasNext() == false) goto L25;
        WeakReference<IGameFliterInterface> r8 = (WeakReference) r7.next();
        IGameFliterInterface r2 = r8.get();
        if (r2 == null) goto L17;
        r1.a(r8);
        if (r2.filter(r1) == false) goto L17;
        return true;
    L25:
        return false;
    L6:
        if (e(r4) == false) goto L9;
        r6 = new CopyOnWriteArrayList(this.b);
        goto L13
    L9:
        if (f(r4) == false) goto L11;
        r6 = new CopyOnWriteArrayList(this.c);
        goto L13
    L11:
        r6 = null;
        goto L13
    }

    public void g(int r2, IGameFliterInterface r3) {
        if (e(r2) == false) goto L6;
        e.c(this.b, r3);
    L6:
        if (d(r2) == false) goto L9;
        e.c(this.a, r3);
    L9:
        if (f(r2) == false) goto L12;
        e.c(this.c, r3);
        return;
    }
}
