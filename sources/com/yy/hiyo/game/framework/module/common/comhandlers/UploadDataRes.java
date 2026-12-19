package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
abstract class UploadDataRes {

    @SerializedName("code")
    private final int code;

    @SerializedName(RemoteMessageConst.MessageBody.MSG)
    @NotNull
    private final String msg;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @NotNull
    private final String url;

    public static abstract class a extends UploadDataRes {

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.comhandlers.UploadDataRes$a$a, reason: collision with other inner class name */
        public static final class C1836a extends a {
            public C1836a(@NotNull String r3) {
                Intrinsics.checkNotNullParameter(r3, "notSupportedEncoder");
                super(-104, r3 + " is not supported Encoder", null);
            }
        }

        public static final class b extends a {
            public b(int r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
                super(-100, r2 + ' ' + r3, null);
            }
        }

        public static final class c extends a {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(-102, "Requesting object is not json", null);
            }
        }

        public static final class d extends a {

            @NotNull
            public static final d a = null;

            static {
                a = new d();
            }

            private d() {
                super(-103, "parse json error", null);
            }
        }

        public static final class e extends a {

            @NotNull
            public static final e a = null;

            static {
                a = new e();
            }

            private e() {
                super(-101, "Service not inited", null);
            }
        }

        public static final class f extends a {

            @NotNull
            public static final f a = null;

            static {
                a = new f();
            }

            private f() {
                super(-105, "upload data decode error on base64", null);
            }
        }

        private a(int r3, String r4) {
            super(r3, r4, "", null);
        }

        public /* synthetic */ a(int r1, String r2, DefaultConstructorMarker r3) {
            this(r1, r2);
        }
    }

    public static final class b extends UploadDataRes {
        public b(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
            super(0, "", r4, null);
        }
    }

    private UploadDataRes(int r1, String r2, String r3) {
        this.code = r1;
        this.msg = r2;
        this.url = r3;
    }

    public /* synthetic */ UploadDataRes(int r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4, null);
    }

    public /* synthetic */ UploadDataRes(int r1, String r2, String r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }
}
