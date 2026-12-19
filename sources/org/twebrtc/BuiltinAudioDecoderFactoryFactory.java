package org.twebrtc;

/* JADX INFO: loaded from: classes12.dex */
public class BuiltinAudioDecoderFactoryFactory implements AudioDecoderFactoryFactory {
    public BuiltinAudioDecoderFactoryFactory() {
    }

    public static native long nativeCreateBuiltinAudioDecoderFactory();

    @Override // org.twebrtc.AudioDecoderFactoryFactory
    public long createNativeAudioDecoderFactory() {
        return nativeCreateBuiltinAudioDecoderFactory();
    }
}
