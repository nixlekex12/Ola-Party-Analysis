package com.facebook.login;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum DefaultAudience extends Enum<DefaultAudience> {
    private static final /* synthetic */ DefaultAudience[] $VALUES = null;
    public static final DefaultAudience EVERYONE = null;
    public static final DefaultAudience FRIENDS = null;
    public static final DefaultAudience NONE = null;
    public static final DefaultAudience ONLY_ME = null;

    @Nullable
    private final String nativeProtocolAudience;

    private static final /* synthetic */ DefaultAudience[] $values() {
        return new DefaultAudience[]{NONE, ONLY_ME, FRIENDS, EVERYONE};
    }

    static {
        NONE = new DefaultAudience("NONE", 0, null);
        ONLY_ME = new DefaultAudience("ONLY_ME", 1, "only_me");
        FRIENDS = new DefaultAudience("FRIENDS", 2, "friends");
        EVERYONE = new DefaultAudience("EVERYONE", 3, "everyone");
        $VALUES = $values();
    }

    private DefaultAudience(String r1, int r2, String r3) {
        super(r1, r2);
        this.nativeProtocolAudience = r3;
    }

    public static DefaultAudience valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (DefaultAudience) Enum.valueOf(DefaultAudience.class, r1);
    }

    public static DefaultAudience[] values() {
        DefaultAudience[] r0 = $VALUES;
        return (DefaultAudience[]) Arrays.copyOf(r0, r0.length);
    }

    @Nullable
    public final String getNativeProtocolAudience() {
        return this.nativeProtocolAudience;
    }
}
