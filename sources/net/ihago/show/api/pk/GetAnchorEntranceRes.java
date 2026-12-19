package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAnchorEntranceRes extends AndroidMessage<GetAnchorEntranceRes, Builder> {
    public static final ProtoAdapter<GetAnchorEntranceRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAnchorEntranceRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_OPEN = null;
    public static final Long DEFAULT_ROUND_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.show.api.pk.AnchorEntrance#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<AnchorEntrance> entrances;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_open;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long round_time;

    public static final class Builder extends Message.Builder<GetAnchorEntranceRes, Builder> {
        public List<AnchorEntrance> entrances;
        public boolean is_open;
        public Result result;
        public long round_time;

        public Builder() {
            this.entrances = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAnchorEntranceRes build() {
            return new GetAnchorEntranceRes(this.result, Boolean.valueOf(this.is_open), Long.valueOf(this.round_time), this.entrances, super.buildUnknownFields());
        }

        public Builder entrances(List<AnchorEntrance> r1) {
            Internal.checkElementsNotNull(r1);
            this.entrances = r1;
            return this;
        }

        public Builder is_open(Boolean r1) {
            this.is_open = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder round_time(Long r3) {
            this.round_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAnchorEntranceRes> r0 = ProtoAdapter.newMessageAdapter(GetAnchorEntranceRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_OPEN = Boolean.FALSE;
        DEFAULT_ROUND_TIME = 0L;
    }

    public GetAnchorEntranceRes(Result r7, Boolean r8, Long r9, List<AnchorEntrance> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAnchorEntranceRes(Result r2, Boolean r3, Long r4, List<AnchorEntrance> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.is_open = r3;
        this.round_time = r4;
        this.entrances = Internal.immutableCopyOf("entrances", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAnchorEntranceRes) == true) goto L8;
        return false;
    L8:
        GetAnchorEntranceRes r6 = (GetAnchorEntranceRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.is_open, r6.is_open) == false) goto L19;
        if (Internal.equals(this.round_time, r6.round_time) == false) goto L19;
        if (this.entrances.equals(r6.entrances) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_open;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.round_time;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.entrances.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.is_open = this.is_open.booleanValue();
        r0.round_time = this.round_time.longValue();
        r0.entrances = Internal.copyOf(this.entrances);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
