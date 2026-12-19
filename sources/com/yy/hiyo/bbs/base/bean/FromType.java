package com.yy.hiyo.bbs.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final enum FromType extends Enum<FromType> {
    private static final /* synthetic */ FromType[] $VALUES = null;
    public static final FromType ADD_TAG_GUIDE = null;
    public static final FromType CHANNEL_LIST_ENTRY = null;
    public static final FromType CHANNEL_SETTING = null;
    public static final FromType CREATE_CHANNEL = null;
    public static final FromType DISCOVERY_FROM = null;
    public static final FromType HOME_GAME_LIST_ENTRY = null;
    public static final FromType NONE = null;
    public static final FromType PERMISSION_SETTING = null;
    public static final FromType POST_EDITOR = null;
    public static final FromType TAG_ENTER = null;
    public static final FromType TAG_MODULE = null;
    public static final FromType TOPIC_TAB = null;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FromType.values().length];
            r0[FromType.POST_EDITOR.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[FromType.ADD_TAG_GUIDE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    private static final /* synthetic */ FromType[] $values() {
        return new FromType[]{NONE, HOME_GAME_LIST_ENTRY, CHANNEL_LIST_ENTRY, POST_EDITOR, CHANNEL_SETTING, TAG_MODULE, PERMISSION_SETTING, CREATE_CHANNEL, DISCOVERY_FROM, TOPIC_TAB, TAG_ENTER, ADD_TAG_GUIDE};
    }

    static {
        NONE = new FromType("NONE", 0);
        HOME_GAME_LIST_ENTRY = new FromType("HOME_GAME_LIST_ENTRY", 1);
        CHANNEL_LIST_ENTRY = new FromType("CHANNEL_LIST_ENTRY", 2);
        POST_EDITOR = new FromType("POST_EDITOR", 3);
        CHANNEL_SETTING = new FromType("CHANNEL_SETTING", 4);
        TAG_MODULE = new FromType("TAG_MODULE", 5);
        PERMISSION_SETTING = new FromType("PERMISSION_SETTING", 6);
        CREATE_CHANNEL = new FromType("CREATE_CHANNEL", 7);
        DISCOVERY_FROM = new FromType("DISCOVERY_FROM", 8);
        TOPIC_TAB = new FromType("TOPIC_TAB", 9);
        TAG_ENTER = new FromType("TAG_ENTER", 10);
        ADD_TAG_GUIDE = new FromType("ADD_TAG_GUIDE", 11);
        $VALUES = $values();
    }

    private FromType(String r1, int r2) {
        super(r1, r2);
    }

    public static FromType valueOf(String r1) {
        return (FromType) Enum.valueOf(FromType.class, r1);
    }

    public static FromType[] values() {
        return (FromType[]) $VALUES.clone();
    }

    @NotNull
    public final String toHiidoPageSource() {
        int r0 = a.a[ordinal()];
        if (r0 != 1) goto L5;
        return "1";
    L5:
        if (r0 == 2) goto L7;
        return "2";
    L7:
        return "3";
    }
}
