package com.yy.sdk.crashreport;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class ReportInfo implements Serializable {
    public String crashId;
    public String crashType;
    public List<String> fileList;
    public String history;
    public String nyyData;

    public ReportInfo() {
        this.fileList = new ArrayList();
    }

    public static Object deserialize(String r2) throws IOException, ClassNotFoundException {
        ObjectInputStream r0 = new ObjectInputStream(new ByteArrayInputStream(Base64.decode(r2, 0)));
        Object r3 = r0.readObject();
        r0.close();
        return r3;
    }

    public void clearFiles(List<String> r4) {
        Iterator<String> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L24;
        String r0 = r5.next();
        if (r0 == null) goto L4;
        File r1 = new File(r0);
        if (r1.getName().endsWith(".syslog") == true) goto L22;
        if (r1.getName().endsWith(".dmp") == true) goto L22;
        if (r1.getName().endsWith(".symbol") == true) goto L22;
        if (r1.getName().endsWith(".txt") == true) goto L22;
        if (r1.getName().contains(this.crashId) == false) goto L4;
        if (r1.exists() == false) goto L4;
        r1.delete();
        d.h();
    L22:
        if (r1.exists() == false) goto L4;
        r1.delete();
        d.i();
        goto L4
    }

    public String serialize() throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        ObjectOutputStream r1 = new ObjectOutputStream(r0);
        r1.writeObject(this);
        r1.close();
        return Base64.encodeToString(r0.toByteArray(), 0);
    }
}
