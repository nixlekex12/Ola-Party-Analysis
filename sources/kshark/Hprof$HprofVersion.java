package kshark;

import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@Metadata
public final enum Hprof$HprofVersion extends Enum<Hprof$HprofVersion> {
    private static final /* synthetic */ Hprof$HprofVersion[] $VALUES = null;
    public static final Hprof$HprofVersion ANDROID = null;
    public static final Hprof$HprofVersion JDK1_2_BETA3 = null;
    public static final Hprof$HprofVersion JDK1_2_BETA4 = null;
    public static final Hprof$HprofVersion JDK_6 = null;

    private static final /* synthetic */ Hprof$HprofVersion[] $values() {
        return new Hprof$HprofVersion[]{JDK1_2_BETA3, JDK1_2_BETA4, JDK_6, ANDROID};
    }

    static {
        JDK1_2_BETA3 = new Hprof$HprofVersion("JDK1_2_BETA3", 0);
        JDK1_2_BETA4 = new Hprof$HprofVersion("JDK1_2_BETA4", 1);
        JDK_6 = new Hprof$HprofVersion("JDK_6", 2);
        ANDROID = new Hprof$HprofVersion("ANDROID", 3);
        $VALUES = $values();
    }

    private Hprof$HprofVersion(String r1, int r2) {
        super(r1, r2);
    }

    public static Hprof$HprofVersion valueOf(String r1) {
        return (Hprof$HprofVersion) Enum.valueOf(Hprof$HprofVersion.class, r1);
    }

    public static Hprof$HprofVersion[] values() {
        return (Hprof$HprofVersion[]) $VALUES.clone();
    }

    @NotNull
    public final String getVersionString() {
        return HprofVersion.valueOf(name()).getVersionString();
    }
}
