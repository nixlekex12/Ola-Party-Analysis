package com.iab.omid.library.bytedance2.adsession.media;

/* JADX INFO: loaded from: classes4.dex */
public final enum InteractionType extends Enum<InteractionType> {
    private static final /* synthetic */ InteractionType[] $VALUES = null;
    public static final InteractionType CLICK = null;
    public static final InteractionType INVITATION_ACCEPTED = null;
    String interactionType;

    static {
        InteractionType r0 = new InteractionType("CLICK", 0, "click");
        CLICK = r0;
        InteractionType r1 = new InteractionType("INVITATION_ACCEPTED", 1, "invitationAccept");
        INVITATION_ACCEPTED = r1;
        $VALUES = new InteractionType[]{r0, r1};
    }

    private InteractionType(String r1, int r2, String r3) {
        super(r1, r2);
        this.interactionType = r3;
    }

    public static InteractionType valueOf(String r1) {
        return (InteractionType) Enum.valueOf(InteractionType.class, r1);
    }

    public static InteractionType[] values() {
        return (InteractionType[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.interactionType;
    }
}
