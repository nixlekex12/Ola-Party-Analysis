package com.huawei.secure.android.common.xml;

import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public class XmlPullParserFactorySecurity {
    public XmlPullParserFactorySecurity() {
    }

    public static XmlPullParserFactory getInstance() throws XmlPullParserException {
        XmlPullParserFactory r0 = XmlPullParserFactory.newInstance();
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#report-namespace-prefixes", false);
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", true);
        r0.setFeature("http://xmlpull.org/v1/doc/features.html#validation", false);
        return r0;
    }
}
