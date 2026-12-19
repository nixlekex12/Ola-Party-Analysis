package com.yy.game.gamerecom;

import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final LinkedHashSet<String> b = null;

    @NotNull
    private static String c;

    @NotNull
    private static String d;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a() {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "back_pop_cancel_click").p("gid", g()).p("recommend_gid", h()));
        }

        public final void b() {
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "back_pop_sure_click").p("gid", g()).p("recommend_gid", h()));
        }

        public final void c(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r4, "triggerType");
            Intrinsics.checkNotNullParameter(r5, "clickGid");
            Intrinsics.checkNotNullParameter(r6, "locationn");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "game_downloaded_finish").p("trigger_type", r4).p("gid", g()).p("recommend_gid", r5).p("location_id", r6));
        }

        public final int d(@Nullable String r4, @Nullable List<com.yy.game.gamerecom.bean.a> r5) {
            if (r.f(r5) == false) goto L5;
            return 0;
        L5:
            if (p1.G(r4) == false) goto L24;
            if (r5 == null) goto L25;
            Iterator<com.yy.game.gamerecom.bean.a> r0 = r5.iterator();
        L9:
            if (r0.hasNext() == false) goto L26;
            com.yy.game.gamerecom.bean.a r1 = r0.next();
            if ((r1 instanceof com.yy.game.gamerecom.bean.c) == false) goto L9;
            if (Intrinsics.c(r4, ((com.yy.game.gamerecom.bean.c) r1).b()) == false) goto L9;
            return r5.indexOf(r1);
        L26:
            return 0;
        L25:
            return 0;
        L24:
            return 0;
        }

        @NotNull
        public final List<String> e() {
            return kotlin.collections.r.X0(e.a());
        }

        @NotNull
        public final String f(@Nullable List<? extends com.yy.game.gamerecom.bean.a> r4) {
            String r0 = "";
            if (r4 == null) goto L10;
            Iterator<T> r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L10;
            com.yy.game.gamerecom.bean.a r1 = (com.yy.game.gamerecom.bean.a) r5.next();
            if ((r1 instanceof com.yy.game.gamerecom.bean.c) == false) goto L6;
            r0 = r0 + ((com.yy.game.gamerecom.bean.c) r1).b() + '#';
        L10:
            h.A0(r0, "#");
            return r0;
        }

        @NotNull
        public final String g() {
            return e.b();
        }

        @NotNull
        public final String h() {
            return e.c();
        }

        public final void i(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r4, "triggerType");
            Intrinsics.checkNotNullParameter(r5, "clickGid");
            Intrinsics.checkNotNullParameter(r6, "locationn");
            Intrinsics.checkNotNullParameter(r7, "ifDownload");
            Intrinsics.checkNotNullParameter(r8, "cid");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "pop_game_click").p("trigger_type", r4).p("gid", g()).p("room_id", r8).p("recommend_gid", r5).p("location_id", r6).p("if_downloaded", r7));
        }

        public final void j(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "triggerType");
            Intrinsics.checkNotNullParameter(r5, "cid");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "pop_show").p("trigger_type", r4).p("gid", g()).p("recommend_gid", h()).p("room_id", r5));
        }

        public final void k(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "triggerType");
            Intrinsics.checkNotNullParameter(r5, "recommendId");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "pop_show").p("trigger_type", r4).p("gid", g()).p("recommend_gid", r5));
        }

        public final void l(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "cid");
            if (r3 == true) goto L5;
            e.a().remove(r2);
            return;
        L5:
            if (r.t(e.a()) < 300) goto L7;
            String r4 = (String) kotlin.collections.r.c0(e.a(), 0);
            e.a().remove(r4);
        L7:
            e.a().add(r2);
        }

        public final void m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            e.d(r2);
        }

        public final void n(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "triggerType");
            Intrinsics.checkNotNullParameter(r5, "clickGid");
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20040237").p("function_id", "succ_open_game").p("trigger_type", r4).p("gid", g()).p("recommend_gid", r5));
        }
    }

    static {
        a = new a(null);
        b = new LinkedHashSet(300);
        c = "";
        d = "";
    }

    public static final /* synthetic */ LinkedHashSet a() {
        return b;
    }

    public static final /* synthetic */ String b() {
        return c;
    }

    public static final /* synthetic */ String c() {
        return d;
    }

    public static final /* synthetic */ void d(String r0) {
        c = r0;
    }
}
