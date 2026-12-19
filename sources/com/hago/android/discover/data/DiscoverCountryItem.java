package com.hago.android.discover.data;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DiscoverCountryItem extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "country_code")
    @NotNull
    private String countryCode;

    @KvoFieldAnnotation(name = "country_icon")
    @NotNull
    private String countryIcon;

    @KvoFieldAnnotation(name = "country_name")
    @NotNull
    private String countryName;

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

    public DiscoverCountryItem() {
        this.countryCode = "";
        this.countryIcon = "";
        this.countryName = "";
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getCountryIcon() {
        return this.countryIcon;
    }

    @NotNull
    public final String getCountryName() {
        return this.countryName;
    }

    public final void setCountryCode(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("country_code", r2);
    }

    public final void setCountryIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("country_icon", r2);
    }

    public final void setCountryName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("country_name", r2);
    }
}
