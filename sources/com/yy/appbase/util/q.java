package com.yy.appbase.util;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    @NotNull
    public static final q a = null;

    @NotNull
    private static final Pattern b = null;

    static {
        a = new q();
        Pattern r0 = Pattern.compile("[-a-zA-Z0-9@:%_+.~#?&//=]{2,256}\\.[a-z]{2,4}\\b([-a-zA-Z0-9@:%_+.~#?&//=]*)?");
        Intrinsics.checkNotNullExpressionValue(r0, "compile(URL_REGEX)");
        b = r0;
    }

    private q() {
    }

    @NotNull
    public final Matcher a(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        Matcher r3 = b.matcher(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "WEB_URL_PAT.matcher(content)");
        return r3;
    }
}
