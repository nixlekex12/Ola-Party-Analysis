package com.yy.hiyo.wallet.redpacket.room.presenter.grab;

/* JADX INFO: loaded from: classes9.dex */
public class GrabPacketState {
    private String a;
    private GrabState b;
    private PacketSate c;

    public static final enum GrabState extends Enum<GrabState> {
        private static final /* synthetic */ GrabState[] $VALUES = null;
        public static final GrabState miss = null;
        public static final GrabState none = null;
        public static final GrabState success = null;

        static {
            GrabState r0 = new GrabState("none", 0);
            none = r0;
            GrabState r1 = new GrabState("success", 1);
            success = r1;
            GrabState r3 = new GrabState("miss", 2);
            miss = r3;
            $VALUES = new GrabState[]{r0, r1, r3};
        }

        private GrabState(String r1, int r2) {
            super(r1, r2);
        }

        public static GrabState valueOf(String r1) {
            return (GrabState) Enum.valueOf(GrabState.class, r1);
        }

        public static GrabState[] values() {
            return (GrabState[]) $VALUES.clone();
        }
    }

    public static final enum PacketSate extends Enum<PacketSate> {
        private static final /* synthetic */ PacketSate[] $VALUES = null;
        public static final PacketSate finish = null;
        public static final PacketSate none = null;
        public static final PacketSate over = null;
        public static final PacketSate remain = null;

        static {
            PacketSate r0 = new PacketSate("none", 0);
            none = r0;
            PacketSate r1 = new PacketSate("remain", 1);
            remain = r1;
            PacketSate r3 = new PacketSate("finish", 2);
            finish = r3;
            PacketSate r5 = new PacketSate("over", 3);
            over = r5;
            $VALUES = new PacketSate[]{r0, r1, r3, r5};
        }

        private PacketSate(String r1, int r2) {
            super(r1, r2);
        }

        public static PacketSate valueOf(String r1) {
            return (PacketSate) Enum.valueOf(PacketSate.class, r1);
        }

        public static PacketSate[] values() {
            return (PacketSate[]) $VALUES.clone();
        }
    }

    public GrabPacketState(String r2) {
        this.b = GrabState.none;
        this.c = PacketSate.none;
        this.a = r2;
    }

    public GrabState a() {
        return this.b;
    }

    public void b(GrabState r1) {
        this.b = r1;
    }

    public void c(PacketSate r1) {
        this.c = r1;
    }
}
