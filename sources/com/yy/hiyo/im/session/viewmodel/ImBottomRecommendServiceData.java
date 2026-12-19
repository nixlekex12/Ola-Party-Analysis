package com.yy.hiyo.im.session.viewmodel;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ImBottomRecommendServiceData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "recommend_data")
    @NotNull
    private final com.yy.base.event.kvo.list.a<j> recommendData;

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

    public ImBottomRecommendServiceData() {
        this.recommendData = new com.yy.base.event.kvo.list.a(this, "recommend_data");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<j> getRecommendData() {
        return this.recommendData;
    }
}
