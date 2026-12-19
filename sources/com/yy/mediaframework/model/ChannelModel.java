package com.yy.mediaframework.model;

/* JADX INFO: loaded from: classes9.dex */
public class ChannelModel {
    public int channelId;
    public int channelType;
    public int fillMode;
    public Rect location;

    public class Rect {
        public int bottom;
        public int left;
        public int right;
        final /* synthetic */ ChannelModel this$0;
        public int top;

        public Rect(ChannelModel r1, int r2, int r3, int r4, int r5) {
            this.this$0 = r1;
            this.left = r2;
            this.top = r3;
            this.right = r4;
            this.bottom = r5;
        }
    }

    public ChannelModel() {
    }
}
