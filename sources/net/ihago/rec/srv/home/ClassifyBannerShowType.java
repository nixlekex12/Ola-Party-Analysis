package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ClassifyBannerShowType extends Enum<ClassifyBannerShowType> implements WireEnum {
    private static final /* synthetic */ ClassifyBannerShowType[] $VALUES = null;
    public static final ProtoAdapter<ClassifyBannerShowType> ADAPTER = null;
    public static final ClassifyBannerShowType GameShowType = null;
    public static final ClassifyBannerShowType H5ShowType = null;
    public static final ClassifyBannerShowType NoneShowType = null;
    public static final ClassifyBannerShowType UNRECOGNIZED = null;
    private final int value;

    static {
        ClassifyBannerShowType r0 = new ClassifyBannerShowType("NoneShowType", 0, 0);
        NoneShowType = r0;
        ClassifyBannerShowType r1 = new ClassifyBannerShowType("GameShowType", 1, 1);
        GameShowType = r1;
        ClassifyBannerShowType r3 = new ClassifyBannerShowType("H5ShowType", 2, 2);
        H5ShowType = r3;
        ClassifyBannerShowType r5 = new ClassifyBannerShowType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ClassifyBannerShowType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ClassifyBannerShowType.class);
    }

    private ClassifyBannerShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ClassifyBannerShowType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return H5ShowType;
    L12:
        return GameShowType;
    L14:
        return NoneShowType;
    }

    public static ClassifyBannerShowType valueOf(String r1) {
        return (ClassifyBannerShowType) Enum.valueOf(ClassifyBannerShowType.class, r1);
    }

    public static ClassifyBannerShowType[] values() {
        return (ClassifyBannerShowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
