package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderCustomServiceChannelReceiverImpl implements ThunderCustomServiceChannelReceiver {
    public ThunderCustomServiceChannelReceiverImpl() {
    }

    private native void onCustomServiceChannelConnChanged(int r1);

    private native void onCustomServiceChannelReceiveMsg(byte[] r1, String r2, String r3);

    @Override // com.thunder.livesdk.ThunderCustomServiceChannelReceiver
    public void onChannelConnectionChanged(int r1) {
        onCustomServiceChannelConnChanged(r1);
    }

    @Override // com.thunder.livesdk.ThunderCustomServiceChannelReceiver
    public void onChannelReceiveMsg(byte[] r1, String r2, String r3) {
        onCustomServiceChannelReceiveMsg(r1, r2, r3);
    }
}
