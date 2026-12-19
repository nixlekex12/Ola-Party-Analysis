package net.ihago.money.api.privilege;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftEffectsRes extends AndroidMessage<GetGiftEffectsRes, Builder> {
    public static final ProtoAdapter<GetGiftEffectsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftEffectsRes> CREATOR = null;
    public static final Long DEFAULT_CACHE_SECS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cache_secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Map<Long, Long> infos;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGiftEffectsRes, Builder> {
        public long cache_secs;
        public Map<Long, Long> infos;
        public Result result;

        public Builder() {
            this.infos = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftEffectsRes build() {
            return new GetGiftEffectsRes(this.result, this.infos, Long.valueOf(this.cache_secs), super.buildUnknownFields());
        }

        public Builder cache_secs(Long r3) {
            this.cache_secs = r3.longValue();
            return this;
        }

        public Builder infos(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftEffectsRes> r0 = ProtoAdapter.newMessageAdapter(GetGiftEffectsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CACHE_SECS = 0L;
    }

    public GetGiftEffectsRes(Result r2, Map<Long, Long> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGiftEffectsRes(Result r2, Map<Long, Long> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.infos = Internal.immutableCopyOf("infos", r3);
        this.cache_secs = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftEffectsRes) == true) goto L8;
        return false;
    L8:
        GetGiftEffectsRes r6 = (GetGiftEffectsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.infos.equals(r6.infos) == false) goto L17;
        if (Internal.equals(this.cache_secs, r6.cache_secs) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.infos.hashCode()) * 37;
        Long r6 = this.cache_secs;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.result = this.result;
        r0.infos = Internal.copyOf(this.infos);
        r0.cache_secs = this.cache_secs.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
