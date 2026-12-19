package com.yy.appbase.service.privacy;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class PrivacyModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "force_refresh_home_list")
    private boolean forceRefreshHomeList;

    @KvoFieldAnnotation(name = "recommend_status")
    private boolean recommendStatus;

    @KvoFieldAnnotation(name = "show_recommend_switch")
    private boolean showRecommendSwitch;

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

    public PrivacyModuleData() {
        this.recommendStatus = true;
    }

    public final boolean getForceRefreshHomeList() {
        return this.forceRefreshHomeList;
    }

    public final boolean getRecommendStatus() {
        return this.recommendStatus;
    }

    public final boolean getShowRecommendSwitch() {
        return this.showRecommendSwitch;
    }

    public final void setForceRefreshHomeList(boolean r2) {
        setValue("force_refresh_home_list", Boolean.valueOf(r2));
    }

    public final void setRecommendStatus(boolean r2) {
        setValue("recommend_status", Boolean.valueOf(r2));
    }

    public final void setShowRecommendSwitch(boolean r2) {
        setValue("show_recommend_switch", Boolean.valueOf(r2));
    }
}
