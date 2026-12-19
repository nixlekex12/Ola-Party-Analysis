package com.yy.hiyo.channel.plugins.radio.video.pk;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.hiyo.channel.plugins.radio.video.VideoPkPresenter;
import com.yy.hiyo.pk.base.video.create.d;
import com.yy.hiyo.voice.base.c;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements d {

    @NotNull
    public static final C1651a b = null;

    @NotNull
    private final VideoPkPresenter a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.video.pk.a$a, reason: collision with other inner class name */
    public static final class C1651a {
        private C1651a() {
        }

        public /* synthetic */ C1651a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C1651a(null);
    }

    public a(@NotNull VideoPkPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        this.a = r2;
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        this.a.gg(r2);
        l.e0(this.a.e(), 0);
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void b(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l.e0(this.a.e(), 0);
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L8;
        com.yy.mediaservice.room.a r6 = x.a.a(r0, r5.e(), false, 2, null);
        if (r6 == null) goto L9;
        r6.setSceneId(c.g);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void c(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        l.e0(this.a.e(), 1);
        x r0 = (x) ServiceManagerProxy.getService(x.class);
        if (r0 == null) goto L8;
        com.yy.mediaservice.room.a r6 = x.a.a(r0, r5.e(), false, 2, null);
        if (r6 == null) goto L9;
        r6.setSceneId(c.i);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void onPkEnd(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        l.e0(this.a.e(), 1);
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void onPkPunish(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        l.e0(this.a.e(), 2);
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void onPkShowResult(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        l.e0(this.a.e(), 2);
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void onPkStart(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        l.e0(this.a.e(), 2);
    }

    @Override // com.yy.hiyo.pk.base.video.create.d
    public void onPking(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "pkId");
        l.e0(this.a.e(), 2);
    }
}
