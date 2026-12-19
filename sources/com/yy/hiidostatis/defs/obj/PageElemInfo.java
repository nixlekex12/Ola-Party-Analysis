package com.yy.hiidostatis.defs.obj;

import com.yy.hiidostatis.inner.util.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class PageElemInfo extends ParamableElem implements Elem {
    private static final long serialVersionUID = -5734456734934257499L;
    long dtime;
    long ltime;
    String npage;
    String page;
    long stime;

    public PageElemInfo() {
    }

    public PageElemInfo(String r1, String r2, long r3, long r5, long r7) {
        this.page = r1;
        this.npage = r2;
        this.ltime = r3;
        this.dtime = r5;
        this.stime = r7;
    }

    private void readObject(ObjectInputStream r3) throws IOException, ClassNotFoundException {
        this.page = (String) r3.readObject();
        this.npage = (String) r3.readObject();
        this.ltime = r3.readLong();
        this.dtime = r3.readLong();
        this.stime = r3.readLong();
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.writeObject(this.page);
        r3.writeObject(this.npage);
        r3.writeLong(this.ltime);
        r3.writeLong(this.dtime);
        r3.writeLong(this.stime);
    }

    public PageElemInfo copy() {
        PageElemInfo r0 = new PageElemInfo();
        r0.dtime = this.dtime;
        r0.ltime = this.ltime;
        r0.stime = this.stime;
        r0.page = this.page;
        r0.npage = this.npage;
        r0.addParams(new ArrayList(getParams()));
        return r0;
    }

    public long getDelayedTime() {
        return this.dtime;
    }

    public String getDestinationPage() {
        return this.npage;
    }

    public long getLingerTime() {
        return this.ltime;
    }

    public String getPage() {
        return this.page;
    }

    public long getStime() {
        return this.stime;
    }

    @Override // com.yy.hiidostatis.defs.obj.Elem
    public String getStringRep() {
        StringBuilder r0 = new StringBuilder();
        r0.append(n.o(this.page, ":"));
        r0.append(":");
        r0.append(n.o(this.npage, ":"));
        r0.append(":");
        r0.append(this.stime);
        r0.append(":");
        r0.append(this.ltime);
        r0.append(":");
        r0.append(this.dtime);
        r0.append(":");
        String r1 = getConnectedParams();
        if (n.c(r1) == true) goto L6;
        r0.append(n.o(r1, ":"));
    L6:
        return r0.toString();
    }

    public boolean isValid() {
        if (n.c(this.page) == false) goto L5;
    L7:
        return false;
    L5:
        if (n.c(this.npage) == true) goto L7;
        return true;
    }

    public void setDestinationPage(String r1) {
        this.npage = r1;
    }

    public void setDtime(long r1) {
        this.dtime = r1;
    }

    public void setLtime(long r1) {
        this.ltime = r1;
    }

    public void setPage(String r1) {
        this.page = r1;
    }

    public void setStime(long r1) {
        this.stime = r1;
    }

    public String toString() {
        return " page=" + this.page + ", dest page=" + this.npage + ", stime=" + this.stime + ", lingertime=" + this.ltime + ", dtime=" + this.dtime;
    }
}
