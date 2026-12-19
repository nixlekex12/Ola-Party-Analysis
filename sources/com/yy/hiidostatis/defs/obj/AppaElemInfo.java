package com.yy.hiidostatis.defs.obj;

import com.yy.hiidostatis.inner.util.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class AppaElemInfo extends ParamableElem implements Elem {
    private static final long serialVersionUID = 5075819899173282579L;
    long dtime;
    long ftime;
    long ltime;
    long stime;

    public AppaElemInfo() {
    }

    public AppaElemInfo(long r1, long r3, long r5, long r7) {
        this.stime = r1;
        this.ftime = r3;
        this.ltime = r5;
        this.dtime = r7;
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        this.stime = r3.readLong();
        this.ftime = r3.readLong();
        this.ltime = r3.readLong();
        this.dtime = r3.readLong();
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.writeLong(this.stime);
        r3.writeLong(this.ftime);
        r3.writeLong(this.ltime);
        r3.writeLong(this.dtime);
    }

    public AppaElemInfo copy() {
        AppaElemInfo r0 = new AppaElemInfo();
        r0.dtime = this.dtime;
        r0.ftime = this.ftime;
        r0.ltime = this.ltime;
        r0.stime = this.stime;
        r0.addParams(new ArrayList(getParams()));
        return r0;
    }

    public long getDelayedTime() {
        return this.dtime;
    }

    public long getFtime() {
        return this.ftime;
    }

    public long getLingerTime() {
        return this.ltime;
    }

    public long getStime() {
        return this.stime;
    }

    @Override // com.yy.hiidostatis.defs.obj.Elem
    public String getStringRep() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.stime);
        r0.append(":");
        r0.append(this.ftime);
        r0.append(":");
        r0.append(this.ltime);
        r0.append(":");
        r0.append(this.dtime);
        r0.append(":");
        String r2 = getConnectedParams();
        if (n.c(r2) == true) goto L6;
        r0.append(n.o(r2, ":"));
    L6:
        return r0.toString();
    }

    public void setDtime(long r1) {
        this.dtime = r1;
    }

    public void setFtime(long r1) {
        this.ftime = r1;
    }

    public void setLingerTime(long r1) {
        this.ltime = r1;
    }

    public void setStime(long r1) {
        this.stime = r1;
    }

    public String toString() {
        return "stime=" + this.stime + " ftime(millis)=" + this.ftime + " ltime(millis)=" + this.ltime + " dtime(millis)=" + this.dtime;
    }
}
