package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RecommendGameData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "useAlgorithm")
    private boolean useAlgorithm;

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

    public RecommendGameData() {
    }

    public final boolean getUseAlgorithm() {
        return this.useAlgorithm;
    }

    public final void setUseAlgorithm(boolean r2) {
        setValue("useAlgorithm", Boolean.valueOf(r2));
    }
}
