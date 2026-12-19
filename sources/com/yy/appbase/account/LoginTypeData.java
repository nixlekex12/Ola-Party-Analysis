package com.yy.appbase.account;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum LoginTypeData extends Enum<LoginTypeData> {
    private static final /* synthetic */ LoginTypeData[] $VALUES = null;
    public static final LoginTypeData FACEBOOK = null;
    public static final LoginTypeData GOOGLE = null;
    public static final LoginTypeData GUEST = null;
    public static final LoginTypeData HUAWEI = null;
    public static final LoginTypeData INVALID = null;
    public static final LoginTypeData LINE = null;
    public static final LoginTypeData PHONE = null;
    public static final LoginTypeData RELOGIN = null;
    public static final LoginTypeData RELOGIN_SILENT = null;
    public static final LoginTypeData SNAPCHAT = null;
    public static final LoginTypeData TIKTOK = null;
    public static final LoginTypeData VK = null;
    public static final LoginTypeData WHATSAPP = null;
    public static final LoginTypeData ZALO = null;
    private final String name;
    private int type;
    private boolean visible;

    static {
        LoginTypeData r0 = new LoginTypeData("INVALID", 0, "INVALID", -1);
        INVALID = r0;
        LoginTypeData r1 = new LoginTypeData("FACEBOOK", 1, "FACEBOOK", 1);
        FACEBOOK = r1;
        LoginTypeData r3 = new LoginTypeData("PHONE", 2, "PHONE", 2);
        PHONE = r3;
        LoginTypeData r5 = new LoginTypeData("GOOGLE", 3, "GOOGLE", 3);
        GOOGLE = r5;
        LoginTypeData r7 = new LoginTypeData("LINE", 4, "LINE", 4);
        LINE = r7;
        LoginTypeData r9 = new LoginTypeData("VK", 5, "VK", 5);
        VK = r9;
        LoginTypeData r11 = new LoginTypeData("RELOGIN", 6, "RELOGIN", 6);
        RELOGIN = r11;
        LoginTypeData r13 = new LoginTypeData("ZALO", 7, "ZALO", 7);
        ZALO = r13;
        LoginTypeData r15 = new LoginTypeData("WHATSAPP", 8, "WHATSAPP", 8);
        WHATSAPP = r15;
        LoginTypeData r10 = new LoginTypeData("SNAPCHAT", 9, "SNAPCHAT", 9);
        SNAPCHAT = r10;
        LoginTypeData r8 = new LoginTypeData("GUEST", 10, "GUEST", 10);
        GUEST = r8;
        LoginTypeData r6 = new LoginTypeData("RELOGIN_SILENT", 11, "RELOGIN_SILENT", 11);
        RELOGIN_SILENT = r6;
        LoginTypeData r4 = new LoginTypeData("HUAWEI", 12, "HUAWEI", 12);
        HUAWEI = r4;
        LoginTypeData r2 = new LoginTypeData("TIKTOK", 13, "TIKTOK", 13);
        TIKTOK = r2;
        $VALUES = new LoginTypeData[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r10, r8, r6, r4, r2};
    }

    private LoginTypeData(String r1, int r2, String r3, int r4) {
        super(r1, r2);
        this.visible = true;
        this.name = r3;
        this.type = r4;
        if (r4 != 8) goto L6;
        this.visible = false;
        return;
    }

    @NotNull
    public static LoginTypeData of(int r5) {
        LoginTypeData[] r0 = values();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L11;
        LoginTypeData r3 = r0[r2];
        if (r3.type == r5) goto L7;
        r2 = r2 + 1;
        goto L3
    L7:
        if (r3.checkValid() == false) goto L11;
        return r3;
    L11:
        return INVALID;
    }

    @NotNull
    public static LoginTypeData of(String r1) {
        return valueOf(r1.toUpperCase(Locale.US));
    L4:
        e = move-exception;
        e.printStackTrace();
        return INVALID;
    }

    public static LoginTypeData valueOf(String r1) {
        return (LoginTypeData) Enum.valueOf(LoginTypeData.class, r1);
    }

    public static LoginTypeData[] values() {
        return (LoginTypeData[]) $VALUES.clone();
    }

    public boolean checkValid() {
        if (this == INVALID) goto L5;
        return true;
    L5:
        return false;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setType(int r1) {
        this.type = r1;
    }

    public void setVisible(boolean r1) {
        this.visible = r1;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "LoginType{name=" + this.name + ", type=" + this.type + ", visible=" + this.visible + '}';
    }
}
