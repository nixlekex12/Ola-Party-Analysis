package com.yy.hiyo.channel.base;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements com.yy.hiyo.dyres.inner.n {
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
    private static volatile List<com.yy.hiyo.dyres.inner.d> l;
    private static final Object m = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ h a;

        a(h r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("channel-base", "avatar_in_channel_wave.svga", "01e5f93b7919a4c6666caadf7f5ef32e", "https://o-static.ihago.net/ctest/01e5f93b7919a4c6666caadf7f5ef32e/avatar_in_channel_wave.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("channel-base", "dialog_bg_pick_me_send_gift_tips.png", "9806ea774d4f419ed49bb7589a0eb1e1", "https://o-static.ihago.net/cdyres/9806ea774d4f419ed49bb7589a0eb1e1/dialog_bg_pick_me_send_gift_tips.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("channel-base", "follow_avatar_in_channel_wave.svga", "7e128de56965e77c43520c171c508917", "https://o-static.ihago.net/ctest/7e128de56965e77c43520c171c508917/follow_avatar_in_channel_wave.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("channel-base", "follow_avatar_in_video_wave.svga", "e92140af65632a3b58dfc9bdae912d0b", "https://o-static.ihago.net/ctest/e92140af65632a3b58dfc9bdae912d0b/follow_avatar_in_video_wave.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("channel-base", "interactive_search_online.svga", "2eac064b8fd8935da3a8a9580ee0d7b8", "https://o-hk.ihago.net/cdyres/2eac064b8fd8935da3a8a9580ee0d7b8/interactive_search_online.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("channel-base", "loading_to_room.svga", "bb37ae5806e32c555d3b8b98688b3ef3", "https://o-static.ihago.net/ctest/bb37ae5806e32c555d3b8b98688b3ef3/loading_to_room.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("channel-base", "ludo_matching.svga", "f5183cd7ebe2c8401981ba779db00268", "https://o-static.ihago.net/ctest/f5183cd7ebe2c8401981ba779db00268/ludo_matching.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("channel-base", "profile_avatar_in_channel.svga", "62b0e50a970839c4a5abca488cd01749", "https://o-static.ihago.net/ctest/62b0e50a970839c4a5abca488cd01749/profile_avatar_in_channel.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("channel-base", "profile_bg_in_channel.svga", "700c9a20adf48f2690f9ca951b2ac659", "https://o-static.ihago.net/ctest/700c9a20adf48f2690f9ca951b2ac659/profile_bg_in_channel.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("channel-base", "search_room_live.svga", "aa55f3cb4bcbdafe084bc5e2f70f1f83", "https://o-static.ihago.net/cdyres/aa55f3cb4bcbdafe084bc5e2f70f1f83/search_room_live.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("channel-base", "slide_up_guide.svga", "ad5cbd56fe5429f6ba735b8ecb7b1c28", "https://o-static.ihago.net/cdyres/ad5cbd56fe5429f6ba735b8ecb7b1c28/slide_up_guide.svga", 0, 0);
        m = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new h());
    }

    private h() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (l != null) goto L15;
        Object r0 = m;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (l != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        l = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return l;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "channel-base";
    }
}
