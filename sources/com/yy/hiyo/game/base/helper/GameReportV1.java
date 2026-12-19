package com.yy.hiyo.game.base.helper;

import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameReportV1 {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static ConcurrentHashMap<String, String> content;

    @Nullable
    private static WeakReference<IReporter> reporter;
    private static long startTime;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private final void appendCommon(String r4, String r5) {
            ConcurrentHashMap r0 = GameReportV1.access$getContent$cp();
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.put("gameId", r4);
            ConcurrentHashMap r6 = GameReportV1.access$getContent$cp();
            if (r5 != null) goto L8;
            r5 = "";
        L8:
            r6.put("gameVersion", r5);
            ConcurrentHashMap r7 = GameReportV1.access$getContent$cp();
            String r8 = CommonHttpHeader.getHagoAppVer();
            Intrinsics.checkNotNullExpressionValue(r8, "getHagoAppVer()");
            r7.put("hagoVersion", r8);
            GameReportV1.access$getContent$cp().put("uid", String.valueOf(com.yy.appbase.account.b.n()));
            GameReportV1.access$getContent$cp().put("stage", "downloaded");
        }

        private final void clear() {
            GameReportV1.access$setContent$cp(new ConcurrentHashMap());
            GameReportV1.access$setStartTime$cp(System.currentTimeMillis());
        }

        private final void doReport(boolean r4) {
            m.l("GameReportV1", "report " + GameReportV1.access$getContent$cp(), new Object[0]);
            WeakReference r0 = GameReportV1.access$getReporter$cp();
            if (r0 == null) goto L7;
            IReporter r1 = (IReporter) r0.get();
            if (r1 == null) goto L7;
            r1.report(GameReportV1.access$getContent$cp());
        L7:
            if (r4 == false) goto L10;
            clear();
            return;
        }

        static /* synthetic */ void doReport$default(Companion r0, boolean r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = true;
        L5:
            r0.doReport(r1);
        }

        public final void newEmpty(@Nullable String r1, @Nullable String r2) {
            clear();
            appendCommon(r1, r2);
        }

        public final void reportCallStartGame(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "gid");
            if (Intrinsics.c(r6, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (GameReportV1.access$getContent$cp().containsKey("callStartGameTime") == true) goto L9;
            GameReportV1.access$getContent$cp().put("callStartGameTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
            return;
        }

        public final void reportCallStartRuntime(@Nullable String r6) {
            if (r6 != null) goto L5;
            return;
        L5:
            if (Intrinsics.c(r6, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L7;
            return;
        L7:
            if (GameReportV1.access$getContent$cp().containsKey("callStartRuntimeTime") == true) goto L11;
            GameReportV1.access$getContent$cp().put("callStartRuntimeTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
            return;
        }

        public final void reportGameDownload(@NotNull String r5, @NotNull String r6, long r7, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r6, "downloadType");
            Intrinsics.checkNotNullParameter(r9, "downloadResult");
            if (Intrinsics.c(r5, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (GameReportV1.access$getContent$cp().containsKey("downloadResult") == true) goto L12;
            GameReportV1.access$getContent$cp().put("downloadType", r6);
            if (Intrinsics.c(r9, "0") == false) goto L9;
            GameReportV1.access$getContent$cp().put("downloadTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
        L9:
            GameReportV1.access$getContent$cp().put("downloadResult", r9);
            GameReportV1.access$getContent$cp().put("stage", "download");
            doReport(false);
            GameReportV1.access$setStartTime$cp(System.currentTimeMillis());
            GameReportV1.access$getContent$cp().remove("downloadTime");
            GameReportV1.access$getContent$cp().remove("downloadResult");
            GameReportV1.access$getContent$cp().put("stage", "downloaded");
            return;
        }

        public final void reportGameFirstFrameTime(@NotNull String r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r8, "startGameResult");
            if (Intrinsics.c(r5, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (GameReportV1.access$getContent$cp().containsKey("startGameResult") == true) goto L13;
            GameReportV1.access$getContent$cp().put("startGameResult", r8);
            if (Intrinsics.c(r8, "0") == false) goto L10;
            GameReportV1.access$getContent$cp().put("startGameTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
            if (GameReportV1.access$getContent$cp().containsKey("gameReportResult") == true) goto L10;
            return;
        L10:
            doReport$default(this, false, 1, null);
            return;
        }

        public final void reportGameStartPlayedTime(@NotNull String r5, long r6, @NotNull String r8, @NotNull String r9) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r8, "gameReportResult");
            Intrinsics.checkNotNullParameter(r9, "hasCacheFile");
            if (Intrinsics.c(r5, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (GameReportV1.access$getContent$cp().containsKey("gameReportResult") == false) goto L7;
            return;
        L7:
            if (Intrinsics.c(r8, "0") == false) goto L9;
            GameReportV1.access$getContent$cp().put("gameReportTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
        L9:
            GameReportV1.access$getContent$cp().put("gameReportResult", r8);
            if (p1.G(r9) == false) goto L12;
            GameReportV1.access$getContent$cp().put("hasCacheFile", r9);
        L12:
            GameReportV1.access$getContent$cp().put("stage", "downloaded");
            if (GameReportV1.access$getContent$cp().containsKey("startGameResult") == false) goto L18;
            doReport$default(this, false, 1, null);
            return;
        }

        public final void reportRuntime(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r6, "runtimeResult");
            if (Intrinsics.c(r5, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (GameReportV1.access$getContent$cp().containsKey("runtimeResult") == true) goto L12;
            GameReportV1.access$getContent$cp().put("runtimeResult", r6);
            if (Intrinsics.c(r6, "0") == false) goto L9;
            GameReportV1.access$getContent$cp().put("runtimeTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
            return;
        L9:
            doReport$default(this, false, 1, null);
            return;
        }

        public final void reportToken(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r6, "tokenResult");
            if (Intrinsics.c(r5, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (GameReportV1.access$getContent$cp().containsKey("tokenResult") == true) goto L12;
            GameReportV1.access$getContent$cp().put("tokenResult", r6);
            if (Intrinsics.c(r6, "0") == false) goto L9;
            GameReportV1.access$getContent$cp().put("tokenTime", String.valueOf(System.currentTimeMillis() - GameReportV1.access$getStartTime$cp()));
            return;
        L9:
            doReport$default(this, false, 1, null);
            return;
        }

        public final void reportUserCancel(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            Intrinsics.checkNotNullParameter(r5, "userCancel");
            if (Intrinsics.c(r4, GameReportV1.access$getContent$cp().get("gameId")) == true) goto L5;
            return;
        L5:
            if (Intrinsics.c(r5, "1") == false) goto L9;
            newEmpty(r4, (String) GameReportV1.access$getContent$cp().get("gameVersion"));
            GameReportV1.access$getContent$cp().put("userCancel", r5);
            GameReportV1.access$getContent$cp().put("stage", "cancel");
            doReport$default(this, false, 1, null);
            return;
        }

        public final void setReport(@NotNull IReporter r2) {
            Intrinsics.checkNotNullParameter(r2, "rep");
            WeakReference r0 = GameReportV1.access$getReporter$cp();
            if (r0 == null) goto L5;
            r0.clear();
        L5:
            GameReportV1.access$setReporter$cp(new WeakReference(r2));
        }
    }

    public interface IReporter {
        void report(@NotNull Map<String, String> r1);
    }

    static {
        Companion = new Companion(null);
        content = new ConcurrentHashMap();
    }

    public GameReportV1() {
    }

    public static final /* synthetic */ ConcurrentHashMap access$getContent$cp() {
        return content;
    }

    public static final /* synthetic */ WeakReference access$getReporter$cp() {
        return reporter;
    }

    public static final /* synthetic */ long access$getStartTime$cp() {
        return startTime;
    }

    public static final /* synthetic */ void access$setContent$cp(ConcurrentHashMap r0) {
        content = r0;
    }

    public static final /* synthetic */ void access$setReporter$cp(WeakReference r0) {
        reporter = r0;
    }

    public static final /* synthetic */ void access$setStartTime$cp(long r0) {
        startTime = r0;
    }
}
