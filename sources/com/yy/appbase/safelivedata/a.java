package com.yy.appbase.safelivedata;

import androidx.lifecycle.t;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> extends t<T> {

    @NotNull
    public static final C0763a m = null;

    @Nullable
    private volatile T l;

    /* JADX INFO: renamed from: com.yy.appbase.safelivedata.a$a, reason: collision with other inner class name */
    public static final class C0763a {
        private C0763a() {
        }

        public /* synthetic */ C0763a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T> a<T> a(T r3) {
            a<T> r0 = new a();
            if (u.O() == false) goto L5;
            r0.q(r3);
        L6:
            return r0;
        L5:
            r0.n(r3);
            goto L6
        }
    }

    static {
        m = new C0763a(null);
    }

    public a() {
    }

    @Override // androidx.lifecycle.LiveData
    @Nullable
    public T f() {
        return this.l;
    }

    @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
    public void n(@Nullable T r1) {
        this.l = r1;
        super.n(r1);
    }

    @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
    public void q(@Nullable T r1) {
        this.l = r1;
        super.q(r1);
    }

    @NotNull
    public String toString() {
        return "{SafeLiveData@" + Integer.toHexString(hashCode()) + ", value " + f() + '}';
    }
}
