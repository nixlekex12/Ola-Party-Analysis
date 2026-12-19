package com.yy.videoplayer.decoder;

import com.yy.videoplayer.utils.n;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes10.dex */
public class HardDecoderPool {
    static int mInitialCapacity;
    static ConcurrentLinkedQueue<HardDecodeWay> mUnused;

    static {
        mUnused = new ConcurrentLinkedQueue();
    }

    public HardDecoderPool() {
    }

    public static HardDecodeWay BorrowDecoder() {
        return mUnused.poll();
    }

    public static HardDecodeWay BorrowOrCreateDecoderByType(VideoDecoderCenterExt.HardDecoderStaffVersion r3) {
        int r0 = mUnused.size();
    L3:
        HardDecodeWay r1 = BorrowDecoder();
        r0 = r0 - 1;
        if (r1 == null) goto L11;
        if (r1.getHardDecodeType() == r3) goto L10;
        ReturnDecoder(r1);
        if (r0 > 0) goto L3;
    L10:
        return r1;
    L11:
        VideoDecoderCenterExt.ChooseHardDecoderStaff(r3);
        return VideoDecoderCenterExt.GetNewHardDecodeWay();
    }

    public static void Initialize(int r3) {
        mInitialCapacity = r3;
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L5;
        mUnused.offer(VideoDecoderCenterExt.GetNewHardDecodeWay());
        r0 = r0 + 1;
        goto L3
    }

    public static void Release() {
        Iterator<HardDecodeWay> r0 = mUnused.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().quit();
        goto L4
    L6:
        mUnused.clear();
    }

    public static void ReturnDecoder(HardDecodeWay r2) {
        mUnused.offer(r2);
        n.e(null, "[Decoder ]", "ReturnDecoder, mUnused size:" + mUnused.size());
    }
}
