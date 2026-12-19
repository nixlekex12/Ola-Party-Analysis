package com.tradplus.ads.common.serialization.parser;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class DefaultExtJSONParser extends DefaultJSONParser {
    public DefaultExtJSONParser(String r2) {
        this(r2, ParserConfig.getGlobalInstance());
    }

    public DefaultExtJSONParser(String r1, ParserConfig r2) {
        super(r1, r2);
    }

    public DefaultExtJSONParser(String r1, ParserConfig r2, int r3) {
        super(r1, r2, r3);
    }

    public DefaultExtJSONParser(char[] r1, int r2, ParserConfig r3, int r4) {
        super(r1, r2, r3, r4);
    }
}
