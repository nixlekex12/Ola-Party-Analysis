package com.yy.im.parse.item;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @SerializedName("button")
    @NotNull
    private final List<a> a;

    @SerializedName("replace")
    @NotNull
    private final List<b> b;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private final String c;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @NotNull
    private final String d;

    public static final class a {

        @SerializedName("jump_url")
        @NotNull
        private final String a;

        @SerializedName("button_txt")
        @NotNull
        private final String b;

        @SerializedName("reply_txt")
        @NotNull
        private final String c;

        @SerializedName("reply_uid")
        private final long d;

        public a() {
            this.a = "";
            this.b = "";
            this.c = "";
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        public final long d() {
            return this.d;
        }
    }

    public static final class b {

        @SerializedName("key")
        @NotNull
        private final String a;

        @SerializedName("value")
        @NotNull
        private final String b;

        @SerializedName(RemoteMessageConst.Notification.COLOR)
        @NotNull
        private final String c;

        public b() {
            this.a = "";
            this.b = "";
            this.c = "";
        }

        @NotNull
        public final String a() {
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

    public c() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = "";
        this.d = "";
    }

    @NotNull
    public final List<a> a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final List<b> c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.c;
    }
}
