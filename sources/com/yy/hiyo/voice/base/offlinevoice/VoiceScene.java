package com.yy.hiyo.voice.base.offlinevoice;

/* JADX INFO: loaded from: classes9.dex */
public final enum VoiceScene extends Enum<VoiceScene> {
    private static final /* synthetic */ VoiceScene[] $VALUES = null;
    public static final VoiceScene CHANNEL = null;
    public static final VoiceScene IM = null;

    private static final /* synthetic */ VoiceScene[] $values() {
        return new VoiceScene[]{IM, CHANNEL};
    }

    static {
        IM = new VoiceScene("IM", 0);
        CHANNEL = new VoiceScene("CHANNEL", 1);
        $VALUES = $values();
    }

    private VoiceScene(String r1, int r2) {
        super(r1, r2);
    }

    public static VoiceScene valueOf(String r1) {
        return (VoiceScene) Enum.valueOf(VoiceScene.class, r1);
    }

    public static VoiceScene[] values() {
        return (VoiceScene[]) $VALUES.clone();
    }
}
