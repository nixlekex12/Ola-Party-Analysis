package com.yy.hiyo.gamelist;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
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
    private static volatile List<com.yy.hiyo.dyres.inner.d> m;
    private static final Object n = null;

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.a$a, reason: collision with other inner class name */
    class C1872a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1872a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("gamelist", "bbs_channel_live.svga", "d5a44eb5612e2179cfd383f4c86fe036", "https://o-static.ihago.net/cdyres/d5a44eb5612e2179cfd383f4c86fe036/bbs_channel_live.svga", 1, 0);
        b = new com.yy.hiyo.dyres.inner.d("gamelist", "game_coins_award.svga", "a1066e878f3cad23ef63cc321d3c387d", "https://o-static.ihago.net/cdyres/a1066e878f3cad23ef63cc321d3c387d/game_coins_award.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("gamelist", "game_list_collect_tutorial_column_2.svga", "d9f3e1de074ba52b2d690c1d6dc6334e", "https://o-static.ihago.net/cdyres/d9f3e1de074ba52b2d690c1d6dc6334e/game_list_collect_tutorial_column_2.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("gamelist", "game_list_collect_tutorial_column_3.svga", "0d1fc4635d1a144f2bbe466ca198cf60", "https://o-static.ihago.net/cdyres/0d1fc4635d1a144f2bbe466ca198cf60/game_list_collect_tutorial_column_3.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("gamelist", "game_top_friend_online.svga", "28184420e15cf055f22405360b444457", "https://o-static.ihago.net/cdyres/28184420e15cf055f22405360b444457/game_top_friend_online.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("gamelist", "home_card_bg.svga", "bea40f511720ebef36d1088254ddf99b", "https://o-static.ihago.net/cdyres/bea40f511720ebef36d1088254ddf99b/home_card_bg.svga", 1, 0);
        g = new com.yy.hiyo.dyres.inner.d("gamelist", "home_list_item_wipe.svga", "c4b75a87f140a5acb1d6806dbe4284f0", "https://o-static.ihago.net/cdyres/c4b75a87f140a5acb1d6806dbe4284f0/home_list_item_wipe.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("gamelist", "home_list_item_wipe_bisect.svga", "6c7d019df03a4542caf477f1a9eef1a9", "https://o-static.ihago.net/cdyres/6c7d019df03a4542caf477f1a9eef1a9/home_list_item_wipe_bisect.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("gamelist", "home_list_user_tag_anim.svga", "c2424478edf05df6e420a90a23ce8c8d", "https://o-static.ihago.net/cdyres/c2424478edf05df6e420a90a23ce8c8d/home_list_user_tag_anim.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("gamelist", "home_list_user_tag_anim_bisect.svga", "c568f56b2541648d7829132fce49b506", "https://o-static.ihago.net/cdyres/c568f56b2541648d7829132fce49b506/home_list_user_tag_anim_bisect.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("gamelist", "home_rotate_new.svga", "d880938cdacc7f58bf35225747ad35cb", "https://o-static.ihago.net/cdyres/d880938cdacc7f58bf35225747ad35cb/home_rotate_new.svga", 1, 0);
        l = new com.yy.hiyo.dyres.inner.d("gamelist", "svga_game_collect_guide.svga", "ce95eb2a5d65eedda5e5ce2c9bdadc4b", "https://o-static.ihago.net/cdyres/ce95eb2a5d65eedda5e5ce2c9bdadc4b/svga_game_collect_guide.svga", 0, 0);
        n = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (m != null) goto L15;
        Object r0 = n;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (m != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k, l});     // Catch: Throwable -> L11
        Collections.sort(r1, new C1872a(this));     // Catch: Throwable -> L11
        m = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return m;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "gamelist";
    }
}
