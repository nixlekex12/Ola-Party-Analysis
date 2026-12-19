package com.vungle.ads;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public class AdConfig {

    @NotNull
    public static final a Companion = null;
    private int adOrientation;

    @NotNull
    private Map<String, String> extras;
    private int settings;

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata
    public @interface Orientation {
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Metadata
    public @interface Settings {
    }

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

    public AdConfig() {
        this.extras = new LinkedHashMap();
        this.adOrientation = 2;
    }

    @Orientation
    public static /* synthetic */ void getAdOrientation$annotations() {
    }

    public final int getAdOrientation() {
        return this.adOrientation;
    }

    public final int getSettings() {
        return this.settings;
    }

    @Nullable
    public final String getWatermark$vungle_ads_release() {
        return this.extras.get("WATERMARK");
    }

    public final void setAdOrientation(int r1) {
        this.adOrientation = r1;
    }

    public final void setBackButtonImmediatelyEnabled(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = this.settings | 2;
    L5:
        this.settings = r2;
        return;
    L4:
        r2 = this.settings & (-3);
        goto L5
    }

    public final void setWatermark(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "watermark");
        this.extras.put("WATERMARK", r3);
    }
}
