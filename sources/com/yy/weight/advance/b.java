package com.yy.weight.advance;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Observable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public abstract class b<VIEW extends View, DATA> extends Observable {

    @NotNull
    public static final a e = null;

    @NotNull
    private final Context a;
    protected List<VIEW> b;
    protected List<DATA> c;

    @Nullable
    private MarqueeView<VIEW, DATA> d;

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

    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
    }

    private final boolean h() {
        if (this.d == null) goto L5;
        return true;
    L5:
        return false;
    }

    private final void i() {
        if (h() == false) goto L6;
        setChanged();
        notifyObservers("UPDATE_DATA");
        return;
    }

    public final void a(@NotNull MarqueeView<VIEW, DATA> r3) {
        Intrinsics.checkNotNullParameter(r3, "marqueeView");
        if (h() == true) goto L7;
        this.d = r3;
        addObserver(r3);
        return;
    L7:
        throw new IllegalStateException("The " + this + " has been attached to the " + this.d + " !");
    }

    @NotNull
    protected abstract VIEW b(@NotNull DATA r1);

    @NotNull
    public final Context c() {
        return this.a;
    }

    @NotNull
    public final List<DATA> d() {
        return e();
    }

    @NotNull
    protected final List<DATA> e() {
        List<DATA> r0 = this.c;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("dataList");
        return null;
    }

    @NotNull
    public final List<VIEW> f() {
        if (g().isEmpty() == false) goto L6;
        return new ArrayList();
    L6:
        return g();
    }

    @NotNull
    protected final List<VIEW> g() {
        List<VIEW> r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("viewList");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(@NotNull List<DATA> r3) {
        Intrinsics.checkNotNullParameter(r3, "dataList");
        k(r3);
        l(new ArrayList());
        Iterator r4 = e().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        View r0 = b(r4.next());
        g().add(r0);
        goto L4
    L6:
        i();
    }

    protected final void k(@NotNull List<DATA> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    protected final void l(@NotNull List<VIEW> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
