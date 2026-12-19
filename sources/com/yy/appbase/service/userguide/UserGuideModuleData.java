package com.yy.appbase.service.userguide;

import com.yy.appbase.unifyconfig.config.ba;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class UserGuideModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "localSkipStrokeColor")
    @Nullable
    private String localSkipStrokeColor;

    @KvoFieldAnnotation(name = "localSkipTextColor")
    @Nullable
    private String localSkipTextColor;

    @KvoFieldAnnotation(name = "remote_images")
    @NotNull
    private final com.yy.base.event.kvo.list.a<ba> remoteImages;

    @KvoFieldAnnotation(name = "remoteSkipStrokeColor")
    @Nullable
    private String remoteSkipStrokeColor;

    @KvoFieldAnnotation(name = "remoteSkipTextColor")
    @Nullable
    private String remoteSkipTextColor;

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

    public UserGuideModuleData() {
        this.remoteImages = new com.yy.base.event.kvo.list.a(this, "remote_images");
    }

    @Nullable
    public final String getLocalSkipStrokeColor() {
        return this.localSkipStrokeColor;
    }

    @Nullable
    public final String getLocalSkipTextColor() {
        return this.localSkipTextColor;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<ba> getRemoteImages() {
        return this.remoteImages;
    }

    @Nullable
    public final String getRemoteSkipStrokeColor() {
        return this.remoteSkipStrokeColor;
    }

    @Nullable
    public final String getRemoteSkipTextColor() {
        return this.remoteSkipTextColor;
    }

    public final void setLocalSkipStrokeColor(@Nullable String r2) {
        setValue("localSkipStrokeColor", r2);
    }

    public final void setLocalSkipTextColor(@Nullable String r2) {
        setValue("localSkipTextColor", r2);
    }

    public final void setRemoteSkipStrokeColor(@Nullable String r2) {
        setValue("remoteSkipStrokeColor", r2);
    }

    public final void setRemoteSkipTextColor(@Nullable String r2) {
        setValue("remoteSkipTextColor", r2);
    }
}
