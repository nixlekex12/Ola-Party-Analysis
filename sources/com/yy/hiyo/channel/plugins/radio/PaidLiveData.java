package com.yy.hiyo.channel.plugins.radio;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PaidLiveData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "isPaidLive")
    private boolean isPaidLive;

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

    public PaidLiveData() {
    }

    public final boolean isPaidLive() {
        return this.isPaidLive;
    }

    public final void setPaidLive(boolean r2) {
        setValue("isPaidLive", Boolean.valueOf(r2));
    }
}
