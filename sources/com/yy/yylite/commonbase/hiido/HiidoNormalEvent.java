package com.yy.yylite.commonbase.hiido;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class HiidoNormalEvent {

    @NotNull
    public static final a c = null;

    @NotNull
    private static String d;

    @NotNull
    private static String e;

    @NotNull
    private static String f;

    @NotNull
    private final String a;

    @NotNull
    private b b;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface ExtValueKey {
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface NormalDimensKey {
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface NormalValueKey {
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface TypeDef {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
        d = "event_name";
        e = "sub_name";
        f = "event_type";
    }

    public HiidoNormalEvent(@NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "eventName");
        Intrinsics.checkNotNullParameter(r4, "subName");
        Intrinsics.checkNotNullParameter(r5, "sessionId");
        this.a = r5;
        this.b = new b(r3 + '_' + r4);
        g("once");
        c(d, r3);
        c(e, r4);
    }

    private final HiidoNormalEvent g(String r3) {
        this.b.c().put(f, r3);
        return this;
    }

    @NotNull
    public final b a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final HiidoNormalEvent c(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.b.a().put(r2, r3);
        return this;
    }

    @NotNull
    public final HiidoNormalEvent d(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "dimens");
        this.b.a().putAll(r2);
        return this;
    }

    @NotNull
    public final HiidoNormalEvent e(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.b.c().put(r2, r3);
        return this;
    }

    @NotNull
    public final HiidoNormalEvent f(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "dimens");
        this.b.c().putAll(r2);
        return this;
    }

    @NotNull
    public final HiidoNormalEvent h(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.b.c().put(r2, r3);
        return this;
    }

    @NotNull
    public final HiidoNormalEvent i(@NotNull Map<String, String> r2) {
        Intrinsics.checkNotNullParameter(r2, "extras");
        this.b.c().putAll(r2);
        return this;
    }

    @NotNull
    public final HiidoNormalEvent j(@NotNull String r2, @NotNull Number r3, @NotNull CalActionDefine r4) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        Intrinsics.checkNotNullParameter(r4, "cal");
        com.yy.hiidostatis.message.module.sessionreport.e r0 = new com.yy.hiidostatis.message.module.sessionreport.e(r4.getCalAction(), r2, r3);
        this.b.d().put(r2, r0);
        return this;
    }

    @NotNull
    public String toString() {
        return "HiidoNormalEvent(sessionId='" + this.a + "', hiidoEvent=" + this.b + ')';
    }
}
