package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class ShareRoomPostConfigBean {

    @SerializedName("background_color")
    @NotNull
    private final List<String> backgroundColor;

    @SerializedName("gid")
    @NotNull
    private final String gid;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @NotNull
    private final String icon;

    @SerializedName("member_container")
    @Nullable
    private final a memberContainer;

    @SerializedName(RemoteMessageConst.Notification.TAG)
    @Nullable
    private final b tag;

    public static final class a {

        @SerializedName("text_color")
        @NotNull
        private final String a;

        @SerializedName("text_background_color")
        @NotNull
        private final String b;

        public a(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "textColor");
            Intrinsics.checkNotNullParameter(r3, "textBackgroundColor");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }
    }

    public static final class b {

        @SerializedName(RemoteMessageConst.Notification.ICON)
        @NotNull
        private final String a;

        @SerializedName("label")
        @NotNull
        private final String b;

        @SerializedName("background_color")
        @NotNull
        private final List<String> c;

        @NotNull
        public final List<String> a() {
            return this.c;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.b;
        }
    }

    public ShareRoomPostConfigBean() {
        this(null, null, null, null, null, 31, null);
    }

    public ShareRoomPostConfigBean(@NotNull String r2, @NotNull String r3, @NotNull List<String> r4, @Nullable b r5, @Nullable a r6) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r4, "backgroundColor");
        this.gid = r2;
        this.icon = r3;
        this.backgroundColor = r4;
        this.tag = r5;
        this.memberContainer = r6;
    }

    public /* synthetic */ ShareRoomPostConfigBean(String r4, String r5, List r6, b r7, a r8, int r9, DefaultConstructorMarker r10) {
        String r0 = "";
        if ((r9 & 1) == 0) goto L5;
        String r11 = "";
    L7:
        if ((r9 & 2) != 0) goto L11;
        r0 = r5;
    L11:
        if ((r9 & 4) == 0) goto L13;
        r6 = kotlin.collections.r.m();
    L13:
        List r1 = r6;
        if ((r9 & 8) == 0) goto L16;
        b r2 = null;
    L18:
        if ((r9 & 16) == 0) goto L20;
        a r12 = null;
    L21:
        this(r11, r0, r1, r2, r12);
        return;
    L20:
        r12 = r8;
        goto L21
    L16:
        r2 = r7;
        goto L18
    L5:
        r11 = r4;
        goto L7
    }

    @NotNull
    public final List<String> getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final a getMemberContainer() {
        return this.memberContainer;
    }

    @Nullable
    public final b getTag() {
        return this.tag;
    }
}
