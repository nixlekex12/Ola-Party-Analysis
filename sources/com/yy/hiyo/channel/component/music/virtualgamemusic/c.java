package com.yy.hiyo.channel.component.music.virtualgamemusic;

import android.text.TextUtils;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.resource.file.e;
import com.yy.appbase.unifyconfig.config.id;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    public static /* synthetic */ void a(String r0, d r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void b(d r0, String r1) {
        e(r0, r1);
    }

    private static final void d(String r10, final d r11) {
        Intrinsics.checkNotNullParameter(r10, "$name");
        com.yy.hiyo.dyres.inner.d r12 = id.b.a(r10);
        if (r12 == null) goto L6;
        e r9 = new e(r12.f(), r12.b(), null, -1, null, 16, null);
        r9.i(true);
        ResPersistUtils.d(ResPersistUtils.Dir.PARTY_GAME_MUSIC, r9, new b(r11));
        return;
    }

    private static final void e(d r4, String r5) {
        m.l("GameMusicResUtils", "downLoadGameMusic onSucceed,[filePath:" + r5 + "] ", new Object[0]);
        if (TextUtils.isEmpty(r5) == true) goto L6;
        if (r4 == null) goto L10;
        Intrinsics.e(r5);
        r4.onSuccess(r5);
        return;
    L10:
        return;
    L6:
        m.l("GameMusicResUtils", "downLoadGameMusic onFailed", new Object[0]);
        if (r4 == null) goto L12;
        r4.onFail("path is empty");
        return;
    }

    public final void c(@NotNull final String r2, @Nullable final d r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        u.q(new a(r2, r3));
    }
}
