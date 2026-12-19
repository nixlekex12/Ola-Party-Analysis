package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public final class Constant {

    public static final enum AudioCoderType extends Enum<AudioCoderType> {
        private static final /* synthetic */ AudioCoderType[] $VALUES = null;
        public static final AudioCoderType AAC_ELD_CODEC = null;
        public static final AudioCoderType AAC_LC_CODEC = null;
        public static final AudioCoderType AAC_PLUS_CODEC = null;
        public static final AudioCoderType SILK_CODEC = null;
        public static final AudioCoderType SPEEX_CODEC_2 = null;
        public static final AudioCoderType SPEEX_CODEC_4 = null;
        public static final AudioCoderType SPEEX_CODEC_8 = null;
        public static final AudioCoderType WAV_CODEC = null;

        static {
            AudioCoderType r0 = new AudioCoderType("SILK_CODEC", 0);
            SILK_CODEC = r0;
            AudioCoderType r1 = new AudioCoderType("AAC_PLUS_CODEC", 1);
            AAC_PLUS_CODEC = r1;
            AudioCoderType r3 = new AudioCoderType("AAC_ELD_CODEC", 2);
            AAC_ELD_CODEC = r3;
            AudioCoderType r5 = new AudioCoderType("SPEEX_CODEC_8", 3);
            SPEEX_CODEC_8 = r5;
            AudioCoderType r7 = new AudioCoderType("SPEEX_CODEC_4", 4);
            SPEEX_CODEC_4 = r7;
            AudioCoderType r9 = new AudioCoderType("SPEEX_CODEC_2", 5);
            SPEEX_CODEC_2 = r9;
            AudioCoderType r11 = new AudioCoderType("AAC_LC_CODEC", 6);
            AAC_LC_CODEC = r11;
            AudioCoderType r13 = new AudioCoderType("WAV_CODEC", 7);
            WAV_CODEC = r13;
            $VALUES = new AudioCoderType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        }

        private AudioCoderType(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioCoderType valueOf(String r1) {
            return (AudioCoderType) Enum.valueOf(AudioCoderType.class, r1);
        }

        public static AudioCoderType[] values() {
            return (AudioCoderType[]) $VALUES.clone();
        }
    }

    public static final enum AudioDeviceErrorType extends Enum<AudioDeviceErrorType> {
        private static final /* synthetic */ AudioDeviceErrorType[] $VALUES = null;
        public static final AudioDeviceErrorType AudioDeviceCaptureRuntimeError = null;
        public static final AudioDeviceErrorType AudioDeviceInitCaptureErrorMayOnBackGround = null;
        public static final AudioDeviceErrorType AudioDeviceInitCaptureErrorOrNoPermission = null;
        public static final AudioDeviceErrorType AudioDeviceInitCaptureSuccess = null;
        public static final AudioDeviceErrorType AudioDeviceInitRenderError = null;
        public static final AudioDeviceErrorType AudioDeviceInitRenderErrorMayOnBackGround = null;
        public static final AudioDeviceErrorType AudioDeviceInitRenderSuccess = null;
        public static final AudioDeviceErrorType AudioDeviceReleaseCaptureSuccess = null;
        public static final AudioDeviceErrorType AudioDeviceRenderRuntimeError = null;
        public static final AudioDeviceErrorType AudioDeviceStartRenderError = null;
        public static final AudioDeviceErrorType AudioDeviceStartRenderSuccess = null;
        public static final AudioDeviceErrorType AudioDeviceStopRenderSuccess = null;

        static {
            AudioDeviceErrorType r0 = new AudioDeviceErrorType("AudioDeviceInitCaptureSuccess", 0);
            AudioDeviceInitCaptureSuccess = r0;
            AudioDeviceErrorType r1 = new AudioDeviceErrorType("AudioDeviceInitCaptureErrorOrNoPermission", 1);
            AudioDeviceInitCaptureErrorOrNoPermission = r1;
            AudioDeviceErrorType r3 = new AudioDeviceErrorType("AudioDeviceReleaseCaptureSuccess", 2);
            AudioDeviceReleaseCaptureSuccess = r3;
            AudioDeviceErrorType r5 = new AudioDeviceErrorType("AudioDeviceInitCaptureErrorMayOnBackGround", 3);
            AudioDeviceInitCaptureErrorMayOnBackGround = r5;
            AudioDeviceErrorType r7 = new AudioDeviceErrorType("AudioDeviceCaptureRuntimeError", 4);
            AudioDeviceCaptureRuntimeError = r7;
            AudioDeviceErrorType r9 = new AudioDeviceErrorType("AudioDeviceInitRenderSuccess", 5);
            AudioDeviceInitRenderSuccess = r9;
            AudioDeviceErrorType r11 = new AudioDeviceErrorType("AudioDeviceInitRenderError", 6);
            AudioDeviceInitRenderError = r11;
            AudioDeviceErrorType r13 = new AudioDeviceErrorType("AudioDeviceRenderRuntimeError", 7);
            AudioDeviceRenderRuntimeError = r13;
            AudioDeviceErrorType r15 = new AudioDeviceErrorType("AudioDeviceInitRenderErrorMayOnBackGround", 8);
            AudioDeviceInitRenderErrorMayOnBackGround = r15;
            AudioDeviceErrorType r14 = new AudioDeviceErrorType("AudioDeviceStartRenderSuccess", 9);
            AudioDeviceStartRenderSuccess = r14;
            AudioDeviceErrorType r12 = new AudioDeviceErrorType("AudioDeviceStopRenderSuccess", 10);
            AudioDeviceStopRenderSuccess = r12;
            AudioDeviceErrorType r10 = new AudioDeviceErrorType("AudioDeviceStartRenderError", 11);
            AudioDeviceStartRenderError = r10;
            $VALUES = new AudioDeviceErrorType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
        }

        private AudioDeviceErrorType(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioDeviceErrorType valueOf(String r1) {
            return (AudioDeviceErrorType) Enum.valueOf(AudioDeviceErrorType.class, r1);
        }

        public static AudioDeviceErrorType[] values() {
            return (AudioDeviceErrorType[]) $VALUES.clone();
        }
    }

    public static final enum AudioEngineMode extends Enum<AudioEngineMode> {
        private static final /* synthetic */ AudioEngineMode[] $VALUES = null;
        public static final AudioEngineMode Broadcast = null;
        public static final AudioEngineMode Common = null;
        public static final AudioEngineMode HDVOIP = null;
        public static final AudioEngineMode KaraokeOffLine = null;
        public static final AudioEngineMode SpeechMsg = null;
        public static final AudioEngineMode Voip = null;

        static {
            AudioEngineMode r0 = new AudioEngineMode("Voip", 0);
            Voip = r0;
            AudioEngineMode r1 = new AudioEngineMode("Common", 1);
            Common = r1;
            AudioEngineMode r3 = new AudioEngineMode("SpeechMsg", 2);
            SpeechMsg = r3;
            AudioEngineMode r5 = new AudioEngineMode("Broadcast", 3);
            Broadcast = r5;
            AudioEngineMode r7 = new AudioEngineMode("HDVOIP", 4);
            HDVOIP = r7;
            AudioEngineMode r9 = new AudioEngineMode("KaraokeOffLine", 5);
            KaraokeOffLine = r9;
            $VALUES = new AudioEngineMode[]{r0, r1, r3, r5, r7, r9};
        }

        private AudioEngineMode(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioEngineMode valueOf(String r1) {
            return (AudioEngineMode) Enum.valueOf(AudioEngineMode.class, r1);
        }

        public static AudioEngineMode[] values() {
            return (AudioEngineMode[]) $VALUES.clone();
        }
    }

    public static final enum AudioSaverMode extends Enum<AudioSaverMode> {
        private static final /* synthetic */ AudioSaverMode[] $VALUES = null;
        public static final AudioSaverMode AudioSaverBoth = null;
        public static final AudioSaverMode AudioSaverOnlyCapture = null;
        public static final AudioSaverMode AudioSaverOnlyRender = null;

        static {
            AudioSaverMode r0 = new AudioSaverMode("AudioSaverOnlyCapture", 0);
            AudioSaverOnlyCapture = r0;
            AudioSaverMode r1 = new AudioSaverMode("AudioSaverOnlyRender", 1);
            AudioSaverOnlyRender = r1;
            AudioSaverMode r3 = new AudioSaverMode("AudioSaverBoth", 2);
            AudioSaverBoth = r3;
            $VALUES = new AudioSaverMode[]{r0, r1, r3};
        }

        private AudioSaverMode(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioSaverMode valueOf(String r1) {
            return (AudioSaverMode) Enum.valueOf(AudioSaverMode.class, r1);
        }

        public static AudioSaverMode[] values() {
            return (AudioSaverMode[]) $VALUES.clone();
        }
    }

    public static final enum AudioSaverWriteFileMode extends Enum<AudioSaverWriteFileMode> {
        private static final /* synthetic */ AudioSaverWriteFileMode[] $VALUES = null;
        public static final AudioSaverWriteFileMode AudioSaverFileAppend = null;
        public static final AudioSaverWriteFileMode AudioSaverFileOverride = null;

        static {
            AudioSaverWriteFileMode r0 = new AudioSaverWriteFileMode("AudioSaverFileAppend", 0);
            AudioSaverFileAppend = r0;
            AudioSaverWriteFileMode r1 = new AudioSaverWriteFileMode("AudioSaverFileOverride", 1);
            AudioSaverFileOverride = r1;
            $VALUES = new AudioSaverWriteFileMode[]{r0, r1};
        }

        private AudioSaverWriteFileMode(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioSaverWriteFileMode valueOf(String r1) {
            return (AudioSaverWriteFileMode) Enum.valueOf(AudioSaverWriteFileMode.class, r1);
        }

        public static AudioSaverWriteFileMode[] values() {
            return (AudioSaverWriteFileMode[]) $VALUES.clone();
        }
    }

    public static final enum AudioSourceType extends Enum<AudioSourceType> {
        private static final /* synthetic */ AudioSourceType[] $VALUES = null;
        public static final AudioSourceType AudioSourceTypeMic = null;
        public static final AudioSourceType AudioSourceTypeMix = null;
        public static final AudioSourceType AudioSourceTypeOuterPCM = null;

        static {
            AudioSourceType r0 = new AudioSourceType("AudioSourceTypeMic", 0);
            AudioSourceTypeMic = r0;
            AudioSourceType r1 = new AudioSourceType("AudioSourceTypeOuterPCM", 1);
            AudioSourceTypeOuterPCM = r1;
            AudioSourceType r3 = new AudioSourceType("AudioSourceTypeMix", 2);
            AudioSourceTypeMix = r3;
            $VALUES = new AudioSourceType[]{r0, r1, r3};
        }

        private AudioSourceType(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioSourceType valueOf(String r1) {
            return (AudioSourceType) Enum.valueOf(AudioSourceType.class, r1);
        }

        public static AudioSourceType[] values() {
            return (AudioSourceType[]) $VALUES.clone();
        }
    }

    public static final enum DenoiseModuleType extends Enum<DenoiseModuleType> {
        private static final /* synthetic */ DenoiseModuleType[] $VALUES = null;
        public static final DenoiseModuleType AecImproveNsType = null;
        public static final DenoiseModuleType SpeexNsType = null;
        public static final DenoiseModuleType WebrtcNsType = null;

        static {
            DenoiseModuleType r0 = new DenoiseModuleType("AecImproveNsType", 0);
            AecImproveNsType = r0;
            DenoiseModuleType r1 = new DenoiseModuleType("SpeexNsType", 1);
            SpeexNsType = r1;
            DenoiseModuleType r3 = new DenoiseModuleType("WebrtcNsType", 2);
            WebrtcNsType = r3;
            $VALUES = new DenoiseModuleType[]{r0, r1, r3};
        }

        private DenoiseModuleType(String r1, int r2) {
            super(r1, r2);
        }

        public static DenoiseModuleType valueOf(String r1) {
            return (DenoiseModuleType) Enum.valueOf(DenoiseModuleType.class, r1);
        }

        public static DenoiseModuleType[] values() {
            return (DenoiseModuleType[]) $VALUES.clone();
        }
    }

    public static final enum EncoderType extends Enum<EncoderType> {
        private static final /* synthetic */ EncoderType[] $VALUES = null;
        public static final EncoderType EAAC_PLUS = null;
        public static final EncoderType LC_AAC = null;
        public static final EncoderType OPUS_16KHZ = null;
        public static final EncoderType OPUS_48KHZ = null;
        public static final EncoderType OPUS_COMMON = null;
        public static final EncoderType SILK = null;

        static {
            EncoderType r0 = new EncoderType("SILK", 0);
            SILK = r0;
            EncoderType r1 = new EncoderType("LC_AAC", 1);
            LC_AAC = r1;
            EncoderType r3 = new EncoderType("EAAC_PLUS", 2);
            EAAC_PLUS = r3;
            EncoderType r5 = new EncoderType("OPUS_COMMON", 3);
            OPUS_COMMON = r5;
            EncoderType r7 = new EncoderType("OPUS_16KHZ", 4);
            OPUS_16KHZ = r7;
            EncoderType r9 = new EncoderType("OPUS_48KHZ", 5);
            OPUS_48KHZ = r9;
            $VALUES = new EncoderType[]{r0, r1, r3, r5, r7, r9};
        }

        private EncoderType(String r1, int r2) {
            super(r1, r2);
        }

        public static EncoderType valueOf(String r1) {
            return (EncoderType) Enum.valueOf(EncoderType.class, r1);
        }

        public static EncoderType[] values() {
            return (EncoderType[]) $VALUES.clone();
        }
    }

    public static final enum ReverbMode extends Enum<ReverbMode> {
        private static final /* synthetic */ ReverbMode[] $VALUES = null;
        public static final ReverbMode ReverbDance = null;
        public static final ReverbMode ReverbKTV = null;
        public static final ReverbMode ReverbNone = null;
        public static final ReverbMode ReverbPopular = null;
        public static final ReverbMode ReverbRNB = null;

        static {
            ReverbMode r0 = new ReverbMode("ReverbNone", 0);
            ReverbNone = r0;
            ReverbMode r1 = new ReverbMode("ReverbPopular", 1);
            ReverbPopular = r1;
            ReverbMode r3 = new ReverbMode("ReverbRNB", 2);
            ReverbRNB = r3;
            ReverbMode r5 = new ReverbMode("ReverbDance", 3);
            ReverbDance = r5;
            ReverbMode r7 = new ReverbMode("ReverbKTV", 4);
            ReverbKTV = r7;
            $VALUES = new ReverbMode[]{r0, r1, r3, r5, r7};
        }

        private ReverbMode(String r1, int r2) {
            super(r1, r2);
        }

        public static ReverbMode valueOf(String r1) {
            return (ReverbMode) Enum.valueOf(ReverbMode.class, r1);
        }

        public static ReverbMode[] values() {
            return (ReverbMode[]) $VALUES.clone();
        }
    }

    public static final enum VoiceBeautifyMode extends Enum<VoiceBeautifyMode> {
        private static final /* synthetic */ VoiceBeautifyMode[] $VALUES = null;
        public static final VoiceBeautifyMode VoiceBrightness = null;
        public static final VoiceBeautifyMode VoiceClearness = null;
        public static final VoiceBeautifyMode VoiceSoft = null;
        public static final VoiceBeautifyMode VoiceSweet = null;
        public static final VoiceBeautifyMode VoiceVigorous = null;
        public static final VoiceBeautifyMode VoiceWarm = null;

        static {
            VoiceBeautifyMode r0 = new VoiceBeautifyMode("VoiceSoft", 0);
            VoiceSoft = r0;
            VoiceBeautifyMode r1 = new VoiceBeautifyMode("VoiceClearness", 1);
            VoiceClearness = r1;
            VoiceBeautifyMode r3 = new VoiceBeautifyMode("VoiceWarm", 2);
            VoiceWarm = r3;
            VoiceBeautifyMode r5 = new VoiceBeautifyMode("VoiceSweet", 3);
            VoiceSweet = r5;
            VoiceBeautifyMode r7 = new VoiceBeautifyMode("VoiceBrightness", 4);
            VoiceBrightness = r7;
            VoiceBeautifyMode r9 = new VoiceBeautifyMode("VoiceVigorous", 5);
            VoiceVigorous = r9;
            $VALUES = new VoiceBeautifyMode[]{r0, r1, r3, r5, r7, r9};
        }

        private VoiceBeautifyMode(String r1, int r2) {
            super(r1, r2);
        }

        public static VoiceBeautifyMode valueOf(String r1) {
            return (VoiceBeautifyMode) Enum.valueOf(VoiceBeautifyMode.class, r1);
        }

        public static VoiceBeautifyMode[] values() {
            return (VoiceBeautifyMode[]) $VALUES.clone();
        }
    }

    public static final enum VoiceChangerMode extends Enum<VoiceChangerMode> {
        private static final /* synthetic */ VoiceChangerMode[] $VALUES = null;
        public static final VoiceChangerMode VeoBadBoy = null;
        public static final VoiceChangerMode VeoCold = null;
        public static final VoiceChangerMode VeoDieFat = null;
        public static final VoiceChangerMode VeoEthereal = null;
        public static final VoiceChangerMode VeoFemale2Male = null;
        public static final VoiceChangerMode VeoHeavyMechinery = null;
        public static final VoiceChangerMode VeoHeavyMetal = null;
        public static final VoiceChangerMode VeoHollow = null;
        public static final VoiceChangerMode VeoLorie = null;
        public static final VoiceChangerMode VeoLuBan = null;
        public static final VoiceChangerMode VeoMrBig = null;
        public static final VoiceChangerMode VeoNone = null;
        public static final VoiceChangerMode VeoPowerCurrent = null;
        public static final VoiceChangerMode VeoThriller = null;
        public static final VoiceChangerMode VeoTractor = null;
        public static final VoiceChangerMode VeoTrappedBeast = null;
        public static final VoiceChangerMode VeoUncle = null;
        public static final VoiceChangerMode VeoWarCraft = null;

        static {
            VoiceChangerMode r0 = new VoiceChangerMode("VeoNone", 0);
            VeoNone = r0;
            VoiceChangerMode r1 = new VoiceChangerMode("VeoEthereal", 1);
            VeoEthereal = r1;
            VoiceChangerMode r3 = new VoiceChangerMode("VeoThriller", 2);
            VeoThriller = r3;
            VoiceChangerMode r5 = new VoiceChangerMode("VeoLuBan", 3);
            VeoLuBan = r5;
            VoiceChangerMode r7 = new VoiceChangerMode("VeoLorie", 4);
            VeoLorie = r7;
            VoiceChangerMode r9 = new VoiceChangerMode("VeoUncle", 5);
            VeoUncle = r9;
            VoiceChangerMode r11 = new VoiceChangerMode("VeoDieFat", 6);
            VeoDieFat = r11;
            VoiceChangerMode r13 = new VoiceChangerMode("VeoBadBoy", 7);
            VeoBadBoy = r13;
            VoiceChangerMode r15 = new VoiceChangerMode("VeoWarCraft", 8);
            VeoWarCraft = r15;
            VoiceChangerMode r14 = new VoiceChangerMode("VeoHeavyMetal", 9);
            VeoHeavyMetal = r14;
            VoiceChangerMode r12 = new VoiceChangerMode("VeoCold", 10);
            VeoCold = r12;
            VoiceChangerMode r10 = new VoiceChangerMode("VeoHeavyMechinery", 11);
            VeoHeavyMechinery = r10;
            VoiceChangerMode r8 = new VoiceChangerMode("VeoTrappedBeast", 12);
            VeoTrappedBeast = r8;
            VoiceChangerMode r6 = new VoiceChangerMode("VeoPowerCurrent", 13);
            VeoPowerCurrent = r6;
            VoiceChangerMode r4 = new VoiceChangerMode("VeoMrBig", 14);
            VeoMrBig = r4;
            VoiceChangerMode r2 = new VoiceChangerMode("VeoTractor", 15);
            VeoTractor = r2;
            VoiceChangerMode r16 = new VoiceChangerMode("VeoFemale2Male", 16);
            VeoFemale2Male = r16;
            VoiceChangerMode r17 = new VoiceChangerMode("VeoHollow", 17);
            VeoHollow = r17;
            $VALUES = new VoiceChangerMode[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17};
        }

        private VoiceChangerMode(String r1, int r2) {
            super(r1, r2);
        }

        public static VoiceChangerMode valueOf(String r1) {
            return (VoiceChangerMode) Enum.valueOf(VoiceChangerMode.class, r1);
        }

        public static VoiceChangerMode[] values() {
            return (VoiceChangerMode[]) $VALUES.clone();
        }
    }

    public Constant() {
    }
}
