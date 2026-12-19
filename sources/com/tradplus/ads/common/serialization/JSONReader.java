package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONReaderScanner;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.Closeable;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class JSONReader implements Closeable {
    private JSONStreamContext context;
    private final DefaultJSONParser parser;

    public JSONReader(DefaultJSONParser r1) {
        this.parser = r1;
    }

    public JSONReader(JSONLexer r2) {
        this(new DefaultJSONParser(r2));
    }

    public JSONReader(Reader r2) {
        this(r2, new Feature[0]);
    }

    public JSONReader(Reader r4, Feature... r5) {
        this(new JSONReaderScanner(r4));
        int r6 = r5.length;
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L5;
        jsonCfg(r5[r0], true);
        r0 = r0 + 1;
        goto L3
    }

    private void endStructure() {
        JSONStreamContext r0 = this.context.parent;
        this.context = r0;
        if (r0 != null) goto L6;
        return;
    L6:
        switch(r0.state) {
            case 1001: goto L10;
            case 1002: goto L9;
            case 1003: goto L10;
            case 1004: goto L8;
            default: goto L7;
        };
    L7:
        int r1 = -1;
    L11:
        if (r1 == (-1)) goto L14;
        r0.state = r1;
        return;
    L14:
        return;
    L8:
        r1 = 1005;
        goto L11
    L9:
        r1 = 1003;
        goto L11
    L10:
        r1 = 1002;
        goto L11
    }

    private void readAfter() {
        JSONStreamContext r0 = this.context;
        int r1 = r0.state;
        switch(r1) {
            case 1001: goto L9;
            case 1002: goto L8;
            case 1003: goto L9;
            case 1004: goto L7;
            case 1005: goto L6;
            default: goto L5;
        };
    L6:
        int r2 = -1;
    L10:
        if (r2 == (-1)) goto L13;
        r0.state = r2;
        return;
    L13:
        return;
    L7:
        r2 = 1005;
        goto L10
    L8:
        r2 = 1003;
        goto L10
    L9:
        r2 = 1002;
        goto L10
    L5:
        throw new JSONException("illegal state : " + r1);
    }

    private void readBefore() {
        int r0 = this.context.state;
        int r1 = 16;
        switch(r0) {
            case 1001: goto L11;
            case 1002: goto L8;
            case 1003: goto L7;
            case 1004: goto L11;
            case 1005: goto L6;
            default: goto L5;
        };
    L6:
        DefaultJSONParser r2 = this.parser;
    L9:
        r2.accept(r1);
        return;
    L7:
        this.parser.accept(16, 18);
        return;
    L8:
        r2 = this.parser;
        r1 = 17;
        goto L9
    L11:
        return;
    L5:
        throw new JSONException("illegal state : " + r0);
    }

    private void startStructure() {
        switch(this.context.state) {
            case 1001: goto L10;
            case 1002: goto L7;
            case 1003: goto L6;
            case 1004: goto L10;
            case 1005: goto L6;
            default: goto L5;
        };
    L6:
        DefaultJSONParser r0 = this.parser;
        int r1 = 16;
    L8:
        r0.accept(r1);
        return;
    L7:
        r0 = this.parser;
        r1 = 17;
        goto L8
    L10:
        return;
    L5:
        throw new JSONException("illegal state : " + this.context.state);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.parser.close();
    }

    public void endArray() {
        this.parser.accept(15);
        endStructure();
    }

    public void endObject() {
        this.parser.accept(13);
        endStructure();
    }

    public Locale getLocal() {
        return this.parser.lexer.getLocale();
    }

    public TimeZone getTimzeZone() {
        return this.parser.lexer.getTimeZone();
    }

    public boolean hasNext() {
        if (this.context == null) goto L19;
        int r0 = this.parser.lexer.token();
        int r1 = this.context.state;
        switch(r1) {
            case 1001: goto L14;
            case 1002: goto L7;
            case 1003: goto L14;
            case 1004: goto L9;
            case 1005: goto L9;
            default: goto L7;
        };
    L7:
        throw new JSONException("illegal state : " + r1);
    L9:
        if (r0 != 15) goto L20;
        return false;
    L20:
        return true;
    L14:
        if (r0 != 13) goto L21;
        return false;
    L21:
        return true;
    L19:
        throw new JSONException("context is null");
    }

    public void jsonCfg(Feature r2, boolean r3) {
        this.parser.jsonCfg(r2, r3);
    }

    public int peek() {
        return this.parser.lexer.token();
    }

    public Integer readInteger() {
        if (this.context != null) goto L5;
        Object r0 = this.parser.parse();
    L7:
        return TypeUtils.castToInt(r0);
    L5:
        readBefore();
        r0 = this.parser.parse();
        readAfter();
        goto L7
    }

    public Long readLong() {
        if (this.context != null) goto L5;
        Object r0 = this.parser.parse();
    L7:
        return TypeUtils.castToLong(r0);
    L5:
        readBefore();
        r0 = this.parser.parse();
        readAfter();
        goto L7
    }

    public Object readObject() {
        if (this.context == null) goto L5;
        readBefore();
        int r0 = this.context.state;
        if (r0 != 1001) goto L9;
    L11:
        Object r1 = this.parser.parseKey();
    L12:
        readAfter();
        return r1;
    L9:
        if (r0 == 1003) goto L11;
        r1 = this.parser.parse();
        goto L12
    L5:
        return this.parser.parse();
    }

    public <T> T readObject(TypeReference<T> r1) {
        return (T) readObject(r1.getType());
    }

    public <T> T readObject(Class<T> r2) {
        if (this.context == null) goto L5;
        readBefore();
        T r3 = (T) this.parser.parseObject(r2);
        readAfter();
        return r3;
    L5:
        return (T) this.parser.parseObject(r2);
    }

    public <T> T readObject(Type r2) {
        if (this.context == null) goto L5;
        readBefore();
        T r3 = (T) this.parser.parseObject(r2);
        readAfter();
        return r3;
    L5:
        return (T) this.parser.parseObject(r2);
    }

    public Object readObject(Map r2) {
        if (this.context == null) goto L5;
        readBefore();
        Object r3 = this.parser.parseObject(r2);
        readAfter();
        return r3;
    L5:
        return this.parser.parseObject(r2);
    }

    public void readObject(Object r2) {
        if (this.context != null) goto L6;
        this.parser.parseObject(r2);
        return;
    L6:
        readBefore();
        this.parser.parseObject(r2);
        readAfter();
    }

    public String readString() {
        if (this.context != null) goto L5;
        Object r0 = this.parser.parse();
    L13:
        return TypeUtils.castToString(r0);
    L5:
        readBefore();
        JSONLexer r1 = this.parser.lexer;
        if (this.context.state == 1001) goto L8;
    L10:
        r0 = this.parser.parse();
    L11:
        readAfter();
        goto L13
    L8:
        if (r1.token() != 18) goto L10;
        String r2 = r1.stringVal();
        r1.nextToken();
        r0 = r2;
        goto L11
    }

    public void setLocale(Locale r2) {
        this.parser.lexer.setLocale(r2);
    }

    public void setTimzeZone(TimeZone r2) {
        this.parser.lexer.setTimeZone(r2);
    }

    public void startArray() {
        if (this.context != null) goto L5;
        JSONStreamContext r0 = new JSONStreamContext(null, 1004);
    L6:
        this.context = r0;
        this.parser.accept(14);
        return;
    L5:
        startStructure();
        r0 = new JSONStreamContext(this.context, 1004);
        goto L6
    }

    public void startObject() {
        if (this.context != null) goto L5;
        JSONStreamContext r0 = new JSONStreamContext(null, 1001);
    L6:
        this.context = r0;
        this.parser.accept(12, 18);
        return;
    L5:
        startStructure();
        r0 = new JSONStreamContext(this.context, 1001);
        goto L6
    }
}
