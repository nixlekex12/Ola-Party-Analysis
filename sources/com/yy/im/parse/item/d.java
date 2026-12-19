package com.yy.im.parse.item;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @SerializedName("replace")
    @NotNull
    private final List<a> a;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @NotNull
    private final String b;

    @SerializedName("jump_url")
    @NotNull
    private final String c;

    public static final class a {

        @SerializedName("key")
        @NotNull
        private final String a;

        @SerializedName("value")
        @NotNull
        private final String b;

        @SerializedName(RemoteMessageConst.Notification.COLOR)
        @NotNull
        private final String c;

        public a() {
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

    public d() {
        this.a = new ArrayList();
        this.b = "";
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final List<a> c() {
        return this.a;
    }
}
