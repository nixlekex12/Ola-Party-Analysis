package com.yy.hiyo.game.base.config;

import android.os.Build;
import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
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

/* JADX INFO: loaded from: classes8.dex */
public final class NotchBlackConfig extends a {

    @Nullable
    private String deviceType;
    private boolean hasGetBlack;

    @NotNull
    private final List<String> mBlacks;

    public NotchBlackConfig() {
        this.mBlacks = new CopyOnWriteArrayList();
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
        if (TextUtils.isEmpty(this.deviceType) == false) goto L5;
        this.deviceType = encodeHeadInfo(Build.MANUFACTURER + ' ' + Build.MODEL);
    L5:
        String r0 = this.deviceType;
        if (r0 != null) goto L10;
        return "";
    L10:
        return r0;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.NOTCH_BLACK;
    }

    public final boolean isBlackDevice() {
        if (this.hasGetBlack == true) goto L11;
        this.hasGetBlack = true;
        Iterator<String> r2 = this.mBlacks.iterator();
    L6:
        if (r2.hasNext() == false) goto L11;
        String r3 = r2.next();
        if (p1.G(r3) == false) goto L6;
        if (h.z(r3, getDeviceType(), true) == false) goto L6;
    L11:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.mBlacks.clear();
        if (p1.E(r2) == true) goto L15;
        List r3 = com.yy.base.utils.json.a.i(r2, String.class);     // Catch: Exception -> L10
        if (r3 != null) goto L7;
        return;
    L7:
        if ((!r3.isEmpty()) == false) goto L17;
        this.mBlacks.addAll(r3);     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
