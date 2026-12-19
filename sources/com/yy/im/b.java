package com.yy.im;

import com.yy.hiyo.dyres.inner.n;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements n {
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
    private static volatile List<com.yy.hiyo.dyres.inner.d> k;
    private static final Object l = null;

    class a implements Comparator<com.yy.hiyo.dyres.inner.d> {
        final /* synthetic */ b a;

        a(b r1) {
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
        a = new com.yy.hiyo.dyres.inner.d("im", "face.svga", "bef7479bae5a62d594d698a3de15b9bf", "https://o-static.ihago.net/ctest/bef7479bae5a62d594d698a3de15b9bf/face.svga", 0, 0);
        b = new com.yy.hiyo.dyres.inner.d("im", "im_emoji_full_cry.svga", "9c9944cd1181784ed889637c2fbafd0e", "https://o-static.ihago.net/ctest/9c9944cd1181784ed889637c2fbafd0e/im_emoji_full_cry.svga", 0, 0);
        c = new com.yy.hiyo.dyres.inner.d("im", "im_emoji_full_heart.svga", "367a68db8b7c4222fb2b2ddb9bdd72ef", "https://o-static.ihago.net/ctest/367a68db8b7c4222fb2b2ddb9bdd72ef/im_emoji_full_heart.svga", 0, 0);
        d = new com.yy.hiyo.dyres.inner.d("im", "im_emoji_full_smile.svga", "fde26b8b0e424de3b459634a4401cc52", "https://o-static.ihago.net/ctest/fde26b8b0e424de3b459634a4401cc52/im_emoji_full_smile.svga", 0, 0);
        e = new com.yy.hiyo.dyres.inner.d("im", "im_in_live.svga", "5c9b4fa8938b794ee17e458752a84a37", "https://o-static.ihago.net/cdyres/5c9b4fa8938b794ee17e458752a84a37/im_in_live.svga", 0, 0);
        f = new com.yy.hiyo.dyres.inner.d("im", "im_in_party.svga", "492cffca4f895b3068f2c078c03ce040", "https://o-static.ihago.net/cdyres/492cffca4f895b3068f2c078c03ce040/im_in_party.svga", 0, 0);
        g = new com.yy.hiyo.dyres.inner.d("im", "im_interactive_emoji_cry.svga", "81f9fd3d2ea8cb7481d72ba18c3d8731", "https://o-static.ihago.net/ctest/81f9fd3d2ea8cb7481d72ba18c3d8731/im_interactive_emoji_cry.svga", 0, 0);
        h = new com.yy.hiyo.dyres.inner.d("im", "im_interactive_emoji_heart.svga", "6e6064e26bf00780ec39ea727be214d1", "https://o-static.ihago.net/ctest/6e6064e26bf00780ec39ea727be214d1/im_interactive_emoji_heart.svga", 0, 0);
        i = new com.yy.hiyo.dyres.inner.d("im", "im_interactive_emoji_smile.svga", "945b996fdfe6e05845a9d4a62ea0d151", "https://o-static.ihago.net/ctest/945b996fdfe6e05845a9d4a62ea0d151/im_interactive_emoji_smile.svga", 0, 0);
        j = new com.yy.hiyo.dyres.inner.d("im", "im_post_like.svga", "7b2e6238a85f2afce1051491feaacc64", "https://o-static.ihago.net/ctest/7b2e6238a85f2afce1051491feaacc64/im_post_like.svga", 0, 0);
        l = new Object();
        com.yy.hiyo.dyres.inner.c.a.b(new b());
    }

    private b() {
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final List<com.yy.hiyo.dyres.inner.d> getAllRes() {
        if (k != null) goto L15;
        Object r0 = l;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (k != null) goto L9;
        List r1 = Arrays.asList(new com.yy.hiyo.dyres.inner.d[]{a, b, c, d, e, f, g, h, i, j});     // Catch: Throwable -> L11
        Collections.sort(r1, new a(this));     // Catch: Throwable -> L11
        k = Collections.unmodifiableList(r1);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return k;
    }

    @Override // com.yy.hiyo.dyres.inner.n
    public final String moduleId() {
        return "im";
    }
}
