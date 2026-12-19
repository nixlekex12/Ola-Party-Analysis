package com.yy.appbase.envsetting;

/* JADX INFO: loaded from: classes5.dex */
public final enum EnvSettingType extends Enum<EnvSettingType> {
    private static final /* synthetic */ EnvSettingType[] $VALUES = null;
    public static final EnvSettingType Dev = null;
    public static final EnvSettingType Product = null;
    public static final EnvSettingType Test = null;

    static {
        EnvSettingType r0 = new EnvSettingType("Dev", 0);
        Dev = r0;
        EnvSettingType r1 = new EnvSettingType("Product", 1);
        Product = r1;
        EnvSettingType r3 = new EnvSettingType("Test", 2);
        Test = r3;
        $VALUES = new EnvSettingType[]{r0, r1, r3};
    }

    private EnvSettingType(String r1, int r2) {
        super(r1, r2);
    }

    public static EnvSettingType valueOf(String r1) {
        return (EnvSettingType) Enum.valueOf(EnvSettingType.class, r1);
    }

    public static EnvSettingType[] values() {
        return (EnvSettingType[]) $VALUES.clone();
    }
}
