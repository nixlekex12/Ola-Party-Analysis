package com.yy.hiyo.channel.creator;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements com.yy.hiyo.dyres.inner.n {
    public static final com.yy.hiyo.dyres.inner.d a = null;
    public static final com.yy.hiyo.dyres.inner.d b = null;
    public static final com.yy.hiyo.dyres.inner.d c = null;
    public static final com.yy.hiyo.dyres.inner.d d = null;
    public static final com.yy.hiyo.dyres.inner.d e = null;
    public static final com.yy.hiyo.dyres.inner.d f = null;
    public static final com.yy.hiyo.dyres.inner.d g = null;
    public static final com.yy.hiyo.dyres.inner.d h = null;
    public static final com.yy.hiyo.dyres.inner.d i = null;
    public static final com.yy.hiyo.dyres.inner.d j = null;
    public static final com.yy.hiyo.dyres.inner.d k = null;
    public static final com.yy.hiyo.dyres.inner.d l = null;
    public static final com.yy.hiyo.dyres.inner.d m = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> n;
    private static final Object o = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        public int a(com.yy.hiyo.dyres.inner.d r3, com.yy.hiyo.dyres.inner.d r4) {
            return Long.compare(r3.e(), r4.e());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(com.yy.hiyo.dyres.inner.d r1, com.yy.hiyo.dyres.inner.d r2) {
            return a(r1, r2);
        }
    }

    static {
        a = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_party_chat.svga", "5890817a7ef320cd39122008138c9a53", "https://o-static.ihago.net/cdyres/5890817a7ef320cd39122008138c9a53/bg_channel_party_chat.svga", 1, 0);
        b = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_party_date.svga", "0560cf9a4c4c99843577e8080f3fa2b5", "https://o-static.ihago.net/cdyres/0560cf9a4c4c99843577e8080f3fa2b5/bg_channel_party_date.svga", 1, 0);
        c = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_party_game.svga", "412a49c072a1d351b373729483ba26f1", "https://o-static.ihago.net/cdyres/412a49c072a1d351b373729483ba26f1/bg_channel_party_game.svga", 1, 0);
        d = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_party_ktv.svga", "f04cc6f1698be5eed0eacca5b37a4bb5", "https://o-static.ihago.net/cdyres/f04cc6f1698be5eed0eacca5b37a4bb5/bg_channel_party_ktv.svga", 1, 0);
        e = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_party_movie.svga", "3c6a0ebb5ea3b3180afb18922a436b14", "https://o-static.ihago.net/cdyres/3c6a0ebb5ea3b3180afb18922a436b14/bg_channel_party_movie.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_radio_bottom.svga", "cefbcd8df9edda65bc0bd98bd1172908", "https://o-static.ihago.net/cdyres/cefbcd8df9edda65bc0bd98bd1172908/bg_channel_radio_bottom.svga", 1, 0);
        g = new com.yy.hiyo.dyres.inner.d("channel-creator", "bg_channel_radio_top.svga", "c6961736269db31142992491b625765a", "https://o-static.ihago.net/cdyres/c6961736269db31142992491b625765a/bg_channel_radio_top.svga", 1, 0);
        h = new com.yy.hiyo.dyres.inner.d("channel-creator", "create_party_go_chat.svga", "f96394bbfe14ad987d1ae2b6724a6553", "https://o-static.ihago.net/cdyres/f96394bbfe14ad987d1ae2b6724a6553/create_party_go_chat.svga", 1, 0);
        i = new com.yy.hiyo.dyres.inner.d("channel-creator", "create_party_go_date.svga", "ddbc66bff5ee21c102d5e1bd4e1ab140", "https://o-static.ihago.net/cdyres/ddbc66bff5ee21c102d5e1bd4e1ab140/create_party_go_date.svga", 1, 0);
        j = new com.yy.hiyo.dyres.inner.d("channel-creator", "create_party_go_game.svga", "cb1509445b615ab5acbaef39175dfd07", "https://o-static.ihago.net/cdyres/cb1509445b615ab5acbaef39175dfd07/create_party_go_game.svga", 1, 0);
        k = new com.yy.hiyo.dyres.inner.d("channel-creator", "create_party_go_ktv.svga", "93c3cf939818025b06866b6ff4871b06", "https://o-static.ihago.net/cdyres/93c3cf939818025b06866b6ff4871b06/create_party_go_ktv.svga", 1, 0);
        l = new com.yy.hiyo.dyres.inner.d("channel-creator", "create_party_go_movie.svga", "0ff8b00d81b236a7f7250f4d41bfbb0a", "https://o-static.ihago.net/cdyres/0ff8b00d81b236a7f7250f4d41bfbb0a/create_party_go_movie.svga", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("channel-creator", "party_creator_seat__sound_wave.svga", "c9bc181988ce172bae4cb8eb440c91ed", "https://o-static.ihago.net/cdyres/c9bc181988ce172bae4cb8eb440c91ed/party_creator_seat__sound_wave.svga", 0, 0);
        o = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new n());
    }

    private n() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (n != null) goto L15;
        Object r0 = o;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (n != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k, l, m});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        n = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return n;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "channel-creator";
    }
}
