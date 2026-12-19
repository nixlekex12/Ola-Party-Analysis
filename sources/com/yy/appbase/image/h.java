package com.yy.appbase.image;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.api.StatisContent;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class h implements com.hiyo.hgimage.glide.monitor.a {

    @NotNull
    private final ConcurrentHashMap<String, c> a;

    public h() {
        this.a = new ConcurrentHashMap();
    }

    private final Pair<DataSource, String> d(Exception r10) {
        String r0 = "";
        DataSource r1 = null;
        if (r10 == null) goto L15;
        if ((r10 instanceof GlideException) == false) goto L15;
        List<Throwable> r11 = ((GlideException) r10).getCauses();
        if (r11 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue(r11, "causes");
        Iterator<T> r12 = r11.iterator();
    L10:
        if (r12.hasNext() == false) goto L15;
        Throwable r2 = (Throwable) r12.next();
        if ((r2 instanceof GlideException) == false) goto L10;
        r0 = r0 + kotlin.text.h.J(String.valueOf(r2.getMessage()), "call GlideException#logRootCauses(String) for more detail", "", false, 4, null);
        r1 = ((GlideException) r2).dataSource;
    L15:
        return new Pair(r1, r0);
    }

    @Override // com.hiyo.hgimage.glide.monitor.a
    public void a(int r4, @Nullable String r5, @Nullable Exception r6) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        return;
    L12:
        if (com.yy.base.g.f == false) goto L14;
        com.yy.base.logger.m.c("ImageLoaderMonitor", "load fail, id: " + r4 + ", url: " + r5, r6, new Object[0]);
    L14:
        c r7 = this.a.get(r5);
        if (r7 == null) goto L23;
        Pair<DataSource, String> r8 = d(r6);
        StatisContent r0 = new StatisContent();
        r0.h("act", "imageloadperf");
        r0.f("load_result", 2);
        r0.h(RemoteMessageConst.Notification.URL, r7.d());
        r0.f("width", r7.e());
        r0.f("height", r7.b());
        r0.h("format", r7.a());
        r0.h("error_msg", r8.getSecond());
        DataSource r9 = r8.getFirst();
        if (r9 == null) goto L20;
        String r10 = r9.toString();
        if (r10 == null) goto L20;
    L21:
        r0.h("data_source", r10);
        r0.h("hdid", com.yy.yylite.commonbase.hiido.l.a());
        com.yy.yylite.commonbase.hiido.i.M(r0);
        c r11 = this.a.remove(r5);
        return;
    L20:
        r10 = "";
        goto L21
    L23:
        return;
    L5:
        if (r5.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.hiyo.hgimage.glide.monitor.a
    public void b(int r5, @Nullable String r6, boolean r7, @Nullable DataSource r8, @Nullable s r9, @Nullable Object r10) {
        if (r6 != null) goto L5;
    L8:
        boolean r11 = true;
    L9:
        if (r11 == false) goto L11;
        return;
    L11:
        if (r8 != null) goto L13;
        return;
    L13:
        c r12 = this.a.get(r6);
        if (r12 == null) goto L29;
        long r0 = System.currentTimeMillis() - r12.c();
        StatisContent r13 = new StatisContent();
        r13.h("act", "imageloadperf");
        r13.f("load_result", 1);
        r13.g("load_time", r0);
        r13.h(RemoteMessageConst.Notification.URL, r6);
        r13.f("width", r12.e());
        r13.f("height", r12.b());
        r13.h("data_source", r8.name());
        if (r9 == null) goto L27;
        r13.g("fetch_time", (long) r9.b);
        r13.g("decode_time", (long) r9.a);
        ImageHeaderParser.ImageType r14 = r9.c;
        if (r14 == null) goto L21;
        String r15 = r14.name();
        if (r15 == null) goto L21;
    L22:
        r13.h("format", r15);
        if (r9.d == false) goto L25;
        String r16 = "download";
    L26:
        r13.h("source", r16);
        goto L27
    L25:
        r16 = "normal";
    L21:
        r15 = "";
    L27:
        r13.h("hdid", com.yy.yylite.commonbase.hiido.l.a());
        com.yy.yylite.commonbase.hiido.i.M(r13);
        c r17 = this.a.remove(r6);
        return;
    L29:
        return;
    L5:
        if (r6.length() == 0) goto L8;
        r11 = false;
        goto L9
    }

    @Override // com.hiyo.hgimage.glide.monitor.a
    public void c(int r8, @Nullable String r9, int r10, int r11) {
        if (r9 != null) goto L4;
    L7:
        boolean r12 = true;
    L8:
        if (r12 == false) goto L10;
        return;
    L10:
        this.a.put(r9, new c(r9, r10, r11, System.currentTimeMillis()));
        return;
    L4:
        if (r9.length() == 0) goto L7;
        r12 = false;
        goto L8
    }
}
