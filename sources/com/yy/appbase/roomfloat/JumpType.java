package com.yy.appbase.roomfloat;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.floatingmsg.EJumpType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum JumpType extends Enum<JumpType> {
    private static final /* synthetic */ JumpType[] $VALUES = null;
    public static final JumpType CPGift = null;

    @NotNull
    public static final a Companion = null;
    public static final JumpType FOLLOW_ROOM = null;
    public static final JumpType FullH5 = null;
    public static final JumpType GiftGuide = null;
    public static final JumpType GiftPanel = null;
    public static final JumpType JUMP_URL = null;
    public static final JumpType JoinFamily = null;
    public static final JumpType NewWinH5 = null;
    public static final JumpType RechargeWin = null;
    public static final JumpType SendGift = null;
    public static final JumpType SoloShowSwitchGuide = null;
    public static final JumpType Unkown = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.appbase.roomfloat.JumpType$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0759a {
            public static final /* synthetic */ int[] a = null;

            static {
                int[] r0 = new int[EJumpType.values().length];
                r0[EJumpType.EJumpTypeNewWinH5.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
            L21:
                r0[EJumpType.EJumpTypeFullH5.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
            L31:
                r0[EJumpType.EJumpTypeGiftPanel.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
            L23:
                r0[EJumpType.EJumpTypeRechargeWin.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
            L25:
                r0[EJumpType.EJumpTypeSendGift.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
            L19:
                r0[EJumpType.EJumpTypeCpSendGift.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
            L27:
                r0[EJumpType.EJumpType_EJumpTypeUrl.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
            L10:
                a = r0;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final JumpType a(int r2) {
            if (r2 != net.ihago.money.api.roomnotify.EJumpType.EJumpTypeNewWinH5.getValue()) goto L6;
            return JumpType.NewWinH5;
        L6:
            if (r2 != net.ihago.money.api.roomnotify.EJumpType.EJumpTypeFullH5.getValue()) goto L9;
            return JumpType.FullH5;
        L9:
            if (r2 != net.ihago.money.api.roomnotify.EJumpType.EJumpTypeGiftPanel.getValue()) goto L12;
            return JumpType.GiftPanel;
        L12:
            if (r2 != net.ihago.money.api.roomnotify.EJumpType.EJumpTypeRechargeWin.getValue()) goto L15;
            return JumpType.RechargeWin;
        L15:
            if (r2 != net.ihago.money.api.roomnotify.EJumpType.EJumpTypeSendGift.getValue()) goto L18;
            return JumpType.SendGift;
        L18:
            if (r2 != net.ihago.money.api.roomnotify.EJumpType.EJumpType_EJumpTypeUrl.getValue()) goto L21;
            return JumpType.JUMP_URL;
        L21:
            return JumpType.Unkown;
        }

        @NotNull
        public final JumpType b(@NotNull EJumpType r2) {
            Intrinsics.checkNotNullParameter(r2, "jumpType");
            switch(C0759a.a[r2.ordinal()]) {
                case 1: goto L12;
                case 2: goto L19;
                case 3: goto L18;
                case 4: goto L17;
                case 5: goto L16;
                case 6: goto L15;
                case 7: goto L14;
                default: goto L13;
            };
        L13:
            return JumpType.Unkown;
        L14:
            return JumpType.JUMP_URL;
        L15:
            return JumpType.CPGift;
        L16:
            return JumpType.SendGift;
        L17:
            return JumpType.RechargeWin;
        L18:
            return JumpType.GiftPanel;
        L19:
            return JumpType.FullH5;
        L12:
            return JumpType.NewWinH5;
        }
    }

    private static final /* synthetic */ JumpType[] $values() {
        return new JumpType[]{Unkown, NewWinH5, FullH5, GiftPanel, FOLLOW_ROOM, RechargeWin, SendGift, JUMP_URL, CPGift, SoloShowSwitchGuide, JoinFamily, GiftGuide};
    }

    static {
        Unkown = new JumpType("Unkown", 0);
        NewWinH5 = new JumpType("NewWinH5", 1);
        FullH5 = new JumpType("FullH5", 2);
        GiftPanel = new JumpType("GiftPanel", 3);
        FOLLOW_ROOM = new JumpType("FOLLOW_ROOM", 4);
        RechargeWin = new JumpType("RechargeWin", 5);
        SendGift = new JumpType("SendGift", 6);
        JUMP_URL = new JumpType("JUMP_URL", 7);
        CPGift = new JumpType("CPGift", 8);
        SoloShowSwitchGuide = new JumpType("SoloShowSwitchGuide", 9);
        JoinFamily = new JumpType("JoinFamily", 10);
        GiftGuide = new JumpType("GiftGuide", 11);
        $VALUES = $values();
        Companion = new a(null);
    }

    private JumpType(String r1, int r2) {
        super(r1, r2);
    }

    public static JumpType valueOf(String r1) {
        return (JumpType) Enum.valueOf(JumpType.class, r1);
    }

    public static JumpType[] values() {
        return (JumpType[]) $VALUES.clone();
    }
}
