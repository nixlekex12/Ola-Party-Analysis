package com.vungle.ads.internal.persistence;

import androidx.annotation.VisibleForTesting;
import com.vungle.ads.internal.util.c;
import com.vungle.ads.internal.util.i;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final ConcurrentHashMap<String, b> filePreferenceMap = null;

    @NotNull
    private final File file;

    @NotNull
    private final Executor ioExecutor;

    @NotNull
    private final ConcurrentHashMap<String, Object> values;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ b get$default(a r0, Executor r1, p r2, String r3, int r4, Object r5) {
            if ((r4 & 4) == 0) goto L6;
            r3 = "settings_vungle";
        L6:
            return r0.get(r1, r2, r3);
        }

        @VisibleForTesting
        public static /* synthetic */ void getFILENAME$annotations() {
        }

        @JvmStatic
        @NotNull
        public final synchronized b get(@NotNull Executor r4, @NotNull p r5, @NotNull String r6) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r4, "ioExecutor");     // Catch: Throwable -> L12
            Intrinsics.checkNotNullParameter(r5, "pathProvider");     // Catch: Throwable -> L12
            Intrinsics.checkNotNullParameter(r6, "filename");     // Catch: Throwable -> L12
            ConcurrentHashMap r0 = b.access$getFilePreferenceMap$cp();     // Catch: Throwable -> L12
            Object r1 = r0.get(r6);     // Catch: Throwable -> L12
            if (r1 != null) goto L9;
            r1 = new b(r4, r5, r6, null);     // Catch: Throwable -> L12
            Object r7 = r0.putIfAbsent(r6, r1);     // Catch: Throwable -> L12
            if (r7 == null) goto L9;
            r1 = r7;
        L9:
            Intrinsics.checkNotNullExpressionValue(r1, "filePreferenceMap.getOrP…, filename)\n            }");     // Catch: Throwable -> L12
            b r2 = (b) r1;     // Catch: Throwable -> L12
            monitor-exit(this);
            return r2;
        L12:
            th = move-exception;
            throw th;
        }
    }

    static {
        Companion = new a(null);
        filePreferenceMap = new ConcurrentHashMap();
    }

    private b(Executor r1, p r2, String r3) {
        this.ioExecutor = r1;
        File r4 = new File(r2.getSharedPrefsDir(), r3);
        this.file = r4;
        ConcurrentHashMap<String, Object> r5 = new ConcurrentHashMap();
        this.values = r5;
        Object r6 = i.readSerializable(r4);
        if ((r6 instanceof HashMap) == false) goto L6;
        r5.putAll((HashMap) r6);
        return;
    }

    /* synthetic */ b(Executor r1, p r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "settings_vungle";
    L5:
        this(r1, r2, r3);
    }

    public /* synthetic */ b(Executor r1, p r2, String r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static /* synthetic */ void a(b r0, Serializable r1) {
        m124apply$lambda0(r0, r1);
    }

    public static final /* synthetic */ ConcurrentHashMap access$getFilePreferenceMap$cp() {
        return filePreferenceMap;
    }

    /* JADX INFO: renamed from: apply$lambda-0, reason: not valid java name */
    private static final void m124apply$lambda0(b r1, Serializable r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$serializable");
        i.writeSerializable(r1.file, r2);
    }

    @JvmStatic
    @NotNull
    public static final synchronized b get(@NotNull Executor r2, @NotNull p r3, @NotNull String r4) {
        monitor-enter(b.class);
        b r5 = Companion.get(r2, r3, r4);     // Catch: Throwable -> L7
        monitor-exit(b.class);
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public final void apply() {
        final HashMap r0 = new HashMap(this.values);
        this.ioExecutor.execute(new com.vungle.ads.internal.persistence.a(this, r0));
    }

    @Nullable
    public final Boolean getBoolean(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Object r3 = this.values.get(r2);
        if ((r3 instanceof Boolean) == true) goto L7;
        return null;
    L7:
        return (Boolean) r3;
    }

    public final boolean getBoolean(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Object r4 = this.values.get(r2);
        if ((r4 instanceof Boolean) == true) goto L5;
        return r3;
    L5:
        return ((Boolean) r4).booleanValue();
    }

    public final int getInt(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Object r4 = this.values.get(r2);
        if ((r4 instanceof Integer) == true) goto L5;
        return r3;
    L5:
        return ((Number) r4).intValue();
    }

    public final long getLong(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Object r4 = this.values.get(r2);
        if ((r4 instanceof Long) == true) goto L5;
        return r3;
    L5:
        return ((Number) r4).longValue();
    }

    @Nullable
    public final String getString(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Object r3 = this.values.get(r2);
        if ((r3 instanceof String) == true) goto L7;
        return null;
    L7:
        return (String) r3;
    }

    @NotNull
    public final String getString(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        Object r4 = this.values.get(r2);
        if ((r4 instanceof String) == true) goto L5;
        return r3;
    L5:
        return (String) r4;
    }

    @NotNull
    public final HashSet<String> getStringSet(@NotNull String r2, @NotNull HashSet<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "defaultValue");
        Object r4 = this.values.get(r2);
        if ((r4 instanceof HashSet) == true) goto L5;
        return r3;
    L5:
        return c.getNewHashSet((HashSet) r4);
    }

    @NotNull
    public final b put(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Integer r4 = Integer.valueOf(r3);
        this.values.put(r2, r4);
        return this;
    }

    @NotNull
    public final b put(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Long r4 = Long.valueOf(r3);
        this.values.put(r2, r4);
        return this;
    }

    @NotNull
    public final b put(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.values.put(r2, r3);
        return this;
    }

    @NotNull
    public final b put(@NotNull String r2, @Nullable HashSet<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        this.values.put(r2, c.getNewHashSet(r3));
        return this;
    }

    @NotNull
    public final b put(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Boolean r4 = Boolean.valueOf(r3);
        this.values.put(r2, r4);
        return this;
    }

    @NotNull
    public final b remove(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (this.values.containsKey(r2) == false) goto L5;
        this.values.remove(r2);
    L5:
        return this;
    }
}
