package com.ycloud.svplayer;

/* JADX INFO: loaded from: classes5.dex */
class StandaloneMediaClock implements IMediaClock {
    private long mMediaTime;
    private double mSpeed;
    private long mStartTime;

    StandaloneMediaClock() {
        this.mSpeed = 1.0d;
        start();
    }

    private long microTime() {
        return (long) ((System.nanoTime() / 1000) * this.mSpeed);
    }

    public long getCurrentTime() {
        return microTime() - this.mStartTime;
    }

    @Override // com.ycloud.svplayer.IMediaClock
    public long getOffsetFrom(long r3) {
        return r3 - getCurrentTime();
    }

    public double getSpeed() {
        return this.mSpeed;
    }

    public void setSpeed(double r1) {
        this.mSpeed = r1;
    }

    public void start() {
        startAt(0);
    }

    @Override // com.ycloud.svplayer.IMediaClock
    public void startAt(long r4) {
        if (r4 != Long.MIN_VALUE) goto L5;
        r4 = 0;
    L5:
        this.mMediaTime = r4;
        this.mStartTime = microTime() - r4;
    }

    @Override // com.ycloud.svplayer.IMediaClock
    public void startAtIncrase(long r4) {
        if (r4 <= this.mMediaTime) goto L6;
        startAt(r4);
        return;
    }
}
