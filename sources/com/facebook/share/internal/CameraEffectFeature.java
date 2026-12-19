package com.facebook.share.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum CameraEffectFeature extends Enum<CameraEffectFeature> implements com.facebook.internal.f {
    private static final /* synthetic */ CameraEffectFeature[] $VALUES = null;
    public static final CameraEffectFeature SHARE_CAMERA_EFFECT = null;
    private final int minVersion;

    private static final /* synthetic */ CameraEffectFeature[] $values() {
        return new CameraEffectFeature[]{SHARE_CAMERA_EFFECT};
    }

    static {
        SHARE_CAMERA_EFFECT = new CameraEffectFeature("SHARE_CAMERA_EFFECT", 0, 20170417);
        $VALUES = $values();
    }

    private CameraEffectFeature(String r1, int r2, int r3) {
        super(r1, r2);
        this.minVersion = r3;
    }

    public static CameraEffectFeature valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (CameraEffectFeature) Enum.valueOf(CameraEffectFeature.class, r1);
    }

    public static CameraEffectFeature[] values() {
        CameraEffectFeature[] r0 = $VALUES;
        return (CameraEffectFeature[]) Arrays.copyOf(r0, r0.length);
    }

    @Override // com.facebook.internal.f
    @NotNull
    public String getAction() {
        return "com.facebook.platform.action.request.CAMERA_EFFECT";
    }

    @Override // com.facebook.internal.f
    public int getMinVersion() {
        return this.minVersion;
    }
}
