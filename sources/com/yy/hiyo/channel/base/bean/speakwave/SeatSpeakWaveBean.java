package com.yy.hiyo.channel.base.bean.speakwave;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class SeatSpeakWaveBean extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_speak_wave_style")
    private int currentStyle;

    @KvoFieldAnnotation(name = "key_speak_sex")
    private int sex;

    @KvoFieldAnnotation(name = "key_speak_svga_url")
    @NotNull
    private String svgaUrl;

    @KvoFieldAnnotation(name = "key_speak_theme_data")
    @NotNull
    private com.yy.hiyo.channel.base.bean.speakwave.a themeWaveParam;

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    public @interface SpeakWaveStyle {
    }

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

    public SeatSpeakWaveBean() {
        this.svgaUrl = "";
        this.themeWaveParam = new com.yy.hiyo.channel.base.bean.speakwave.a();
    }

    public static /* synthetic */ void getCurrentStyle$annotations() {
    }

    public static /* synthetic */ void getSex$annotations() {
    }

    public final int getCurrentStyle() {
        return this.currentStyle;
    }

    public final int getSex() {
        return this.sex;
    }

    @NotNull
    public final String getSvgaUrl() {
        return this.svgaUrl;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.bean.speakwave.a getThemeWaveParam() {
        return this.themeWaveParam;
    }

    public final void setCurrentStyle(int r2) {
        setValue("key_speak_wave_style", Integer.valueOf(r2));
    }

    public final void setSex(int r2) {
        setValue("key_speak_sex", Integer.valueOf(r2));
    }

    public final void setSvgaUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_speak_svga_url", r2);
    }

    public final void setThemeWaveParam(@NotNull com.yy.hiyo.channel.base.bean.speakwave.a r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_speak_theme_data", r2);
    }
}
