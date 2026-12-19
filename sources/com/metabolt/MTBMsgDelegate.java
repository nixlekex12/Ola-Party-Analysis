package com.metabolt;

/* JADX INFO: loaded from: classes4.dex */
public class MTBMsgDelegate {

    public static class MTBMsgType {
        public MTBMsgType() {
        }
    }

    public interface MTBReceiver {
        void onRecvMsgAsync(int r1, int r2, String r3);

        String onRecvMsgSync(int r1, int r2, String r3);
    }

    public interface MTBSender {
        void sendMsgAsync(int r1, int r2, String r3);

        String sendMsgSync(int r1, int r2, String r3);
    }

    public MTBMsgDelegate() {
    }
}
