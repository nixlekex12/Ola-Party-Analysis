package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferCodec implements ObjectSerializer, ObjectDeserializer {
    public static final ByteBufferCodec instance = null;

    public static class ByteBufferBean {
        public byte[] array;
        public int limit;
        public int position;

        public ByteBufferBean() {
        }

        public ByteBuffer byteBuffer() {
            ByteBuffer r0 = ByteBuffer.wrap(this.array);
            r0.limit(this.limit);
            r0.position(this.position);
            return r0;
        }
    }

    static {
        instance = new ByteBufferCodec();
    }

    public ByteBufferCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3) {
        return (T) ((ByteBufferBean) r1.parseObject(ByteBufferBean.class)).byteBuffer();
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 14;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        ByteBuffer r6 = (ByteBuffer) r2;
        byte[] r7 = r6.array();
        SerializeWriter r8 = r1.out;
        r8.write(123);
        r8.writeFieldName("array");
        r8.writeByteArray(r7);
        r8.writeFieldValue(',', "limit", r6.limit());
        r8.writeFieldValue(',', "position", r6.position());
        r8.write(125);
    }
}
