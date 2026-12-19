package com.yy.im.protocol;

import android.content.SharedPreferences;
import com.yy.base.g;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes9.dex */
public final enum MsgProtocolSwitch extends Enum<MsgProtocolSwitch> {
    private static final /* synthetic */ MsgProtocolSwitch[] $VALUES = null;
    public static final MsgProtocolSwitch INSTANCE = null;
    private boolean hasFetch;
    private boolean mIsSwitch;

    protected static final enum CIMStorage extends Enum<CIMStorage> {
        private static final /* synthetic */ CIMStorage[] $VALUES = null;
        public static final CIMStorage INSTANCE = null;
        private static SharedPreferences sPrefStorage;

        static {
            CIMStorage r0 = new CIMStorage("INSTANCE", 0);
            INSTANCE = r0;
            $VALUES = new CIMStorage[]{r0};
            sPrefStorage = null;
        }

        private CIMStorage(String r1, int r2) {
            super(r1, r2);
        }

        public static CIMStorage valueOf(String r1) {
            return (CIMStorage) Enum.valueOf(CIMStorage.class, r1);
        }

        public static CIMStorage[] values() {
            return (CIMStorage[]) $VALUES.clone();
        }

        public boolean load(long r2) {
            SharedPreferences r3 = g.b.getSharedPreferences(String.format("im_adapter_%d", new Object[]{Long.valueOf(r2)}), 0);
            sPrefStorage = r3;
            return r3.getBoolean("cim_switch", false);
        }

        public void storeSwitch(boolean r3) {
            SharedPreferences r0 = sPrefStorage;
            if (r0 != null) goto L6;
            m.d("[Hago-CIM]", "Missing cim adapter user context", new Object[0]);
            return;
        L6:
            SharedPreferences.Editor r1 = r0.edit();
            r1.putBoolean("cim_switch", r3);
            r1.apply();
        }
    }

    static {
        MsgProtocolSwitch r0 = new MsgProtocolSwitch("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new MsgProtocolSwitch[]{r0};
    }

    private MsgProtocolSwitch(String r1, int r2) {
        super(r1, r2);
        this.mIsSwitch = true;
    }

    public static MsgProtocolSwitch valueOf(String r1) {
        return (MsgProtocolSwitch) Enum.valueOf(MsgProtocolSwitch.class, r1);
    }

    public static MsgProtocolSwitch[] values() {
        return (MsgProtocolSwitch[]) $VALUES.clone();
    }

    public boolean hasFetch() {
        return this.hasFetch;
    }

    public boolean isSwitch() {
        return this.mIsSwitch;
    }

    public boolean loadSwitch(long r3) {
        this.mIsSwitch = CIMStorage.INSTANCE.load(r3);
        StringBuilder r0 = new StringBuilder();
        r0.append("load is switch to cim:");
        if (this.mIsSwitch == false) goto L5;
        String r1 = "true";
    L6:
        r0.append(r1);
        r0.append(" for uid:");
        r0.append(r3);
        m.l("[Hago-CIM]", r0.toString(), new Object[0]);
        return this.mIsSwitch;
    L5:
        r1 = "false";
        goto L6
    }

    public void setIsSwitch(boolean r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("set is switch to cim:");
        if (r4 == false) goto L5;
        String r1 = "true";
    L6:
        r0.append(r1);
        m.l("[Hago-CIM]", r0.toString(), new Object[0]);
        this.mIsSwitch = r4;
        this.hasFetch = true;
        CIMStorage.INSTANCE.storeSwitch(r4);
        return;
    L5:
        r1 = "false";
        goto L6
    }
}
