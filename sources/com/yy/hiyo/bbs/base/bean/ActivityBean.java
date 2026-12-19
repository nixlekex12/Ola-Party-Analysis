package com.yy.hiyo.bbs.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ActivityBean implements Serializable {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private String mActivityId;

    @NotNull
    private String mActivityName;
    private int mCount;

    @NotNull
    private String mUrl;

    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;
        private int c;

        @NotNull
        private String d;

        public a() {
            this.a = "";
            this.b = "";
            this.d = "";
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "activityId");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "activityName");
            this.d = r2;
            return this;
        }

        @NotNull
        public final ActivityBean c() {
            return new ActivityBean(this, null);
        }

        @NotNull
        public final a d(int r1) {
            this.c = r1;
            return this;
        }

        @NotNull
        public final String e() {
            return this.b;
        }

        @NotNull
        public final String f() {
            return this.d;
        }

        public final int g() {
            return this.c;
        }

        @NotNull
        public final String h() {
            return this.a;
        }

        @NotNull
        public final a i(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.a = r2;
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a() {
            return new a();
        }
    }

    static {
        Companion = new b(null);
    }

    private ActivityBean(a r2) {
        this.mUrl = "";
        this.mActivityId = "";
        this.mActivityName = "";
        this.mUrl = r2.h();
        this.mActivityId = r2.e();
        this.mCount = r2.g();
        this.mActivityName = r2.f();
    }

    public /* synthetic */ ActivityBean(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @JvmStatic
    @NotNull
    public static final a newBuilder() {
        return Companion.a();
    }

    @NotNull
    public final String getMActivityId() {
        return this.mActivityId;
    }

    @NotNull
    public final String getMActivityName() {
        return this.mActivityName;
    }

    public final int getMCount() {
        return this.mCount;
    }

    @NotNull
    public final String getMUrl() {
        return this.mUrl;
    }

    public final void setMActivityId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mActivityId = r2;
    }

    public final void setMActivityName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mActivityName = r2;
    }

    public final void setMCount(int r1) {
        this.mCount = r1;
    }

    public final void setMUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mUrl = r2;
    }

    @NotNull
    public String toString() {
        return "ActivityBean(mUrl='" + this.mUrl + "', mActivityId='" + this.mActivityId + "', mCount=" + this.mCount + ", mActivityName='" + this.mActivityName + "')";
    }
}
