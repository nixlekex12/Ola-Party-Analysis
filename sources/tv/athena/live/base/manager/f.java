package tv.athena.live.base.manager;

/* JADX INFO: loaded from: classes12.dex */
class f {
    private Class<? extends tv.athena.live.base.arch.a> a;
    private String b;
    private androidx.collection.a<String, Integer> c;

    f() {
        this.c = new androidx.collection.a();
    }

    public Class<? extends tv.athena.live.base.arch.a> a() {
        return this.a;
    }

    public androidx.collection.a<String, Integer> b() {
        return this.c;
    }

    public void c(Class<? extends tv.athena.live.base.arch.a> r1) {
        this.a = r1;
    }

    public void d(androidx.collection.a<String, Integer> r1) {
        this.c = r1;
    }

    public String toString() {
        return "ComponentInfo{className=" + this.a + ", name='" + this.b + "', viewResIds=" + this.c + '}';
    }
}
