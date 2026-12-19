package com.yy.hiyo.channel.plugins.chat.theme.data;

import com.yy.appbase.callback.e;
import com.yy.appbase.data.o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.ThemeInfo;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends o {

    @NotNull
    private final e e;

    @Nullable
    private ThemeInfo f;

    @Nullable
    private List<String> g;

    @Nullable
    private ThemeLevel h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.chat.theme.data.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1565a {

        @Nullable
        private ThemeInfo a;

        @Nullable
        private List<String> b;

        @Nullable
        private ThemeLevel c;
        private e d;

        public C1565a() {
        }

        @NotNull
        public final a a() {
            e r1 = this.d;
            if (r1 != null) goto L6;
            Intrinsics.x("listener");
            r1 = null;
        L6:
            return new a(r1, this.a, this.b, this.c);
        }

        @NotNull
        public final C1565a b(@NotNull ThemeLevel r2) {
            Intrinsics.checkNotNullParameter(r2, "level");
            this.c = r2;
            return this;
        }

        @NotNull
        public final C1565a c(@NotNull e r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.d = r2;
            return this;
        }

        @NotNull
        public final C1565a d(@NotNull ThemeInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "theme");
            this.a = r2;
            return this;
        }

        @NotNull
        public final C1565a e(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "urls");
            this.b = r2;
            return this;
        }
    }

    public a(@NotNull e r2, @Nullable ThemeInfo r3, @Nullable List<String> r4, @Nullable ThemeLevel r5) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        super("", "", "", r2);
        this.e = r2;
        this.f = r3;
        this.g = r4;
        this.h = r5;
    }

    @Nullable
    public final ThemeLevel d() {
        return this.h;
    }

    @Nullable
    public final ThemeInfo e() {
        return this.f;
    }

    @Nullable
    public final List<String> f() {
        return this.g;
    }
}
