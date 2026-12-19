package com.yy.hiyo.channel.plugins.radio;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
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

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.a$a, reason: collision with other inner class name */
    class C1626a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ a a;

        C1626a(a r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("radio", "bg_link_mic.jpg", "fdf8655ea58f4f8d027c8ae09ef45007", "https://o-static.ihago.net/ctest/fdf8655ea58f4f8d027c8ae09ef45007/bg_link_mic.jpg", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("radio", "channel_radio_sound_play.svga", "5cc0ad727bc0f96bb521cf1428dd1ac6", "https://o-static.ihago.net/cdyres/5cc0ad727bc0f96bb521cf1428dd1ac6/channel_radio_sound_play.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("radio", "channel_radio_wave.svga", "a703bed439925a5f166ed33c5ba62550", "https://o-static.ihago.net/cdyres/a703bed439925a5f166ed33c5ba62550/channel_radio_wave.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("radio", "chat_icon_paidlive.png", "c49a519f1a8f745537183d8796fb51db", "https://o-static.ihago.net/cdyres/c49a519f1a8f745537183d8796fb51db/chat_icon_paidlive.png", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("radio", "fangda.svga", "2c9c8b682bbdd8ba2bbbfa7ed74a4ab5", "https://o-static.ihago.net/ctest/2c9c8b682bbdd8ba2bbbfa7ed74a4ab5/fangda.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("radio", "fans_club_guide_anim.svga", "785f3854da7743f3efb4462b8faaebdf", "https://o-static.ihago.net/cdyres/785f3854da7743f3efb4462b8faaebdf/fans_club_guide_anim.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("radio", "live_carton_anim.svga", "91aaee4c15ed69edbc0407392b452d24", "https://o-static.ihago.net/ctest/91aaee4c15ed69edbc0407392b452d24/live_carton_anim.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("radio", "qiqiu1.svga", "8475444562884f75f9ad466c65bbeb82", "https://o-static.ihago.net/ctest/8475444562884f75f9ad466c65bbeb82/qiqiu1.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("radio", "qiqiu2.svga", "8c5f0fea81ed6459d0895e8625c0afcf", "https://o-static.ihago.net/ctest/8c5f0fea81ed6459d0895e8625c0afcf/qiqiu2.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("radio", "qiqiu3.svga", "1a3e95ed5925d2dd3966b915a3978b5e", "https://o-static.ihago.net/ctest/1a3e95ed5925d2dd3966b915a3978b5e/qiqiu3.svga", 0, 0);
        k = new com.yy.hiyo.dyres.inner.d("radio", "qiqiu4.svga", "2f3da66434e29224df562e8c8f477413", "https://o-static.ihago.net/ctest/2f3da66434e29224df562e8c8f477413/qiqiu4.svga", 0, 0);
        l = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_1.mp3", "34c0cb7f4c09387b7e199fe77d580eca", "https://o-static.ihago.net/cdyres/34c0cb7f4c09387b7e199fe77d580eca/radio_sound_1.mp3", 0, 0);
        m = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_2.mp3", "21fa285bb50c939b10f65e2a7234286b", "https://o-static.ihago.net/cdyres/21fa285bb50c939b10f65e2a7234286b/radio_sound_2.mp3", 0, 0);
        n = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_3.mp3", "8db830af769bac16f97ba3f273bb4a39", "https://o-static.ihago.net/cdyres/8db830af769bac16f97ba3f273bb4a39/radio_sound_3.mp3", 0, 0);
        o = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_4.mp3", "5047c949304e7bc68cca975e025df667", "https://o-static.ihago.net/cdyres/5047c949304e7bc68cca975e025df667/radio_sound_4.mp3", 0, 0);
        p = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_5.mp3", "4c1c085a8612468fb9eb1c77123d80a0", "https://o-static.ihago.net/cdyres/4c1c085a8612468fb9eb1c77123d80a0/radio_sound_5.mp3", 0, 0);
        q = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_6.mp3", "b7da3c8eaeebb85b793b18e37db730e6", "https://o-static.ihago.net/cdyres/b7da3c8eaeebb85b793b18e37db730e6/radio_sound_6.mp3", 0, 0);
        r = new com.yy.hiyo.dyres.inner.d("radio", "radio_sound_7.mp3", "1fdf393019646fe383e46c270fcfbfa5", "https://o-static.ihago.net/cdyres/1fdf393019646fe383e46c270fcfbfa5/radio_sound_7.mp3", 0, 0);
        s = new com.yy.hiyo.dyres.inner.d("radio", "star1.svga", "b8cbbad7c717274eb15c2039cf600c8c", "https://o-static.ihago.net/ctest/b8cbbad7c717274eb15c2039cf600c8c/star1.svga", 0, 0);
        t = new com.yy.hiyo.dyres.inner.d("radio", "star2.svga", "8cec987ce5c7e15c935303c36c74ea19", "https://o-static.ihago.net/ctest/8cec987ce5c7e15c935303c36c74ea19/star2.svga", 0, 0);
        u = new com.yy.hiyo.dyres.inner.d("radio", "star3.svga", "e2491c706f683487739d78e63e99026e", "https://o-static.ihago.net/ctest/e2491c706f683487739d78e63e99026e/star3.svga", 0, 0);
        v = new com.yy.hiyo.dyres.inner.d("radio", "star4.svga", "93d5c3f50806d8df7748b3a402ab82d9", "https://o-static.ihago.net/ctest/93d5c3f50806d8df7748b3a402ab82d9/star4.svga", 0, 0);
        w = new com.yy.hiyo.dyres.inner.d("radio", "sticker_delete_start.svga", "8aee43625b0dd2247ed91b914a60d781", "https://o-static.ihago.net/cdyres/8aee43625b0dd2247ed91b914a60d781/sticker_delete_start.svga", 0, 0);
        x = new com.yy.hiyo.dyres.inner.d("radio", "sticker_delete_success.svga", "1bc40cc760e3c861c2ec75ca3c373b26", "https://o-static.ihago.net/cdyres/1bc40cc760e3c861c2ec75ca3c373b26/sticker_delete_success.svga", 0, 0);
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
        Collections.sort(r1, new C1626a(this));     // Catch: Throwable -> L11
        y = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return y;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "radio";
    }
}
