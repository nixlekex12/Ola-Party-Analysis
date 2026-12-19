package com.iab.omid.library.bytedance2.adsession;

/* JADX INFO: loaded from: classes4.dex */
public final enum DeviceCategory extends Enum<DeviceCategory> {
    private static final /* synthetic */ DeviceCategory[] $VALUES = null;
    public static final DeviceCategory CTV = null;
    public static final DeviceCategory MOBILE = null;
    public static final DeviceCategory OTHER = null;
    private final String deviceCategory;

    static {
        DeviceCategory r0 = new DeviceCategory("CTV", 0, "ctv");
        CTV = r0;
        DeviceCategory r1 = new DeviceCategory("MOBILE", 1, "mobile");
        MOBILE = r1;
        DeviceCategory r3 = new DeviceCategory("OTHER", 2, "other");
        OTHER = r3;
        $VALUES = new DeviceCategory[]{r0, r1, r3};
    }

    private DeviceCategory(String r1, int r2, String r3) {
        super(r1, r2);
        this.deviceCategory = r3;
    }

    public static DeviceCategory valueOf(String r1) {
        return (DeviceCategory) Enum.valueOf(DeviceCategory.class, r1);
    }

    public static DeviceCategory[] values() {
        return (DeviceCategory[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.deviceCategory;
    }
}
