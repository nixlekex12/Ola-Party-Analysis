package com.tradplus.ads.common.serialization.parser.deserializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public interface PropertyProcessable extends ParseProcess {
    void apply(String r1, Object r2);

    Type getType(String r1);
}
