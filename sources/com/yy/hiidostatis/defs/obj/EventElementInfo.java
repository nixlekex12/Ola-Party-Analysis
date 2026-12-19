package com.yy.hiidostatis.defs.obj;

import com.yy.hiidostatis.inner.util.n;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class EventElementInfo extends ParamableElem implements Elem {
    private static final long serialVersionUID = 7740962417443813455L;
    String cid;
    int ctype;
    String cvalue;
    private Property property;

    public EventElementInfo(String r2, int r3) {
        this.property = new Property();
        this.cid = r2;
        this.ctype = 1;
        this.cvalue = Integer.toString(r3);
    }

    public EventElementInfo(String r2, String r3) {
        this.property = new Property();
        this.cid = r2;
        this.ctype = 0;
        this.cvalue = r3;
    }

    private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
        this.cid = (String) r2.readObject();
        this.ctype = r2.readInt();
        this.cvalue = r2.readUTF();
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        r2.writeObject(this.cid);
        r2.writeInt(this.ctype);
        r2.writeUTF(this.cvalue);
    }

    public String getCustomValue() {
        return this.cvalue;
    }

    public String getEventId() {
        return this.cid;
    }

    public int getEventType() {
        return this.ctype;
    }

    public Property getProperty() {
        return this.property;
    }

    @Override // com.yy.hiidostatis.defs.obj.Elem
    public String getStringRep() {
        StringBuilder r0 = new StringBuilder();
        r0.append(n.o(this.cid, ":"));
        r0.append(":");
        r0.append(this.ctype);
        r0.append(":");
        r0.append(n.o(this.cvalue, ":"));
        r0.append(":");
        String r1 = getConnectedParams();
        if (n.c(r1) == true) goto L5;
        r0.append(n.o(r1, ":"));
    L5:
        r0.append(":");
        Property r2 = this.property;
        if (r2 != null) goto L8;
        String r3 = null;
    L10:
        if (n.c(r3) == true) goto L13;
        r0.append(n.o(r3, ":"));
    L13:
        return r0.toString();
    L8:
        r3 = r2.getConnectedPropertys();
        goto L10
    }

    void setCid(String r1) {
        this.cid = r1;
    }

    void setCtype(int r1) {
        this.ctype = r1;
    }

    public void setCustomValue(String r5) {
        if (this.ctype == 1) goto L10;
    L8:
        this.cvalue = r5;
        return;
    L10:
        Long.parseLong(r5);     // Catch: NumberFormatException -> L6
    L6:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Input arg error %s for %s", new Object[]{r5, e});
        goto L8
    }

    public void setProperty(Property r1) {
        this.property = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("eventId=");
        r0.append(this.cid);
        r0.append(", event type=");
        if (this.ctype != 0) goto L5;
        String r1 = "Custom";
    L6:
        r0.append(r1);
        r0.append(", value=");
        r0.append(this.cvalue);
        return r0.toString();
    L5:
        r1 = "Times";
        goto L6
    }
}
