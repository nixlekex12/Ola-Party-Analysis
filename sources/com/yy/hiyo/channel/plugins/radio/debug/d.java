package com.yy.hiyo.channel.plugins.radio.debug;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g1;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.plugins.radio.video.live.StreamAudiencePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.mediaservice.x;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final h a;

    @NotNull
    private final List<com.yy.hiyo.channel.plugins.radio.debug.a> b;
    private boolean c;

    @NotNull
    private final Object d;

    @NotNull
    private final Map<String, com.yy.hiyo.channel.plugins.radio.debug.a> e;

    @NotNull
    private final Object f;

    @NotNull
    private final Map<String, com.yy.hiyo.channel.plugins.radio.debug.a> g;
    private int h;

    @Nullable
    private g i;

    @NotNull
    private final c j;

    @NotNull
    private final b k;

    public static final class a implements com.yy.hiyo.channel.plugins.radio.debug.b {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.debug.b
        public void j() {
            this.a.j();
        }
    }

    public static final class b {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;

        @NotNull
        private final SharedPreferences d;
        private int e;

        @NotNull
        private String f;
        final /* synthetic */ d g;

        b(d r4) {
            this.g = r4;
            this.a = "未知";
            this.b = "未知";
            this.c = "未知";
            SharedPreferences r0 = a();
            this.d = r0;
            this.e = r0.getInt("selectedFilter", -1);
            this.f = "未知";
        }

        private final SharedPreferences a() {
            long r0 = com.yy.appbase.account.b.n();
            g1 r2 = g1.a;
            Context r3 = com.yy.base.g.b;
            Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
            return r2.e(r3, "radio_beauty" + r0, 0);
        }
    }

    public static final class c extends com.yy.mediaservice.rtc.callback.f {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(d r0, com.yy.hiyo.voice.base.bean.e r1) {
            b(r0, r1);
        }

        private static final void b(d r6, com.yy.hiyo.voice.base.bean.e r7) {
            Intrinsics.checkNotNullParameter(r6, "this$0");
            Intrinsics.checkNotNullParameter(r7, "$stats");
            Object r0 = r6.g();
            monitor-enter(r0);
            ArrayList r1 = new ArrayList();     // Catch: Throwable -> L7
            com.yy.hiyo.channel.cbase.module.common.a r3 = com.yy.hiyo.channel.cbase.module.common.a.a;     // Catch: Throwable -> L7
            r1.add(d.b(r6, "设置分辨率", r3.d()));     // Catch: Throwable -> L7
            StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L7
            r4.append(r7.j());     // Catch: Throwable -> L7
            r4.append('*');     // Catch: Throwable -> L7
            r4.append(r7.e());     // Catch: Throwable -> L7
            r1.add(d.b(r6, "实际分辨率", r4.toString()));     // Catch: Throwable -> L7
            r1.add(d.b(r6, "设置码率", r3.b()));     // Catch: Throwable -> L7
            r1.add(d.b(r6, "接收码率", String.valueOf(r7.g())));     // Catch: Throwable -> L7
            r1.add(d.b(r6, "设置帧率", r3.c()));     // Catch: Throwable -> L7
            r1.add(d.b(r6, "解码帧率", String.valueOf(r7.c())));     // Catch: Throwable -> L7
            r1.add(d.b(r6, "渲染帧率", String.valueOf(r7.h())));     // Catch: Throwable -> L7
            r1.add(d.b(r6, "丢包率", String.valueOf(r7.f())));     // Catch: Throwable -> L7
            r6.k(r1);     // Catch: Throwable -> L7
            Unit r8 = Unit.a;     // Catch: Throwable -> L7
            monitor-exit(r0);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // com.yy.mediaservice.rtc.callback.f, com.yy.mediaservice.rtc.callback.d
        public void R0(@Nullable String r2, @NotNull final com.yy.hiyo.voice.base.bean.e r3) {
            Intrinsics.checkNotNullParameter(r3, "stats");
            super.R0(r2, r3);
            if (this.a.f() == true) goto L5;
            return;
        L5:
            final d r4 = this.a;
            u.q(new e(r4, r3));
        }
    }

    public d(@NotNull h r4) {
        Intrinsics.checkNotNullParameter(r4, "mIMvpContext");
        this.a = r4;
        ArrayList r0 = new ArrayList();
        this.b = r0;
        this.d = new Object();
        this.e = new LinkedHashMap();
        this.f = new Object();
        this.g = new LinkedHashMap();
        this.h = -1;
        this.j = new c(this);
        this.k = new b(this);
        com.yy.hiyo.channel.cbase.module.common.a r1 = com.yy.hiyo.channel.cbase.module.common.a.a;
        r1.n("");
        r1.l("");
        r1.m("");
        this.i = new g(r4.getContext(), r0, new a(this));
    }

    public static /* synthetic */ void a(d r0, Integer r1) {
        d(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.debug.a b(d r0, String r1, String r2) {
        return r0.e(r1, r2);
    }

    private static final void d(d r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        int r3 = -1;
    L6:
        r1.h = r3;
        return;
    L5:
        r3 = r2.intValue();
        goto L6
    }

    private final com.yy.hiyo.channel.plugins.radio.debug.a e(String r3, String r4) {
        if (this.e.containsKey(r3) == false) goto L10;
        com.yy.hiyo.channel.plugins.radio.debug.a r0 = this.e.get(r3);
        if (r0 == null) goto L8;
        r0.c(r4);
    L8:
        com.yy.hiyo.channel.plugins.radio.debug.a r5 = this.e.get(r3);
        Intrinsics.e(r5);
        return r5;
    L10:
        this.e.put(r3, new com.yy.hiyo.channel.plugins.radio.debug.a(r3, r4));
        goto L8
    }

    public final void c() {
        if (this.h == (-1)) goto L5;
        return;
    L5:
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) this.a.getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new com.yy.hiyo.channel.plugins.radio.debug.c(this));
    }

    public final boolean f() {
        return this.c;
    }

    @NotNull
    public final Object g() {
        return this.d;
    }

    public final void h() {
        this.c = true;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        x r1 = (x) r0.U(x.class);
        if (r1 == null) goto L11;
        com.yy.mediaservice.room.a r2 = r1.Ji();
        if (r2 == null) goto L12;
        r2.S(this.j);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void i(@Nullable AbsChannelWindow r3, boolean r4) {
        g r0 = this.i;
        if (r0 == null) goto L5;
        r0.a0(r3);
    L5:
        g r5 = this.i;
        if (r5 == null) goto L8;
        r5.s3(this.b);
    L8:
        if (r4 == false) goto L10;
        c();
        return;
    L10:
        StreamAudiencePresenter r6 = (StreamAudiencePresenter) this.a.getPresenter(StreamAudiencePresenter.class);
        com.yy.hiyo.channel.cbase.module.common.a r7 = com.yy.hiyo.channel.cbase.module.common.a.a;
        StringBuilder r1 = new StringBuilder();
        r1.append(r6.Uf());
        r1.append('*');
        r1.append(r6.Tf());
        r7.n(r1.toString());
        r7.l("");
        r7.m("");
        h();
    }

    public final void j() {
        this.c = false;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        x r1 = (x) r0.U(x.class);
        if (r1 == null) goto L11;
        com.yy.mediaservice.room.a r2 = r1.Ji();
        if (r2 == null) goto L12;
        r2.k0(this.j);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void k(@NotNull List<com.yy.hiyo.channel.plugins.radio.debug.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "updateData");
        this.b.clear();
        this.b.addAll(r2);
        g r3 = this.i;
        if (r3 == null) goto L6;
        r3.s3(this.b);
        return;
    }
}
