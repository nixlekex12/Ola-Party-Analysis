package com.yy.hiyo.channel.module.recommend.v2.main;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.ihago.room.api.rrec.ECode;
import net.ihago.room.api.rrec.GetRadioPostReq;
import net.ihago.room.api.rrec.GetRadioPostRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 {

    @NotNull
    public static final a g = null;

    @NotNull
    private final Context a;
    private long b;
    private boolean c;

    @NotNull
    private final List<Bitmap> d;

    @NotNull
    private final List<String> e;

    @Nullable
    private Function1<? super List<Bitmap>, Unit> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetRadioPostRes> {
        final /* synthetic */ a0 d;

        b(a0 r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            com.yy.base.logger.m.l("MultiVideoQuickJoinModel", "getRandomAvatar 结果:%s", new Object[]{Integer.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.l("MultiVideoQuickJoinModel", "getRandomAvatar 结果: timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetRadioPostRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetRadioPostRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            com.yy.base.logger.m.l("MultiVideoQuickJoinModel", "getRandomAvatar code:%s", new Object[]{Long.valueOf(r7)});
            if (r7 != ECode.EOK.getValue()) goto L6;
            com.yy.base.logger.m.l("MultiVideoQuickJoinModel", "getRandomAvatar size:%s", new Object[]{Integer.valueOf(r6.img_urls.size())});
            this.d.g(true);
            List<String> r8 = this.d.d();
            List<String> r10 = r6.img_urls;
            Intrinsics.checkNotNullExpressionValue(r10, "message.img_urls");
            r8.addAll(r10);
            return;
        }
    }

    public static final class c implements com.yy.base.imageloader.g.d {
        final /* synthetic */ a0 a;
        final /* synthetic */ ArrayDeque<String> b;

        c(a0 r1, ArrayDeque<String> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            a0.a(this.a, this.b);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable Bitmap r2) {
            if (r2 == null) goto L4;
            this.a.c().add(r2);
        L4:
            a0.a(this.a, this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    static {
        g = new a(null);
    }

    public a0(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.d = new ArrayList();
        this.e = new ArrayList();
    }

    public static final /* synthetic */ void a(a0 r0, ArrayDeque r1) {
        r0.h(r1);
    }

    private final void h(ArrayDeque<String> r4) {
        if ((!r4.isEmpty()) == false) goto L5;
        com.yy.base.imageloader.g.H(this.a, r4.poll() + x1.j(w0.d(60.0f)), new c(this, r4));
        return;
    L5:
        Function1<? super List<Bitmap>, Unit> r5 = this.f;
        if (r5 == null) goto L8;
        r5.invoke(this.d);
    L8:
        this.d.clear();
    }

    public final void b() {
        GetRadioPostReq r0 = new GetRadioPostReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this));
    }

    @NotNull
    public final List<Bitmap> c() {
        return this.d;
    }

    @NotNull
    public final List<String> d() {
        return this.e;
    }

    public final boolean e() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.b) >= 15000) goto L5;
    L16:
        return false;
    L5:
        if (this.e.isEmpty() == true) goto L16;
        this.b = r0;
        int r1 = this.e.size();
        int r2 = 3;
        if (r1 > 3) goto L11;
        r2 = r1;
    L11:
        ArrayDeque<String> r3 = new ArrayDeque(r1);
        int r4 = 0;
    L12:
        if (r4 >= r2) goto L14;
        r3.offer(this.e.get(kotlin.ranges.l.l(kotlin.ranges.l.o(0, r1), Random.Default)));
        r4 = r4 + 1;
        goto L12
    L14:
        com.yy.base.logger.m.l("MultiVideoQuickJoinModel", "getRandomAvatar headSize: " + r1 + ", toDownList: " + r3, new Object[0]);
        this.d.clear();
        h(r3);
        return true;
    }

    public final void f(@Nullable Function1<? super List<Bitmap>, Unit> r1) {
        this.f = r1;
    }

    public final void g(boolean r1) {
        this.c = r1;
    }
}
