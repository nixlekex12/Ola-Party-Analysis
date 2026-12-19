package com.yy.base.okhttp.cookie.store;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.Cookie;

/* JADX INFO: loaded from: classes5.dex */
public class SerializableHttpCookie implements Serializable {
    private static final long serialVersionUID = 6374381323722046732L;
    private transient Cookie clientCookie;
    private final transient Cookie cookie;

    public SerializableHttpCookie(Cookie r1) {
        this.cookie = r1;
    }

    private void readObject(ObjectInputStream r10) throws IOException, ClassNotFoundException {
        String r0 = (String) r10.readObject();
        String r1 = (String) r10.readObject();
        long r2 = r10.readLong();
        String r4 = (String) r10.readObject();
        String r5 = (String) r10.readObject();
        boolean r6 = r10.readBoolean();
        boolean r7 = r10.readBoolean();
        boolean r8 = r10.readBoolean();
        r10.readBoolean();
        Cookie.Builder r11 = new Cookie.Builder().name(r0).value(r1).expiresAt(r2);
        if (r8 == false) goto L5;
        Cookie.Builder r12 = r11.hostOnlyDomain(r4);
    L6:
        Cookie.Builder r13 = r12.path(r5);
        if (r6 == false) goto L9;
        r13 = r13.secure();
    L9:
        if (r7 == false) goto L11;
        r13 = r13.httpOnly();
    L11:
        this.clientCookie = r13.build();
        return;
    L5:
        r12 = r11.domain(r4);
        goto L6
    }

    private void writeObject(ObjectOutputStream r3) throws IOException {
        r3.writeObject(this.cookie.name());
        r3.writeObject(this.cookie.value());
        r3.writeLong(this.cookie.expiresAt());
        r3.writeObject(this.cookie.domain());
        r3.writeObject(this.cookie.path());
        r3.writeBoolean(this.cookie.secure());
        r3.writeBoolean(this.cookie.httpOnly());
        r3.writeBoolean(this.cookie.hostOnly());
        r3.writeBoolean(this.cookie.persistent());
    }

    public Cookie getCookie() {
        Cookie r0 = this.cookie;
        Cookie r1 = this.clientCookie;
        if (r1 != null) goto L5;
        return r0;
    L5:
        return r1;
    }
}
