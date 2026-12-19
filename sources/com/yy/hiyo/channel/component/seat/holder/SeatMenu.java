package com.yy.hiyo.channel.component.seat.holder;

/* JADX INFO: loaded from: classes6.dex */
public class SeatMenu {
    public MenuType a;
    public int b;
    public int c;

    public static final enum MenuType extends Enum<MenuType> {
        private static final /* synthetic */ MenuType[] $VALUES = null;
        public static final MenuType INVITE = null;
        public static final MenuType LOCK = null;
        public static final MenuType NONE = null;
        public static final MenuType SEAT = null;
        public static final MenuType UNLOCK = null;

        static {
            MenuType r0 = new MenuType("NONE", 0);
            NONE = r0;
            MenuType r1 = new MenuType("INVITE", 1);
            INVITE = r1;
            MenuType r3 = new MenuType("LOCK", 2);
            LOCK = r3;
            MenuType r5 = new MenuType("UNLOCK", 3);
            UNLOCK = r5;
            MenuType r7 = new MenuType("SEAT", 4);
            SEAT = r7;
            $VALUES = new MenuType[]{r0, r1, r3, r5, r7};
        }

        private MenuType(String r1, int r2) {
            super(r1, r2);
        }

        public static MenuType valueOf(String r1) {
            return (MenuType) Enum.valueOf(MenuType.class, r1);
        }

        public static MenuType[] values() {
            return (MenuType[]) $VALUES.clone();
        }
    }

    public SeatMenu() {
        this.a = MenuType.NONE;
    }

    public String toString() {
        return "SeatMenu{type=" + this.a + '}';
    }
}
