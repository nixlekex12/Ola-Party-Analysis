package com.yy.hiyo.channel.base.rolepermission;

import androidx.collection.b;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final enum RoleSession extends Enum<RoleSession> {
    private static final /* synthetic */ RoleSession[] $VALUES = null;
    public static final RoleSession ANCHOR_GUEST = null;
    public static final RoleSession ANCHOR_MASTER = null;
    public static final RoleSession ANCHOR_MEMBER = null;
    public static final RoleSession ANCHOR_OWNER = null;
    public static final RoleSession GUEST = null;
    public static final RoleSession MASTER = null;
    public static final RoleSession MEMBER = null;
    public static final RoleSession NONE = null;
    public static final RoleSession OWNER = null;
    public static final RoleSession VIP = null;
    private final Set<RolePermission> mPermissions;
    private final int mRole;

    static {
        RolePermission r3 = RolePermission.INPUT;
        RoleSession r0 = new RoleSession("NONE", 0, 1, new RolePermission[]{r3});
        NONE = r0;
        RolePermission r7 = RolePermission.JOIN;
        RoleSession r2 = new RoleSession("GUEST", 1, 1, new RolePermission[]{r3, r7});
        GUEST = r2;
        RoleSession r6 = new RoleSession("MEMBER", 2, 5, new RolePermission[]{r3, r7});
        MEMBER = r6;
        RoleSession r8 = new RoleSession("VIP", 3, 5, new RolePermission[]{r3, r7});
        VIP = r8;
        RolePermission r12 = RolePermission.SET_ROLE;
        RolePermission r13 = RolePermission.KICK_OUT_CHANNEL;
        RolePermission r14 = RolePermission.UPDATE_JOIN_MODE;
        RolePermission r15 = RolePermission.UPDATE_INPUT_MODE;
        RolePermission r16 = RolePermission.BAN_INPUT;
        RolePermission r18 = RolePermission.MANAGE_SEAT;
        RoleSession r4 = new RoleSession("MASTER", 4, 10, new RolePermission[]{r12, r13, r14, r15, r16, r18});
        MASTER = r4;
        RolePermission r21 = RolePermission.ADD_DELETE_CHANNEL;
        RolePermission r22 = RolePermission.UPDATE_CHANNEL_NAME;
        RolePermission r23 = RolePermission.UPDATE_CHANNEL_ANNOUNCEMENT;
        RoleSession r10 = new RoleSession("OWNER", 5, 15, new RolePermission[]{r21, r22, r23, r13, r12, r14, r15, r16, r18});
        OWNER = r10;
        RoleSession r5 = new RoleSession("ANCHOR_OWNER", 6, 15, new RolePermission[]{r21, r22, r23, r13, r12, r14, r15, r16, r18});
        ANCHOR_OWNER = r5;
        RoleSession r1 = new RoleSession("ANCHOR_MASTER", 7, 10, new RolePermission[]{r21, r22, r23, r13, r12, r14, r15, r16, r18});
        ANCHOR_MASTER = r1;
        RoleSession r9 = new RoleSession("ANCHOR_MEMBER", 8, 5, new RolePermission[]{r21, r22, r23, r13, r12, r14, r15, r16, r18});
        ANCHOR_MEMBER = r9;
        RoleSession r11 = new RoleSession("ANCHOR_GUEST", 9, 1, new RolePermission[]{r21, r22, r23, r13, r12, r14, r15, r16, r18});
        ANCHOR_GUEST = r11;
        $VALUES = new RoleSession[]{r0, r2, r6, r8, r4, r10, r5, r1, r9, r11};
    }

    private RoleSession(String r1, int r2, int r3, RolePermission... r4) {
        super(r1, r2);
        this.mRole = r3;
        this.mPermissions = Collections.unmodifiableSet(new b(Arrays.asList(r4)));
    }

    public static RoleSession getSession(int r3, boolean r4) {
        if (r4 == false) goto L15;
        if (r3 == 5) goto L14;
        if (r3 == 10) goto L12;
        if (r3 == 15) goto L10;
        return ANCHOR_GUEST;
    L10:
        return ANCHOR_OWNER;
    L12:
        return ANCHOR_MASTER;
    L14:
        return ANCHOR_MEMBER;
    L15:
        if (r3 == 5) goto L25;
        if (r3 == 10) goto L23;
        if (r3 == 15) goto L21;
        return GUEST;
    L21:
        return OWNER;
    L23:
        return MASTER;
    L25:
        return MEMBER;
    }

    public static RoleSession valueOf(String r1) {
        return (RoleSession) Enum.valueOf(RoleSession.class, r1);
    }

    public static RoleSession[] values() {
        return (RoleSession[]) $VALUES.clone();
    }

    public Set<RolePermission> getPermissions() {
        return this.mPermissions;
    }

    public int getRole() {
        return this.mRole;
    }

    public boolean hasPermission(RolePermission r2) {
        return this.mPermissions.contains(r2);
    }
}
