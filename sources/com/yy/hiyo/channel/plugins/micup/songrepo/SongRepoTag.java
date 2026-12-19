package com.yy.hiyo.channel.plugins.micup.songrepo;

/* JADX INFO: loaded from: classes7.dex */
public final enum SongRepoTag extends Enum<SongRepoTag> {
    private static final /* synthetic */ SongRepoTag[] $VALUES = null;
    public static final SongRepoTag HOT = null;
    public static final SongRepoTag NEW = null;
    public static final SongRepoTag NONE = null;

    private static final /* synthetic */ SongRepoTag[] $values() {
        return new SongRepoTag[]{NONE, NEW, HOT};
    }

    static {
        NONE = new SongRepoTag("NONE", 0);
        NEW = new SongRepoTag("NEW", 1);
        HOT = new SongRepoTag("HOT", 2);
        $VALUES = $values();
    }

    private SongRepoTag(String r1, int r2) {
        super(r1, r2);
    }

    public static SongRepoTag valueOf(String r1) {
        return (SongRepoTag) Enum.valueOf(SongRepoTag.class, r1);
    }

    public static SongRepoTag[] values() {
        return (SongRepoTag[]) $VALUES.clone();
    }
}
