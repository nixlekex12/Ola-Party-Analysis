package com.yy.hiidostatis.config;

/* JADX INFO: loaded from: classes5.dex */
public final enum ABNameDefine extends Enum<ABNameDefine> {
    private static final /* synthetic */ ABNameDefine[] $VALUES = null;
    public static final ABNameDefine GSLB = null;
    public static final ABNameDefine NEW_SEND_MODULE = null;
    public static final ABNameDefine VERIFY_RETURN = null;
    private int defaultValue;
    private String name;

    static {
        ABNameDefine r0 = new ABNameDefine("GSLB", 0, "gslb", 1);
        GSLB = r0;
        ABNameDefine r1 = new ABNameDefine("VERIFY_RETURN", 1, "verifyreturn", 1);
        VERIFY_RETURN = r1;
        ABNameDefine r3 = new ABNameDefine("NEW_SEND_MODULE", 2, "newsendmodule", 1);
        NEW_SEND_MODULE = r3;
        $VALUES = new ABNameDefine[]{r0, r1, r3};
    }

    private ABNameDefine(String r1, int r2, String r3, int r4) {
        super(r1, r2);
        this.name = r3;
        this.defaultValue = r4;
    }

    public static ABNameDefine valueOf(String r1) {
        return (ABNameDefine) Enum.valueOf(ABNameDefine.class, r1);
    }

    public static ABNameDefine[] values() {
        return (ABNameDefine[]) $VALUES.clone();
    }

    public int getDefaultValue() {
        return this.defaultValue;
    }

    public String getName() {
        return this.name;
    }

    public void setDefaultValue(int r1) {
        this.defaultValue = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }
}
