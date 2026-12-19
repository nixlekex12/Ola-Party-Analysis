package com.yy.appbase.socialmdeia;

/* JADX INFO: loaded from: classes5.dex */
public final enum SocialMediaSource extends Enum<SocialMediaSource> {
    private static final /* synthetic */ SocialMediaSource[] $VALUES = null;
    public static final SocialMediaSource ADD_FRIEND = null;
    public static final SocialMediaSource HOME = null;
    public static final SocialMediaSource OFFICIAL_MSG = null;
    public static final SocialMediaSource PERSON = null;

    private static final /* synthetic */ SocialMediaSource[] $values() {
        return new SocialMediaSource[]{HOME, PERSON, ADD_FRIEND, OFFICIAL_MSG};
    }

    static {
        HOME = new SocialMediaSource("HOME", 0);
        PERSON = new SocialMediaSource("PERSON", 1);
        ADD_FRIEND = new SocialMediaSource("ADD_FRIEND", 2);
        OFFICIAL_MSG = new SocialMediaSource("OFFICIAL_MSG", 3);
        $VALUES = $values();
    }

    private SocialMediaSource(String r1, int r2) {
        super(r1, r2);
    }

    public static SocialMediaSource valueOf(String r1) {
        return (SocialMediaSource) Enum.valueOf(SocialMediaSource.class, r1);
    }

    public static SocialMediaSource[] values() {
        return (SocialMediaSource[]) $VALUES.clone();
    }
}
