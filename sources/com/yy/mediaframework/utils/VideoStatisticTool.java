package com.yy.mediaframework.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class VideoStatisticTool {
    private boolean isDebug;
    private boolean isStallingMode;
    private List<Integer> mAverageList;
    private List<Integer> mCountList;
    private int mCounter;
    private long mCurSample;
    private long mCurrentTime;
    private long mLastSample;
    private long mLastTime;
    private List<Integer> mMaxList;
    private List<Integer> mMinList;
    private VideoStatisticResult mResult;
    private List<Integer> mSumList;
    private int max;
    private int min;
    private int sum;

    public static class StallingModel {
        public StallingModel() {
        }

        public static int calcStallingRate(List<Integer> r17) {
            if (r17 != null) goto L5;
            return 0;
        L5:
            if (r17.size() <= 0) goto L10;
            ArrayList r1 = new ArrayList();
            ArrayList r2 = new ArrayList();
            double r3 = r17.size();
            filterStallingData(r17, r1);
            filterGte1sData(r17, r2);
            double r5 = sum(r1);
            double r0 = r1.size();
            return (int) ((1.0d - Math.exp((((-3.499999875202775E-4d) * r0) * r5) * (((r5 * 0.9990000128746033d) / (((r3 - ((double) r2.size())) * 1000.0d) + ((double) sum(r2)))) + ((r0 * 9.999871253967285E-4d) / r3)))) * 100.0d);
        L10:
            return 0;
        }

        public static void filterGte1sData(List<Integer> r2, List<Integer> r3) {
            Iterator<Integer> r4 = r2.iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            int r0 = r4.next().intValue();
            if (maxOut(r0, 1000) <= 0) goto L4;
            r3.add(Integer.valueOf(r0));
            goto L4
        }

        public static void filterStallingData(List<Integer> r2, List<Integer> r3) {
            Iterator<Integer> r4 = r2.iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            int r0 = r4.next().intValue();
            if (maxOut(r0, 500) <= 0) goto L4;
            r3.add(Integer.valueOf(r0));
            goto L4
        }

        public static int maxOut(int r0, int r1) {
            if (r0 < r1) goto L4;
            return r0;
        L4:
            return 0;
        }

        public static int sum(List<Integer> r2) {
            Iterator<Integer> r3 = r2.iterator();
            int r0 = 0;
        L4:
            if (r3.hasNext() == false) goto L6;
            r0 = r0 + r3.next().intValue();
            goto L4
        L6:
            return r0;
        }
    }

    public class VideoStatisticResult {
        public boolean isValid;
        public int maxDeal;
        public int meanCount;
        public int meanDeal;
        public int minDeal;
        public int other;
        public int sumDeal;
        final /* synthetic */ VideoStatisticTool this$0;

        public VideoStatisticResult(VideoStatisticTool r1) {
            this.this$0 = r1;
            this.minDeal = -1;
            this.maxDeal = -1;
            this.meanDeal = -1;
            this.other = -1;
        }
    }

    public VideoStatisticTool() {
        this.max = -1;
        this.min = -1;
        this.mCountList = new ArrayList();
        this.mAverageList = new ArrayList();
        this.mMaxList = new ArrayList();
        this.mMinList = new ArrayList();
        this.mSumList = new ArrayList();
        this.mResult = new VideoStatisticResult(this);
    }

    private void printListInfo(List<Integer> r5, List<Integer> r6, List<Integer> r7, List<Integer> r8) {
        if (r5 != null) goto L4;
        return;
    L4:
        int r0 = 0;
        String r1 = " ";
    L6:
        if (r0 >= r5.size()) goto L8;
        r1 = r1 + r5.get(r0) + ":" + r6.get(r0) + ":" + r7.get(r0) + ":" + r8.get(r0) + ", ";
        r0 = r0 + 1;
        goto L6
    L8:
        YMFLog.info(this, "[CCapture]", "listInfo:[" + r1 + "]");
    }

    public synchronized void flush() {
        monitor-enter(this);
        VideoStatisticResult r0 = this.mResult;     // Catch: Throwable -> L38
        r0.meanDeal = -1;     // Catch: Throwable -> L38
        r0.maxDeal = this.max;     // Catch: Throwable -> L38
        r0.minDeal = this.min;     // Catch: Throwable -> L38
        int r2 = this.mCounter;     // Catch: Throwable -> L38
        r0.meanCount = r2;     // Catch: Throwable -> L38
        if (r2 <= 0) goto L6;
        r0.meanDeal = this.sum / r2;     // Catch: Throwable -> L38
    L6:
        this.max = -1;     // Catch: Throwable -> L38
        this.min = -1;     // Catch: Throwable -> L38
        this.sum = 0;     // Catch: Throwable -> L38
        this.mCounter = 0;     // Catch: Throwable -> L38
        List<Integer> r1 = this.mAverageList;     // Catch: Throwable -> L38
        if (r1 != null) goto L9;
    L11:
        List<Integer> r3 = this.mMaxList;     // Catch: Throwable -> L38
        if (r3 != null) goto L14;
    L21:
        List<Integer> r4 = this.mMinList;     // Catch: Throwable -> L38
        if (r4 != null) goto L24;
    L26:
        List<Integer> r5 = this.mCountList;     // Catch: Throwable -> L38
        if (r5 != null) goto L29;
    L31:
        List<Integer> r6 = this.mSumList;     // Catch: Throwable -> L38
        if (r6 != null) goto L34;
    L36:
        monitor-exit(this);
        return;
    L34:
        if (r6.size() <= 0) goto L36;
        this.mResult.sumDeal = CommonUtil.calcListSum(this.mSumList);     // Catch: Throwable -> L38
        this.mSumList.clear();     // Catch: Throwable -> L38
        goto L36
    L29:
        if (r5.size() <= 0) goto L31;
        this.mResult.meanCount = CommonUtil.calcListMean(this.mCountList);     // Catch: Throwable -> L38
        this.mCountList.clear();     // Catch: Throwable -> L38
        goto L31
    L24:
        if (r4.size() <= 0) goto L26;
        this.mResult.minDeal = CommonUtil.calcListMin(this.mMinList);     // Catch: Throwable -> L38
        this.mMinList.clear();     // Catch: Throwable -> L38
        goto L26
    L14:
        if (r3.size() <= 0) goto L21;
        this.mResult.maxDeal = CommonUtil.calcListMax(this.mMaxList);     // Catch: Throwable -> L38
        if (this.isStallingMode == false) goto L20;
        this.mResult.other = StallingModel.calcStallingRate(this.mMaxList);     // Catch: Throwable -> L38
        if (this.mResult.other <= 0) goto L20;
        YMFLog.info(this, "[CCapture]", "mResult.other:" + this.mResult.other + "MaxListInfo:" + this.mMaxList);     // Catch: Throwable -> L38
    L20:
        this.mMaxList.clear();     // Catch: Throwable -> L38
        goto L21
    L9:
        if (r1.size() <= 0) goto L11;
        this.mResult.meanDeal = CommonUtil.calcListMean(this.mAverageList);     // Catch: Throwable -> L38
        this.mAverageList.clear();     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        throw th;
    }

    public synchronized VideoStatisticResult getStatisticResult() {
        monitor-enter(this);
        VideoStatisticResult r0 = this.mResult;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerStatistic() {
        monitor-enter(this);
        this.mCurrentTime = System.currentTimeMillis();     // Catch: Throwable -> L31
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L31
        this.mCurSample = r0;     // Catch: Throwable -> L31
        long r2 = this.mLastTime;     // Catch: Throwable -> L31
        if (r2 == 0) goto L28;
        long r6 = this.mLastSample;     // Catch: Throwable -> L31
        if (r6 == 0) goto L28;
        int r5 = (int) (r0 - r6);     // Catch: Throwable -> L31
        if (this.min == (-1)) goto L11;
    L13:
        int r4 = this.mCounter + 1;     // Catch: Throwable -> L31
        this.mCounter = r4;     // Catch: Throwable -> L31
        int r7 = this.max;     // Catch: Throwable -> L31
        if (r7 >= r5) goto L16;
        r7 = r5;
    L16:
        this.max = r7;     // Catch: Throwable -> L31
        int r8 = this.min;     // Catch: Throwable -> L31
        if (r8 < r5) goto L20;
        r8 = r5;
    L20:
        this.min = r8;     // Catch: Throwable -> L31
        this.sum += r5;     // Catch: Throwable -> L31
        if ((this.mCurrentTime - r2) < 1000) goto L25;
        this.mCountList.add(Integer.valueOf(r4));     // Catch: Throwable -> L31
        this.mAverageList.add(Integer.valueOf(this.sum / this.mCounter));     // Catch: Throwable -> L31
        this.mMaxList.add(Integer.valueOf(this.max));     // Catch: Throwable -> L31
        this.mMinList.add(Integer.valueOf(this.min));     // Catch: Throwable -> L31
        this.mSumList.add(Integer.valueOf(this.sum));     // Catch: Throwable -> L31
        this.mLastTime = this.mCurrentTime;     // Catch: Throwable -> L31
        this.mLastSample = this.mCurSample;     // Catch: Throwable -> L31
        this.mCounter = 0;     // Catch: Throwable -> L31
        this.max = -1;     // Catch: Throwable -> L31
        this.sum = 0;     // Catch: Throwable -> L31
        this.min = -1;     // Catch: Throwable -> L31
        monitor-exit(this);
        return;
    L25:
        this.mLastSample = r0;     // Catch: Throwable -> L31
        monitor-exit(this);
        return;
    L11:
        if (this.max != (-1)) goto L13;
        this.min = r5;     // Catch: Throwable -> L31
        this.max = r5;     // Catch: Throwable -> L31
    L28:
        this.mLastSample = System.currentTimeMillis();     // Catch: Throwable -> L31
        this.mLastTime = System.currentTimeMillis();     // Catch: Throwable -> L31
        monitor-exit(this);
        return;
    L31:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerStatistic(int r3) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L4:
        if (this.min == (-1)) goto L6;
    L8:
        this.mCounter++;     // Catch: Throwable -> L18
        int r0 = this.max;     // Catch: Throwable -> L18
        if (r0 >= r3) goto L11;
        r0 = r3;
    L11:
        this.max = r0;     // Catch: Throwable -> L18
        int r1 = this.min;     // Catch: Throwable -> L18
        if (r1 < r3) goto L15;
        r1 = r3;
    L15:
        this.min = r1;     // Catch: Throwable -> L18
        this.sum += r3;     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L6:
        if (this.max != (-1)) goto L8;
        this.min = r3;     // Catch: Throwable -> L18
        this.max = r3;     // Catch: Throwable -> L18
        goto L8
    }

    public synchronized void triggerStatisticCalcBySecond(int r8) {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L25
        this.mCurrentTime = r0;     // Catch: Throwable -> L25
        long r2 = this.mLastTime;     // Catch: Throwable -> L25
        if (r2 != 0) goto L9;
        this.mLastTime = System.currentTimeMillis();     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L9:
        if (this.min == (-1)) goto L11;
    L13:
        int r4 = this.mCounter + 1;     // Catch: Throwable -> L25
        this.mCounter = r4;     // Catch: Throwable -> L25
        int r6 = this.max;     // Catch: Throwable -> L25
        if (r6 >= r8) goto L16;
        r6 = r8;
    L16:
        this.max = r6;     // Catch: Throwable -> L25
        int r7 = this.min;     // Catch: Throwable -> L25
        if (r7 < r8) goto L20;
        r7 = r8;
    L20:
        this.min = r7;     // Catch: Throwable -> L25
        this.sum += r8;     // Catch: Throwable -> L25
        if ((r0 - r2) < 1000) goto L23;
        this.mCountList.add(Integer.valueOf(r4));     // Catch: Throwable -> L25
        this.mAverageList.add(Integer.valueOf(this.sum / this.mCounter));     // Catch: Throwable -> L25
        this.mMaxList.add(Integer.valueOf(this.max));     // Catch: Throwable -> L25
        this.mMinList.add(Integer.valueOf(this.min));     // Catch: Throwable -> L25
        this.mSumList.add(Integer.valueOf(this.sum));     // Catch: Throwable -> L25
        this.mCounter = 0;     // Catch: Throwable -> L25
        this.mLastTime = this.mCurrentTime;     // Catch: Throwable -> L25
        this.max = -1;     // Catch: Throwable -> L25
        this.sum = 0;     // Catch: Throwable -> L25
        this.min = -1;     // Catch: Throwable -> L25
    L23:
        monitor-exit(this);
        return;
    L11:
        if (this.max != (-1)) goto L13;
        this.min = r8;     // Catch: Throwable -> L25
        this.max = r8;     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    public synchronized void triggerStatisticCalcStalling(int r9) {
        monitor-enter(this);
        this.isStallingMode = true;     // Catch: Throwable -> L26
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L26
        this.mCurrentTime = r1;     // Catch: Throwable -> L26
        long r3 = this.mLastTime;     // Catch: Throwable -> L26
        if (r3 != 0) goto L10;
        this.mLastTime = System.currentTimeMillis();     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L10:
        if (this.min == (-1)) goto L12;
    L14:
        int r5 = this.mCounter + 1;     // Catch: Throwable -> L26
        this.mCounter = r5;     // Catch: Throwable -> L26
        int r0 = this.max;     // Catch: Throwable -> L26
        if (r0 >= r9) goto L17;
        r0 = r9;
    L17:
        this.max = r0;     // Catch: Throwable -> L26
        int r2 = this.min;     // Catch: Throwable -> L26
        if (r2 < r9) goto L21;
        r2 = r9;
    L21:
        this.min = r2;     // Catch: Throwable -> L26
        this.sum += r9;     // Catch: Throwable -> L26
        if ((r1 - r3) < 1000) goto L24;
        this.mCountList.add(Integer.valueOf(r5));     // Catch: Throwable -> L26
        this.mAverageList.add(Integer.valueOf(this.sum / this.mCounter));     // Catch: Throwable -> L26
        this.mMaxList.add(Integer.valueOf(this.max));     // Catch: Throwable -> L26
        this.mMinList.add(Integer.valueOf(this.min));     // Catch: Throwable -> L26
        this.mSumList.add(Integer.valueOf(this.sum));     // Catch: Throwable -> L26
        this.mCounter = 0;     // Catch: Throwable -> L26
        this.mLastTime = this.mCurrentTime;     // Catch: Throwable -> L26
        this.max = -1;     // Catch: Throwable -> L26
        this.sum = 0;     // Catch: Throwable -> L26
        this.min = -1;     // Catch: Throwable -> L26
    L24:
        monitor-exit(this);
        return;
    L12:
        if (this.max != (-1)) goto L14;
        this.min = r9;     // Catch: Throwable -> L26
        this.max = r9;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }
}
