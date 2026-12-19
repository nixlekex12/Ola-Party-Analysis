package com.tp.adx.open;

/* JADX INFO: loaded from: classes4.dex */
public final class TPAdOptions {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;

    public static final class Builder {
        public boolean a;
        public long b;
        public int c;
        public int d;
        public boolean e;
        public boolean f;
        public int g;
        public int h;
        public boolean i;

        public Builder() {
            this.a = false;
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = true;
            this.f = false;
            this.g = 0;
            this.h = 0;
        }

        public static /* synthetic */ boolean a(Builder r0) {
            return r0.a;
        }

        public static /* synthetic */ long b(Builder r2) {
            return r2.b;
        }

        public static /* synthetic */ int c(Builder r0) {
            return r0.c;
        }

        public static /* synthetic */ int d(Builder r0) {
            return r0.d;
        }

        public static /* synthetic */ boolean e(Builder r0) {
            return r0.e;
        }

        public static /* synthetic */ boolean f(Builder r0) {
            return r0.f;
        }

        public static /* synthetic */ int g(Builder r0) {
            return r0.h;
        }

        public static /* synthetic */ int h(Builder r0) {
            return r0.g;
        }

        public static /* synthetic */ boolean i(Builder r0) {
            return r0.i;
        }

        public final TPAdOptions build() {
            return new TPAdOptions(this);
        }

        public boolean isLandscape() {
            return this.i;
        }

        public final Builder setBannerSize(int r1, int r2) {
            this.c = r1;
            this.d = r2;
            return this;
        }

        public final Builder setLandscape(boolean r1) {
            this.i = r1;
            return this;
        }

        public final Builder setMute(boolean r1) {
            this.e = r1;
            return this;
        }

        public final Builder setNeedPayload(boolean r1) {
            this.f = r1;
            return this;
        }

        public final Builder setPayloadStartTime(long r1) {
            this.b = r1;
            return this;
        }

        public final Builder setRewarded(int r1) {
            this.g = r1;
            return this;
        }

        public final Builder setShowCloseBtn(boolean r1) {
            this.a = r1;
            return this;
        }

        public final Builder setSkipTime(int r1) {
            this.h = r1;
            return this;
        }
    }

    public TPAdOptions(Builder r3) {
        this.a = Builder.a(r3);
        this.d = Builder.b(r3);
        this.e = Builder.c(r3);
        this.f = Builder.d(r3);
        this.b = Builder.e(r3);
        this.c = Builder.f(r3);
        this.h = Builder.g(r3);
        this.g = Builder.h(r3);
        this.i = Builder.i(r3);
    }

    public final int getHeight() {
        return this.f;
    }

    public final long getPayloadStartTime() {
        return this.d;
    }

    public int getRewarded() {
        return this.g;
    }

    public final int getSkipTime() {
        return this.h;
    }

    public final int getWidth() {
        return this.e;
    }

    public boolean isLandscape() {
        return this.i;
    }

    public final boolean isMute() {
        return this.b;
    }

    public final boolean isNeedPayload() {
        return this.c;
    }

    public final boolean isShowCloseBtn() {
        return this.a;
    }
}
