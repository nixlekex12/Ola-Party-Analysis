package com.yy.weight.extensions;

import com.yy.base.taskexecutor.q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class a {
    private final int a;

    /* JADX INFO: renamed from: com.yy.weight.extensions.a$a, reason: collision with other inner class name */
    public static final class C2724a extends a {

        @NotNull
        public static final C2724a b = null;

        static {
            b = new C2724a();
        }

        private C2724a() {
            super(10, null);
        }
    }

    public static final class b extends a {
        public b(int r2) {
            super(r2, null);
        }
    }

    public static final class c extends a {

        @NotNull
        public static final c b = null;

        static {
            b = new c();
        }

        private c() {
            super(q.a, null);
        }
    }

    private a(int r1) {
        this.a = r1;
    }

    public /* synthetic */ a(int r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public final int a() {
        return this.a;
    }
}
