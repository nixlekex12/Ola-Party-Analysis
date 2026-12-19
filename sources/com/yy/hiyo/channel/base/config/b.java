package com.yy.hiyo.channel.base.config;

import android.os.Build;
import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private final List<String> a;

    @Nullable
    private String b;
    private boolean c;
    private boolean d;

    public b() {
        this.a = new CopyOnWriteArrayList();
    }

    private final String encodeHeadInfo(String r8) {
        StringBuffer r0 = new StringBuffer();
        int r1 = r8.length();
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L12;
        char r4 = r8.charAt(r3);
        if (Intrinsics.h(r4, 31) > 0) goto L7;
    L10:
        d0 r5 = d0.a;
        String r6 = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(r4)}, 1));
        Intrinsics.checkNotNullExpressionValue(r6, "format(format, *args)");
        r0.append(r6);
    L11:
        r3 = r3 + 1;
        goto L3
    L7:
        if (Intrinsics.h(r4, 127) >= 0) goto L10;
        r0.append(r4);
        goto L11
    L12:
        String r9 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r9, "stringBuffer.toString()");
        return r9;
    }

    private final String getDeviceType() {
        if (TextUtils.isEmpty(this.b) == false) goto L5;
        this.b = encodeHeadInfo(Build.MANUFACTURER + ' ' + Build.MODEL);
    L5:
        String r0 = this.b;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VIDEO_COVER_SUPPORT_BLACK;
    }

    public final boolean isBlackDevice() {
        if (this.c == true) goto L14;
        this.c = true;
        Iterator<String> r1 = this.a.iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        String r2 = r1.next();
        if (p1.G(r2) == false) goto L6;
        if (h.z(r2, getDeviceType(), true) == false) goto L6;
        this.d = true;
        return true;
    L14:
        return this.d;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a.clear();
        if (p1.E(r2) == false) goto L14;
    L12:
        d1.u("key_video_cover_support_black_device", isBlackDevice());
        return;
    L14:
        List r3 = com.yy.base.utils.json.a.i(r2, String.class);     // Catch: Exception -> L10
        if (r3 == null) goto L12;
        if ((!r3.isEmpty()) == false) goto L12;
        this.a.addAll(r3);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    }
}
