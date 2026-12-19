package com.yy.hiyo.channel.plugins.multivideo;

import android.os.SystemClock;
import com.yy.hiidostatis.api.StatisContent;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class s {

    @NotNull
    public static final a c = null;
    private long a;

    @NotNull
    private final ConcurrentHashMap<String, com.yy.hiyo.channel.plugins.multivideo.a> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public s() {
        this.b = new ConcurrentHashMap();
    }

    public final void a(@Nullable String r9, @Nullable com.yy.hiyo.voice.base.bean.e r10) {
        ConcurrentHashMap<String, com.yy.hiyo.channel.plugins.multivideo.a> r0 = this.b;
        if (r9 != null) goto L5;
        r9 = "";
    L5:
        com.yy.hiyo.channel.plugins.multivideo.a r1 = r0.get(r9);
        if (r1 != null) goto L11;
        r1 = new com.yy.hiyo.channel.plugins.multivideo.a(0, 0, 0, 4, null);
        com.yy.hiyo.channel.plugins.multivideo.a r11 = r0.putIfAbsent(r9, r1);
        if (r11 == null) goto L11;
        r1 = r11;
    L11:
        com.yy.hiyo.channel.plugins.multivideo.a r2 = r1;
        int r12 = r2.a();
        if (r10 == null) goto L14;
        int r13 = r10.i();
    L15:
        r2.d(r13);
        if (r12 == r13) goto L19;
        r2.e(r2.b() + 1);
        return;
    L19:
        return;
    L14:
        r13 = 0;
        goto L15
    }

    public final void b() {
        long r0 = SystemClock.elapsedRealtime() - this.a;
        String r2 = com.yy.base.utils.u.g();
        int r3 = com.yy.base.utils.u.f();
        String r4 = com.yy.base.utils.u.e();
        com.yy.base.logger.m.l("MultiVideoStat", "staticCartonInfo cpuRealName:" + r2 + ", cpuCoreCount:" + r3 + ", cpuArch:" + r4 + ", totalWatchTs:" + r0, new Object[0]);
        Collection<com.yy.hiyo.channel.plugins.multivideo.a> r5 = this.b.values();
        Intrinsics.checkNotNullExpressionValue(r5, "mCurCartonInfo.values");
        Iterator<T> r6 = r5.iterator();
        int r7 = 0;
    L4:
        if (r6.hasNext() == false) goto L13;
        Object r9 = r6.next();
        int r10 = r7 + 1;
        if (r7 >= 0) goto L8;
        r.v();
    L8:
        com.yy.hiyo.channel.plugins.multivideo.a r11 = (com.yy.hiyo.channel.plugins.multivideo.a) r9;
        int r12 = r11.c() + r11.a();
        if (r12 <= 0) goto L12;
        com.yy.base.logger.m.l("MultiVideoStat", "upload carton uid: " + r7 + ", info:" + r11, new Object[0]);
        StatisContent r13 = new StatisContent();
        r13.h("act", "hagoperf");
        r13.h("perftype", "multivideo_carton");
        r13.f("ifield", r12);
        r13.f("ifieldtwo", r11.b());
        r13.g("ifieldthree", r0);
        r13.h("sfield", r2);
        r13.f("sfieldtwo", r3);
        r13.h("sfieldthree", r4);
        r13.f("sfieldfour", r7);
        com.yy.yylite.commonbase.hiido.i.M(r13);
    L12:
        r7 = r10;
        goto L4
    L13:
        this.b.clear();
    }

    public final void c(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "remoteUid");
        com.yy.hiyo.channel.plugins.multivideo.a r4 = this.b.get(r3);
        if (r4 == null) goto L6;
        r4.f(r4.c() + r4.a());
        r4.d(0);
        return;
    }
}
