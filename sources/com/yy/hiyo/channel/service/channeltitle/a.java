package com.yy.hiyo.channel.service.channeltitle;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e2;
import com.yy.hiyo.channel.base.bean.t;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.s;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.hiyo.channel.service.a implements s {

    @NotNull
    private static final C1674a i = null;

    @NotNull
    private final Map<String, t> d;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @NotNull
    private String h;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.channeltitle.a$a, reason: collision with other inner class name */
    private static final class C1674a {
        private C1674a() {
        }

        public /* synthetic */ C1674a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new C1674a(null);
    }

    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = new LinkedHashMap();
        this.f = "#ffb202";
        this.g = "#18c893";
        this.h = "#ba5dd7";
        e2 r3 = (e2) UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_TITLE_BG);
        if (r3 == null) goto L8;
        e2.a r4 = r3.a();
        if (r4 == null) goto L9;
        this.f = r4.a();
        this.g = r4.b();
        this.h = r4.c();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.s
    public void EM(@NotNull String r2, @NotNull t r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, "channelTitleBgBean");
        this.d.put(r2, r3);
    }

    @Override // com.yy.hiyo.channel.base.service.s
    @NotNull
    public String xG(int r2) {
        if (r2 == 1) goto L15;
        if (r2 == 2) goto L13;
        if (r2 == 3) goto L11;
        return this.g;
    L11:
        return this.g;
    L13:
        return this.h;
    L15:
        return this.f;
    }

    @Override // com.yy.hiyo.channel.base.service.s
    @Nullable
    public String xM(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        if (this.d.containsKey(r3) == false) goto L22;
        t r5 = this.d.get(r3);
        if (r4 != 1) goto L7;
        if (r5 != null) goto L19;
        return null;
    L19:
        return r5.a();
    L7:
        if (r4 != 2) goto L9;
        if (r5 != null) goto L16;
        return null;
    L16:
        return r5.c();
    L9:
        if (r4 == 3) goto L11;
        return null;
    L11:
        if (r5 != null) goto L13;
        return null;
    L13:
        return r5.b();
    L22:
        return null;
    }
}
