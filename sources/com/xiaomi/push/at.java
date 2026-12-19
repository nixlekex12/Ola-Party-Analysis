package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class at {

    public static final class a extends e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f109a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f110a;
        private int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f111b;
        private int c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f112c;
        private boolean d;
        private boolean e;
        private boolean f;

        public a() {
            this.f109a = Collections.emptyList();
            this.c = -1;
        }

        public static a a(byte[] r1) {
            return (a) new a().a(r1);
        }

        public static a b(b r1) {
            return new a().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.c >= 0) goto L6;
            b();
        L6:
            return this.c;
        }

        public a a(int r2) {
            this.f110a = true;
            this.a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L22;
            if (r0 != 8) goto L7;
            a(r3.c());
            goto L2
        L7:
            if (r0 != 16) goto L9;
            a(r3.m354a());
            goto L2
        L9:
            if (r0 != 24) goto L11;
            b(r3.m357b());
            goto L2
        L11:
            if (r0 != 32) goto L13;
            b(r3.m354a());
            goto L2
        L13:
            if (r0 != 42) goto L15;
            a(r3.m351a());
            goto L2
        L15:
            if (a(r3, r0) == true) goto L2;
            return this;
        L22:
            return this;
        }

        public a a(String r2) {
            r2.getClass();
            if (this.f109a.isEmpty() == false) goto L5;
            this.f109a = new ArrayList();
        L5:
            this.f109a.add(r2);
            return this;
        }

        public a a(boolean r2) {
            this.f111b = true;
            this.f112c = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ e a(b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public List<String> m277a() {
            return this.f109a;
        }

        @Override // com.xiaomi.push.e
        public void a(c r4) {
            if (m278a() == false) goto L6;
            r4.m418b(1, c());
        L6:
            if (m280c() == false) goto L9;
            r4.m410a(2, m279b());
        L9:
            if (m281d() == false) goto L12;
            r4.m405a(3, d());
        L12:
            if (f() == false) goto L14;
            r4.m410a(4, e());
        L14:
            Iterator<String> r0 = m277a().iterator();
        L16:
            if (r0.hasNext() == false) goto L18;
            r4.m409a(5, r0.next());
            goto L16
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m278a() {
            return this.f110a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r2 = 0;
            if (m278a() == false) goto L5;
            int r0 = c.b(1, c()) + 0;
        L7:
            if (m280c() == false) goto L10;
            r0 = r0 + c.a(2, m279b());
        L10:
            if (m281d() == false) goto L13;
            r0 = r0 + c.a(3, d());
        L13:
            if (f() == false) goto L15;
            r0 = r0 + c.a(4, e());
        L15:
            Iterator<String> r3 = m277a().iterator();
        L17:
            if (r3.hasNext() == false) goto L19;
            r2 = r2 + c.a(r3.next());
            goto L17
        L19:
            int r1 = (r0 + r2) + (m277a().size() * 1);
            this.c = r1;
            return r1;
        L5:
            r0 = 0;
            goto L7
        }

        public a b(int r2) {
            this.d = true;
            this.b = r2;
            return this;
        }

        public a b(boolean r2) {
            this.e = true;
            this.f = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m279b() {
            return this.f112c;
        }

        public int c() {
            return this.a;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m280c() {
            return this.f111b;
        }

        public int d() {
            return this.b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m281d() {
            return this.d;
        }

        public boolean e() {
            return this.f;
        }

        public boolean f() {
            return this.e;
        }
    }
}
