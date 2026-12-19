package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum VoiceGameMode extends Enum<VoiceGameMode> implements WireEnum {
    private static final /* synthetic */ VoiceGameMode[] $VALUES = null;
    public static final ProtoAdapter<VoiceGameMode> ADAPTER = null;
    public static final VoiceGameMode EVGM_BulletScreenCloud = null;
    public static final VoiceGameMode EVGM_NONE = null;
    public static final VoiceGameMode UNRECOGNIZED = null;
    private final int value;

    static {
        VoiceGameMode r0 = new VoiceGameMode("EVGM_NONE", 0, 0);
        EVGM_NONE = r0;
        VoiceGameMode r1 = new VoiceGameMode("EVGM_BulletScreenCloud", 1, 1);
        EVGM_BulletScreenCloud = r1;
        VoiceGameMode r3 = new VoiceGameMode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new VoiceGameMode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(VoiceGameMode.class);
    }

    private VoiceGameMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static VoiceGameMode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EVGM_BulletScreenCloud;
    L10:
        return EVGM_NONE;
    }

    public static VoiceGameMode valueOf(String r1) {
        return (VoiceGameMode) Enum.valueOf(VoiceGameMode.class, r1);
    }

    public static VoiceGameMode[] values() {
        return (VoiceGameMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
