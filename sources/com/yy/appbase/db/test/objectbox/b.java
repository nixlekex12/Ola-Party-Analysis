package com.yy.appbase.db.test.objectbox;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final a c = null;

    @NotNull
    private static AtomicBoolean d;
    private final int a;

    @NotNull
    private String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        d = new AtomicBoolean(false);
    }

    public b() {
        this.a = 100000;
        this.b = "ReadWriteTest";
    }

    public static final /* synthetic */ int a(b r0) {
        return r0.a;
    }

    public static final /* synthetic */ AtomicBoolean b() {
        return d;
    }

    public static final /* synthetic */ String c(b r0) {
        return r0.b;
    }
}
