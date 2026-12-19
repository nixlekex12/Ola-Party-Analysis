package com.tradplus.ads.common.serialization;

import com.tradplus.ads.common.serialization.serializer.JSONSerializer;
import com.tradplus.ads.common.serialization.serializer.SerializeWriter;
import com.tradplus.ads.common.serialization.serializer.SerializerFeature;
import java.io.Closeable;
import java.io.Flushable;
import java.io.Writer;

/* JADX INFO: loaded from: classes4.dex */
public class JSONWriter implements Closeable, Flushable {
    private JSONStreamContext context;
    private JSONSerializer serializer;
    private SerializeWriter writer;

    public JSONWriter(Writer r2) {
        SerializeWriter r0 = new SerializeWriter(r2);
        this.writer = r0;
        this.serializer = new JSONSerializer(r0);
    }

    private void afterWrite() {
        JSONStreamContext r0 = this.context;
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

    private void beforeWrite() {
        JSONStreamContext r0 = this.context;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.state;
        if (r1 != 1002) goto L8;
        SerializeWriter r2 = this.writer;
        int r3 = 58;
    L14:
        r2.write(r3);
        return;
    L8:
        if (r1 != 1003) goto L10;
    L12:
        r2 = this.writer;
        r3 = 44;
        goto L14
    L10:
        if (r1 == 1005) goto L12;
    }

    private void beginStructure() {
        int r0 = this.context.state;
        switch(r0) {
            case 1001: goto L10;
            case 1002: goto L7;
            case 1003: goto L5;
            case 1004: goto L10;
            case 1005: goto L6;
            default: goto L5;
        };
    L6:
        SerializeWriter r1 = this.writer;
        int r2 = 44;
    L8:
        r1.write(r2);
        return;
    L7:
        r1 = this.writer;
        r2 = 58;
        goto L8
    L10:
        return;
    L5:
        throw new JSONException("illegal state : " + r0);
    }

    private void endStructure() {
        JSONStreamContext r0 = this.context.parent;
        this.context = r0;
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = r0.state;
        int r3 = 1002;
        if (r1 == 1001) goto L13;
        if (r1 != 1002) goto L9;
        r3 = 1003;
        goto L13
    L9:
        if (r1 == 1004) goto L11;
        r3 = -1;
        goto L13
    L11:
        r3 = 1005;
    L13:
        if (r3 == (-1)) goto L16;
        r0.state = r3;
        return;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.writer.close();
    }

    public void endArray() {
        this.writer.write(93);
        endStructure();
    }

    public void endObject() {
        this.writer.write(125);
        endStructure();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.writer.flush();
    }

    public void jsonCfg(SerializerFeature r2, boolean r3) {
        this.writer.jsonCfg(r2, r3);
    }

    public void startArray() {
        if (this.context == null) goto L5;
        beginStructure();
    L5:
        this.context = new JSONStreamContext(this.context, 1004);
        this.writer.write(91);
    }

    public void startObject() {
        if (this.context == null) goto L5;
        beginStructure();
    L5:
        this.context = new JSONStreamContext(this.context, 1001);
        this.writer.write(123);
    }

    @Deprecated
    public void writeEndArray() {
        endArray();
    }

    @Deprecated
    public void writeEndObject() {
        endObject();
    }

    public void writeKey(String r1) {
        writeObject(r1);
    }

    public void writeObject(Object r2) {
        beforeWrite();
        this.serializer.write(r2);
        afterWrite();
    }

    public void writeObject(String r2) {
        beforeWrite();
        this.serializer.write(r2);
        afterWrite();
    }

    @Deprecated
    public void writeStartArray() {
        startArray();
    }

    @Deprecated
    public void writeStartObject() {
        startObject();
    }

    public void writeValue(Object r1) {
        writeObject(r1);
    }
}
