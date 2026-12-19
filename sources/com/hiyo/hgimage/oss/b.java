package com.hiyo.hgimage.oss;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.hiyo.hgimage.oss.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            return Intrinsics.c("format,webp", r2);
        }

        @NotNull
        public final b b() {
            return new b();
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    @Override // com.hiyo.hgimage.oss.a
    public void a(@NotNull StringBuilder r2) {
        Intrinsics.checkNotNullParameter(r2, "stringBuilder");
        r2.append("/");
        r2.append("format,webp");
    }
}
