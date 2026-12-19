package kshark;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum HprofVersion extends Enum<HprofVersion> {
    private static final /* synthetic */ HprofVersion[] $VALUES = null;
    public static final HprofVersion ANDROID = null;
    public static final HprofVersion JDK1_2_BETA3 = null;
    public static final HprofVersion JDK1_2_BETA4 = null;
    public static final HprofVersion JDK_6 = null;

    @NotNull
    private final String versionString;

    private static final /* synthetic */ HprofVersion[] $values() {
        return new HprofVersion[]{JDK1_2_BETA3, JDK1_2_BETA4, JDK_6, ANDROID};
    }

    static {
        JDK1_2_BETA3 = new HprofVersion("JDK1_2_BETA3", 0, "JAVA PROFILE 1.0");
        JDK1_2_BETA4 = new HprofVersion("JDK1_2_BETA4", 1, "JAVA PROFILE 1.0.1");
        JDK_6 = new HprofVersion("JDK_6", 2, "JAVA PROFILE 1.0.2");
        ANDROID = new HprofVersion("ANDROID", 3, "JAVA PROFILE 1.0.3");
        $VALUES = $values();
    }

    private HprofVersion(String r1, int r2, String r3) {
        super(r1, r2);
        this.versionString = r3;
    }

    public static HprofVersion valueOf(String r1) {
        return (HprofVersion) Enum.valueOf(HprofVersion.class, r1);
    }

    public static HprofVersion[] values() {
        return (HprofVersion[]) $VALUES.clone();
    }

    @NotNull
    public final String getVersionString() {
        return this.versionString;
    }
}
