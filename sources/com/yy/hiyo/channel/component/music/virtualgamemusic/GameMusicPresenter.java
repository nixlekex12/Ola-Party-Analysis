package com.yy.hiyo.channel.component.music.virtualgamemusic;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.id;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.mediaservice.rtc.api.AudioPlayerEvent;
import com.yy.mediaservice.x;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GameMusicPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a l = null;

    @Nullable
    private com.yy.mediaservice.rtc.api.d h;

    @NotNull
    private final Object i;
    private boolean j;

    @NotNull
    private final com.yy.mediaservice.rtc.api.a k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.mediaservice.rtc.api.a {
        final /* synthetic */ GameMusicPresenter a;

        b(GameMusicPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.rtc.api.a
        public void onAudioStateChange(@NotNull AudioPlayerEvent r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "event");
            com.yy.mediaservice.rtc.api.a.C2652a.a(this, r6, r7);
            Object r8 = GameMusicPresenter.lf(this.a);
            GameMusicPresenter r0 = this.a;
            monitor-enter(r8);
            m.l("GameMusicPresenter", "onAudioStateChange:" + r6, new Object[0]);     // Catch: Throwable -> L14
            if (AudioPlayerEvent.END == r6) goto L7;
        L11:
            Unit r9 = Unit.a;     // Catch: Throwable -> L14
            monitor-exit(r8);
            return;
        L7:
            if (GameMusicPresenter.mf(r0) == false) goto L11;
            m.l("GameMusicPresenter", "continue play music", new Object[0]);     // Catch: Throwable -> L14
            com.yy.mediaservice.rtc.api.d r10 = GameMusicPresenter.kf(r0);     // Catch: Throwable -> L14
            if (r10 == null) goto L11;
            r10.c();     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.mediaservice.rtc.api.a
        public void onVolumeChanged(long r1, long r3, long r5) {
            com.yy.mediaservice.rtc.api.a.C2652a.b(this, r1, r3, r5);
        }
    }

    public static final class c implements d {
        final /* synthetic */ GameMusicPresenter a;
        final /* synthetic */ String b;

        c(GameMusicPresenter r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.component.music.virtualgamemusic.d
        public void onFail(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            m.l("GameMusicPresenter", "getMusicPath fail msg:" + r4 + " set playMusic false", new Object[0]);
            GameMusicPresenter.nf(this.a, false);
        }

        @Override // com.yy.hiyo.channel.component.music.virtualgamemusic.d
        public void onSuccess(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "filePath");
            m.l("GameMusicPresenter", "getMusicPath success playMusic:" + GameMusicPresenter.mf(this.a) + " filePath:" + r4, new Object[0]);
            if (GameMusicPresenter.mf(this.a) == false) goto L20;
            int r0 = id.b.c(this.b);
            com.yy.mediaservice.rtc.api.d r1 = GameMusicPresenter.kf(this.a);
            if (r1 == null) goto L7;
            r1.b(r4);
        L7:
            com.yy.mediaservice.rtc.api.d r5 = GameMusicPresenter.kf(this.a);
            if (r5 == null) goto L10;
            r5.c();
        L10:
            com.yy.mediaservice.rtc.api.d r6 = GameMusicPresenter.kf(this.a);
            if (r6 == null) goto L13;
            r6.f(r0);
        L13:
            com.yy.mediaservice.rtc.api.d r7 = GameMusicPresenter.kf(this.a);
            if (r7 == null) goto L16;
            r7.publish(true);
        L16:
            com.yy.mediaservice.rtc.api.d r8 = GameMusicPresenter.kf(this.a);
            if (r8 == null) goto L21;
            r8.e(GameMusicPresenter.jf(this.a));
            return;
        L21:
            return;
        }
    }

    static {
        l = new a(null);
    }

    public GameMusicPresenter() {
        this.i = new Object();
        this.k = new b(this);
    }

    public static final /* synthetic */ com.yy.mediaservice.rtc.api.a jf(GameMusicPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.mediaservice.rtc.api.d kf(GameMusicPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ Object lf(GameMusicPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean mf(GameMusicPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void nf(GameMusicPresenter r0, boolean r1) {
        r0.j = r1;
    }

    private final com.yy.mediaservice.rtc.api.d pf() {
        if (this.h != null) goto L10;
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        com.yy.mediaservice.room.a r1 = ((x) r0.U(x.class)).SE(e(), false);
        if (r1 == null) goto L7;
        com.yy.mediaservice.rtc.api.d r2 = r1.M();
    L8:
        this.h = r2;
        goto L10
    L7:
        r2 = null;
    L10:
        return this.h;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        m.l("GameMusicPresenter", "onDestroy", new Object[0]);
        com.yy.mediaservice.rtc.api.d r0 = this.h;
        if (r0 == null) goto L5;
        r0.stop();
    L5:
        com.yy.mediaservice.rtc.api.d r1 = this.h;
        if (r1 == null) goto L8;
        r1.close();
    L8:
        com.yy.mediaservice.rtc.api.d r2 = this.h;
        if (r2 == null) goto L12;
        r2.release();
        return;
    }

    public final void qf(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "name");
        m.l("GameMusicPresenter", "playMusic:" + r5, new Object[0]);
        Object r0 = this.i;
        monitor-enter(r0);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.j == false) goto L10;
        m.l("GameMusicPresenter", "return because playMusic true", new Object[0]);     // Catch: Throwable -> L17
        monitor-exit(r0);
        return;
    L10:
        this.j = true;     // Catch: Throwable -> L17
        pf();     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r5) == false) goto L14;
        monitor-exit(r0);
        return;
    L14:
        com.yy.hiyo.channel.component.music.virtualgamemusic.c.a.c(r5, new c(this, r5));     // Catch: Throwable -> L17
        Unit r6 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(r0);
    }

    public final void rf() {
        m.l("GameMusicPresenter", "stopMusic", new Object[0]);
        if (this.j == true) goto L6;
        m.l("GameMusicPresenter", "stopMusic return because playMusic false", new Object[0]);
        return;
    L6:
        Object r0 = this.i;
        monitor-enter(r0);
        this.j = false;     // Catch: Throwable -> L16
        com.yy.mediaservice.rtc.api.d r1 = this.h;     // Catch: Throwable -> L16
        if (r1 == null) goto L11;
        r1.stop();     // Catch: Throwable -> L16
    L11:
        com.yy.mediaservice.rtc.api.d r2 = this.h;     // Catch: Throwable -> L16
        if (r2 == null) goto L14;
        r2.close();     // Catch: Throwable -> L16
        Unit r3 = Unit.a;     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);
        return;
    L16:
        th = move-exception;
        throw th;
    }
}
