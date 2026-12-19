package net.ihago.ktv.api.biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KaraokeStartSingRsp extends AndroidMessage<KaraokeStartSingRsp, Builder> {
    public static final ProtoAdapter<KaraokeStartSingRsp> ADAPTER = null;
    public static final Parcelable.Creator<KaraokeStartSingRsp> CREATOR = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ktv.api.biz.CommonRetInfo#ADAPTER", tag = 1)
    public final CommonRetInfo common_ret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, Integer> compressor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> equalizer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.REPEATED, tag = 6)
    public final List<Float> limiter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, Float> sound_parameters;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer version;

    public static final class Builder extends Message.Builder<KaraokeStartSingRsp, Builder> {
        public CommonRetInfo common_ret;
        public Map<String, Integer> compressor;
        public List<Integer> equalizer;
        public List<Float> limiter;
        public Map<String, Float> sound_parameters;
        public int version;

        public Builder() {
            this.sound_parameters = Internal.newMutableMap();
            this.equalizer = Internal.newMutableList();
            this.compressor = Internal.newMutableMap();
            this.limiter = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KaraokeStartSingRsp build() {
            return new KaraokeStartSingRsp(this.common_ret, Integer.valueOf(this.version), this.sound_parameters, this.equalizer, this.compressor, this.limiter, super.buildUnknownFields());
        }

        public Builder common_ret(CommonRetInfo r1) {
            this.common_ret = r1;
            return this;
        }

        public Builder compressor(Map<String, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.compressor = r1;
            return this;
        }

        public Builder equalizer(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.equalizer = r1;
            return this;
        }

        public Builder limiter(List<Float> r1) {
            Internal.checkElementsNotNull(r1);
            this.limiter = r1;
            return this;
        }

        public Builder sound_parameters(Map<String, Float> r1) {
            Internal.checkElementsNotNull(r1);
            this.sound_parameters = r1;
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<KaraokeStartSingRsp> r0 = ProtoAdapter.newMessageAdapter(KaraokeStartSingRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_VERSION = 0;
    }

    public KaraokeStartSingRsp(CommonRetInfo r9, Integer r10, Map<String, Float> r11, List<Integer> r12, Map<String, Integer> r13, List<Float> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public KaraokeStartSingRsp(CommonRetInfo r2, Integer r3, Map<String, Float> r4, List<Integer> r5, Map<String, Integer> r6, List<Float> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.common_ret = r2;
        this.version = r3;
        this.sound_parameters = Internal.immutableCopyOf("sound_parameters", r4);
        this.equalizer = Internal.immutableCopyOf("equalizer", r5);
        this.compressor = Internal.immutableCopyOf("compressor", r6);
        this.limiter = Internal.immutableCopyOf("limiter", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KaraokeStartSingRsp) == true) goto L8;
        return false;
    L8:
        KaraokeStartSingRsp r6 = (KaraokeStartSingRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.common_ret, r6.common_ret) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        if (this.sound_parameters.equals(r6.sound_parameters) == false) goto L23;
        if (this.equalizer.equals(r6.equalizer) == false) goto L23;
        if (this.compressor.equals(r6.compressor) == false) goto L23;
        if (this.limiter.equals(r6.limiter) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        CommonRetInfo r2 = this.common_ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((((r5 + r3) * 37) + this.sound_parameters.hashCode()) * 37) + this.equalizer.hashCode()) * 37) + this.compressor.hashCode()) * 37) + this.limiter.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.common_ret = this.common_ret;
        r0.version = this.version.intValue();
        r0.sound_parameters = Internal.copyOf(this.sound_parameters);
        r0.equalizer = Internal.copyOf(this.equalizer);
        r0.compressor = Internal.copyOf(this.compressor);
        r0.limiter = Internal.copyOf(this.limiter);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
