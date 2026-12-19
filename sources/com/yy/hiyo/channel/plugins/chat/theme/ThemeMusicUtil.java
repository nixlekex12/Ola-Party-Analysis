package com.yy.hiyo.channel.plugins.chat.theme;

import android.net.Uri;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.component.music.MusicHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ThemeMusicUtil {

    @NotNull
    private final b a;

    @NotNull
    private final List<f> b;

    @NotNull
    private final List<MusicPlaylistDBBean> c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;
    private boolean f;
    private int g;
    private boolean h;

    public static final class a implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ f a;
        final /* synthetic */ Function1<f, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(f r1, Function1<? super f, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            this.a.d(true);
            this.b.invoke(null);
            m.d("ThemeMusicUtil", "fetchFile onFail errCode: %d, msg: %s", new Object[]{Integer.valueOf(r3), r4});
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.d(true);
            if (CommonExtensionsKt.k(r2) == false) goto L5;
            this.a.e(r2);
            this.b.invoke(this.a);
            return;
        L5:
            this.b.invoke(null);
            m.d("ThemeMusicUtil", "fetchFile onSuccess but data is empty", new Object[0]);
        }
    }

    public ThemeMusicUtil(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = kotlin.k.b(ThemeMusicUtil$cacheDir$2.INSTANCE);
        this.e = kotlin.k.b(new ThemeMusicUtil$download$2(this));
        this.h = true;
    }

    public static final /* synthetic */ String a(ThemeMusicUtil r0) {
        return r0.i();
    }

    public static final /* synthetic */ boolean b(ThemeMusicUtil r0) {
        return r0.f;
    }

    public static final /* synthetic */ boolean c(ThemeMusicUtil r0) {
        return r0.h;
    }

    public static final /* synthetic */ void d(ThemeMusicUtil r0, int r1, f r2, String r3) {
        r0.p(r1, r2, r3);
    }

    private final void e(MusicPlaylistDBBean r4, int r5, String r6) {
        ArrayList r0 = new ArrayList();
        r4.setAddTimestamp(System.currentTimeMillis());
        r4.setChatThemeTag(r6);
        r0.add(r4);
        c0 r7 = ServiceManagerProxy.d();
        if (r7 == null) goto L7;
        o r8 = (o) r7.U(o.class);
        if (r8 == null) goto L7;
        com.yy.appbase.data.j r9 = r8.Pk(MusicPlaylistDBBean.class);
    L8:
        if (r9 == null) goto L10;
        r9.V(r0, true);
        MusicHelper.h();
    L10:
        this.c.add(r4);
        if (this.g != 0) goto L14;
        this.g = r5;
        this.a.a(r5, this.c.get(0));
        return;
    L14:
        return;
    L7:
        r9 = null;
        goto L8
    }

    private final void h(f r5, Function1<? super f, Unit> r6) {
        String r0 = MusicHelper.d(r5.b());
        j().w(r5.b(), r0, new a(r5, r6));
    }

    private final String i() {
        return (String) this.d.getValue();
    }

    private final ResDownloadUtils j() {
        return (ResDownloadUtils) this.e.getValue();
    }

    private final boolean l(f r4) {
        Iterator<T> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (p1.k(((MusicPlaylistDBBean) r0.next()).getMusicPath(), r4.a()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private final void m(List<? extends MusicPlaylistDBBean> r3) {
        if (r3.isEmpty() == false) goto L5;
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L10;
        com.yy.appbase.data.j r2 = r1.Pk(MusicPlaylistDBBean.class);
    L11:
        if (r2 == null) goto L25;
        r2.A(r3);
        if (MusicHelper.f() == null) goto L20;
        Iterator<? extends MusicPlaylistDBBean> r4 = r3.iterator();
    L16:
        if (r4.hasNext() == false) goto L20;
        if (Intrinsics.c(r4.next().getMusicPath(), MusicHelper.f().getMusicPath()) == false) goto L16;
        v.r().a(com.yy.framework.core.d.STOP_VOICE_ROOM_MUSIC);
    L20:
        MusicHelper.h();
        return;
    L25:
        return;
    L10:
        r2 = null;
        goto L11
    }

    private final boolean o() {
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (((f) r0.next()).c() == true) goto L4;
        return false;
    L9:
        return true;
    }

    private final void p(int r4, f r5, String r6) {
        if (l(r5) == false) goto L6;
        m.d("ThemeMusicUtil", "onDownloadSuccess hasCacheOnMusicPlaylist return!", new Object[0]);
        return;
    L6:
        MusicPlaylistDBBean r0 = new MusicPlaylistDBBean();
        r0.setMusicPath(r5.a());
        r0.setMusicName(x0.k(R.string.chat_room_theme_music_name) + (this.c.size() + 1));
        r0.setContentUri(Uri.parse(r0.getMusicPath()).toString());
        r0.setFileExist(true);
        e(r0, r4, r6);
    }

    public final void f() {
        q();
        this.f = true;
    }

    public final void g(@NotNull List<String> r5, final int r6, @NotNull final String r7) {
        Intrinsics.checkNotNullParameter(r5, "urls");
        Intrinsics.checkNotNullParameter(r7, "themeTag");
        if (this.g != r6) goto L5;
        return;
    L5:
        q();
        this.h = false;
        Iterator<T> r8 = r5.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        f r2 = new f((String) r8.next(), null, false);
        this.b.add(r2);
        goto L7
    L9:
        Iterator<T> r9 = this.b.iterator();
    L11:
        if (r9.hasNext() == false) goto L13;
        h((f) r9.next(), new ThemeMusicUtil$downloadMusic$2$1(this, r6, r7));
        goto L11
    }

    public final boolean k(int r2) {
        if (this.g != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public final void n() {
        if (this.c.size() <= 0) goto L5;
        this.a.a(this.g, this.c.get(0));
        return;
    L5:
        m.d("ThemeMusicUtil", "invokeCallback error!", new Object[0]);
    }

    public final void q() {
        if ((!this.b.isEmpty()) == true) goto L5;
    L7:
        this.h = true;
        this.g = 0;
        this.b.clear();
        m(this.c);
        this.c.clear();
        return;
    L5:
        if (o() == true) goto L7;
        m.d("ThemeMusicUtil", "removeMusic mCacheMusicUrls is not all download, themeId:" + this.g, new Object[0]);
        goto L7
    }
}
