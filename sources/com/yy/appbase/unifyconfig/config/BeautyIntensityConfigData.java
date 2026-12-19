package com.yy.appbase.unifyconfig.config;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class BeautyIntensityConfigData {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final BeautyIntensityConfigData DEFAULT = null;
    private int beautyIntensity;
    private int filterIntensity;
    private int thinFaceIntensity;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BeautyIntensityConfigData a() {
            return BeautyIntensityConfigData.access$getDEFAULT$cp();
        }
    }

    static {
        Companion = new a(null);
        DEFAULT = new BeautyIntensityConfigData();
    }

    public BeautyIntensityConfigData() {
        this.filterIntensity = 70;
        this.beautyIntensity = 50;
    }

    public static final /* synthetic */ BeautyIntensityConfigData access$getDEFAULT$cp() {
        return DEFAULT;
    }

    public final int getBeautyIntensity() {
        return this.beautyIntensity;
    }

    public final int getFilterIntensity() {
        return this.filterIntensity;
    }

    public final int getThinFaceIntensity() {
        return this.thinFaceIntensity;
    }

    public final void setBeautyIntensity(int r1) {
        this.beautyIntensity = r1;
    }

    public final void setFilterIntensity(int r1) {
        this.filterIntensity = r1;
    }

    public final void setThinFaceIntensity(int r1) {
        this.thinFaceIntensity = r1;
    }

    @NotNull
    public String toString() {
        return "BeautyIntensityConfigData(filterIntensity=" + this.filterIntensity + ", beautyIntensity=" + this.beautyIntensity + ", thinFaceIntensity=" + this.thinFaceIntensity + ')';
    }
}
