package com.yy.hiyo.tools.revenue;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements n {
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
    public static final com.yy.hiyo.dyres.inner.d p = null;
    public static final com.yy.hiyo.dyres.inner.d q = null;
    public static final com.yy.hiyo.dyres.inner.d r = null;
    public static final com.yy.hiyo.dyres.inner.d s = null;
    public static final com.yy.hiyo.dyres.inner.d t = null;
    public static final com.yy.hiyo.dyres.inner.d u = null;
    public static final com.yy.hiyo.dyres.inner.d v = null;
    public static final com.yy.hiyo.dyres.inner.d w = null;
    public static final com.yy.hiyo.dyres.inner.d x = null;
    private static volatile List<com.yy.hiyo.dyres.inner.d> y;
    private static final Object z = null;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.a$a, reason: collision with other inner class name */
    class C2362a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C2362a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("revenue", "bg_calculator_top.png", "8dfb2ad6407d130c239ccb51286ef11c", "https://o-static.ihago.net/cdyres/8dfb2ad6407d130c239ccb51286ef11c/bg_calculator_top.png", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("revenue", "bg_float_game_rank_top.png", "7027010b6e4651c23f237c32f490578a", "https://o-static.ihago.net/cdyres/7027010b6e4651c23f237c32f490578a/bg_float_game_rank_top.png", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("revenue", "bg_people_top.png", "1e809ad7c4582e0a6a15cab39f973540", "https://o-static.ihago.net/cdyres/1e809ad7c4582e0a6a15cab39f973540/bg_people_top.png", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_default_boy.png", "5873cbae371929cf4468dd93e6782b46", "https://o-hk.ihago.net/cdyres/5873cbae371929cf4468dd93e6782b46/icon_cp_default_boy.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_default_girl.png", "60df785271a1cd9c1f3e617f67e988bd", "https://o-hk.ihago.net/cdyres/60df785271a1cd9c1f3e617f67e988bd/icon_cp_default_girl.png", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_female_wave_bg.png", "2a4ccde5713dea1171b7ec30e08e7cf2", "https://o-static.ihago.net/cdyres/2a4ccde5713dea1171b7ec30e08e7cf2/icon_cp_female_wave_bg.png", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_guide_bg.png", "b0ca3c88a309a68f5cd2dd93255938f9", "https://o-static.ihago.net/cdyres/b0ca3c88a309a68f5cd2dd93255938f9/icon_cp_guide_bg.png", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_male_wave_bg.png", "51fe54795470673b1bcc743756bd6958", "https://o-static.ihago.net/cdyres/51fe54795470673b1bcc743756bd6958/icon_cp_male_wave_bg.png", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_mic_default_bg.png", "a98b930795553b46f324f6e800cdb574", "https://o-hk.ihago.net/cdyres/a98b930795553b46f324f6e800cdb574/icon_cp_mic_default_bg.png", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_mic_effect_dialog_bg.png", "eff25ed1735277d03622b95d92616adc", "https://o-static.ihago.net/cdyres/eff25ed1735277d03622b95d92616adc/icon_cp_mic_effect_dialog_bg.png", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("revenue", "icon_cp_mic_effect_panel_bg.png", "b2c8cd40595e1f1f76673536b2c19ef0", "https://o-static.ihago.net/cdyres/b2c8cd40595e1f1f76673536b2c19ef0/icon_cp_mic_effect_panel_bg.png", 0, 0);
        l = new com.yy.hiyo.dyres.inner.d("revenue", "icon_family_float_bg.png", "de5c6ccc96e0824298137818470011fb", "https://o-static.ihago.net/cdyres/de5c6ccc96e0824298137818470011fb/icon_family_float_bg.png", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box.svga", "bf00238a9d64b3810aae537181f21f58", "https://o-static.ihago.net/ctest/bf00238a9d64b3810aae537181f21f58/pk_point_box.svga", 0, 0);
        n = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_bg.svga", "58b7bc08fbe16e8859736f1b3efaed2e", "https://o-static.ihago.net/ctest/58b7bc08fbe16e8859736f1b3efaed2e/pk_point_box_bg.svga", 0, 0);
        o = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_btn.svga", "e3c6f7ca60828084e4fe9ed9ae0b0e12", "https://o-static.ihago.net/ctest/e3c6f7ca60828084e4fe9ed9ae0b0e12/pk_point_box_btn.svga", 0, 0);
        p = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_enter.svga", "847300dd89969efaff0919cdef66c20f", "https://o-static.ihago.net/ctest/847300dd89969efaff0919cdef66c20f/pk_point_box_enter.svga", 0, 0);
        q = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_first_open.svga", "deba5794f252dff2332a941f2b862227", "https://o-static.ihago.net/ctest/deba5794f252dff2332a941f2b862227/pk_point_box_first_open.svga", 0, 0);
        r = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_guide.svga", "4f595639c7b330d1e3a157f362106133", "https://o-static.ihago.net/ctest/4f595639c7b330d1e3a157f362106133/pk_point_box_guide.svga", 0, 0);
        s = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_miss.svga", "da11749e5f1edc26eaa1897cd9b46c20", "https://o-static.ihago.net/ctest/da11749e5f1edc26eaa1897cd9b46c20/pk_point_box_miss.svga", 0, 0);
        t = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_box_miss_first.svga", "deba5794f252dff2332a941f2b862227", "https://o-static.ihago.net/ctest/deba5794f252dff2332a941f2b862227/pk_point_box_miss_first.svga", 0, 0);
        u = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_grab_sucess.svga", "ac089c35df81bcf22fffc1d605e35794", "https://o-static.ihago.net/ctest/ac089c35df81bcf22fffc1d605e35794/pk_point_grab_sucess.svga", 0, 0);
        v = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_miss.svga", "5126f16464d0905dc63cf3985cb29ced", "https://o-static.ihago.net/ctest/5126f16464d0905dc63cf3985cb29ced/pk_point_miss.svga", 0, 0);
        w = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_vip_avatar_anim.png", "f7f80e374a18055e47afbc6d8dd9ea02", "https://o-static.ihago.net/cdyres/f7f80e374a18055e47afbc6d8dd9ea02/pk_point_vip_avatar_anim.png", 0, 0);
        x = new com.yy.hiyo.dyres.inner.d("revenue", "pk_point_vip_user.svga", "650abd9322b7d6bb1fb4095553c09458", "https://o-static.ihago.net/ctest/650abd9322b7d6bb1fb4095553c09458/pk_point_vip_user.svga", 0, 0);
        z = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new a());
    }

    private a() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (y != null) goto L15;
        Object r0 = z;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (y != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x});     // Catch: Throwable -> L11
        Collections.sort(r1, new C2362a(this));     // Catch: Throwable -> L11
        y = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return y;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "revenue";
    }
}
