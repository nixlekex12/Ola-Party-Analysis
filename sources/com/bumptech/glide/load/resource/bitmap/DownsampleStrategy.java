package com.bumptech.glide.load.resource.bitmap;

/* JADX INFO: loaded from: classes.dex */
public abstract class DownsampleStrategy {
    public static final DownsampleStrategy a = null;
    public static final DownsampleStrategy b = null;
    public static final DownsampleStrategy c = null;
    public static final DownsampleStrategy d = null;
    public static final DownsampleStrategy e = null;
    public static final DownsampleStrategy f = null;
    public static final DownsampleStrategy g = null;
    public static final com.bumptech.glide.load.e<DownsampleStrategy> h = null;
    static final boolean i = false;

    public static final enum SampleSizeRounding extends Enum<SampleSizeRounding> {
        private static final /* synthetic */ SampleSizeRounding[] $VALUES = null;
        public static final SampleSizeRounding MEMORY = null;
        public static final SampleSizeRounding QUALITY = null;

        static {
            SampleSizeRounding r0 = new SampleSizeRounding("MEMORY", 0);
            MEMORY = r0;
            SampleSizeRounding r1 = new SampleSizeRounding("QUALITY", 1);
            QUALITY = r1;
            $VALUES = new SampleSizeRounding[]{r0, r1};
        }

        private SampleSizeRounding(String r1, int r2) {
            super(r1, r2);
        }

        public static SampleSizeRounding valueOf(String r1) {
            return (SampleSizeRounding) Enum.valueOf(SampleSizeRounding.class, r1);
        }

        public static SampleSizeRounding[] values() {
            return (SampleSizeRounding[]) $VALUES.clone();
        }
    }

    private static class a extends DownsampleStrategy {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r1, int r2, int r3, int r4) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r1, int r2, int r3, int r4) {
            int r5 = Math.min(r2 / r4, r1 / r3);
            if (r5 != 0) goto L6;
            return 1.0f;
        L6:
            return 1.0f / Integer.highestOneBit(r5);
        }
    }

    private static class b extends DownsampleStrategy {
        b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r1, int r2, int r3, int r4) {
            return SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r1, int r2, int r3, int r4) {
            int r5 = (int) Math.ceil(Math.max(r2 / r4, r1 / r3));
            int r6 = 1;
            int r7 = Math.max(1, Integer.highestOneBit(r5));
            if (r7 < r5) goto L7;
            r6 = 0;
        L7:
            return 1.0f / (r7 << r6);
        }
    }

    private static class c extends DownsampleStrategy {
        c() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r3, int r4, int r5, int r6) {
            if (b(r3, r4, r5, r6) != 1.0f) goto L6;
            return SampleSizeRounding.QUALITY;
        L6:
            return DownsampleStrategy.c.a(r3, r4, r5, r6);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r2, int r3, int r4, int r5) {
            return Math.min(1.0f, DownsampleStrategy.c.b(r2, r3, r4, r5));
        }
    }

    private static class d extends DownsampleStrategy {
        d() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r1, int r2, int r3, int r4) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r1, int r2, int r3, int r4) {
            return Math.max(r3 / r1, r4 / r2);
        }
    }

    private static class e extends DownsampleStrategy {
        e() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r1, int r2, int r3, int r4) {
            if (DownsampleStrategy.i == false) goto L7;
            return SampleSizeRounding.QUALITY;
        L7:
            return SampleSizeRounding.MEMORY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r2, int r3, int r4, int r5) {
            if (DownsampleStrategy.i == true) goto L5;
            int r6 = Math.max(r3 / r5, r2 / r4);
            if (r6 != 0) goto L10;
            return 1.0f;
        L10:
            return 1.0f / Integer.highestOneBit(r6);
        L5:
            return Math.min(r4 / r2, r5 / r3);
        }
    }

    private static class f extends DownsampleStrategy {
        f() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public SampleSizeRounding a(int r1, int r2, int r3, int r4) {
            return SampleSizeRounding.QUALITY;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DownsampleStrategy
        public float b(int r1, int r2, int r3, int r4) {
            return 1.0f;
        }
    }

    static {
        a = new a();
        b = new b();
        c = new e();
        d = new c();
        d r0 = new d();
        e = r0;
        f = new f();
        g = r0;
        h = com.bumptech.glide.load.e.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", r0);
        i = true;
    }

    public DownsampleStrategy() {
    }

    public abstract SampleSizeRounding a(int r1, int r2, int r3, int r4);

    public abstract float b(int r1, int r2, int r3, int r4);
}
