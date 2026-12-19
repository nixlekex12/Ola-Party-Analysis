package com.facebook.share.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ShareStoryFeature extends Enum<ShareStoryFeature> implements com.facebook.internal.f {
    private static final /* synthetic */ ShareStoryFeature[] $VALUES = null;
    public static final ShareStoryFeature SHARE_STORY_ASSET = null;
    private final int minVersion;

    private static final /* synthetic */ ShareStoryFeature[] $values() {
        return new ShareStoryFeature[]{SHARE_STORY_ASSET};
    }

    static {
        SHARE_STORY_ASSET = new ShareStoryFeature("SHARE_STORY_ASSET", 0, 20170417);
        $VALUES = $values();
    }

    private ShareStoryFeature(String r1, int r2, int r3) {
        super(r1, r2);
        this.minVersion = r3;
    }

    public static ShareStoryFeature valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (ShareStoryFeature) Enum.valueOf(ShareStoryFeature.class, r1);
    }

    public static ShareStoryFeature[] values() {
        ShareStoryFeature[] r0 = $VALUES;
        return (ShareStoryFeature[]) Arrays.copyOf(r0, r0.length);
    }

    @Override // com.facebook.internal.f
    @NotNull
    public String getAction() {
        return "com.facebook.platform.action.request.SHARE_STORY";
    }

    @Override // com.facebook.internal.f
    public int getMinVersion() {
        return this.minVersion;
    }
}
