package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface ObjectDeserializer {
    <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3);

    int getFastMatchToken();
}
