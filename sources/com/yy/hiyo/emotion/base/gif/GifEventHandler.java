package com.yy.hiyo.emotion.base.gif;

import com.yy.yylite.commonbase.hiido.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GifEventHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface GifEvent {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public GifEventHandler() {
        this.a = k.b(GifEventHandler$eventMap$2.INSTANCE);
    }

    private final com.yy.yylite.commonbase.hiido.a b(@GifEvent int r5) {
        com.yy.yylite.commonbase.hiido.a r6 = c(r5);
        if (r6 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o();
        r0.d(r6.h()).c(r6.g()).m(r6.j()).s(r6.k());
        r0.q(r6.i());
        return null;
    L7:
        return null;
    }

    private final Map<Integer, com.yy.yylite.commonbase.hiido.a> d() {
        return (Map) this.a.getValue();
    }

    public final void a(@GifEvent int r2, @Nullable com.yy.yylite.commonbase.hiido.a r3) {
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r2);
        d().put(r4, r3);
        return;
    }

    @Nullable
    public final com.yy.yylite.commonbase.hiido.a c(@GifEvent int r2) {
        return d().get(Integer.valueOf(r2));
    }

    public final void e(@GifEvent int r1) {
        com.yy.yylite.commonbase.hiido.a r2 = b(r1);
        if (r2 == null) goto L6;
        i.O(r2);
        return;
    }
}
