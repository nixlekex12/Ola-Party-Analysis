package com.yy.appbase.resource.file;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ResPersistUtils {
    public static String a = "ResPersist";
    private static u b;

    public static final enum Dir extends Enum<Dir> {
        private static final /* synthetic */ Dir[] $VALUES = null;
        public static final Dir AR_GIFT = null;
        public static final Dir CHAT_THEME_VIDEO = null;
        public static final Dir GIFT_SVGA = null;
        public static final Dir GIFT_VIDEO = null;
        public static final Dir GIFT_VOICE = null;
        public static final Dir HOME_AD = null;
        public static final Dir PARTY_GAME_MUSIC = null;
        public static final Dir PROPS_3D_Url = null;
        public static final Dir SPLASH = null;
        public static final Dir SUB_MODE_SCENE_VIDEO = null;
        private boolean canClosePreload;
        String dir;

        static {
            Dir r0 = new Dir("HOME_AD", 0, "home_ad_res");
            HOME_AD = r0;
            Dir r1 = new Dir("SPLASH", 1, "plash_res");
            SPLASH = r1;
            Dir r3 = new Dir("GIFT_SVGA", 2, "gift_res_svga", true);
            GIFT_SVGA = r3;
            Dir r5 = new Dir("AR_GIFT", 3, "ar_gift", true);
            AR_GIFT = r5;
            Dir r7 = new Dir("GIFT_VOICE", 4, "gift_voice", true);
            GIFT_VOICE = r7;
            Dir r9 = new Dir("GIFT_VIDEO", 5, "gift_video", true);
            GIFT_VIDEO = r9;
            Dir r11 = new Dir("PROPS_3D_Url", 6, "props_3d_url", true);
            PROPS_3D_Url = r11;
            Dir r13 = new Dir("CHAT_THEME_VIDEO", 7, "chat_theme_video", true);
            CHAT_THEME_VIDEO = r13;
            Dir r12 = new Dir("PARTY_GAME_MUSIC", 8, "party_game_music", true);
            PARTY_GAME_MUSIC = r12;
            Dir r10 = new Dir("SUB_MODE_SCENE_VIDEO", 9, "sub_mode_scene_video", true);
            SUB_MODE_SCENE_VIDEO = r10;
            $VALUES = new Dir[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        }

        private Dir(String r1, int r2, String r3) {
            super(r1, r2);
            this.dir = r3;
        }

        private Dir(String r1, int r2, String r3, boolean r4) {
            super(r1, r2);
            this.dir = r3;
            this.canClosePreload = r4;
        }

        public static Dir valueOf(String r1) {
            return (Dir) Enum.valueOf(Dir.class, r1);
        }

        public static Dir[] values() {
            return (Dir[]) $VALUES.clone();
        }

        public String getDir() {
            return this.dir;
        }

        boolean needPreload() {
            if (d1.g("key_force_close_preload_gift", false) == true) goto L5;
            return true;
        L5:
            return !this.canClosePreload;
        }
    }

    class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ com.yy.framework.core.ui.svga.a a;
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ LoadStatus d;
        final /* synthetic */ Dir e;

        a(com.yy.framework.core.ui.svga.a r1, String r2, long r3, LoadStatus r5, Dir r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r5) {
            ResPersistUtils.c().t(this.e, this.b, null);
            com.yy.framework.core.ui.svga.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.onFailed(r5);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r4) {
            com.yy.framework.core.ui.svga.a r0 = this.a;
            if (r0 == null) goto L5;
            r0.onFinished(r4);
        L5:
            ResPersistUtils.b(this.b, this.c, this.d);
        }
    }

    static {
    }

    public ResPersistUtils() {
    }

    public static /* synthetic */ void a(SVGAImageView r0, e r1, Dir r2, com.yy.framework.core.ui.svga.a r3, long r4, boolean r6, String r7) {
        k(r0, r1, r2, r3, r4, r6, r7);
    }

    static /* synthetic */ void b(String r0, long r1, LoadStatus r3) {
        q(r0, r1, r3);
    }

    static /* synthetic */ u c() {
        return i();
    }

    public static void d(Dir r1, e r2, com.yy.appbase.resource.file.a r3) {
        i().B(r1, r2, r3);
    }

    public static void e(Dir r8, String r9, boolean r10, com.yy.appbase.resource.file.a r11) {
        e r0 = i().f0(r9);
        if (r0 != null) goto L5;
        r0 = new e(r9, "", null, -1, null);
        r0.i(r10);
    L5:
        d(r8, r0, r11);
    }

    @Deprecated
    public static String f(Dir r2, String r3) {
        return i().A(r2, r3, "");
    }

    public static String g(String r2) {
        if (com.yy.base.utils.r.e(r2) == false) goto L5;
        return "";
    L5:
        if (r2.contains(".") == true) goto L8;
        return "";
    L8:
        return r2.substring(r2.lastIndexOf("."));
    }

    public static String h(Dir r0) {
        i();
        return u.I(r0);
    }

    private static u i() {
        if (b != null) goto L15;
        monitor-enter(ResPersistUtils.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new u();     // Catch: Throwable -> L11
    L9:
        monitor-exit(ResPersistUtils.class);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    public static Dir j(String r6) {
        if (r6.contains("/persist/") == true) goto L5;
        return null;
    L5:
        Dir[] r0 = Dir.values();
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L11;
        Dir r4 = r0[r3];
        if (p1.k(r6, u.I(r4)) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return r4;
    L11:
        return null;
    }

    private static /* synthetic */ void k(SVGAImageView r8, e r9, Dir r10, com.yy.framework.core.ui.svga.a r11, long r12, boolean r14, String r15) {
        if (r8 == null) goto L4;
        r8.setTag(R.id.dyres_svga_drawable_id, r9.h());
    L4:
        n(r15, r9.h(), r10, r8, r11, r12, r14);
    }

    public static void l(SVGAImageView r1, Dir r2, e r3, com.yy.framework.core.ui.svga.a r4) {
        m(r1, r2, r3, r4, false);
    }

    public static void m(final SVGAImageView r9, final Dir r10, final e r11, final com.yy.framework.core.ui.svga.a r12, final boolean r13) {
        if (r11 != null) goto L4;
    L18:
        if (r12 == null) goto L21;
        r12.onFailed(new IllegalArgumentException("url is empty"));
        return;
    L21:
        return;
    L4:
        if (TextUtils.isEmpty(r11.h()) == true) goto L18;
        if (r9 == null) goto L16;
        Object r0 = r9.getTag(R.id.dyres_svga_drawable_id);
        if ((r0 instanceof String) == false) goto L16;
        if (p1.k(r11.h(), (String) r0) == false) goto L16;
        Drawable r1 = r9.getDrawable();
        if ((r1 instanceof com.opensource.svgaplayer.h) == false) goto L16;
        if (r12 == null) goto L16;
        r12.onFinished(((com.opensource.svgaplayer.h) r1).f());
        return;
    L16:
        final long r5 = System.currentTimeMillis();
        d(r10, r11, new g(r9, r11, r10, r12, r5, r13));
    }

    private static void n(String r8, String r9, Dir r10, SVGAImageView r11, com.yy.framework.core.ui.svga.a r12, long r13, boolean r15) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        LoadStatus r0 = LoadStatus.NO_CACHE;
    L6:
        LoadStatus r6 = r0;
        if (TextUtils.isEmpty(r8) == false) goto L9;
        r8 = r9;
    L9:
        a r1 = new a(r12, r9, r13, r6, r10);
        if (r15 == false) goto L12;
        com.yy.framework.core.ui.svga.i.p(r11, r8, r1);
        return;
    L12:
        com.yy.framework.core.ui.svga.i.l(r11, r8, r1);
        return;
    L5:
        r0 = LoadStatus.HAVE_CACHE;
        goto L6
    }

    @Deprecated
    public static synchronized void o(Dir r12, Set<String> r13) {
        monitor-enter(ResPersistUtils.class);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (com.yy.base.utils.r.f(r13) == false) goto L9;
        monitor-exit(ResPersistUtils.class);
        return;
    L9:
        HashSet r1 = new HashSet(r13.size());     // Catch: Throwable -> L16
        Iterator<String> r14 = r13.iterator();     // Catch: Throwable -> L16
    L11:
        if (r14.hasNext() == false) goto L13;
        r1.add(new e(r14.next(), "", null, 0, null));     // Catch: Throwable -> L16
        goto L11
    L13:
        p(r12, r1);     // Catch: Throwable -> L16
        monitor-exit(ResPersistUtils.class);
    }

    public static synchronized void p(Dir r2, Set<e> r3) {
        monitor-enter(ResPersistUtils.class);
        i().a0(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(ResPersistUtils.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void q(String r3, long r4, LoadStatus r6) {
        HashMap r0 = new HashMap();
        r0.put(RemoteMessageConst.Notification.URL, r3);
        f.a("svga", System.currentTimeMillis() - r4, r6, r0);
    }
}
