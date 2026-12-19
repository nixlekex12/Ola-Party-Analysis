package tv.athena.live.component.videoeffect.render;

import tv.athena.live.component.videoeffect.PerformanceLevel;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private boolean a;
    private String b;
    private String c;
    private String[] d;
    private PerformanceLevel e;
    private boolean f;

    public static class a {
        private b a;

        public a() {
            this.a = new b();
        }

        public b a() {
            return this.a;
        }

        public a b(String[] r2) {
            b.d(this.a, r2);
            return this;
        }

        public a c(String r2) {
            b.b(this.a, r2);
            return this;
        }

        public a d(String r2) {
            b.c(this.a, r2);
            return this;
        }

        public a e(boolean r2) {
            b.a(this.a, r2);
            return this;
        }

        public a f(boolean r2) {
            b.e(this.a, r2);
            return this;
        }

        public a g(PerformanceLevel r2) {
            b.f(this.a, r2);
            return this;
        }
    }

    public b() {
        this.a = true;
    }

    static /* synthetic */ boolean a(b r0, boolean r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ String b(b r0, String r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ String c(b r0, String r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ String[] d(b r0, String[] r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ boolean e(b r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ PerformanceLevel f(b r0, PerformanceLevel r1) {
        r0.e = r1;
        return r1;
    }

    public String[] g() {
        return this.d;
    }

    public String h() {
        return this.b;
    }

    public String i() {
        return this.c;
    }

    public boolean j() {
        return this.f;
    }

    public PerformanceLevel k() {
        return this.e;
    }

    public boolean l() {
        return this.a;
    }

    public String toString() {
        return "VideoEffectConfig{faceRecognitionEnable=" + this.a + ", faceModelInitFromAssetsPath='" + this.b + "', faceModelInitVersion='" + this.c + "', isCropOFVersion='" + this.f + "', faceModeArray='" + this.d + "', performanceLevel='" + this.e + "'}";
    }
}
