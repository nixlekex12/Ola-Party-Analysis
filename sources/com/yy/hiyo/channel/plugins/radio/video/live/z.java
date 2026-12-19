package com.yy.hiyo.channel.plugins.radio.video.live;

import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.voice.base.mediav1.bean.From;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.PlaybackStatus;
import com.yy.mediaservice.PlayerErrorReason;
import com.yy.mediaservice.PlayerStatus;
import com.yy.mediaservice.b0;
import com.yy.mediaservice.m0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class z {

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @Nullable
    private final com.yy.mediaservice.d b;

    @Nullable
    private final com.yy.mediaservice.g c;

    @NotNull
    private final b d;

    @NotNull
    private final c e;

    @NotNull
    private final CopyOnWriteArrayList<b0> f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[StreamType.values().length];
            r0[StreamType.STREAM_TYPE_CDN.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[StreamType.STREAM_TYPE_RTC.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements b0 {
        final /* synthetic */ z a;

        b(z r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlaybackStatus r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "status");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).Ie(r3, r4);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).J3(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).W2(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r3, @NotNull MediaEntity r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).Xd(r3, r4);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).fe(r3);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlayerErrorReason r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "reason");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).l9(r3, r4);
            goto L4
        }
    }

    @SourceDebugExtension
    public static final class c implements b0 {
        final /* synthetic */ z a;

        c(z r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.b0
        public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlaybackStatus r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "status");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).Ie(r3, r4);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).J3(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).W2(r3, r4, r5);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void Xd(@Nullable String r3, @NotNull MediaEntity r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).Xd(r3, r4);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).fe(r3);
            goto L4
        }

        @Override // com.yy.mediaservice.b0
        public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull PlayerErrorReason r4) {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "reason");
            Iterator r0 = z.a(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b0) r0.next()).l9(r3, r4);
            goto L4
        }
    }

    public z(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.b = r2.D3().t();
        this.c = r2.D3().h();
        this.d = new b(this);
        this.e = new c(this);
        this.f = new CopyOnWriteArrayList();
    }

    public static final /* synthetic */ CopyOnWriteArrayList a(z r0) {
        return r0.f;
    }

    private final com.yy.mediaservice.e c() {
        com.yy.mediaservice.d r0 = this.b;
        if (r0 == null) goto L5;
        PlayerStatus r1 = r0.k();
    L6:
        PlayerStatus r2 = PlayerStatus.STARTED;
        if (r1 == r2) goto L30;
        com.yy.mediaservice.d r3 = this.b;
        if (r3 == null) goto L11;
        PlayerStatus r4 = r3.k();
    L12:
        PlayerStatus r5 = PlayerStatus.PLAYED;
        if (r4 == r5) goto L30;
        com.yy.mediaservice.g r6 = this.c;
        if (r6 == null) goto L18;
        PlayerStatus r7 = r6.k();
    L19:
        if (r7 == r2) goto L28;
        com.yy.mediaservice.g r8 = this.c;
        if (r8 == null) goto L23;
        PlayerStatus r9 = r8.k();
    L24:
        if (r9 == r5) goto L28;
        return null;
    L23:
        r9 = null;
    L28:
        return this.c;
    L18:
        r7 = null;
        goto L19
    L11:
        r4 = null;
    L30:
        return this.b;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void j(z r7, com.yy.hiyo.voice.base.mediav1.bean.c r8, ViewGroup r9, m0 r10, int r11, Object r12) {
        if ((r11 & 4) == 0) goto L5;
        r10 = new m0(false, From.NORMAL, 0, null, 12, null);
    L5:
        r7.i(r8, r9, r10);
    }

    public final void b(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f.add(r2);
    }

    @NotNull
    public final PlaybackStatus d() {
        com.yy.mediaservice.e r0 = c();
        if (r0 == null) goto L7;
        PlaybackStatus r1 = r0.j();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return PlaybackStatus.UNKNOWN;
    }

    @NotNull
    public final PlayerStatus e() {
        com.yy.mediaservice.e r0 = c();
        if (r0 == null) goto L7;
        PlayerStatus r1 = r0.k();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return PlayerStatus.INITIALED;
    }

    @Nullable
    public final com.yy.hiyo.voice.base.mediav1.bean.c f() {
        com.yy.mediaservice.d r0 = this.b;
        if (r0 == null) goto L5;
        com.yy.hiyo.voice.base.mediav1.bean.c r1 = r0.l();
    L6:
        if (r1 == null) goto L20;
        com.yy.mediaservice.d r2 = this.b;
        if (r2 == null) goto L10;
        PlayerStatus r3 = r2.k();
    L12:
        if (r3 == PlayerStatus.STARTED) goto L19;
        com.yy.mediaservice.d r4 = this.b;
        if (r4 == null) goto L16;
        PlayerStatus r5 = r4.k();
    L18:
        if (r5 != PlayerStatus.PLAYED) goto L20;
    L16:
        r5 = null;
    L19:
        return r1;
    L10:
        r3 = null;
    L20:
        com.yy.mediaservice.g r6 = this.c;
        if (r6 == null) goto L23;
        com.yy.hiyo.voice.base.mediav1.bean.c r7 = r6.l();
    L24:
        if (r7 == null) goto L38;
        com.yy.mediaservice.g r8 = this.c;
        if (r8 == null) goto L28;
        PlayerStatus r9 = r8.k();
    L30:
        if (r9 == PlayerStatus.STARTED) goto L37;
        com.yy.mediaservice.g r10 = this.c;
        if (r10 == null) goto L34;
        PlayerStatus r11 = r10.k();
    L36:
        if (r11 != PlayerStatus.PLAYED) goto L38;
    L34:
        r11 = null;
    L37:
        return r7;
    L28:
        r9 = null;
    L38:
        return null;
    L23:
        r7 = null;
        goto L24
    L5:
        r1 = null;
        goto L6
    }

    public final int g() {
        com.yy.mediaservice.e r0 = c();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getVideoHeight();
    }

    public final int h() {
        com.yy.mediaservice.e r0 = c();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getVideoWidth();
    }

    public final void i(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r3, @NotNull ViewGroup r4, @NotNull m0 r5) {
        Intrinsics.checkNotNullParameter(r3, "stream");
        Intrinsics.checkNotNullParameter(r4, "playerContainer");
        Intrinsics.checkNotNullParameter(r5, "playerOptions");
        com.yy.hiyo.voice.base.mediav1.bean.c r0 = f();
        if (r0 == null) goto L5;
        StreamType r1 = r0.d();
    L7:
        if (r1 == r3.d()) goto L12;
        com.yy.mediaservice.e r2 = c();
        if (r2 == null) goto L12;
        r2.stop();
    L12:
        if (r3.d() != StreamType.STREAM_TYPE_CDN) goto L26;
        com.yy.mediaservice.g r6 = this.c;
        if (r6 == null) goto L16;
        r6.b(this.e);
    L16:
        com.yy.mediaservice.d r7 = this.b;
        if (r7 == null) goto L19;
        r7.a(this.d);
    L19:
        com.yy.mediaservice.d r8 = this.b;
        if (r8 == null) goto L22;
        r8.s(1000);
    L22:
        com.yy.mediaservice.w r9 = this.b;
        if (r9 == null) goto L37;
    L35:
        r9.c(r4, r3, r5);
        return;
    L37:
        return;
    L26:
        if (r3.d() != StreamType.STREAM_TYPE_RTC) goto L38;
        com.yy.mediaservice.d r10 = this.b;
        if (r10 == null) goto L30;
        r10.b(this.d);
    L30:
        com.yy.mediaservice.g r11 = this.c;
        if (r11 == null) goto L33;
        r11.a(this.e);
    L33:
        r9 = this.c;
        if (r9 != null) goto L35;
        return;
    L38:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public final void k(@NotNull b0 r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.f.remove(r2);
    }

    public final void l() {
        com.yy.hiyo.voice.base.mediav1.bean.c r0 = f();
        if (r0 == null) goto L16;
        StreamType r1 = r0.d();
        int r2 = a.a[r1.ordinal()];
        if (r2 != 1) goto L7;
        com.yy.mediaservice.w r3 = this.b;
        if (r3 == null) goto L18;
    L14:
        r3.stop();
        return;
    L18:
        return;
    L7:
        if (r2 != 2) goto L19;
        r3 = this.c;
        if (r3 != null) goto L14;
        return;
    L19:
        return;
    }
}
