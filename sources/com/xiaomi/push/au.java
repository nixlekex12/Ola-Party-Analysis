package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final class au {

    public static final class a extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private long f113a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f114a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f115a;
        private int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f116b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f117b;
        private int c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f118c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f119c;
        private int d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f120d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f121d;
        private int e;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private String f122e;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f123e;
        private String f;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f124f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;

        public a() {
            this.f114a = "";
            this.f116b = "";
            this.f118c = "";
            this.f120d = "";
            this.f122e = "";
            this.b = 1;
            this.f = "";
            this.e = -1;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.e >= 0) goto L6;
            b();
        L6:
            return this.e;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public long m282a() {
            return this.f113a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public a m283a() {
            this.f124f = false;
            this.f120d = "";
            return this;
        }

        public a a(int r2) {
            this.f115a = true;
            this.a = r2;
            return this;
        }

        public a a(long r2) {
            this.f117b = true;
            this.f113a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public a a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            switch(r0) {
                case 0: goto L18;
                case 8: goto L17;
                case 16: goto L16;
                case 26: goto L15;
                case 34: goto L14;
                case 42: goto L13;
                case 50: goto L12;
                case 58: goto L11;
                case 64: goto L10;
                case 72: goto L9;
                case 80: goto L8;
                case 90: goto L7;
                default: goto L5;
            };
        L7:
            f(r3.m351a());
            goto L2
        L8:
            d(r3.m357b());
            goto L2
        L9:
            c(r3.m357b());
            goto L2
        L10:
            b(r3.m357b());
            goto L2
        L11:
            e(r3.m351a());
            goto L2
        L12:
            d(r3.m351a());
            goto L2
        L13:
            c(r3.m351a());
            goto L2
        L14:
            b(r3.m351a());
            goto L2
        L15:
            a(r3.m351a());
            goto L2
        L16:
            a(r3.m349a());
            goto L2
        L17:
            a(r3.m357b());
            goto L2
        L18:
            return this;
        L5:
            if (a(r3, r0) == true) goto L2;
            return this;
        }

        public a a(String r2) {
            this.f119c = true;
            this.f114a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m284a() {
            return this.f114a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r4) {
            if (m285a() == false) goto L6;
            r4.m405a(1, c());
        L6:
            if (m287b() == false) goto L9;
            r4.m406a(2, m282a());
        L9:
            if (m289c() == false) goto L12;
            r4.m409a(3, m284a());
        L12:
            if (m291d() == false) goto L15;
            r4.m409a(4, m286b());
        L15:
            if (m293e() == false) goto L18;
            r4.m409a(5, m288c());
        L18:
            if (m295f() == false) goto L21;
            r4.m409a(6, m290d());
        L21:
            if (g() == false) goto L24;
            r4.m409a(7, m292e());
        L24:
            if (h() == false) goto L27;
            r4.m405a(8, d());
        L27:
            if (i() == false) goto L30;
            r4.m405a(9, e());
        L30:
            if (j() == false) goto L33;
            r4.m405a(10, f());
        L33:
            if (k() == false) goto L36;
            r4.m409a(11, m294f());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m285a() {
            return this.f115a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m285a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, c());
        L6:
            if (m287b() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(2, m282a());
        L9:
            if (m289c() == false) goto L12;
            r1 = r1 + com.xiaomi.push.c.a(3, m284a());
        L12:
            if (m291d() == false) goto L15;
            r1 = r1 + com.xiaomi.push.c.a(4, m286b());
        L15:
            if (m293e() == false) goto L18;
            r1 = r1 + com.xiaomi.push.c.a(5, m288c());
        L18:
            if (m295f() == false) goto L21;
            r1 = r1 + com.xiaomi.push.c.a(6, m290d());
        L21:
            if (g() == false) goto L24;
            r1 = r1 + com.xiaomi.push.c.a(7, m292e());
        L24:
            if (h() == false) goto L27;
            r1 = r1 + com.xiaomi.push.c.a(8, d());
        L27:
            if (i() == false) goto L30;
            r1 = r1 + com.xiaomi.push.c.a(9, e());
        L30:
            if (j() == false) goto L33;
            r1 = r1 + com.xiaomi.push.c.a(10, f());
        L33:
            if (k() == false) goto L35;
            r1 = r1 + com.xiaomi.push.c.a(11, m294f());
        L35:
            this.e = r1;
            return r1;
        }

        public a b(int r2) {
            this.h = true;
            this.b = r2;
            return this;
        }

        public a b(String r2) {
            this.f121d = true;
            this.f116b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m286b() {
            return this.f116b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m287b() {
            return this.f117b;
        }

        public int c() {
            return this.a;
        }

        public a c(int r2) {
            this.i = true;
            this.c = r2;
            return this;
        }

        public a c(String r2) {
            this.f123e = true;
            this.f118c = r2;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m288c() {
            return this.f118c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m289c() {
            return this.f119c;
        }

        public int d() {
            return this.b;
        }

        public a d(int r2) {
            this.j = true;
            this.d = r2;
            return this;
        }

        public a d(String r2) {
            this.f124f = true;
            this.f120d = r2;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m290d() {
            return this.f120d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m291d() {
            return this.f121d;
        }

        public int e() {
            return this.c;
        }

        public a e(String r2) {
            this.g = true;
            this.f122e = r2;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m292e() {
            return this.f122e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m293e() {
            return this.f123e;
        }

        public int f() {
            return this.d;
        }

        public a f(String r2) {
            this.k = true;
            this.f = r2;
            return this;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public String m294f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m295f() {
            return this.f124f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }

        public boolean k() {
            return this.k;
        }
    }

    public static final class b extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f125a;
        private int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f126b;
        private int c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f127c;
        private int d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f128d;
        private boolean e;

        public b() {
            this.d = -1;
        }

        public static b a(byte[] r1) {
            return (b) new b().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d >= 0) goto L6;
            b();
        L6:
            return this.d;
        }

        public b a(int r2) {
            this.f127c = true;
            this.a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public b a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            a(r3.m354a());
            goto L2
        L7:
            if (r0 != 24) goto L9;
            a(r3.m357b());
            goto L2
        L9:
            if (r0 != 32) goto L11;
            b(r3.m357b());
            goto L2
        L11:
            if (r0 != 40) goto L13;
            c(r3.m357b());
            goto L2
        L13:
            if (a(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        public b a(boolean r2) {
            this.f125a = true;
            this.f126b = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m297b() == false) goto L6;
            r3.m410a(1, m296a());
        L6:
            if (m298c() == false) goto L9;
            r3.m405a(3, c());
        L9:
            if (m299d() == false) goto L12;
            r3.m405a(4, d());
        L12:
            if (m300e() == false) goto L15;
            r3.m405a(5, e());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m296a() {
            return this.f126b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m297b() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, m296a());
        L6:
            if (m298c() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(3, c());
        L9:
            if (m299d() == false) goto L12;
            r1 = r1 + com.xiaomi.push.c.a(4, d());
        L12:
            if (m300e() == false) goto L14;
            r1 = r1 + com.xiaomi.push.c.a(5, e());
        L14:
            this.d = r1;
            return r1;
        }

        public b b(int r2) {
            this.f128d = true;
            this.b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m297b() {
            return this.f125a;
        }

        public int c() {
            return this.a;
        }

        public b c(int r2) {
            this.e = true;
            this.c = r2;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m298c() {
            return this.f127c;
        }

        public int d() {
            return this.b;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m299d() {
            return this.f128d;
        }

        public int e() {
            return this.c;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m300e() {
            return this.e;
        }
    }

    public static final class c extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f129a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f130a;
        private String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f131b;
        private String c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f132c;
        private String d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f133d;
        private String e;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f134e;
        private String f;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f135f;

        public c() {
            this.f129a = "";
            this.b = "";
            this.c = "";
            this.d = "";
            this.e = "";
            this.f = "";
            this.a = -1;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a >= 0) goto L6;
            b();
        L6:
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public c a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L25;
            if (r0 != 10) goto L7;
            a(r3.m351a());
            goto L2
        L7:
            if (r0 != 18) goto L9;
            b(r3.m351a());
            goto L2
        L9:
            if (r0 != 26) goto L11;
            c(r3.m351a());
            goto L2
        L11:
            if (r0 != 34) goto L13;
            d(r3.m351a());
            goto L2
        L13:
            if (r0 != 42) goto L15;
            e(r3.m351a());
            goto L2
        L15:
            if (r0 != 50) goto L17;
            f(r3.m351a());
            goto L2
        L17:
            if (a(r3, r0) == true) goto L2;
            return this;
        L25:
            return this;
        }

        public c a(String r2) {
            this.f130a = true;
            this.f129a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m301a() {
            return this.f129a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m302a() == false) goto L6;
            r3.m409a(1, m301a());
        L6:
            if (m304b() == false) goto L9;
            r3.m409a(2, m303b());
        L9:
            if (m305c() == false) goto L12;
            r3.m409a(3, c());
        L12:
            if (m306d() == false) goto L15;
            r3.m409a(4, d());
        L15:
            if (m307e() == false) goto L18;
            r3.m409a(5, e());
        L18:
            if (m308f() == false) goto L21;
            r3.m409a(6, f());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m302a() {
            return this.f130a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m302a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, m301a());
        L6:
            if (m304b() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(2, m303b());
        L9:
            if (m305c() == false) goto L12;
            r1 = r1 + com.xiaomi.push.c.a(3, c());
        L12:
            if (m306d() == false) goto L15;
            r1 = r1 + com.xiaomi.push.c.a(4, d());
        L15:
            if (m307e() == false) goto L18;
            r1 = r1 + com.xiaomi.push.c.a(5, e());
        L18:
            if (m308f() == false) goto L20;
            r1 = r1 + com.xiaomi.push.c.a(6, f());
        L20:
            this.a = r1;
            return r1;
        }

        public c b(String r2) {
            this.f131b = true;
            this.b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m303b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m304b() {
            return this.f131b;
        }

        public c c(String r2) {
            this.f132c = true;
            this.c = r2;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m305c() {
            return this.f132c;
        }

        public c d(String r2) {
            this.f133d = true;
            this.d = r2;
            return this;
        }

        public String d() {
            return this.d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m306d() {
            return this.f133d;
        }

        public c e(String r2) {
            this.f134e = true;
            this.e = r2;
            return this;
        }

        public String e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m307e() {
            return this.f134e;
        }

        public c f(String r2) {
            this.f135f = true;
            this.f = r2;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m308f() {
            return this.f135f;
        }
    }

    public static final class d extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f136a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f137a;
        private String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f138b;
        private String c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f139c;
        private boolean d;
        private boolean e;

        public d() {
            this.f136a = "";
            this.b = "";
            this.c = "";
            this.a = -1;
        }

        public static d a(byte[] r1) {
            return (d) new d().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a >= 0) goto L6;
            b();
        L6:
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public d a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L19;
            if (r0 != 8) goto L7;
            a(r3.m354a());
            goto L2
        L7:
            if (r0 != 18) goto L9;
            a(r3.m351a());
            goto L2
        L9:
            if (r0 != 26) goto L11;
            b(r3.m351a());
            goto L2
        L11:
            if (r0 != 34) goto L13;
            c(r3.m351a());
            goto L2
        L13:
            if (a(r3, r0) == true) goto L2;
            return this;
        L19:
            return this;
        }

        public d a(String r2) {
            this.f139c = true;
            this.f136a = r2;
            return this;
        }

        public d a(boolean r2) {
            this.f137a = true;
            this.f138b = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m309a() {
            return this.f136a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m312b() == false) goto L6;
            r3.m410a(1, m310a());
        L6:
            if (m313c() == false) goto L9;
            r3.m409a(2, m309a());
        L9:
            if (d() == false) goto L12;
            r3.m409a(3, m311b());
        L12:
            if (e() == false) goto L15;
            r3.m409a(4, c());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m310a() {
            return this.f138b;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m312b() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, m310a());
        L6:
            if (m313c() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(2, m309a());
        L9:
            if (d() == false) goto L12;
            r1 = r1 + com.xiaomi.push.c.a(3, m311b());
        L12:
            if (e() == false) goto L14;
            r1 = r1 + com.xiaomi.push.c.a(4, c());
        L14:
            this.a = r1;
            return r1;
        }

        public d b(String r2) {
            this.d = true;
            this.b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m311b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m312b() {
            return this.f137a;
        }

        public d c(String r2) {
            this.e = true;
            this.c = r2;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m313c() {
            return this.f139c;
        }

        public boolean d() {
            return this.d;
        }

        public boolean e() {
            return this.e;
        }
    }

    public static final class e extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f140a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f141a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f142a;
        private int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private String f143b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f144b;
        private int c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private String f145c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f146c;
        private int d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private String f147d;

        /* JADX INFO: renamed from: d, reason: collision with other field name */
        private boolean f148d;
        private String e;

        /* JADX INFO: renamed from: e, reason: collision with other field name */
        private boolean f149e;
        private String f;

        /* JADX INFO: renamed from: f, reason: collision with other field name */
        private boolean f150f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;

        public e() {
            this.f141a = "";
            this.f143b = "";
            this.f145c = "";
            this.f147d = "";
            this.e = "";
            this.f = "";
            this.d = -1;
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.d >= 0) goto L6;
            b();
        L6:
            return this.d;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m314a() {
            return this.f140a;
        }

        public e a(int r2) {
            this.f142a = true;
            this.a = r2;
            return this;
        }

        public e a(b r2) {
            r2.getClass();
            this.i = true;
            this.f140a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public e a(com.xiaomi.push.b r2) {
        L2:
            int r0 = r2.m348a();
            switch(r0) {
                case 0: goto L17;
                case 8: goto L16;
                case 18: goto L15;
                case 26: goto L14;
                case 34: goto L13;
                case 40: goto L12;
                case 50: goto L11;
                case 58: goto L10;
                case 66: goto L9;
                case 74: goto L8;
                case 80: goto L7;
                default: goto L5;
            };
        L7:
            c(r2.m357b());
            goto L2
        L8:
            b r1 = new b();
            r2.a(r1);
            a(r1);
            goto L2
        L9:
            f(r2.m351a());
            goto L2
        L10:
            e(r2.m351a());
            goto L2
        L11:
            d(r2.m351a());
            goto L2
        L12:
            b(r2.m357b());
            goto L2
        L13:
            c(r2.m351a());
            goto L2
        L14:
            b(r2.m351a());
            goto L2
        L15:
            a(r2.m351a());
            goto L2
        L16:
            a(r2.c());
            goto L2
        L17:
            return this;
        L5:
            if (a(r2, r0) == true) goto L2;
            return this;
        }

        public e a(String r2) {
            this.f144b = true;
            this.f141a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m315a() {
            return this.f141a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m316a() == false) goto L6;
            r3.m418b(1, c());
        L6:
            if (m318b() == false) goto L9;
            r3.m409a(2, m315a());
        L9:
            if (m320c() == false) goto L12;
            r3.m409a(3, m317b());
        L12:
            if (m322d() == false) goto L15;
            r3.m409a(4, m319c());
        L15:
            if (m324e() == false) goto L18;
            r3.m405a(5, d());
        L18:
            if (m325f() == false) goto L21;
            r3.m409a(6, m321d());
        L21:
            if (g() == false) goto L24;
            r3.m409a(7, m323e());
        L24:
            if (h() == false) goto L27;
            r3.m409a(8, f());
        L27:
            if (i() == false) goto L30;
            r3.m408a(9, m314a());
        L30:
            if (j() == false) goto L33;
            r3.m405a(10, e());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m316a() {
            return this.f142a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m316a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.b(1, c());
        L6:
            if (m318b() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(2, m315a());
        L9:
            if (m320c() == false) goto L12;
            r1 = r1 + com.xiaomi.push.c.a(3, m317b());
        L12:
            if (m322d() == false) goto L15;
            r1 = r1 + com.xiaomi.push.c.a(4, m319c());
        L15:
            if (m324e() == false) goto L18;
            r1 = r1 + com.xiaomi.push.c.a(5, d());
        L18:
            if (m325f() == false) goto L21;
            r1 = r1 + com.xiaomi.push.c.a(6, m321d());
        L21:
            if (g() == false) goto L24;
            r1 = r1 + com.xiaomi.push.c.a(7, m323e());
        L24:
            if (h() == false) goto L27;
            r1 = r1 + com.xiaomi.push.c.a(8, f());
        L27:
            if (i() == false) goto L30;
            r1 = r1 + com.xiaomi.push.c.a(9, m314a());
        L30:
            if (j() == false) goto L32;
            r1 = r1 + com.xiaomi.push.c.a(10, e());
        L32:
            this.d = r1;
            return r1;
        }

        public e b(int r2) {
            this.f149e = true;
            this.b = r2;
            return this;
        }

        public e b(String r2) {
            this.f146c = true;
            this.f143b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m317b() {
            return this.f143b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m318b() {
            return this.f144b;
        }

        public int c() {
            return this.a;
        }

        public e c(int r2) {
            this.j = true;
            this.c = r2;
            return this;
        }

        public e c(String r2) {
            this.f148d = true;
            this.f145c = r2;
            return this;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public String m319c() {
            return this.f145c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m320c() {
            return this.f146c;
        }

        public int d() {
            return this.b;
        }

        public e d(String r2) {
            this.f150f = true;
            this.f147d = r2;
            return this;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public String m321d() {
            return this.f147d;
        }

        /* JADX INFO: renamed from: d, reason: collision with other method in class */
        public boolean m322d() {
            return this.f148d;
        }

        public int e() {
            return this.c;
        }

        public e e(String r2) {
            this.g = true;
            this.e = r2;
            return this;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public String m323e() {
            return this.e;
        }

        /* JADX INFO: renamed from: e, reason: collision with other method in class */
        public boolean m324e() {
            return this.f149e;
        }

        public e f(String r2) {
            this.h = true;
            this.f = r2;
            return this;
        }

        public String f() {
            return this.f;
        }

        /* JADX INFO: renamed from: f, reason: collision with other method in class */
        public boolean m325f() {
            return this.f150f;
        }

        public boolean g() {
            return this.g;
        }

        public boolean h() {
            return this.h;
        }

        public boolean i() {
            return this.i;
        }

        public boolean j() {
            return this.j;
        }
    }

    public static final class f extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f151a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f152a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f153a;
        private String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f154b;
        private boolean c;

        public f() {
            this.f152a = "";
            this.b = "";
            this.a = -1;
        }

        public static f a(byte[] r1) {
            return (f) new f().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a >= 0) goto L6;
            b();
        L6:
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m326a() {
            return this.f151a;
        }

        public f a(b r2) {
            r2.getClass();
            this.c = true;
            this.f151a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public f a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            a(r3.m351a());
            goto L2
        L7:
            if (r0 != 18) goto L9;
            b(r3.m351a());
            goto L2
        L9:
            if (r0 != 26) goto L11;
            b r1 = new b();
            r3.a(r1);
            a(r1);
            goto L2
        L11:
            if (a(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        public f a(String r2) {
            this.f153a = true;
            this.f152a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m327a() {
            return this.f152a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m328a() == false) goto L6;
            r3.m409a(1, m327a());
        L6:
            if (m330b() == false) goto L9;
            r3.m409a(2, m329b());
        L9:
            if (c() == false) goto L12;
            r3.m408a(3, m326a());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m328a() {
            return this.f153a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m328a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, m327a());
        L6:
            if (m330b() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(2, m329b());
        L9:
            if (c() == false) goto L11;
            r1 = r1 + com.xiaomi.push.c.a(3, m326a());
        L11:
            this.a = r1;
            return r1;
        }

        public f b(String r2) {
            this.f154b = true;
            this.b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m329b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m330b() {
            return this.f154b;
        }

        public boolean c() {
            return this.c;
        }
    }

    public static final class g extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f155a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f156a;
        private String b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f157b;
        private String c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private boolean f158c;

        public g() {
            this.f155a = "";
            this.b = "";
            this.c = "";
            this.a = -1;
        }

        public static g a(byte[] r1) {
            return (g) new g().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a >= 0) goto L6;
            b();
        L6:
            return this.a;
        }

        @Override // com.xiaomi.push.e
        public g a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L16;
            if (r0 != 10) goto L7;
            a(r3.m351a());
            goto L2
        L7:
            if (r0 != 18) goto L9;
            b(r3.m351a());
            goto L2
        L9:
            if (r0 != 26) goto L11;
            c(r3.m351a());
            goto L2
        L11:
            if (a(r3, r0) == true) goto L2;
            return this;
        L16:
            return this;
        }

        public g a(String r2) {
            this.f156a = true;
            this.f155a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m331a() {
            return this.f155a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m332a() == false) goto L6;
            r3.m409a(1, m331a());
        L6:
            if (m334b() == false) goto L9;
            r3.m409a(2, m333b());
        L9:
            if (m335c() == false) goto L12;
            r3.m409a(3, c());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m332a() {
            return this.f156a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m332a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, m331a());
        L6:
            if (m334b() == false) goto L9;
            r1 = r1 + com.xiaomi.push.c.a(2, m333b());
        L9:
            if (m335c() == false) goto L11;
            r1 = r1 + com.xiaomi.push.c.a(3, c());
        L11:
            this.a = r1;
            return r1;
        }

        public g b(String r2) {
            this.f157b = true;
            this.b = r2;
            return this;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public String m333b() {
            return this.b;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m334b() {
            return this.f157b;
        }

        public g c(String r2) {
            this.f158c = true;
            this.c = r2;
            return this;
        }

        public String c() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: collision with other method in class */
        public boolean m335c() {
            return this.f158c;
        }
    }

    public static final class h extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f159a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f160a;
        private int b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f161b;

        public h() {
            this.f159a = "";
            this.b = -1;
        }

        public static h a(byte[] r1) {
            return (h) new h().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.b >= 0) goto L6;
            b();
        L6:
            return this.b;
        }

        public h a(int r2) {
            this.f160a = true;
            this.a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public h a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L13;
            if (r0 != 8) goto L7;
            a(r3.m357b());
            goto L2
        L7:
            if (r0 != 18) goto L9;
            a(r3.m351a());
            goto L2
        L9:
            if (a(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        public h a(String r2) {
            this.f161b = true;
            this.f159a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m336a() {
            return this.f159a;
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m337a() == false) goto L6;
            r3.m405a(1, c());
        L6:
            if (m338b() == false) goto L9;
            r3.m409a(2, m336a());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m337a() {
            return this.f160a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m337a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, c());
        L6:
            if (m338b() == false) goto L8;
            r1 = r1 + com.xiaomi.push.c.a(2, m336a());
        L8:
            this.b = r1;
            return r1;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m338b() {
            return this.f161b;
        }

        public int c() {
            return this.a;
        }
    }

    public static final class i extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f162a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f163a;

        public i() {
            this.f162a = com.xiaomi.push.a.a;
            this.a = -1;
        }

        public static i a(byte[] r1) {
            return (i) new i().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a >= 0) goto L6;
            b();
        L6:
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m339a() {
            return this.f162a;
        }

        public i a(com.xiaomi.push.a r2) {
            this.f163a = true;
            this.f162a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public i a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L10;
            if (r0 != 10) goto L7;
            a(r3.m350a());
            goto L2
        L7:
            if (a(r3, r0) == true) goto L2;
            return this;
        L10:
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m340a() == false) goto L6;
            r3.m407a(1, m339a());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m340a() {
            return this.f163a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m340a() == false) goto L5;
            r1 = 0 + com.xiaomi.push.c.a(1, m339a());
        L5:
            this.a = r1;
            return r1;
        }
    }

    public static final class j extends com.xiaomi.push.e {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private com.xiaomi.push.a f164a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private b f165a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f166a;
        private boolean b;

        public j() {
            this.f164a = com.xiaomi.push.a.a;
            this.a = -1;
        }

        public static j a(byte[] r1) {
            return (j) new j().a(r1);
        }

        @Override // com.xiaomi.push.e
        public int a() {
            if (this.a >= 0) goto L6;
            b();
        L6:
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public com.xiaomi.push.a m341a() {
            return this.f164a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public b m342a() {
            return this.f165a;
        }

        public j a(com.xiaomi.push.a r2) {
            this.f166a = true;
            this.f164a = r2;
            return this;
        }

        public j a(b r2) {
            r2.getClass();
            this.b = true;
            this.f165a = r2;
            return this;
        }

        @Override // com.xiaomi.push.e
        public j a(com.xiaomi.push.b r3) {
        L2:
            int r0 = r3.m348a();
            if (r0 == 0) goto L13;
            if (r0 != 10) goto L7;
            a(r3.m350a());
            goto L2
        L7:
            if (r0 != 18) goto L9;
            b r1 = new b();
            r3.a(r1);
            a(r1);
            goto L2
        L9:
            if (a(r3, r0) == true) goto L2;
            return this;
        L13:
            return this;
        }

        @Override // com.xiaomi.push.e
        public /* bridge */ /* synthetic */ com.xiaomi.push.e a(com.xiaomi.push.b r1) {
            return a(r1);
        }

        @Override // com.xiaomi.push.e
        public void a(com.xiaomi.push.c r3) {
            if (m343a() == false) goto L6;
            r3.m407a(1, m341a());
        L6:
            if (m344b() == false) goto L9;
            r3.m408a(2, m342a());
            return;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m343a() {
            return this.f166a;
        }

        @Override // com.xiaomi.push.e
        public int b() {
            int r1 = 0;
            if (m343a() == false) goto L6;
            r1 = 0 + com.xiaomi.push.c.a(1, m341a());
        L6:
            if (m344b() == false) goto L8;
            r1 = r1 + com.xiaomi.push.c.a(2, m342a());
        L8:
            this.a = r1;
            return r1;
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        public boolean m344b() {
            return this.b;
        }
    }
}
