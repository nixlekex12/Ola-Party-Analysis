package com.yy.hiyo.user.interest;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class InterestLabelModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "allInterestLabels")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> allInterestLabels;

    @KvoFieldAnnotation(name = "userInterestLabels")
    @NotNull
    private final com.yy.base.event.kvo.list.a<b> userInterestLabels;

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

    public InterestLabelModuleData() {
        this.allInterestLabels = new com.yy.base.event.kvo.list.a(this, "allInterestLabels");
        this.userInterestLabels = new com.yy.base.event.kvo.list.a(this, "userInterestLabels");
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getAllInterestLabels() {
        return this.allInterestLabels;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<b> getUserInterestLabels() {
        return this.userInterestLabels;
    }
}
