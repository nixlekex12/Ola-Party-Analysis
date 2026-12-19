package com.yy.hiyo.voice.base.channelvoice;

/* JADX INFO: loaded from: classes9.dex */
public interface IKtvLiveServiceExtend extends com.hgrouter.service.b {

    public static final enum VoiceType extends Enum<VoiceType> {
        private static final /* synthetic */ VoiceType[] $VALUES = null;
        public static final VoiceType AGORA = null;
        public static final VoiceType YYVOICE = null;
        public long mSceneId;
        public String mSessionId;

        static {
            VoiceType r0 = new VoiceType("AGORA", 0);
            AGORA = r0;
            VoiceType r1 = new VoiceType("YYVOICE", 1);
            YYVOICE = r1;
            $VALUES = new VoiceType[]{r0, r1};
        }

        private VoiceType(String r1, int r2) {
            super(r1, r2);
        }

        public static VoiceType valueOf(String r1) {
            return (VoiceType) Enum.valueOf(VoiceType.class, r1);
        }

        public static VoiceType[] values() {
            return (VoiceType[]) $VALUES.clone();
        }

        public void setSceneId(long r1) {
            this.mSceneId = r1;
        }

        public void setSessionId(String r1) {
            this.mSessionId = r1;
        }
    }
}
