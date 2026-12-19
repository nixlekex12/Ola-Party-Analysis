package com.vungle.ads.internal.session;

import android.content.Context;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.util.i;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.h;
import kotlinx.serialization.json.m;
import kotlinx.serialization.modules.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class UnclosedAdDetector {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final kotlinx.serialization.json.a json = null;

    @NotNull
    private final Context context;

    @NotNull
    private final com.vungle.ads.internal.executor.a executors;

    @NotNull
    private File file;

    @NotNull
    private final p pathProvider;

    @NotNull
    private final String sessionId;

    @NotNull
    private final CopyOnWriteArrayList<l> unclosedAdList;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        json = m.b(null, UnclosedAdDetector$Companion$json$1.INSTANCE, 1, null);
    }

    public UnclosedAdDetector(@NotNull Context r2, @NotNull String r3, @NotNull com.vungle.ads.internal.executor.a r4, @NotNull p r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        Intrinsics.checkNotNullParameter(r4, "executors");
        Intrinsics.checkNotNullParameter(r5, "pathProvider");
        this.context = r2;
        this.sessionId = r3;
        this.executors = r4;
        this.pathProvider = r5;
        this.file = r5.getUnclosedAdFile("unclosed_ad");
        this.unclosedAdList = new CopyOnWriteArrayList();
        File r6 = this.file;
        if (r6 != null) goto L5;
        return;
    L5:
        if (r6.exists() == true) goto L9;
        this.file.createNewFile();
        return;
    }

    public static /* synthetic */ void a(UnclosedAdDetector r0) {
        m138retrieveUnclosedAd$lambda1(r0);
    }

    public static /* synthetic */ void b(UnclosedAdDetector r0, String r1) {
        m139writeUnclosedAdToFile$lambda3(r0, r1);
    }

    public static /* synthetic */ List c(UnclosedAdDetector r0) {
        return m137readUnclosedAdFromFile$lambda2(r0);
    }

    private final /* synthetic */ <T> T decodeJson(String r5) {
        kotlinx.serialization.json.a r0 = json;
        d r1 = r0.a();
        Intrinsics.l(6, "T");
        kotlinx.serialization.c<Object> r2 = h.b(r1, null);
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        return (T) r0.d(r2, r5);
    }

    private final List<l> readUnclosedAdFromFile() {
        return (List) new com.vungle.ads.internal.executor.b(this.executors.getIoExecutor().submit(new c(this))).get(1000, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: readUnclosedAdFromFile$lambda-2, reason: not valid java name */
    private static final List m137readUnclosedAdFromFile$lambda2(UnclosedAdDetector r5) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        String r6 = i.INSTANCE.readString(r5.file);     // Catch: Exception -> L14
        if (r6 != null) goto L6;
    L9:
        boolean r0 = true;
    L10:
        if (r0 == true) goto L19;
        kotlinx.serialization.json.a r1 = json;     // Catch: Exception -> L14
        kotlinx.serialization.c<Object> r2 = h.b(r1.a(), z.n(List.class, KTypeProjection.c.a(z.m(l.class))));     // Catch: Exception -> L14
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L14
        return (List) r1.d(r2, r6);
    L19:
        return new ArrayList();
    L6:
        if (r6.length() == 0) goto L9;
        r0 = false;
    L14:
        e = move-exception;
        o.Companion.e("UnclosedAdDetector", "Fail to read unclosed ad file " + e.getMessage());
        return new ArrayList();
    }

    /* JADX INFO: renamed from: retrieveUnclosedAd$lambda-1, reason: not valid java name */
    private static final void m138retrieveUnclosedAd$lambda1(UnclosedAdDetector r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        i.deleteAndLogIfFailed(r3.file);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        o.Companion.e("UnclosedAdDetector", "Fail to delete file " + e.getMessage());
    }

    private final void writeUnclosedAdToFile(List<l> r6) {
        kotlinx.serialization.json.a r0 = json;     // Catch: Exception -> L4
        kotlinx.serialization.c<Object> r1 = h.b(r0.a(), z.n(List.class, KTypeProjection.c.a(z.m(l.class))));     // Catch: Exception -> L4
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L4
        final String r7 = r0.c(r1, r6);     // Catch: Exception -> L4
        this.executors.getIoExecutor().execute(new b(this, r7));     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        o.Companion.e("UnclosedAdDetector", "Fail to write unclosed ad file " + e.getMessage());
    }

    /* JADX INFO: renamed from: writeUnclosedAdToFile$lambda-3, reason: not valid java name */
    private static final void m139writeUnclosedAdToFile$lambda3(UnclosedAdDetector r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$jsonContent");
        i.INSTANCE.writeString(r1.file, r2);
    }

    public final void addUnclosedAd(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        r2.setSessionId(this.sessionId);
        this.unclosedAdList.add(r2);
        writeUnclosedAdToFile(this.unclosedAdList);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final com.vungle.ads.internal.executor.a getExecutors() {
        return this.executors;
    }

    @NotNull
    public final p getPathProvider() {
        return this.pathProvider;
    }

    public final void removeUnclosedAd(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "ad");
        if (this.unclosedAdList.contains(r2) == false) goto L6;
        this.unclosedAdList.remove(r2);
        writeUnclosedAdToFile(this.unclosedAdList);
        return;
    }

    @NotNull
    public final List<l> retrieveUnclosedAd() {
        ArrayList r0 = new ArrayList();
        List<l> r1 = readUnclosedAdFromFile();
        if (r1 == null) goto L5;
        r0.addAll(r1);
    L5:
        this.executors.getIoExecutor().execute(new com.vungle.ads.internal.session.a(this));
        return r0;
    }
}
