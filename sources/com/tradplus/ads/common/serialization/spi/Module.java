package com.tradplus.ads.common.serialization.spi;

import com.tradplus.ads.common.serialization.parser.ParserConfig;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.serializer.ObjectSerializer;
import com.tradplus.ads.common.serialization.serializer.SerializeConfig;

/* JADX INFO: loaded from: classes4.dex */
public interface Module {
    ObjectDeserializer createDeserializer(ParserConfig r1, Class r2);

    ObjectSerializer createSerializer(SerializeConfig r1, Class r2);
}
