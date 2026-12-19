package tv.athena.live.component.videoeffect.render;

import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
public class a {
    public final String a;
    public final String b;
    public final float c;
    public String d;
    public String e;
    public final float f;
    public final float g;
    public HashMap<Integer, Float> h;
    public HashMap<Integer, Float> i;

    /* JADX INFO: renamed from: tv.athena.live.component.videoeffect.render.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2870a {
    }

    public static class b {
        private String a;
        private String b;
        private float c;
        private float d;
        private float e;
        private String f;
        private String g;
        private HashMap<Integer, Float> h;
        private HashMap<Integer, Float> i;

        public b() {
            this.a = "invalid";
            this.b = "invalid";
            this.c = -1.0f;
            this.d = -1.0f;
            this.e = -1.0f;
            this.f = "invalid";
            this.g = "invalid";
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.b;
        }

        static /* synthetic */ float c(b r0) {
            return r0.c;
        }

        static /* synthetic */ float d(b r0) {
            return r0.d;
        }

        static /* synthetic */ float e(b r0) {
            return r0.e;
        }

        static /* synthetic */ String f(b r0) {
            return r0.f;
        }

        static /* synthetic */ String g(b r0) {
            return r0.g;
        }

        static /* synthetic */ HashMap h(b r0) {
            return r0.h;
        }

        static /* synthetic */ HashMap i(b r0) {
            return r0.i;
        }

        public a j() {
            return new a(this, null);
        }

        public b k(String r1) {
            this.f = r1;
            return this;
        }

        public b l(String r1) {
            this.b = r1;
            return this;
        }

        public b m(float r1) {
            this.c = r1;
            return this;
        }

        public b n(String r1) {
            this.a = r1;
            return this;
        }

        public b o(float r1) {
            this.e = r1;
            return this;
        }
    }

    private a(b r2) {
        this.a = b.a(r2);
        this.b = b.b(r2);
        this.c = b.c(r2);
        this.f = b.d(r2);
        this.g = b.e(r2);
        this.e = b.f(r2);
        this.d = b.g(r2);
        this.h = b.h(r2);
        this.i = b.i(r2);
    }

    /* synthetic */ a(b r1, C2870a r2) {
        this(r1);
    }

    public String toString() {
        return "EffectRender{stickerDirPath='" + this.a + "', lookupTablePath='" + this.b + "', beauty5EffectPath=" + this.e + "', witnessEffectPath=" + this.d + "', beautyParam=" + this.f + ", thinFaceParam=" + this.g + ", lookupTableParam=" + this.c + '}';
    }
}
