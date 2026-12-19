package com.yy.hiyo.channel.base.service;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PaidLiveData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "config")
    @NotNull
    private com.yy.hiyo.channel.base.bean.b1 config;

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
        this.config = new com.yy.hiyo.channel.base.bean.b1(kotlin.collections.r.m(), kotlin.collections.r.m(), 0, false, 12, null);
    }

    @NotNull
    public final com.yy.hiyo.channel.base.bean.b1 getConfig() {
        return this.config;
    }

    public final void setConfig(@NotNull com.yy.hiyo.channel.base.bean.b1 r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("config", r2);
    }
}
