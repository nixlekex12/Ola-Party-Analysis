package com.yy.hiyo.proto.thirdnotify;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    public static final a a = null;
    public static final a b = null;
    public static final a c = null;
    public static final a d = null;
    public static final a e = null;
    public static final a f = null;
    public static final a g = null;
    public static final a h = null;
    public static final a i = null;

    public static class a {
        public final String a;
        public final long b;

        public a(String r1, long r2) {
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            this.a = r1;
            this.b = r2;
        }

        public boolean equals(Object r6) {
            if (r6 != this) goto L6;
            return true;
        L6:
            if ((r6 instanceof a) == false) goto L15;
            a r7 = (a) r6;
            if (this.a.equals(r7.a) == true) goto L10;
        L12:
            return false;
        L10:
            if (this.b != r7.b) goto L12;
            return true;
        L15:
            return super.equals(r6);
        }

        public int hashCode() {
            return ((this.a.hashCode() * 17) + 11) + (((int) this.b) * 19);
        }
    }

    static {
        a = new a("net.ihago.turnover.srv.notice", 4042323043L);
        b = new a("net.ihago.turnover.srv.notice", 4042324835L);
        c = new a("net.ihago.turnover.srv.notice", 4042393955L);
        d = new a("net.ihago.turnover.srv.notice", 4042389859L);
        e = new a("net.ihago.turnover.srv.notice", 4042392419L);
        f = new a("net.ihago.turnover.srv.notice", 4042323555L);
        g = new a("net.ihago.turnover.srv.notice", 4042389603L);
        h = new a("net.ihago.turnover.srv.notice", 4042390115L);
        i = new a("net.ihago.turnover.srv.notice", 4042390371L);
    }
}
