package com.yy.hiyo.channel.module.endpage.viewmodel;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public final class RewardResource {

    @NotNull
    private final String icon;

    @NotNull
    private final String id;
    private final boolean isTimeUnit;

    @SerializedName("translated_name")
    @Nullable
    private final HashMap<String, String> translatedName;
    private final int type;

    @NotNull
    private final String unit;

    @NotNull
    private final String units;

    public RewardResource() {
        this(null, null, null, 0, null, null, false, 127, null);
    }

    public RewardResource(@NotNull String r2, @NotNull String r3, @Nullable HashMap<String, String> r4, int r5, @NotNull String r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r6, "unit");
        Intrinsics.checkNotNullParameter(r7, "units");
        this.id = r2;
        this.icon = r3;
        this.translatedName = r4;
        this.type = r5;
        this.unit = r6;
        this.units = r7;
        this.isTimeUnit = r8;
    }

    public /* synthetic */ RewardResource(String r6, String r7, HashMap r8, int r9, String r10, String r11, boolean r12, int r13, DefaultConstructorMarker r14) {
        String r0 = "";
        if ((r13 & 1) == 0) goto L5;
        String r15 = "";
    L7:
        if ((r13 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r13 & 4) == 0) goto L13;
        r8 = null;
    L13:
        HashMap r2 = r8;
        if ((r13 & 8) == 0) goto L16;
        int r3 = 0;
    L18:
        if ((r13 & 16) == 0) goto L20;
        String r4 = "";
    L22:
        if ((r13 & 32) != 0) goto L26;
        r0 = r11;
    L26:
        if ((r13 & 64) == 0) goto L28;
        boolean r16 = false;
    L29:
        this(r15, r1, r2, r3, r4, r0, r16);
        return;
    L28:
        r16 = r12;
        goto L29
    L20:
        r4 = r10;
        goto L22
    L16:
        r3 = r9;
        goto L18
    L9:
        r1 = r7;
        goto L11
    L5:
        r15 = r6;
        goto L7
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        String r0 = SystemUtils.f();
        Intrinsics.checkNotNullExpressionValue(r0, "getLang()");
        Locale r1 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r1, "ENGLISH");
        String r2 = r0.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(locale)");
        HashMap<String, String> r3 = this.translatedName;
        String r4 = null;
        if (r3 == null) goto L5;
        String r5 = r3.get(r2);
    L6:
        boolean r6 = false;
        m.l("EndVM", "RewardResource name " + r2 + ", " + r5, new Object[0]);
        if (r5 != null) goto L9;
    L10:
        r6 = true;
    L11:
        if (r6 == false) goto L19;
        HashMap<String, String> r7 = this.translatedName;
        if (r7 == null) goto L15;
        r4 = r7.get("en");
    L15:
        if (r4 != null) goto L18;
        return "";
    L18:
        return r4;
    L19:
        return r5;
    L9:
        if (r5.length() != 0) goto L11;
    L5:
        r5 = null;
        goto L6
    }

    @Nullable
    public final HashMap<String, String> getTranslatedName() {
        return this.translatedName;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getUnit() {
        return this.unit;
    }

    @NotNull
    public final String getUnits() {
        return this.units;
    }

    public final boolean isTimeUnit() {
        return this.isTimeUnit;
    }
}
