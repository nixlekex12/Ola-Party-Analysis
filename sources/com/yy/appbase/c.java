package com.yy.appbase;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements n {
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
        final /* synthetic */ c a;

        a(c r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("appbase", "coins_game_double_svga0.svga", "ca4d79e552824a59aca655b653a5749f", "https://o-static.ihago.net/ctest/ca4d79e552824a59aca655b653a5749f/coins_game_double_svga0.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("appbase", "coins_game_double_svga1.svga", "4b8940aa99dc380f6d3f80f0f40a78d1", "https://o-static.ihago.net/ctest/4b8940aa99dc380f6d3f80f0f40a78d1/coins_game_double_svga1.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("appbase", "coins_game_double_svga2.svga", "fd0ddd778c56f7cbd294f291e13fa5e4", "https://o-static.ihago.net/ctest/fd0ddd778c56f7cbd294f291e13fa5e4/coins_game_double_svga2.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("appbase", "coins_game_double_svga3.svga", "24e36a99570680b7a7a66b4e74fb14d3", "https://o-static.ihago.net/ctest/24e36a99570680b7a7a66b4e74fb14d3/coins_game_double_svga3.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("appbase", "coins_game_double_svga4.svga", "af77eb50651382377ef3bd5076003107", "https://o-static.ihago.net/ctest/af77eb50651382377ef3bd5076003107/coins_game_double_svga4.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("appbase", "icon_master_tag.png", "77f62cfc01bb2502eebe2aef4954f04d", "https://o-static.ihago.net/ctest/77f62cfc01bb2502eebe2aef4954f04d/icon_master_tag.png", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("appbase", "icon_super_master_tag.png", "cb411fba2c8526947b19dddd077ae6bb", "https://o-static.ihago.net/ctest/cb411fba2c8526947b19dddd077ae6bb/icon_super_master_tag.png", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("appbase", "more_game_switch.svga", "3c43ed405030740ed02d3c895e4dadc7", "https://o-static.ihago.net/cdyres/3c43ed405030740ed02d3c895e4dadc7/more_game_switch.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("appbase", "svga_common_in_room.svga", "2eac064b8fd8935da3a8a9580ee0d7b8", "https://o-static.ihago.net/cdyres/2eac064b8fd8935da3a8a9580ee0d7b8/svga_common_in_room.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("appbase", "tab_global.svga", "d5b8cb574ad31ef0940ff5485445f585", "https://o-static.ihago.net/cdyres/d5b8cb574ad31ef0940ff5485445f585/tab_global.svga", 1, 0);
        k = new com.yy.hiyo.dyres.inner.d("appbase", "tab_recommend.svga", "7136c69dce27f9a9ec3fac5cbc83d85c", "https://o-static.ihago.net/cdyres/7136c69dce27f9a9ec3fac5cbc83d85c/tab_recommend.svga", 1, 0);
        m = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new c());
    }

    private c() {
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
        return "appbase";
    }
}
