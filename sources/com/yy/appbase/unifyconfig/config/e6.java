package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a d = null;
    private volatile boolean a;
    private boolean b;

    @NotNull
    private final Map<String, String> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_SOCIAL_ROOM_RECOMMEND_GANG_UP_ICON);
            Boolean r2 = null;
            if ((r0 instanceof e6) == false) goto L5;
            e6 r1 = (e6) r0;
        L6:
            if (r1 == null) goto L9;
            r2 = Boolean.valueOf(e6.a(r1));
        L9:
            return com.yy.appbase.extension.a.a(r2);
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        d = new a(null);
    }

    public e6() {
        this.c = new LinkedHashMap();
    }

    public static final /* synthetic */ boolean a(e6 r0) {
        return r0.b;
    }

    public final boolean b() {
        return this.a;
    }

    @Nullable
    public final synchronized String c(@NotNull String r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "gid");     // Catch: Throwable -> L6
        String r3 = this.c.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_SOCIAL_ROOM_RECOMMEND_GANG_UP_ICON;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        ImSocialRoomRecommend r6 = (ImSocialRoomRecommend) com.yy.base.utils.json.a.j(r5, ImSocialRoomRecommend.class);
        if (r6 != null) goto L13;
        return;
    L13:
        monitor-enter(this);
        Iterator<IMSocialRoomRecommendGangUpIcon> r1 = r6.getGameIcon().iterator();     // Catch: Throwable -> L21
    L16:
        if (r1.hasNext() == false) goto L18;
        IMSocialRoomRecommendGangUpIcon r2 = r1.next();     // Catch: Throwable -> L21
        this.c.put(r2.getGid(), r2.getIcon());     // Catch: Throwable -> L21
        goto L16
    L18:
        this.a = r6.getEnableGangup();     // Catch: Throwable -> L21
        this.b = r6.getEnableParty3d();     // Catch: Throwable -> L21
        Unit r7 = Unit.a;     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    L21:
        th = move-exception;
        throw th;
    L4:
        if (kotlin.text.h.C(r5) == true) goto L7;
        r0 = false;
        goto L8
    }
}
