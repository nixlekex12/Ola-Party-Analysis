package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class id extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private jd a;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final List<com.yy.hiyo.dyres.inner.d> b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_GAME_MUSIC_RES);
            ArrayList r1 = new ArrayList();
            if ((r0 instanceof id) == false) goto L10;
            jd r2 = ((id) r0).a();
            if (r2 == null) goto L10;
            Iterator<T> r3 = r2.b().iterator();
        L8:
            if (r3.hasNext() == false) goto L10;
            hd r4 = (hd) r3.next();
            r1.add(id.b.d(r4));
        L10:
            return r1;
        }

        @Nullable
        public final com.yy.hiyo.dyres.inner.d a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "name");
            Iterator<T> r0 = b().iterator();
        L4:
            if (r0.hasNext() == false) goto L8;
            com.yy.hiyo.dyres.inner.d r1 = (com.yy.hiyo.dyres.inner.d) r0.next();
            if (Intrinsics.c(r1.d(), r4) == false) goto L4;
            return r1;
        L8:
            return null;
        }

        public final int c(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "name");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VIRTUAL_GAME_MUSIC_RES);
            if ((r0 instanceof id) == false) goto L22;
            id r1 = (id) r0;
            jd r2 = r1.a();
            if (r2 == null) goto L15;
            Map<String, Integer> r3 = r2.c();
            if (r3 == null) goto L15;
            Iterator<Map.Entry<String, Integer>> r4 = r3.entrySet().iterator();
        L10:
            if (r4.hasNext() == false) goto L15;
            Map.Entry<String, Integer> r5 = r4.next();
            if (Intrinsics.c(r5.getKey(), r6) == false) goto L10;
            return r5.getValue().intValue();
        L15:
            jd r7 = r1.a();
            if (r7 != null) goto L18;
            return 40;
        L18:
            return r7.a();
        L22:
            return 40;
        }

        @NotNull
        public final com.yy.hiyo.dyres.inner.d d(@NotNull hd r10) {
            Intrinsics.checkNotNullParameter(r10, "dr");
            return new com.yy.hiyo.dyres.inner.d(r10.a(), r10.d(), r10.b(), r10.f(), r10.c(), r10.e());
        }
    }

    static {
        b = new a(null);
    }

    public id() {
    }

    @Nullable
    public final jd a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VIRTUAL_GAME_MUSIC_RES;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (jd) com.yy.base.utils.json.a.j(r5, jd.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("VirtualGameMusicResConfig", "VirtualGameMusicResConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("VirtualGameMusicResConfig", "VirtualGameMusicResConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("VirtualGameMusicResConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
