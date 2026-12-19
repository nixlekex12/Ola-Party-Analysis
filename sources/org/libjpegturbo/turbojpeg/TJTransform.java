package org.libjpegturbo.turbojpeg;

/* JADX INFO: loaded from: classes12.dex */
public class TJTransform extends Rectangle {
    private static final long serialVersionUID = -127367705761430371L;
    public TJCustomFilter cf;
    public int op;
    public int options;

    public TJTransform() {
    }

    public TJTransform(int r1, int r2, int r3, int r4, int r5, int r6, TJCustomFilter r7) {
        super(r1, r2, r3, r4);
        this.op = r5;
        this.options = r6;
        this.cf = r7;
    }

    public TJTransform(Rectangle r1, int r2, int r3, TJCustomFilter r4) {
        super(r1);
        this.op = r2;
        this.options = r3;
        this.cf = r4;
    }
}
