package com.yy.appbase.eventobserver;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> {

    @NotNull
    public static final C0747a c = null;
    private final T a;
    private boolean b;

    /* JADX INFO: renamed from: com.yy.appbase.eventobserver.a$a, reason: collision with other inner class name */
    public static final class C0747a {
        private C0747a() {
        }

        public /* synthetic */ C0747a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T> a<T> a(T r2) {
            return new a(r2);
        }
    }

    static {
        c = new C0747a(null);
    }

    public a(T r1) {
        this.a = r1;
    }

    @Nullable
    public final T a() {
        if (this.b == false) goto L5;
        return null;
    L5:
        this.b = true;
        return this.a;
    }

    public final T b() {
        return this.a;
    }
}
