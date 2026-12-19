package com.duowan.hiyo.furniture.resource;

import com.duowan.hiyo.furniture.base.model.bean.FurnitureResourceInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import downloader.d;
import downloader.e;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class FurnitureResourceManager {

    @NotNull
    public static final a d = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final ConcurrentHashMap<String, FurnitureResourceInfo> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements e {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ FurnitureResourceManager c;
        final /* synthetic */ FurnitureResourceInfo d;

        b(String r1, String r2, FurnitureResourceManager r3, FurnitureResourceInfo r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public static /* synthetic */ void g(FurnitureResourceManager r0) {
            i(r0);
        }

        public static /* synthetic */ void h(FurnitureResourceManager r0) {
            j(r0);
        }

        private static final void i(FurnitureResourceManager r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FurnitureResourceManager.b(r1);
        }

        private static final void j(FurnitureResourceManager r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            FurnitureResourceManager.b(r1);
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r3) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            m.l("FurnitureResourceManager", "download resource start url: %s, path: %s", new Object[]{this.a, this.b});
            FurnitureResourceManager.d(this.c, this.d, FurnitureResourceInfo.State.DOWNLOADING);
        }

        @Override // downloader.e
        public void c(@NotNull downloader.c r3, long r4, long r6) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            if (this.d.getTotalBytes() > 0) goto L6;
            this.d.setValue("kvo_total", Long.valueOf(r4));
            return;
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r1, int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r1, "downloader");
            Intrinsics.checkNotNullParameter(r3, "errorInfo");
            m.d("FurnitureResourceManager", "downloadRes url:" + this.a + ", path: " + this.b + " error:" + r3, new Object[0]);
            FurnitureResourceManager.d(this.c, this.d, FurnitureResourceInfo.State.FAIL);
            final FurnitureResourceManager r4 = this.c;
            FurnitureResourceManager.c(r4, new com.duowan.hiyo.furniture.resource.b(r4));
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r3) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            m.l("FurnitureResourceManager", "download dynamic resource success url:" + this.a + ", path: " + this.b, new Object[0]);
            FurnitureResourceManager.d(this.c, this.d, FurnitureResourceInfo.State.SUCCESS);
            final FurnitureResourceManager r4 = this.c;
            FurnitureResourceManager.c(r4, new c(r4));
        }
    }

    static {
        d = new a(null);
    }

    public FurnitureResourceManager() {
        this.a = k.b(FurnitureResourceManager$resDirPath$2.INSTANCE);
        this.b = k.b(FurnitureResourceManager$queueExecutor$2.INSTANCE);
        this.c = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(FurnitureResourceManager r0, FurnitureResourceInfo r1) {
        m(r0, r1);
    }

    public static final /* synthetic */ void b(FurnitureResourceManager r0) {
        r0.f();
    }

    public static final /* synthetic */ void c(FurnitureResourceManager r0, Runnable r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ void d(FurnitureResourceManager r0, FurnitureResourceInfo r1, FurnitureResourceInfo.State r2) {
        r0.p(r1, r2);
    }

    private final void e(FurnitureResourceInfo r5) {
        String r0 = r5.getFilePath();
        boolean r2 = false;
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r0 = i(r5);
        r5.setFilePath(r0);
    L8:
        File r3 = new File(r0);
        if (w1.f0(r3) == false) goto L22;
        File[] r4 = r3.listFiles();
        if (r4 != null) goto L13;
    L19:
        if (r2 == false) goto L23;
        p(r5, FurnitureResourceInfo.State.SUCCESS);
        return;
    L23:
        return;
    L13:
        if (r4.length != 0) goto L15;
        boolean r6 = true;
    L17:
        if ((!r6) != true) goto L19;
        r2 = true;
        goto L19
    L15:
        r6 = false;
        goto L17
    L22:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void f() {
        Collection<FurnitureResourceInfo> r0 = this.c.values();
        Intrinsics.checkNotNullExpressionValue(r0, "resMap.values");
        Iterator<T> r1 = r0.iterator();
        FurnitureResourceInfo r2 = null;
    L4:
        if (r1.hasNext() == false) goto L13;
        FurnitureResourceInfo r3 = (FurnitureResourceInfo) r1.next();
        if (r3.getState() == FurnitureResourceInfo.State.PENDING) goto L4;
        if (r3.getState() == FurnitureResourceInfo.State.DOWNLOADING) goto L4;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        if (o(r3) == false) goto L4;
        r2 = r3;
        goto L4
    L13:
        if (r2 == null) goto L25;
        e(r2);
        m.l("FurnitureResourceManager", "download silence next: %s", new Object[]{r2});
        g(r2);
        return;
    }

    private final void g(FurnitureResourceInfo r6) {
        if (o(r6) == true) goto L6;
        f();
        return;
    L6:
        String r0 = r6.getUrl();
        String r1 = r6.getFilePath();
        downloader.c.a r2 = new downloader.c.a(r0, r1);
        r2.r(true);
        r2.n(DownloadBussinessGroup.r);
        r2.m(true);
        r2.o("5");
        if (p1.G(r6.getFileMd5()) == false) goto L9;
        r2.h("md5", r6.getFileMd5());
    L9:
        System.currentTimeMillis();
        r2.f(new b(r0, r1, this, r6));
        downloader.c r3 = r2.a();
        p(r6, FurnitureResourceInfo.State.PENDING);
        r3.k();
    }

    private final void h(Runnable r4) {
        j().execute(r4, 0);
    }

    private final String i(FurnitureResourceInfo r3) {
        return k() + '/' + r3.getUrlMd5();
    }

    private final com.yy.base.taskexecutor.j j() {
        return (com.yy.base.taskexecutor.j) this.b.getValue();
    }

    private final String k() {
        return (String) this.a.getValue();
    }

    private static final void m(FurnitureResourceManager r2, FurnitureResourceInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$info");
        r2.e(r3);
        if (r3.isFileValid() == false) goto L5;
        return;
    L5:
        if (r3.getState() != FurnitureResourceInfo.State.FAIL) goto L7;
        r3.setState(FurnitureResourceInfo.State.NONE);
    L7:
        r2.g(r3);
    }

    private final FurnitureResourceInfo n(String r3) {
        if (this.c.containsKey(r3) == false) goto L5;
        FurnitureResourceInfo r0 = this.c.get(r3);
    L6:
        if (r0 != null) goto L9;
        FurnitureResourceInfo r1 = new FurnitureResourceInfo(r3);
        this.c.put(r3, r1);
        return r1;
    L9:
        return r0;
    L5:
        r0 = null;
        goto L6
    }

    private final boolean o(FurnitureResourceInfo r3) {
        if (r3.isFileValid() == false) goto L5;
    L9:
        return false;
    L5:
        if (r3.getState() != FurnitureResourceInfo.State.NONE) goto L7;
    L8:
        return true;
    L7:
        if (r3.getState() != FurnitureResourceInfo.State.FAIL) goto L9;
        goto L8
    }

    private final void p(FurnitureResourceInfo r4, FurnitureResourceInfo.State r5) {
        m.l("FurnitureResourceManager", "updateState state: " + r5 + ", info: " + r4 + ' ', new Object[0]);
        if (r5 != FurnitureResourceInfo.State.SUCCESS) goto L5;
        r4.setFileValid(true);
    L5:
        r4.setValue("kvo_state", r5);
    }

    @NotNull
    public final FurnitureResourceInfo l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        final FurnitureResourceInfo r3 = n(r2);
        if (r3.isFileValid() == true) goto L5;
        h(new com.duowan.hiyo.furniture.resource.a(this, r3));
    L5:
        return r3;
    }
}
