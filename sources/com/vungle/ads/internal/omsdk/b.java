package com.vungle.ads.internal.omsdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;
import com.iab.omid.library.vungle.Omid;
import com.vungle.ads.internal.util.i;
import com.vungle.ads.internal.util.o;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final AtomicReference<Context> contextRef;

    @NotNull
    private final Handler uiHandler;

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
    }

    public b(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.contextRef = new AtomicReference(r3.getApplicationContext());
    }

    public static /* synthetic */ void a(b r0) {
        m123init$lambda0(r0);
    }

    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    private static final void m123init$lambda0(b r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
    L7:
        e = move-exception;
        o.Companion.e("OMSDK", "error: " + e.getLocalizedMessage());
        return;
    L4:
        if (Omid.isActive() == true) goto L12;
        Omid.activate(r3.contextRef.get());     // Catch: NoClassDefFoundError -> L7
        return;
    }

    private final File writeToFile(String r3, File r4) throws IOException {
        FileWriter r0 = null;
        FileWriter r1 = new FileWriter(r4);     // Catch: Throwable -> L9
        r1.write(r3);     // Catch: Throwable -> L7
        r1.flush();     // Catch: Throwable -> L7
        i.INSTANCE.closeQuietly(r1);
        return r4;
    L7:
        th = th;
        r0 = r1;
    L10:
        i.INSTANCE.closeQuietly(r0);
        throw th;
    L9:
        th = th;
        goto L10
    }

    public final void init() {
        this.uiHandler.post(new com.vungle.ads.internal.omsdk.a(this));
    }

    @WorkerThread
    @NotNull
    public final List<File> injectJsFiles(@NotNull File r6) throws IOException {
        Intrinsics.checkNotNullParameter(r6, "dir");
        ArrayList r0 = new ArrayList();
        d r1 = d.INSTANCE;
        r0.add(writeToFile(r1.getOM_JS$vungle_ads_release(), new File(r6, "omsdk.js")));
        r0.add(writeToFile(r1.getOM_SESSION_JS$vungle_ads_release(), new File(r6, "omsdk-session.js")));
        return r0;
    }
}
