package com.yy.hiyo.wallet.base.revenue.gift.event;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;

/* JADX INFO: loaded from: classes9.dex */
public interface IShowGiftInterceptor {

    public static final enum Opt extends Enum<Opt> {
        private static final /* synthetic */ Opt[] $VALUES = null;
        public static final Opt FORCE_HIDE = null;
        public static final Opt FORCE_SHOW = null;
        public static final Opt HIDE = null;
        public static final Opt NONE = null;
        public static final Opt SHOW = null;

        static {
            Opt r0 = new Opt("NONE", 0);
            NONE = r0;
            Opt r1 = new Opt("SHOW", 1);
            SHOW = r1;
            Opt r3 = new Opt("HIDE", 2);
            HIDE = r3;
            Opt r5 = new Opt("FORCE_SHOW", 3);
            FORCE_SHOW = r5;
            Opt r7 = new Opt("FORCE_HIDE", 4);
            FORCE_HIDE = r7;
            $VALUES = new Opt[]{r0, r1, r3, r5, r7};
        }

        private Opt(String r1, int r2) {
            super(r1, r2);
        }

        public static Opt valueOf(String r1) {
            return (Opt) Enum.valueOf(Opt.class, r1);
        }

        public static Opt[] values() {
            return (Opt[]) $VALUES.clone();
        }
    }

    Opt a(GiftItemInfo r1);
}
