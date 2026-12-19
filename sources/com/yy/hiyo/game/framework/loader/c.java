package com.yy.hiyo.game.framework.loader;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class c implements com.yy.hago.gamesdk.interfaces.c {

    @NotNull
    private final String a;

    @NotNull
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<a>> b;

    @Nullable
    private WeakReference<IGameDownloadInterface> c;

    private static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private com.yy.hago.gamesdk.download.a c;
        private int d;

        public a(@NotNull String r2, @NotNull String r3, @NotNull com.yy.hago.gamesdk.download.a r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "downloadUrl");
            Intrinsics.checkNotNullParameter(r3, "localPath");
            Intrinsics.checkNotNullParameter(r4, "callback");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public final int a() {
            return this.d;
        }
    }

    public static final class b implements downloader.e {
        final /* synthetic */ c a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.hago.gamesdk.download.a d;
        final /* synthetic */ int e;

        b(c r1, String r2, String r3, com.yy.hago.gamesdk.download.a r4, int r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // downloader.e
        public void a(@Nullable downloader.c r13, long r14, long r16, @Nullable byte[] r18) {
            downloader.d.b(this, r13, r14, r16, r18);
            com.yy.base.logger.m.l(this.a.d(), "gameDownloadFile, onProgressChange: totalSize:%d, curSize:%s", new Object[]{Long.valueOf(r14), Long.valueOf(r16)});
            this.d.a(this.b, r16, r14, r18, this.e);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r2) {
            Intrinsics.checkNotNullParameter(r2, "downloader");
        }

        @Override // downloader.e
        public void c(@Nullable downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r6, int r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r6, "downloader");
            Intrinsics.checkNotNullParameter(r8, "errorInfo");
            com.yy.base.logger.m.l(this.a.d(), "gameDownloadFile, url:%s, errorType:%d, errorInfo:%s", new Object[]{this.b, Integer.valueOf(r7), r8});
            if (r7 != 3) goto L8;
            CopyOnWriteArrayList r9 = (CopyOnWriteArrayList) c.c(this.a).get(this.b);
            if (r9 != null) goto L7;
            r9 = new CopyOnWriteArrayList();
            c.c(this.a).put(this.b, r9);
        L7:
            com.yy.base.logger.m.l(this.a.d(), "gameDownloadFile onError DOWNLOAD_TASK_HAD_EXIST and add cache!!!tag,:%d", new Object[]{Integer.valueOf(this.e)});
            r9.add(new a(this.b, this.c, this.d, this.e));
            return;
        L8:
            this.d.c(this.b, r7, r8, this.e);
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r4) {
            Intrinsics.checkNotNullParameter(r4, "downloader");
            com.yy.base.logger.m.l(this.a.d(), "gameDownloadFile complete, url:%s, toFilePath:%s", new Object[]{this.b, this.c});
            this.d.b(this.b, this.c, this.e);
        }
    }

    public c() {
        this.a = "GameFileFunction";
        this.b = new ConcurrentHashMap();
    }

    public static final /* synthetic */ ConcurrentHashMap c(c r0) {
        return r0.b;
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void a(@NotNull String r9, long r10, long r12, @Nullable byte[] r14, int r15) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.URL);
        WeakReference<IGameDownloadInterface> r0 = this.c;
        if (r0 == null) goto L7;
        IGameDownloadInterface r1 = r0.get();
        if (r1 == null) goto L7;
        r1.onProgress(r9, (int) r10, (int) r12, r14, r15);
    L7:
        CopyOnWriteArrayList<a> r16 = this.b.get(r9);
        if (r16 != null) goto L10;
        return;
    L10:
        if (r16.isEmpty() == true) goto L27;
        Iterator<a> r17 = r16.iterator();
    L13:
        if (r17.hasNext() == false) goto L28;
        a r2 = r17.next();
        WeakReference<IGameDownloadInterface> r3 = this.c;
        if (r3 == null) goto L13;
        IGameDownloadInterface r4 = r3.get();
        if (r4 == null) goto L13;
        r4.onProgress(r9, (int) r10, (int) r12, r14, r2.a());
        goto L13
    L28:
        return;
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void b(@NotNull String r15, @NotNull String r16, @NotNull com.yy.hago.gamesdk.download.a r17, int r18) {
        Intrinsics.checkNotNullParameter(r15, "fileUrl");
        Intrinsics.checkNotNullParameter(r16, "toFilePath");
        Intrinsics.checkNotNullParameter(r17, "callback");
        if (p1.E(r15) == false) goto L5;
    L13:
        com.yy.base.logger.m.l(this.a, "gameDownloadFile err, fileUrl:%s, toFilePath:%s", new Object[]{r15, r16});
        return;
    L5:
        if (p1.E(r16) == true) goto L13;
        int r0 = kotlin.text.h.n0(r16, "/", 0, false, 6, null);
        if (r0 >= 0) goto L11;
        com.yy.base.logger.m.l(this.a, "toFilePath not valid,path:%s", new Object[]{r16});
        return;
    L11:
        int r1 = r0 + 1;
        String r7 = r16.substring(0, r1);
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String…ing(startIndex, endIndex)");
        String r2 = r16.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).substring(startIndex)");
        downloader.c.a r8 = new downloader.c.a(r15, r7, r2);
        r8.m(!kotlin.text.h.y(r15, ".wasm", false, 2, null));
        r8.l(true);
        int r3 = DownloadBussinessGroup.j;
        r8.n(r3);
        r8.o(String.valueOf(DownloadBussinessGroup.b(r3)));
        r8.f(new b(this, r15, r16, r17, r18));
        r8.a().k();
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public void e(@Nullable IGameDownloadInterface r2) {
        this.c = new WeakReference(r2);
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void fileNotInManifest(int r2) {
        WeakReference<IGameDownloadInterface> r0 = this.c;
        if (r0 == null) goto L8;
        IGameDownloadInterface r1 = r0.get();
        if (r1 == null) goto L9;
        r1.fileNotInManifest(r2);
        return;
    L9:
        return;
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void onGetFileFail(@NotNull String r3, int r4, int r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        WeakReference<IGameDownloadInterface> r0 = this.c;
        if (r0 == null) goto L7;
        IGameDownloadInterface r1 = r0.get();
        if (r1 == null) goto L7;
        r1.onGetFileFail(r3, r4, r5, r6);
    L7:
        CopyOnWriteArrayList<a> r7 = this.b.get(r3);
        if (r7 != null) goto L10;
    L19:
        this.b.remove(r3);
        return;
    L10:
        if (r7.isEmpty() == true) goto L19;
        Iterator<a> r8 = r7.iterator();
    L13:
        if (r8.hasNext() == false) goto L19;
        a r2 = r8.next();
        WeakReference<IGameDownloadInterface> r9 = this.c;
        if (r9 == null) goto L13;
        IGameDownloadInterface r10 = r9.get();
        if (r10 == null) goto L13;
        r10.onGetFileFail(r3, r2.a(), r5, r6);
        goto L13
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void onGetFileSuccess(@NotNull String r3, @NotNull String r4, int r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        Intrinsics.checkNotNullParameter(r4, "dest");
        WeakReference<IGameDownloadInterface> r0 = this.c;
        if (r0 == null) goto L7;
        IGameDownloadInterface r1 = r0.get();
        if (r1 == null) goto L7;
        r1.onGetFileSuccess(r3, r4, r5, r6);
    L7:
        CopyOnWriteArrayList<a> r7 = this.b.get(r3);
        if (r7 != null) goto L10;
    L19:
        this.b.remove(r3);
        return;
    L10:
        if (r7.isEmpty() == true) goto L19;
        Iterator<a> r8 = r7.iterator();
    L13:
        if (r8.hasNext() == false) goto L19;
        a r2 = r8.next();
        WeakReference<IGameDownloadInterface> r9 = this.c;
        if (r9 == null) goto L13;
        IGameDownloadInterface r10 = r9.get();
        if (r10 == null) goto L13;
        r10.onGetFileSuccess(r3, r4, r2.a(), r6);
        goto L13
    }
}
