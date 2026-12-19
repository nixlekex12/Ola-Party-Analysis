package com.yy.hiyo.channel.plugins.radio.video.live;

import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import com.yy.hiyo.voice.base.mediav1.bean.StreamType;
import com.yy.mediaservice.Status;
import com.yy.mediaservice.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VideoStreamManager {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @Nullable
    private x0 d;

    @NotNull
    private final c e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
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

    public static final class c implements x0 {
        final /* synthetic */ VideoStreamManager a;

        c(VideoStreamManager r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.x0
        public void a(@NotNull Status r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "status");
            Intrinsics.checkNotNullParameter(r3, "type");
            x0 r0 = VideoStreamManager.a(this.a);
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void b(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "added");
            Intrinsics.checkNotNullParameter(r3, "type");
            x0 r0 = VideoStreamManager.a(this.a);
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }

        @Override // com.yy.mediaservice.x0
        public void c(@NotNull List<? extends com.yy.hiyo.voice.base.mediav1.bean.c> r2, @NotNull StreamType r3) {
            Intrinsics.checkNotNullParameter(r2, "removed");
            Intrinsics.checkNotNullParameter(r3, "type");
            x0 r0 = VideoStreamManager.a(this.a);
            if (r0 == null) goto L6;
            r0.c(r2, r3);
            return;
        }
    }

    static {
        f = new a(null);
    }

    public VideoStreamManager(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
        this.b = kotlin.k.b(new VideoStreamManager$cdnStreamManager$2(this));
        this.c = kotlin.k.b(new VideoStreamManager$rtcStreamManager$2(this));
        this.e = new c(this);
    }

    public static final /* synthetic */ x0 a(VideoStreamManager r0) {
        return r0.d;
    }

    private final com.yy.hiyo.voice.base.mediav1.bean.c b(String r9, StreamSubType r10, String r11, String r12) {
        com.yy.mediaservice.c r0 = c();
        if (r0 == null) goto L22;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r1 = r0.a();
        if (r1 == null) goto L22;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L23;
        Object r4 = r3.next();
        com.yy.hiyo.voice.base.mediav1.bean.c r5 = (com.yy.hiyo.voice.base.mediav1.bean.c) r4;
        boolean r6 = true;
        if (r5.c() == r10) goto L12;
    L19:
        r6 = false;
    L20:
        if (r6 == false) goto L8;
        r2.add(r4);
        goto L8
    L12:
        if (Intrinsics.c(r9, r5.e()) == true) goto L20;
        if (r9.length() != 0) goto L16;
        boolean r7 = true;
    L17:
        if (r7 == false) goto L19;
    L16:
        r7 = false;
    L23:
        if (r2 == null) goto L30;
        ArrayList r13 = new ArrayList();
        Iterator r14 = r2.iterator();
    L26:
        if (r14.hasNext() == false) goto L32;
        Object r8 = r14.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r8).a(), r11) == false) goto L26;
        r13.add(r8);
    L32:
        if (Intrinsics.c(r12, "unknown") == false) goto L41;
        if (r13 == null) goto L38;
        com.yy.hiyo.voice.base.mediav1.bean.c r15 = (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r13);
        if (r15 == null) goto L38;
        return r15;
    L38:
        if (r2 != null) goto L40;
        return null;
    L40:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r2);
    L41:
        if (r13 == null) goto L53;
        Iterator r16 = r13.iterator();
    L44:
        if (r16.hasNext() == false) goto L48;
        Object r17 = r16.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r17).f(), r12) == false) goto L44;
    L49:
        com.yy.hiyo.voice.base.mediav1.bean.c r18 = (com.yy.hiyo.voice.base.mediav1.bean.c) r17;
        if (r18 == null) goto L53;
        return r18;
    L48:
        r17 = null;
    L53:
        if (r13 == null) goto L55;
        com.yy.hiyo.voice.base.mediav1.bean.c r19 = (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r13);
    L56:
        if (r19 != null) goto L72;
        if (r2 == null) goto L66;
        Iterator r20 = r2.iterator();
    L60:
        if (r20.hasNext() == false) goto L64;
        Object r110 = r20.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r110).f(), r12) == false) goto L60;
    L65:
        com.yy.hiyo.voice.base.mediav1.bean.c r111 = (com.yy.hiyo.voice.base.mediav1.bean.c) r110;
    L67:
        if (r111 != null) goto L94;
        if (r2 != null) goto L93;
        return null;
    L93:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r2);
    L94:
        return r111;
    L64:
        r110 = null;
        goto L65
    L66:
        r111 = null;
        goto L67
    L72:
        return r19;
    L55:
        r19 = null;
        goto L56
    L30:
        r13 = null;
    L22:
        r2 = null;
        goto L23
    }

    private final com.yy.mediaservice.c c() {
        return (com.yy.mediaservice.c) this.b.getValue();
    }

    private final com.yy.hiyo.voice.base.mediav1.bean.c e(String r8, StreamSubType r9) {
        com.yy.mediaservice.f r0 = f();
        if (r0 == null) goto L5;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r1 = r0.a();
    L7:
        if (r8.length() != 0) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L29;
        if (r1 == null) goto L26;
        Iterator<T> r10 = r1.iterator();
    L14:
        if (r10.hasNext() == false) goto L21;
        Object r3 = r10.next();
        if (((com.yy.hiyo.voice.base.mediav1.bean.c) r3).c() != r9) goto L18;
        boolean r5 = true;
    L19:
        if (r5 == false) goto L14;
    L22:
        com.yy.hiyo.voice.base.mediav1.bean.c r4 = (com.yy.hiyo.voice.base.mediav1.bean.c) r3;
        if (r4 == null) goto L26;
        return r4;
    L18:
        r5 = false;
        goto L19
    L21:
        r3 = null;
    L26:
        if (r1 == null) goto L74;
        Object r11 = kotlin.collections.r.j0(r1);
    L75:
        return (com.yy.hiyo.voice.base.mediav1.bean.c) r11;
    L74:
        return null;
    L29:
        com.yy.mediaservice.f r6 = f();
        if (r6 == null) goto L39;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r7 = r6.a();
        if (r7 == null) goto L39;
        ArrayList r12 = new ArrayList();
        Iterator<T> r13 = r7.iterator();
    L35:
        if (r13.hasNext() == false) goto L40;
        Object r14 = r13.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r14).e(), r8) == false) goto L35;
        r12.add(r14);
    L40:
        if (r12 == null) goto L50;
        ArrayList r15 = new ArrayList();
        Iterator r16 = r12.iterator();
    L43:
        if (r16.hasNext() == false) goto L51;
        Object r17 = r16.next();
        if (((com.yy.hiyo.voice.base.mediav1.bean.c) r17).c() != r9) goto L47;
        boolean r18 = true;
    L48:
        if (r18 == false) goto L43;
        r15.add(r17);
        goto L43
    L47:
        r18 = false;
    L51:
        if (r15 == null) goto L56;
        com.yy.hiyo.voice.base.mediav1.bean.c r19 = (com.yy.hiyo.voice.base.mediav1.bean.c) kotlin.collections.r.j0(r15);
        if (r19 == null) goto L56;
        return r19;
    L56:
        if (r12 == null) goto L77;
        r11 = kotlin.collections.r.j0(r12);
        goto L75
    L77:
        return null;
    L50:
        r15 = null;
    L39:
        r12 = null;
        goto L40
    L9:
        r2 = false;
        goto L10
    L5:
        r1 = null;
        goto L7
    }

    private final com.yy.mediaservice.f f() {
        return (com.yy.mediaservice.f) this.c.getValue();
    }

    public static /* synthetic */ com.yy.hiyo.voice.base.mediav1.bean.c h(VideoStreamManager r0, String r1, StreamSubType r2, String r3, String r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = "unknown";
    L9:
        if ((r5 & 8) == 0) goto L12;
        r4 = "hd";
    L12:
        return r0.g(r1, r2, r3, r4);
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j d() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.voice.base.mediav1.bean.c g(@NotNull String r3, @NotNull StreamSubType r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "uid");
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, "videoCodecType");
        Intrinsics.checkNotNullParameter(r6, "codeRate");
        if (r4.getType() != StreamType.STREAM_TYPE_RTC) goto L7;
        return e(r3, r4);
    L7:
        return b(r3, r4, r6, r5);
    }

    @NotNull
    public final List<com.yy.hiyo.voice.base.mediav1.bean.c> i(@NotNull String r5, @Nullable StreamType r6) {
        Intrinsics.checkNotNullParameter(r5, "uid");
        if (r6 != null) goto L5;
        int r7 = -1;
    L6:
        boolean r0 = false;
        if (r7 == 1) goto L70;
        if (r7 == 2) goto L48;
        ArrayList r8 = new ArrayList();
        if (r5.length() != 0) goto L13;
        r0 = true;
    L13:
        if (r0 == false) goto L24;
        com.yy.mediaservice.c r9 = c();
        if (r9 == null) goto L19;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r10 = r9.a();
        if (r10 == null) goto L19;
        r8.addAll(r10);
    L19:
        com.yy.mediaservice.f r11 = f();
        if (r11 == null) goto L46;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r12 = r11.a();
        if (r12 == null) goto L46;
        r8.addAll(r12);
    L46:
        return r8;
    L24:
        com.yy.mediaservice.c r1 = c();
        if (r1 == null) goto L35;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r2 = r1.a();
        if (r2 == null) goto L35;
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L30:
        if (r4.hasNext() == false) goto L34;
        Object r13 = r4.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r13).e(), r5) == false) goto L30;
        r3.add(r13);
        goto L30
    L34:
        r8.addAll(r3);
    L35:
        com.yy.mediaservice.f r14 = f();
        if (r14 == null) goto L46;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r15 = r14.a();
        if (r15 == null) goto L46;
        ArrayList r16 = new ArrayList();
        Iterator<T> r17 = r15.iterator();
    L41:
        if (r17.hasNext() == false) goto L45;
        Object r18 = r17.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r18).e(), r5) == false) goto L41;
        r16.add(r18);
        goto L41
    L45:
        r8.addAll(r16);
        goto L46
    L48:
        if (r5.length() != 0) goto L50;
        r0 = true;
    L50:
        if (r0 == false) goto L57;
        com.yy.mediaservice.f r19 = f();
        if (r19 == null) goto L56;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r20 = r19.a();
        if (r20 == null) goto L56;
        return r20;
    L56:
        return kotlin.collections.r.m();
    L57:
        com.yy.mediaservice.f r21 = f();
        if (r21 == null) goto L68;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r22 = r21.a();
        if (r22 == null) goto L68;
        ArrayList r23 = new ArrayList();
        Iterator<T> r24 = r22.iterator();
    L63:
        if (r24.hasNext() == false) goto L112;
        Object r25 = r24.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r25).e(), r5) == false) goto L63;
        r23.add(r25);
        goto L63
    L112:
        return r23;
    L68:
        return kotlin.collections.r.m();
    L70:
        if (r5.length() != 0) goto L72;
        r0 = true;
    L72:
        if (r0 == false) goto L79;
        com.yy.mediaservice.c r26 = c();
        if (r26 == null) goto L78;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r27 = r26.a();
        if (r27 == null) goto L78;
        return r27;
    L78:
        return kotlin.collections.r.m();
    L79:
        com.yy.mediaservice.c r28 = c();
        if (r28 == null) goto L90;
        List<com.yy.hiyo.voice.base.mediav1.bean.c> r29 = r28.a();
        if (r29 == null) goto L90;
        ArrayList r30 = new ArrayList();
        Iterator<T> r31 = r29.iterator();
    L85:
        if (r31.hasNext() == false) goto L114;
        Object r32 = r31.next();
        if (Intrinsics.c(((com.yy.hiyo.voice.base.mediav1.bean.c) r32).e(), r5) == false) goto L85;
        r30.add(r32);
        goto L85
    L114:
        return r30;
    L90:
        return kotlin.collections.r.m();
    L5:
        r7 = b.a[r6.ordinal()];
        goto L6
    }

    public final void j(@Nullable x0 r1) {
        this.d = r1;
    }

    public final void k() {
        com.yy.mediaservice.c r0 = c();
        if (r0 == null) goto L5;
        r0.start("");
    L5:
        com.yy.mediaservice.c r1 = c();
        if (r1 == null) goto L8;
        r1.b(this.e);
    L8:
        com.yy.mediaservice.f r2 = f();
        if (r2 == null) goto L12;
        r2.b(this.e);
        return;
    }

    public final void l() {
        com.yy.mediaservice.c r0 = c();
        if (r0 == null) goto L5;
        r0.i(this.e);
    L5:
        com.yy.mediaservice.f r1 = f();
        if (r1 == null) goto L8;
        r1.i(this.e);
    L8:
        com.yy.mediaservice.c r2 = c();
        if (r2 == null) goto L12;
        r2.k();
        return;
    }
}
