package com.yy.hiyo.login.security.setting;

import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.account.LoginTypeData;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class BindItem extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "avatar")
    @NotNull
    private String avatar;

    @NotNull
    private String countryCode;

    @NotNull
    private final Drawable icon;

    @KvoFieldAnnotation(name = "isBound")
    private boolean isBound;

    @NotNull
    private String openId;

    @NotNull
    private String openKey;
    private int openSource;

    @NotNull
    private String phoneNum;

    @NotNull
    private final String title;

    @NotNull
    private final LoginTypeData type;

    @NotNull
    private String userName;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public BindItem(@NotNull LoginTypeData r2, @NotNull String r3, @NotNull String r4, @NotNull Drawable r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, int r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "openId");
        Intrinsics.checkNotNullParameter(r4, "userName");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r6, "title");
        Intrinsics.checkNotNullParameter(r7, "phoneNum");
        Intrinsics.checkNotNullParameter(r8, "countryCode");
        Intrinsics.checkNotNullParameter(r10, "openKey");
        this.type = r2;
        this.openId = r3;
        this.userName = r4;
        this.icon = r5;
        this.title = r6;
        this.phoneNum = r7;
        this.countryCode = r8;
        this.openSource = r9;
        this.openKey = r10;
        this.avatar = "";
    }

    public /* synthetic */ BindItem(LoginTypeData r14, String r15, String r16, Drawable r17, String r18, String r19, String r20, int r21, String r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 32) == 0) goto L5;
        String r9 = "";
    L7:
        if ((r23 & 64) == 0) goto L9;
        String r10 = "";
    L11:
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        int r11 = 0;
    L14:
        this(r14, r15, r16, r17, r18, r9, r10, r11, r22);
        return;
    L13:
        r11 = r21;
        goto L14
    L9:
        r10 = r20;
        goto L11
    L5:
        r9 = r19;
        goto L7
    }

    public static /* synthetic */ BindItem copy$default(BindItem r10, LoginTypeData r11, String r12, String r13, Drawable r14, String r15, String r16, String r17, int r18, String r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        LoginTypeData r2 = r10.type;
    L7:
        if ((r20 & 2) == 0) goto L9;
        String r3 = r10.openId;
    L11:
        if ((r20 & 4) == 0) goto L13;
        String r4 = r10.userName;
    L15:
        if ((r20 & 8) == 0) goto L17;
        Drawable r5 = r10.icon;
    L19:
        if ((r20 & 16) == 0) goto L21;
        String r6 = r10.title;
    L23:
        if ((r20 & 32) == 0) goto L25;
        String r7 = r10.phoneNum;
    L27:
        if ((r20 & 64) == 0) goto L29;
        String r8 = r10.countryCode;
    L31:
        if ((r20 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        int r9 = r10.openSource;
    L35:
        if ((r20 & 256) == 0) goto L37;
        String r1 = r10.openKey;
    L39:
        return r10.copy(r2, r3, r4, r5, r6, r7, r8, r9, r1);
    L37:
        r1 = r19;
        goto L39
    L33:
        r9 = r18;
        goto L35
    L29:
        r8 = r17;
        goto L31
    L25:
        r7 = r16;
        goto L27
    L21:
        r6 = r15;
        goto L23
    L17:
        r5 = r14;
        goto L19
    L13:
        r4 = r13;
        goto L15
    L9:
        r3 = r12;
        goto L11
    L5:
        r2 = r11;
        goto L7
    }

    @NotNull
    public final LoginTypeData component1() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.openId;
    }

    @NotNull
    public final String component3() {
        return this.userName;
    }

    @NotNull
    public final Drawable component4() {
        return this.icon;
    }

    @NotNull
    public final String component5() {
        return this.title;
    }

    @NotNull
    public final String component6() {
        return this.phoneNum;
    }

    @NotNull
    public final String component7() {
        return this.countryCode;
    }

    public final int component8() {
        return this.openSource;
    }

    @NotNull
    public final String component9() {
        return this.openKey;
    }

    @NotNull
    public final BindItem copy(@NotNull LoginTypeData r12, @NotNull String r13, @NotNull String r14, @NotNull Drawable r15, @NotNull String r16, @NotNull String r17, @NotNull String r18, int r19, @NotNull String r20) {
        Intrinsics.checkNotNullParameter(r12, "type");
        Intrinsics.checkNotNullParameter(r13, "openId");
        Intrinsics.checkNotNullParameter(r14, "userName");
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r16, "title");
        Intrinsics.checkNotNullParameter(r17, "phoneNum");
        Intrinsics.checkNotNullParameter(r18, "countryCode");
        Intrinsics.checkNotNullParameter(r20, "openKey");
        return new BindItem(r12, r13, r14, r15, r16, r17, r18, r19, r20);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof BindItem) == true) goto L8;
        return false;
    L8:
        BindItem r6 = (BindItem) r5;
        if (this.type == r6.type) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.openId, r6.openId) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.userName, r6.userName) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.icon, r6.icon) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.title, r6.title) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.phoneNum, r6.phoneNum) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.countryCode, r6.countryCode) == true) goto L30;
        return false;
    L30:
        if (this.openSource == r6.openSource) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.openKey, r6.openKey) == true) goto L35;
        return false;
    L35:
        return true;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getOpenId() {
        return this.openId;
    }

    @NotNull
    public final String getOpenKey() {
        return this.openKey;
    }

    public final int getOpenSource() {
        return this.openSource;
    }

    @NotNull
    public final String getPhoneNum() {
        return this.phoneNum;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final LoginTypeData getType() {
        return this.type;
    }

    @NotNull
    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        return (((((((((((((((this.type.hashCode() * 31) + this.openId.hashCode()) * 31) + this.userName.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.title.hashCode()) * 31) + this.phoneNum.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.openSource) * 31) + this.openKey.hashCode();
    }

    public final boolean isBound() {
        return this.isBound;
    }

    public final void setAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("avatar", r2);
    }

    public final void setBound(boolean r2) {
        setValue("isBound", Boolean.valueOf(r2));
    }

    public final void setCountryCode(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.countryCode = r2;
    }

    public final void setOpenId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.openId = r2;
    }

    public final void setOpenKey(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.openKey = r2;
    }

    public final void setOpenSource(int r1) {
        this.openSource = r1;
    }

    public final void setPhoneNum(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.phoneNum = r2;
    }

    public final void setUserName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.userName = r2;
    }

    @NotNull
    public String toString() {
        return "BindItem(type=" + this.type + ", openId=" + this.openId + ", userName=" + this.userName + ", icon=" + this.icon + ", title=" + this.title + ", phoneNum=" + this.phoneNum + ", countryCode=" + this.countryCode + ", openSource=" + this.openSource + ", openKey=" + this.openKey + ')';
    }
}
