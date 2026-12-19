package com.yy.hiyo.newhome.v5.dialog;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    private final int a;

    /* JADX INFO: renamed from: com.yy.hiyo.newhome.v5.dialog.a$a, reason: collision with other inner class name */
    public static final class C2204a extends a {

        @NotNull
        public static final C2204a b = null;

        static {
            b = new C2204a();
        }

        private C2204a() {
            super(600, null);
        }
    }

    public static final class b extends a {

        @NotNull
        public static final b b = null;

        static {
            b = new b();
        }

        private b() {
            super(700, null);
        }
    }

    public static final class c extends a {

        @NotNull
        public static final c b = null;

        static {
            b = new c();
        }

        private c() {
            super(500, null);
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
