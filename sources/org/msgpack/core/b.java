package org.msgpack.core;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.nio.charset.CodingErrorAction;
import okio.Segment;
import org.msgpack.core.buffer.ArrayBufferInput;
import org.msgpack.core.buffer.MessageBufferInput;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    public static final Charset a = null;
    public static final C2832b b = null;
    public static final c c = null;

    public static final class a {
        public static final boolean a(byte r1) {
            int r2 = r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (r2 > 127) goto L5;
        L8:
            return true;
        L5:
            if (r2 >= 224) goto L8;
            return false;
        }

        public static final boolean b(byte r1) {
            if ((r1 & (-32)) != (-96)) goto L5;
            return true;
        L5:
            return false;
        }

        public static final boolean c(byte r1) {
            if ((r1 & (-16)) != (-112)) goto L5;
            return true;
        L5:
            return false;
        }

        public static final boolean d(byte r1) {
            if ((r1 & (-16)) != (-128)) goto L5;
            return true;
        L5:
            return false;
        }

        public static final boolean e(byte r1) {
            if ((r1 & (-32)) != (-96)) goto L5;
            return true;
        L5:
            return false;
        }

        public static final boolean f(byte r1) {
            if ((r1 & (-32)) != (-32)) goto L5;
            return true;
        L5:
            return false;
        }

        public static final boolean g(byte r0) {
            if ((r0 & (-128)) != 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    /* JADX INFO: renamed from: org.msgpack.core.b$b, reason: collision with other inner class name */
    public static class C2832b implements Cloneable {
        private int a;
        private int b;
        private int c;
        private boolean d;

        public C2832b() {
            this.a = 512;
            this.b = Segment.SIZE;
            this.c = Segment.SIZE;
            this.d = true;
        }

        private C2832b(C2832b r2) {
            this.a = 512;
            this.b = Segment.SIZE;
            this.c = Segment.SIZE;
            this.d = true;
            this.a = r2.a;
            this.b = r2.b;
            this.c = r2.c;
            this.d = r2.d;
        }

        public C2832b b() {
            return new C2832b(this);
        }

        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return b();
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof C2832b) == true) goto L5;
            return false;
        L5:
            C2832b r5 = (C2832b) r4;
            if (this.a == r5.a) goto L8;
            return false;
        L8:
            if (this.b == r5.b) goto L10;
            return false;
        L10:
            if (this.c == r5.c) goto L12;
            return false;
        L12:
            if (this.d != r5.d) goto L18;
            return true;
        L18:
            return false;
        }

        public int hashCode() {
            return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + (this.d ? 1 : 0);
        }
    }

    public static class c implements Cloneable {
        private boolean a;
        private boolean b;
        private CodingErrorAction c;
        private CodingErrorAction d;
        private int f;
        private int g;
        private int h;

        public c() {
            this.a = true;
            this.b = true;
            CodingErrorAction r0 = CodingErrorAction.REPLACE;
            this.c = r0;
            this.d = r0;
            this.f = Integer.MAX_VALUE;
            this.g = Segment.SIZE;
            this.h = Segment.SIZE;
        }

        private c(c r2) {
            this.a = true;
            this.b = true;
            CodingErrorAction r0 = CodingErrorAction.REPLACE;
            this.c = r0;
            this.d = r0;
            this.f = Integer.MAX_VALUE;
            this.g = Segment.SIZE;
            this.h = Segment.SIZE;
            this.a = r2.a;
            this.b = r2.b;
            this.c = r2.c;
            this.d = r2.d;
            this.f = r2.f;
            this.g = r2.g;
        }

        public c b() {
            return new c(this);
        }

        public CodingErrorAction c() {
            return this.c;
        }

        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return b();
        }

        public CodingErrorAction e() {
            return this.d;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof c) == true) goto L5;
            return false;
        L5:
            c r5 = (c) r4;
            if (this.a == r5.a) goto L8;
            return false;
        L8:
            if (this.b == r5.b) goto L10;
            return false;
        L10:
            if (this.c == r5.c) goto L12;
            return false;
        L12:
            if (this.d == r5.d) goto L14;
            return false;
        L14:
            if (this.f == r5.f) goto L16;
            return false;
        L16:
            if (this.h == r5.h) goto L18;
            return false;
        L18:
            if (this.g != r5.g) goto L27;
            return true;
        L27:
            return false;
        }

        public boolean f() {
            return this.b;
        }

        public boolean g() {
            return this.a;
        }

        public int h() {
            return this.h;
        }

        public int hashCode() {
            int r0 = (((this.a ? 1 : 0) * 31) + (this.b ? 1 : 0)) * 31;
            CodingErrorAction r1 = this.c;
            int r2 = 0;
            if (r1 == null) goto L5;
            int r3 = r1.hashCode();
        L6:
            int r4 = (r0 + r3) * 31;
            CodingErrorAction r5 = this.d;
            if (r5 == null) goto L10;
            r2 = r5.hashCode();
        L10:
            return ((((((r4 + r2) * 31) + this.f) * 31) + this.g) * 31) + this.h;
        L5:
            r3 = 0;
            goto L6
        }

        public int i() {
            return this.f;
        }

        public org.msgpack.core.c j(MessageBufferInput r2) {
            return new org.msgpack.core.c(r2, this);
        }

        public org.msgpack.core.c k(byte[] r2) {
            return j(new ArrayBufferInput(r2));
        }
    }

    static {
        a = Charset.forName("UTF-8");
        b = new C2832b();
        c = new c();
    }

    public static org.msgpack.core.c a(byte[] r1) {
        return c.k(r1);
    }
}
