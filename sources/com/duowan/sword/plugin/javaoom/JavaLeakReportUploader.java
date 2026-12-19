package com.duowan.sword.plugin.javaoom;

import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface JavaLeakReportUploader {

    @Metadata
    public static final enum HprofType extends Enum<HprofType> {
        private static final /* synthetic */ HprofType[] $VALUES = null;
        public static final HprofType ORIGIN = null;
        public static final HprofType STRIPPED = null;

        private static final /* synthetic */ HprofType[] $values() {
            return new HprofType[]{ORIGIN, STRIPPED};
        }

        static {
            ORIGIN = new HprofType("ORIGIN", 0);
            STRIPPED = new HprofType("STRIPPED", 1);
            $VALUES = $values();
        }

        private HprofType(String r1, int r2) {
            super(r1, r2);
        }

        public static HprofType valueOf(String r1) {
            return (HprofType) Enum.valueOf(HprofType.class, r1);
        }

        public static HprofType[] values() {
            return (HprofType[]) $VALUES.clone();
        }
    }

    void a(@Nullable File r1, @Nullable File r2, @NotNull HprofType r3);
}
