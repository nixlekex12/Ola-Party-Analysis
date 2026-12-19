package com.hiyo.hgimage.oss;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class NotSupportParams implements com.hiyo.hgimage.oss.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final j<Regex> c = null;

    @NotNull
    private final String a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ boolean a(a r0, String r1) {
            return r0.c(r1);
        }

        private final Regex b() {
            return (Regex) NotSupportParams.b().getValue();
        }

        private final boolean c(String r5) {
            boolean r0 = h.U(r5, "image", false, 2, null);
            return b().matches(r5) | r0;
        }
    }

    static {
        b = new a(null);
        c = k.b(NotSupportParams$Companion$MATCH_RULE$2.INSTANCE);
    }

    public NotSupportParams(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        this.a = r2;
    }

    public static final /* synthetic */ j b() {
        return c;
    }

    @Override // com.hiyo.hgimage.oss.a
    public void a(@NotNull StringBuilder r3) {
        Intrinsics.checkNotNullParameter(r3, "stringBuilder");
        if (a.a(b, this.a) == true) goto L6;
        r3.append("/");
        r3.append(this.a);
        return;
    }
}
