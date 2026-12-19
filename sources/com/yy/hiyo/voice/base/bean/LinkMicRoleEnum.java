package com.yy.hiyo.voice.base.bean;

/* JADX INFO: loaded from: classes9.dex */
public final enum LinkMicRoleEnum extends Enum<LinkMicRoleEnum> {
    private static final /* synthetic */ LinkMicRoleEnum[] $VALUES = null;
    public static final LinkMicRoleEnum Anchor = null;
    public static final LinkMicRoleEnum Audience = null;
    public static final LinkMicRoleEnum LinkMicAudience = null;

    private static final /* synthetic */ LinkMicRoleEnum[] $values() {
        return new LinkMicRoleEnum[]{Anchor, LinkMicAudience, Audience};
    }

    static {
        Anchor = new LinkMicRoleEnum("Anchor", 0);
        LinkMicAudience = new LinkMicRoleEnum("LinkMicAudience", 1);
        Audience = new LinkMicRoleEnum("Audience", 2);
        $VALUES = $values();
    }

    private LinkMicRoleEnum(String r1, int r2) {
        super(r1, r2);
    }

    public static LinkMicRoleEnum valueOf(String r1) {
        return (LinkMicRoleEnum) Enum.valueOf(LinkMicRoleEnum.class, r1);
    }

    public static LinkMicRoleEnum[] values() {
        return (LinkMicRoleEnum[]) $VALUES.clone();
    }
}
