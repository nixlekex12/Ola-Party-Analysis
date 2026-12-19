package com.yy.hiyo.bbs.util;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.o;
import com.yy.hiyo.videorecord.IPlayerStateUpdateListener;
import com.yy.hiyo.videorecord.d;
import com.yy.hiyo.videorecord.s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @Nullable
    private BasePostInfo a;
    private int b;
    private int c;

    @Nullable
    private IPlayerStateUpdateListener d;

    @NotNull
    private final String e;
    private int f;
    private int g;
    private int h;

    public b() {
        this.c = -1;
        this.e = "VideoReportHelper-" + hashCode();
        this.f = -1;
        this.h = -1;
    }

    private final void c(d r19, String r20, int r21) {
        if (this.f >= 0) goto L5;
        return;
    L5:
        if (this.h >= 0) goto L8;
        this.h = r19.c();
    L8:
        if (this.h >= 0) goto L10;
        return;
    L10:
        String r1 = ((s) ServiceManagerProxy.getService(s.class)).Jx();
        BasePostInfo r2 = this.a;
        if (r2 == null) goto L16;
        VideoSectionInfo r3 = o.i(r2);
        if (r3 == null) goto L16;
        String r4 = r3.getMUrl();
        if (r4 == null) goto L16;
    L17:
        Intrinsics.checkNotNullExpressionValue(r1, "playingUrl");
        if (r1.length() != 0) goto L20;
        boolean r5 = true;
    L22:
        if (r5 == true) goto L25;
        Intrinsics.checkNotNullExpressionValue(r1, "playingUrl");
        if (h.U(r1, r4, false, 2, null) == false) goto L25;
    L26:
        m.l(this.e, "onPlayerState report " + r20 + " : " + this.f + ", " + this.h + ' ' + this.g, new Object[0]);
        b1 r8 = b1.a;
        int r9 = this.b;
        BasePostInfo r10 = this.a;
        int r11 = this.c;
        int r12 = this.f;
        int r13 = this.h;
        int r14 = this.g;
        Intrinsics.checkNotNullExpressionValue(r1, "playingUrl");
        r8.i2(r9, r10, r11, r12, r13, r14, r21, r20, r1);
        this.f = -1;
        this.h = -1;
        return;
    L25:
        r1 = "##" + r4;
        m.d(this.e, "Playing Url Invalid?? " + r4 + ' ' + r1, new Object[0]);
        goto L26
    L20:
        r5 = false;
    L16:
        r4 = "";
        goto L17
    }

    public final void a(@NotNull d r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "videoSlot");
        switch(r7) {
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            case 8: goto L5;
            default: goto L4;
        };
    L4:
        m.l(this.e, "onPlayerState:" + r7, new Object[0]);
    L18:
        IPlayerStateUpdateListener r8 = this.d;
        if (r8 == null) goto L22;
        r8.G7(r7);
        return;
    L22:
        return;
    L5:
        this.h = r6.c();
        m.l(this.e, "onPlayerState Error End:" + this.h, new Object[0]);
        c(r6, "Play Error", 3);
        goto L18
    L6:
        this.h = r6.b();
        m.l(this.e, "onPlayerState End End:" + this.h, new Object[0]);
        c(r6, "Play End", 1);
        this.g = this.g + 1;
        goto L18
    L7:
        this.h = r6.c();
        m.l(this.e, "onPlayerState Play Pause End:" + this.h, new Object[0]);
        b(r6, "User Pause!");
        goto L18
    L8:
        this.f = r6.c();
        this.h = -1;
        String r9 = this.e;
        StringBuilder r1 = new StringBuilder();
        r1.append("onPlayerState Play Start:");
        r1.append(this.f);
        r1.append(' ');
        BasePostInfo r3 = this.a;
        String r4 = null;
        if (r3 == null) goto L11;
        String r5 = r3.getCreatorNick();
    L12:
        r1.append(r5);
        r1.append(' ');
        BasePostInfo r2 = this.a;
        if (r2 == null) goto L17;
        VideoSectionInfo r10 = o.i(r2);
        if (r10 == null) goto L17;
        r4 = r10.getMUrl();
    L17:
        r1.append(r4);
        m.l(r9, r1.toString(), new Object[0]);
        goto L18
    L11:
        r5 = null;
        goto L12
    }

    public final void b(@NotNull d r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "videoSlot");
        Intrinsics.checkNotNullParameter(r5, "reason");
        m.l(this.e, "Report Play Event Reason: " + r5 + ' ' + this.f, new Object[0]);
        c(r4, r5, 2);
    }

    public final void d(int r1) {
        this.b = r1;
    }

    public final void e(@Nullable BasePostInfo r1) {
        this.a = r1;
    }

    public final void f(int r1) {
        this.c = r1;
    }

    public final void g(@Nullable IPlayerStateUpdateListener r1) {
        this.d = r1;
    }
}
