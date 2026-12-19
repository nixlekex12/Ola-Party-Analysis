package com.facebook.appevents.cloudbridge;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum SettingsAPIFields extends Enum<SettingsAPIFields> {
    private static final /* synthetic */ SettingsAPIFields[] $VALUES = null;
    public static final SettingsAPIFields ACCESSKEY = null;
    public static final SettingsAPIFields DATASETID = null;
    public static final SettingsAPIFields ENABLED = null;
    public static final SettingsAPIFields URL = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ SettingsAPIFields[] $values() {
        return new SettingsAPIFields[]{URL, ENABLED, DATASETID, ACCESSKEY};
    }

    static {
        URL = new SettingsAPIFields("URL", 0, "endpoint");
        ENABLED = new SettingsAPIFields("ENABLED", 1, "is_enabled");
        DATASETID = new SettingsAPIFields("DATASETID", 2, "dataset_id");
        ACCESSKEY = new SettingsAPIFields("ACCESSKEY", 3, "access_key");
        $VALUES = $values();
    }

    private SettingsAPIFields(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static SettingsAPIFields valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (SettingsAPIFields) Enum.valueOf(SettingsAPIFields.class, r1);
    }

    public static SettingsAPIFields[] values() {
        SettingsAPIFields[] r0 = $VALUES;
        return (SettingsAPIFields[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
