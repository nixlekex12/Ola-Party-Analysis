package com.bykv.vk.openvk.component.video.pvs.icD.NB;

import com.bykv.vk.openvk.component.video.pvs.icD.Mxy;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs {
    NB icD;
    List<Mxy.icD> pvs;

    public pvs() {
    }

    public abstract InputStream Jd();

    public abstract String NB();

    public abstract boolean icD();

    public abstract int pvs();

    protected Mxy.icD pvs(String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        List<Mxy.icD> r1 = this.pvs;
        if (r1 != null) goto L8;
    L15:
        return null;
    L8:
        if (r1.size() <= 0) goto L15;
        Iterator<Mxy.icD> r2 = this.pvs.iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        Mxy.icD r3 = r2.next();
        if (r5.equals(r3.pvs) == false) goto L11;
        return r3;
    }

    protected String pvs(int r1) {
        switch(r1) {
            case 200: goto L41;
            case 201: goto L40;
            case 202: goto L39;
            case 203: goto L38;
            case 204: goto L37;
            case 205: goto L36;
            case 206: goto L35;
            default: goto L3;
        };
    L3:
        switch(r1) {
            case 300: goto L34;
            case 301: goto L33;
            case 302: goto L32;
            case 303: goto L31;
            case 304: goto L30;
            case 305: goto L29;
            default: goto L4;
        };
    L4:
        switch(r1) {
            case 400: goto L28;
            case 401: goto L27;
            case 402: goto L26;
            case 403: goto L25;
            case 404: goto L24;
            case 405: goto L23;
            case 406: goto L22;
            case 407: goto L21;
            case 408: goto L20;
            case 409: goto L19;
            case 410: goto L18;
            case 411: goto L17;
            case 412: goto L16;
            case 413: goto L15;
            case 414: goto L14;
            case 415: goto L13;
            default: goto L5;
        };
    L5:
        switch(r1) {
            case 500: goto L12;
            case 501: goto L11;
            case 502: goto L10;
            case 503: goto L9;
            case 504: goto L8;
            case 505: goto L7;
            default: goto L6;
        };
    L6:
        return "";
    L7:
        return "HTTP Version Not Supported";
    L8:
        return "Gateway Timeout";
    L9:
        return "Service Unavailable";
    L10:
        return "Bad Gateway";
    L11:
        return "Not Implemented";
    L12:
        return "Internal Server Error";
    L13:
        return "Unsupported Media Type";
    L14:
        return "Request-URI Too Large";
    L15:
        return "Request Entity Too Large";
    L16:
        return "Precondition Failed";
    L17:
        return "Length Required";
    L18:
        return "Gone";
    L19:
        return "Conflict";
    L20:
        return "Request Time-Out";
    L21:
        return "Proxy Authentication Required";
    L22:
        return "Not Acceptable";
    L23:
        return "Method Not Allowed";
    L24:
        return "Not Found";
    L25:
        return "Forbidden";
    L26:
        return "Payment Required";
    L27:
        return "Unauthorized";
    L28:
        return "Bad Request";
    L29:
        return "Use Proxy";
    L30:
        return "Not Modified";
    L31:
        return "See Other";
    L32:
        return "Temporary Redirect";
    L33:
        return "Moved Permanently";
    L34:
        return "Multiple Choices";
    L35:
        return "Partial Content";
    L36:
        return "Reset Content";
    L37:
        return "No Content";
    L38:
        return "Non-Authoritative";
    L39:
        return "Accepted";
    L40:
        return "Created";
    L41:
        return "OK";
    }

    public abstract String pvs(String r1, String r2);

    public abstract String sUS();

    public abstract List<Mxy.icD> vG();

    public NB yiw() {
        return this.icD;
    }
}
