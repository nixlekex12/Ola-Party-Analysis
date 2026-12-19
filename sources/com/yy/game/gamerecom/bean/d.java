package com.yy.game.gamerecom.bean;

import com.yy.base.utils.p1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    @NotNull
    private final Map<String, a> a;

    public static final class a {

        @Nullable
        private final String a;
        private final int b;
        private final boolean c;

        public a(@Nullable String r1, int r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Nullable
        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.c;
        }

        @NotNull
        public String toString() {
            return "Config(gameId=" + this.a + ", threshold=" + this.b + ", triggerWhenExit:" + this.c + ')';
        }
    }

    public d() {
        this.a = new LinkedHashMap();
    }

    public final void a(@Nullable String r3, @Nullable Integer r4, boolean r5) {
        if (p1.G(r3) == false) goto L7;
        if (r4 == null) goto L8;
        Map<String, a> r0 = this.a;
        Intrinsics.e(r3);
        r0.put(r3, new a(r3, r4.intValue(), r5));
        return;
    L8:
        return;
    }

    @Nullable
    public final a b(@Nullable String r2) {
        if (p1.G(r2) == true) goto L7;
        return null;
    L7:
        return this.a.get(r2);
    }

    @NotNull
    public String toString() {
        return "RecomGameConfig(configs=" + this.a + ')';
    }
}
