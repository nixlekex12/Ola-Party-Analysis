package com.yy.hiyo.user;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements com.yy.hiyo.dyres.inner.n {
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
    public static final com.yy.hiyo.dyres.inner.d n = null;
    public static final com.yy.hiyo.dyres.inner.d o = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> p;
    private static final Object q = null;

    /* JADX INFO: renamed from: com.yy.hiyo.user.a$a, reason: collision with other inner class name */
    class C2388a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2388a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("user", "bg_honor_share.png", "2ebcea0909ea54ff8f413bb3857ee3ef", "https://o-static.ihago.net/ctest/2ebcea0909ea54ff8f413bb3857ee3ef/bg_honor_share.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("user", "channel_chat.svga", "2020b83750104688b8b155432cf15915", "https://o-static.ihago.net/ctest/2020b83750104688b8b155432cf15915/channel_chat.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("user", "channel_live.svga", "4fe845f964c7ec60e6e7439dcfd05ba8", "https://o-static.ihago.net/ctest/4fe845f964c7ec60e6e7439dcfd05ba8/channel_live.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("user", "channel_ring.svga", "ada091e2311c835ced4f1fb9c4b854f3", "https://o-static.ihago.net/ctest/ada091e2311c835ced4f1fb9c4b854f3/channel_ring.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("user", "dress_create_guide_bg.png", "fe953975434c9c3b9ad6f326e08ab356", "https://o-static.ihago.net/cdyres/fe953975434c9c3b9ad6f326e08ab356/dress_create_guide_bg.png", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("user", "per_info_like.svga", "5e191eff92e2c3e96ade24d2349956ec", "https://o-static.ihago.net/ctest/5e191eff92e2c3e96ade24d2349956ec/per_info_like.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("user", "per_info_status_live.svga", "5c9b4fa8938b794ee17e458752a84a37", "https://o-static.ihago.net/ctest/5c9b4fa8938b794ee17e458752a84a37/per_info_status_live.svga", 1, 0);
        h = new com.yy.hiyo.dyres.inner.d("user", "per_info_status_party.svga", "bc8328a9cd40e00190bb07e6e7cd311e", "https://o-static.ihago.net/ctest/bc8328a9cd40e00190bb07e6e7cd311e/per_info_status_party.svga", 1, 0);
        i = new com.yy.hiyo.dyres.inner.d("user", "profile_like.svga", "f80f65c240614b89445f36a47e7184e7", "https://o-static.ihago.net/ctest/f80f65c240614b89445f36a47e7184e7/profile_like.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("user", "solo_show_loading.svga", "8773df21dccd65d6866bf092ad775eac", "https://o-static.ihago.net/cdyres/8773df21dccd65d6866bf092ad775eac/solo_show_loading.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("user", "svga_profile_in_room_ring.svga", "68663af74e7825b19d45dafa0f252f3e", "https://o-static.ihago.net/cdyres/68663af74e7825b19d45dafa0f252f3e/svga_profile_in_room_ring.svga", 0, 0);
        l = new com.yy.hiyo.dyres.inner.d("user", "svga_profile_in_room_sound.svga", "2b786df667233d8332116e1976a36623", "https://o-static.ihago.net/cdyres/2b786df667233d8332116e1976a36623/svga_profile_in_room_sound.svga", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("user", "svga_profile_status_in_room.svga", "7f040ed573d3904fc4be88f169264bf2", "https://o-static.ihago.net/cdyres/7f040ed573d3904fc4be88f169264bf2/svga_profile_status_in_room.svga", 0, 0);
        n = new com.yy.hiyo.dyres.inner.d("user", "user_level_upgrade_bg.svga", "7095b33489c8490067c434d501fc3f63", "https://o-static.ihago.net/ctest/7095b33489c8490067c434d501fc3f63/user_level_upgrade_bg.svga", 1, 0);
        o = new com.yy.hiyo.dyres.inner.d("user", "user_profile_like_new.svga", "1fc842d1b1146137c1168d9d56dab17d", "https://o-static.ihago.net/cdyres/1fc842d1b1146137c1168d9d56dab17d/user_profile_like_new.svga", 0, 0);
        q = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (p != null) goto L15;
        Object r0 = q;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (p != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2388a(this));     // Catch: Throwable -> L11
        p = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return p;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "user";
    }
}
