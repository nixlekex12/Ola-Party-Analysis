package com.ycloud.mediafilters;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface FrameConsumer {
    int getHeight();

    int getRotation();

    int getWidth();

    void onFeeding(int r1, long r2, int r4, int r5);

    void onFeeding(ByteBuffer r1, long r2, int r4, int r5);

    void setHeight(int r1);

    void setWidth(int r1);
}
