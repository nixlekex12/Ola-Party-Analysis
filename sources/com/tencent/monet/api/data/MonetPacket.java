package com.tencent.monet.api.data;

import androidx.annotation.IntRange;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public abstract class MonetPacket {
    protected int mFormat;

    @IntRange
    protected int mHeight;
    private HashMap<String, String> mParams;

    @IntRange
    protected int mWidth;

    @Retention(RetentionPolicy.SOURCE)
    public @interface MonetPacketType {
    }

    public MonetPacket() {
        this.mParams = new HashMap();
    }

    public int format() {
        return this.mFormat;
    }

    @NonNull
    public Map<String, String> getPacketParameter() {
        return this.mParams;
    }

    public int height() {
        return this.mHeight;
    }

    public abstract int packetType();

    public void setPacketParameter(@NonNull String r2, @NonNull String r3) {
        this.mParams.put(r2, r3);
    }

    public int width() {
        return this.mWidth;
    }
}
