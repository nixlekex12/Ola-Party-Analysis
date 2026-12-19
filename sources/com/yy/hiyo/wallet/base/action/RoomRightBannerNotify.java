package com.yy.hiyo.wallet.base.action;

import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.ihago.money.api.appconfigcenter.RoomRightBannerInfo;

/* JADX INFO: loaded from: classes9.dex */
public class RoomRightBannerNotify {
    public String a;
    public BannerNotifyCmd b;
    public long c;
    public RoomActivityActionList d;
    public int e;

    public static final enum BannerNotifyCmd extends Enum<BannerNotifyCmd> {
        private static final /* synthetic */ BannerNotifyCmd[] $VALUES = null;
        public static final BannerNotifyCmd ADDACT = null;
        public static final BannerNotifyCmd CLOSEACTID = null;
        public static final BannerNotifyCmd CLOSEACTTYPE = null;
        public static final BannerNotifyCmd CLOSEBANNER = null;
        public static final BannerNotifyCmd NONE = null;
        public static final BannerNotifyCmd OPEN = null;
        public static final BannerNotifyCmd REFRESH = null;

        static {
            BannerNotifyCmd r0 = new BannerNotifyCmd("NONE", 0);
            NONE = r0;
            BannerNotifyCmd r1 = new BannerNotifyCmd("OPEN", 1);
            OPEN = r1;
            BannerNotifyCmd r3 = new BannerNotifyCmd("CLOSEBANNER", 2);
            CLOSEBANNER = r3;
            BannerNotifyCmd r5 = new BannerNotifyCmd("CLOSEACTTYPE", 3);
            CLOSEACTTYPE = r5;
            BannerNotifyCmd r7 = new BannerNotifyCmd("CLOSEACTID", 4);
            CLOSEACTID = r7;
            BannerNotifyCmd r9 = new BannerNotifyCmd("REFRESH", 5);
            REFRESH = r9;
            BannerNotifyCmd r11 = new BannerNotifyCmd("ADDACT", 6);
            ADDACT = r11;
            $VALUES = new BannerNotifyCmd[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private BannerNotifyCmd(String r1, int r2) {
            super(r1, r2);
        }

        public static BannerNotifyCmd convert(int r1) {
            if (r1 == 0) goto L30;
            if (r1 == 1) goto L28;
            if (r1 == 2) goto L26;
            if (r1 == 3) goto L24;
            if (r1 == 4) goto L22;
            if (r1 == 6) goto L20;
            if (r1 == 7) goto L18;
            return NONE;
        L18:
            return ADDACT;
        L20:
            return REFRESH;
        L22:
            return CLOSEACTID;
        L24:
            return CLOSEACTTYPE;
        L26:
            return CLOSEBANNER;
        L28:
            return OPEN;
        L30:
            return NONE;
        }

        public static BannerNotifyCmd valueOf(String r1) {
            return (BannerNotifyCmd) Enum.valueOf(BannerNotifyCmd.class, r1);
        }

        public static BannerNotifyCmd[] values() {
            return (BannerNotifyCmd[]) $VALUES.clone();
        }
    }

    public RoomRightBannerNotify() {
    }

    public static RoomRightBannerNotify a(net.ihago.money.api.appconfigcenter.RoomRightBannerNotify r4) {
        RoomRightBannerNotify r0 = new RoomRightBannerNotify();
        r0.b = BannerNotifyCmd.convert(r4.getCmdValue());
        r0.c = r4.version.longValue();
        List<RoomRightBannerInfo> r1 = r4.infos;
        r0.d = new RoomActivityActionList();
        if (r.f(r1) == true) goto L11;
        ArrayList r2 = new ArrayList(r1.size());
        Iterator<RoomRightBannerInfo> r3 = r1.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        RoomRightBannerInfo r5 = r3.next();
        if (r5 == null) goto L6;
        r2.add(RoomActivityAction.from(r5));
        goto L6
    L10:
        RoomActivityActionList r6 = r0.d;
        r6.list = new CopyOnWriteArrayList(r2);
    L12:
        r0.e = r4.refresh_rand_seond.intValue();
        return r0;
    L11:
        r0.d.list = null;
        goto L12
    }
}
