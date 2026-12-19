package com.yy.appbase.deeplink;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final enum DeeplinkSource extends Enum<DeeplinkSource> {
    private static final /* synthetic */ DeeplinkSource[] $VALUES = null;
    public static final DeeplinkSource APK_CHANNEL = null;
    public static final DeeplinkSource APP_FLYER = null;
    public static final DeeplinkSource APP_INTENT = null;

    @NotNull
    public static final a Companion = null;
    public static final DeeplinkSource FACEBOOK = null;
    public static final DeeplinkSource GOOGLE_PLAY = null;
    public static final DeeplinkSource GOOGLE_S2S = null;

    @NotNull
    private final String source;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final DeeplinkSource a(@NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "value");
            DeeplinkSource[] r0 = DeeplinkSource.values();     // Catch: Exception -> L9
            int r1 = 0;
            int r2 = r0.length;     // Catch: Exception -> L9
        L4:
            if (r1 >= r2) goto L17;
            DeeplinkSource r3 = r0[r1];     // Catch: Exception -> L9
            if (Intrinsics.c(DeeplinkSource.access$getSource$p(r3), r6) == true) goto L7;
            r1 = r1 + 1;
            goto L4
        L7:
            return r3;
        L17:
            return null;
        L9:
            e = move-exception;
            e.printStackTrace();
            return null;
        }
    }

    private static final /* synthetic */ DeeplinkSource[] $values() {
        return new DeeplinkSource[]{FACEBOOK, APP_FLYER, GOOGLE_S2S, GOOGLE_PLAY, APK_CHANNEL, APP_INTENT};
    }

    static {
        FACEBOOK = new DeeplinkSource("FACEBOOK", 0, "facebook");
        APP_FLYER = new DeeplinkSource("APP_FLYER", 1, "appsflyer");
        GOOGLE_S2S = new DeeplinkSource("GOOGLE_S2S", 2, "google_s2s");
        GOOGLE_PLAY = new DeeplinkSource("GOOGLE_PLAY", 3, "google_play");
        APK_CHANNEL = new DeeplinkSource("APK_CHANNEL", 4, "apk_channel");
        APP_INTENT = new DeeplinkSource("APP_INTENT", 5, "app_intent");
        $VALUES = $values();
        Companion = new a(null);
    }

    private DeeplinkSource(String r1, int r2, String r3) {
        super(r1, r2);
        this.source = r3;
    }

    public static final /* synthetic */ String access$getSource$p(DeeplinkSource r0) {
        return r0.source;
    }

    @JvmStatic
    @Nullable
    public static final DeeplinkSource ofOrNull(@NotNull String r1) {
        return Companion.a(r1);
    }

    public static DeeplinkSource valueOf(String r1) {
        return (DeeplinkSource) Enum.valueOf(DeeplinkSource.class, r1);
    }

    public static DeeplinkSource[] values() {
        return (DeeplinkSource[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.source;
    }
}
