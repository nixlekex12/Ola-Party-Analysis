package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class BuiltinAudioEncoderFactoryFactory implements AudioEncoderFactoryFactory {
    public BuiltinAudioEncoderFactoryFactory() {
    }

    public static native long nativeCreateBuiltinAudioEncoderFactory();

    @Override // org.twebrtc.AudioEncoderFactoryFactory
    public long createNativeAudioEncoderFactory() {
        return nativeCreateBuiltinAudioEncoderFactory();
    }
}
