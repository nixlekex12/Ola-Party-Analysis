package com.yy.hiyo.game.framework.loader;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements com.yy.hago.gamesdk.interfaces.c {

    @NotNull
    private final com.yy.hago.gamesdk.interfaces.c a;

    public static final class a implements com.yy.hago.gamesdk.download.a {
        final /* synthetic */ com.yy.hago.gamesdk.download.a a;

        a(com.yy.hago.gamesdk.download.a r1) {
            this.a = r1;
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void a(@NotNull String r10, long r11, long r13, @Nullable byte[] r15, int r16) {
            Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
            this.a.a(r10, r11, r13, r15, r16);
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void b(@NotNull String r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r3, "dest");
            this.a.b(r2, r3, r4);
        }

        @Override // com.yy.hago.gamesdk.download.a
        public void c(@NotNull String r2, int r3, @Nullable String r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a.c(r2, r3, r4, r5);
        }
    }

    public d(@NotNull com.yy.hago.gamesdk.interfaces.c r2) {
        Intrinsics.checkNotNullParameter(r2, "gameFileFunction");
        this.a = r2;
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void a(@NotNull String r10, long r11, long r13, @Nullable byte[] r15, int r16) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.Notification.URL);
        this.a.a(r10, r11, r13, r15, r16);
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void b(@NotNull String r3, @NotNull String r4, @NotNull com.yy.hago.gamesdk.download.a r5, int r6) {
        Intrinsics.checkNotNullParameter(r3, "filePath");
        Intrinsics.checkNotNullParameter(r4, "dest");
        Intrinsics.checkNotNullParameter(r5, "callback");
        System.currentTimeMillis();
        this.a.b(r3, r4, new a(r5), r6);
    }

    @NotNull
    public final com.yy.hago.gamesdk.interfaces.c c() {
        return this.a;
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void fileNotInManifest(int r2) {
        this.a.fileNotInManifest(r2);
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void onGetFileFail(@NotNull String r2, int r3, int r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        this.a.onGetFileFail(r2, r3, r4, r5);
    }

    @Override // com.yy.hago.gamesdk.interfaces.c
    public void onGetFileSuccess(@NotNull String r2, @NotNull String r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "filePath");
        Intrinsics.checkNotNullParameter(r3, "dest");
        this.a.onGetFileSuccess(r2, r3, r4, r5);
    }
}
