package com.yy.hiyo.gamelist.base.service;

import com.yy.appbase.service.x;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends x<GameTabData> {

    public static final class a {
        public static /* synthetic */ void a(b r0, List r1, GameDownloadInfo.DownloadType r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = GameDownloadInfo.DownloadType.silent;
        L6:
            r0.CI(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preloadGames");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void b(b r0, Function1 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.uA(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preloadTabs");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void c(b r0, Function1 r1, int r2, Object r3) {
            if (r3 != null) goto L9;
            if ((r2 & 1) == 0) goto L6;
            r1 = null;
        L6:
            r0.QM(r1);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestTabs");
        }
    }

    void CI(@NotNull List<String> r1, @NotNull GameDownloadInfo.DownloadType r2);

    void QM(@Nullable Function1<? super Boolean, Unit> r1);

    void b0();

    @NotNull
    IHomeTabModule k();

    void uA(@Nullable Function1<? super Boolean, Unit> r1);
}
