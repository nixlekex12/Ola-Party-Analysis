package com.yy.hiyo.videorecord.utils;

import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static String b;

    static {
        a = new a();
        b = "shooting";
    }

    private a() {
    }

    private final void d(Pair<String, String> r3) {
        b(r.g(new Pair[]{r3}));
    }

    @NotNull
    public final String a(long r4) {
        if (r4 != 2) goto L7;
        return "photo";
    L7:
        if (r4 != 4) goto L10;
        return "video";
    L10:
        return "";
    }

    public final void b(@NotNull List<Pair<String, String>> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Pair r1 = (Pair) r5.next();
        r0.p((String) r1.getFirst(), (String) r1.getSecond());
        goto L4
    L6:
        i.O(r0);
    }

    public final void c(@NotNull Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r4, "datas");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, String> r1 = r5.next();
        r0.p(r1.getKey(), r1.getValue());
        goto L4
    L6:
        i.O(r0);
    }

    public final void e(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "category");
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_tab"), new Pair("category_id", r5), new Pair("music_select_entrance", b)}));
    }

    public final void f(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        d(new Pair("function_id", r3));
    }

    public final void g(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "func");
        h(r2, a(r3));
    }

    public final void h(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "func");
        Intrinsics.checkNotNullParameter(r5, "mode");
        b(r.g(new Pair[]{new Pair("function_id", r4), new Pair("mask_mode", r5)}));
    }

    public final void i() {
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_his_click")}));
    }

    public final void j(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pgType");
        b(r.g(new Pair[]{new Pair("function_id", "sticker_click"), new Pair("edit_source", r5)}));
    }

    public final void k(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "func");
        Intrinsics.checkNotNullParameter(r5, "mode");
        Intrinsics.checkNotNullParameter(r6, "maskId");
        b(r.g(new Pair[]{new Pair("function_id", r4), new Pair("mask_mode", r5), new Pair("mask_id", r6)}));
    }

    public final void l(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "func");
        b(r.g(new Pair[]{new Pair("function_id", r4), new Pair("music_select_entrance", b)}));
    }

    public final void m(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "songId");
        Intrinsics.checkNotNullParameter(r6, "pgType");
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_mus_click"), new Pair("music_pg_type", r6), new Pair("song_id", r5)}));
    }

    public final void n(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pgType");
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_show"), new Pair("music_pg_type", r5)}));
    }

    public final void o() {
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_ranks_click")}));
    }

    public final void p(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "source");
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_find_click"), new Pair("find_source", r5)}));
    }

    public final void q() {
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_singer_click")}));
    }

    public final void r(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "musicId");
        b(r.g(new Pair[]{new Pair("function_id", "music_pg_add"), new Pair("song_id", r5), new Pair("music_select_entrance", b)}));
    }

    public final void s(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "pgType");
        b(r.g(new Pair[]{new Pair("function_id", "filter_click"), new Pair("edit_source", r5)}));
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        b = r2;
    }
}
