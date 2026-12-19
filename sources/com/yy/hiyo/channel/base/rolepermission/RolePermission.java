package com.yy.hiyo.channel.base.rolepermission;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final enum RolePermission extends Enum<RolePermission> {
    private static final /* synthetic */ RolePermission[] $VALUES = null;
    public static final RolePermission ADD_DELETE_CHANNEL = null;
    public static final RolePermission ADD_DELETE_USER_ROLE = null;
    public static final RolePermission BAN_INPUT = null;
    public static final RolePermission INPUT = null;
    public static final RolePermission JOIN = null;
    public static final RolePermission KICK_OUT_CHANNEL = null;
    public static final RolePermission MANAGE_SEAT = null;
    public static final RolePermission SET_ROLE = null;
    public static final RolePermission UPDATE_CHANNEL_ANNOUNCEMENT = null;
    public static final RolePermission UPDATE_CHANNEL_NAME = null;
    public static final RolePermission UPDATE_INPUT_MODE = null;
    public static final RolePermission UPDATE_JOIN_MODE = null;

    static {
        RolePermission r0 = new RolePermission("ADD_DELETE_CHANNEL", 0);
        ADD_DELETE_CHANNEL = r0;
        RolePermission r1 = new RolePermission("UPDATE_CHANNEL_NAME", 1);
        UPDATE_CHANNEL_NAME = r1;
        RolePermission r3 = new RolePermission("UPDATE_CHANNEL_ANNOUNCEMENT", 2);
        UPDATE_CHANNEL_ANNOUNCEMENT = r3;
        RolePermission r5 = new RolePermission("KICK_OUT_CHANNEL", 3);
        KICK_OUT_CHANNEL = r5;
        RolePermission r7 = new RolePermission("ADD_DELETE_USER_ROLE", 4);
        ADD_DELETE_USER_ROLE = r7;
        RolePermission r9 = new RolePermission("UPDATE_JOIN_MODE", 5);
        UPDATE_JOIN_MODE = r9;
        RolePermission r11 = new RolePermission("UPDATE_INPUT_MODE", 6);
        UPDATE_INPUT_MODE = r11;
        RolePermission r13 = new RolePermission("SET_ROLE", 7);
        SET_ROLE = r13;
        RolePermission r15 = new RolePermission("BAN_INPUT", 8);
        BAN_INPUT = r15;
        RolePermission r14 = new RolePermission("INPUT", 9);
        INPUT = r14;
        RolePermission r12 = new RolePermission("JOIN", 10);
        JOIN = r12;
        RolePermission r10 = new RolePermission("MANAGE_SEAT", 11);
        MANAGE_SEAT = r10;
        $VALUES = new RolePermission[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
    }

    private RolePermission(String r1, int r2) {
        super(r1, r2);
    }

    public static RolePermission valueOf(String r1) {
        return (RolePermission) Enum.valueOf(RolePermission.class, r1);
    }

    public static RolePermission[] values() {
        return (RolePermission[]) $VALUES.clone();
    }
}
