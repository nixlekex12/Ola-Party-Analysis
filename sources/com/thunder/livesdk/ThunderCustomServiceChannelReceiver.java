package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public interface ThunderCustomServiceChannelReceiver {

    public static final class ThunderCustomServiceChannelConnState {
        public ThunderCustomServiceChannelConnState() {
        }
    }

    void onChannelConnectionChanged(int r1);

    void onChannelReceiveMsg(byte[] r1, String r2, String r3);
}
