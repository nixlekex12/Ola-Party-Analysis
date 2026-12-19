package com.yy.hiyo.wallet.base;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class AdModuleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "adLoaded")
    private boolean adLoaded;
    private boolean isAppOpenAdShowing;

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

    public AdModuleData() {
    }

    public final boolean getAdLoaded() {
        return this.adLoaded;
    }

    public final boolean isAppOpenAdShowing() {
        return this.isAppOpenAdShowing;
    }

    public final void setAdLoaded(boolean r2) {
        setValue("adLoaded", Boolean.valueOf(r2));
    }

    public final void setAppOpenAdShowing(boolean r1) {
        this.isAppOpenAdShowing = r1;
    }
}
