package com.huawei.secure.android.common.xml;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

/* JADX INFO: loaded from: classes4.dex */
public class DocumentBuilderFactorySecurity {
    public DocumentBuilderFactorySecurity() {
    }

    public static DocumentBuilderFactory getInstance() throws ParserConfigurationException, NullPointerException {
        DocumentBuilderFactory r0 = DocumentBuilderFactory.newInstance();
        r0.setFeature("http://xml.org/sax/features/namespaces", true);
        r0.setFeature("http://xml.org/sax/features/validation", false);
        r0.setExpandEntityReferences(false);
        return r0;
    }
}
