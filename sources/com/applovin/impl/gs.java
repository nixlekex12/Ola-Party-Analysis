package com.applovin.impl;

import android.util.Xml;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.TimeUnit;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class gs {
    private final com.applovin.impl.sdk.t a;
    private Stack b;
    private StringBuilder c;
    private long d;
    private b e;

    class a implements ContentHandler {
        final /* synthetic */ gs a;

        a(gs r1) {
            this.a = r1;
        }

        @Override // org.xml.sax.ContentHandler
        public void characters(char[] r2, int r3, int r4) {
            String r5 = new String(Arrays.copyOfRange(r2, r3, r4)).trim();
            if (StringUtils.isValidString(r5) == false) goto L6;
            gs.e(this.a).append(r5);
            return;
        }

        @Override // org.xml.sax.ContentHandler
        public void endDocument() {
            long r0 = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - gs.b(this.a);
            gs.a(this.a);
            if (com.applovin.impl.sdk.t.a() == false) goto L6;
            gs.a(this.a).a("XmlParser", "Finished parsing in " + r0 + " seconds");
            return;
        }

        @Override // org.xml.sax.ContentHandler
        public void endElement(String r1, String r2, String r3) {
            gs r4 = this.a;
            gs.a(r4, (b) gs.c(r4).pop());
            gs.d(this.a).d(gs.e(this.a).toString().trim());
            gs.e(this.a).setLength(0);
        }

        @Override // org.xml.sax.ContentHandler
        public void endPrefixMapping(String r1) {
        }

        @Override // org.xml.sax.ContentHandler
        public void ignorableWhitespace(char[] r1, int r2, int r3) {
        }

        @Override // org.xml.sax.ContentHandler
        public void processingInstruction(String r1, String r2) {
        }

        @Override // org.xml.sax.ContentHandler
        public void setDocumentLocator(Locator r1) {
        }

        @Override // org.xml.sax.ContentHandler
        public void skippedEntity(String r1) {
        }

        @Override // org.xml.sax.ContentHandler
        public void startDocument() {
            gs.a(this.a);
            if (com.applovin.impl.sdk.t.a() == false) goto L5;
            gs.a(this.a).a("XmlParser", "Begin parsing...");
        L5:
            gs.a(this.a, TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()));
        }

        @Override // org.xml.sax.ContentHandler
        public void startElement(String r2, String r3, String r4, Attributes r5) {
        L11:
            e = move-exception;
            gs.a(this.a);
            if (com.applovin.impl.sdk.t.a() == false) goto L16;
            gs.a(this.a).a("XmlParser", "Unable to process element <" + r3 + ">", e);
        L16:
            throw new SAXException("Failed to start element", e);
        L3:
            if (gs.c(this.a).isEmpty() == true) goto L5;
            b r6 = (b) gs.c(this.a).peek();     // Catch: Exception -> L11
        L6:
            b r7 = new b(r3, gs.a(this.a, r5), r6);     // Catch: Exception -> L11
            if (r6 == null) goto L9;
            r6.a(r7);     // Catch: Exception -> L11
        L9:
            gs.c(this.a).push(r7);     // Catch: Exception -> L11
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // org.xml.sax.ContentHandler
        public void startPrefixMapping(String r1, String r2) {
        }
    }

    private static class b extends fs {
        b(String r1, Map r2, fs r3) {
            super(r1, r2, r3);
        }

        void a(fs r2) {
            if (r2 == null) goto L6;
            this.e.add(r2);
            return;
        L6:
            throw new IllegalArgumentException("None specified.");
        }

        void d(String r1) {
            this.d = r1;
        }
    }

    gs(com.applovin.impl.sdk.k r2) {
        if (r2 == null) goto L7;
        this.a = r2.L();
        return;
    L7:
        throw new IllegalArgumentException("No sdk specified.");
    }

    static /* synthetic */ long a(gs r0, long r1) {
        r0.d = r1;
        return r1;
    }

    public static fs a(String r1, com.applovin.impl.sdk.k r2) {
        return new gs(r2).a(r1);
    }

    static /* synthetic */ b a(gs r0, b r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ com.applovin.impl.sdk.t a(gs r0) {
        return r0.a;
    }

    static /* synthetic */ Map a(gs r0, Attributes r1) {
        return r0.a(r1);
    }

    private Map a(Attributes r6) {
        if (r6 == null) goto L8;
        int r0 = r6.getLength();
        HashMap r1 = new HashMap(r0);
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L6;
        r1.put(r6.getQName(r2), r6.getValue(r2));
        r2 = r2 + 1;
        goto L4
    L6:
        return r1;
    L8:
        return Collections.emptyMap();
    }

    static /* synthetic */ long b(gs r2) {
        return r2.d;
    }

    static /* synthetic */ Stack c(gs r0) {
        return r0.b;
    }

    static /* synthetic */ b d(gs r0) {
        return r0.e;
    }

    static /* synthetic */ StringBuilder e(gs r0) {
        return r0.c;
    }

    public fs a(String r2) {
        if (r2 == null) goto L9;
        this.c = new StringBuilder();
        this.b = new Stack();
        this.e = null;
        Xml.parse(r2, new a(this));
        b r3 = this.e;
        if (r3 == null) goto L7;
        return r3;
    L7:
        throw new SAXException("Unable to parse XML into node");
    L9:
        throw new IllegalArgumentException("Unable to parse. No XML specified.");
    }
}
